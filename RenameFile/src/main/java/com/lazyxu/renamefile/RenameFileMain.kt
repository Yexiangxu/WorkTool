package com.lazyxu.renamefile

import java.awt.BorderLayout
import java.awt.datatransfer.DataFlavor
import java.awt.dnd.DnDConstants
import java.awt.dnd.DropTarget
import java.awt.dnd.DropTargetAdapter
import java.awt.dnd.DropTargetDropEvent
import javax.swing.BorderFactory
import javax.swing.BoxLayout
import javax.swing.JButton
import javax.swing.JFrame
import javax.swing.JLabel
import javax.swing.JOptionPane
import javax.swing.JPanel
import javax.swing.JScrollPane
import javax.swing.JTextArea
import javax.swing.JTextField
import javax.swing.SwingUtilities
import javax.swing.border.EmptyBorder


class ProguardDictionaryTool () : JFrame() {

    // 生成配置（可动态修改）
    private var customPrefix = "zzhx"
    private var savePath = "./dictionary"

    private val results = java.util.ArrayList<kotlin.String>()

    // Swing 组件
    private var prefixField: JTextField? = null
    private var pathField: JTextField? = null
    private var logArea: JTextArea? = null

    init  {
        title = "Proguard 混淆字典生成工具"
        setSize(650, 450)
        defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        setLocationRelativeTo(null)
        initUI()
    }

    private fun initUI() {
        val mainPanel = JPanel()
        mainPanel.layout = BoxLayout(mainPanel, BoxLayout.Y_AXIS)
        mainPanel.border = EmptyBorder(20, 20, 20, 20)
        add(mainPanel)

        // 前缀设置
        val prefixPanel: JPanel = JPanel(BorderLayout(5, 5))
        prefixPanel.add(JLabel("自定义前缀："), BorderLayout.WEST)
        prefixField = JTextField(customPrefix)
        prefixPanel.add(prefixField, BorderLayout.CENTER)
        mainPanel.add(prefixPanel)
        mainPanel.add(javax.swing.Box.createVerticalStrut(10))

        // 路径设置 + 拖拽
        val pathPanel: JPanel = JPanel(BorderLayout(5, 5))
        pathPanel.add(JLabel("保存路径（可拖拽文件夹）："), BorderLayout.WEST)
        pathField = JTextField(savePath)
        pathPanel.add(pathField, BorderLayout.CENTER)
        mainPanel.add(pathPanel)
        mainPanel.add(javax.swing.Box.createVerticalStrut(10))

        // 拖拽支持
        enableDragDrop(pathField!!)

        // 生成按钮
        val startBtn: JButton = JButton("开始生成混淆字典")
        startBtn.font = java.awt.Font("微软雅黑", java.awt.Font.BOLD, 14)
        startBtn.background = java.awt.Color(56, 152, 229)
        startBtn.foreground = java.awt.Color.WHITE
        startBtn.isBorderPainted = false
        startBtn.isFocusPainted = false
        mainPanel.add(startBtn)
        mainPanel.add(javax.swing.Box.createVerticalStrut(15))

        // 日志区域
        logArea = JTextArea()
        logArea!!.isEditable = false
        val scroll: JScrollPane = JScrollPane(logArea)
        scroll.border = BorderFactory.createTitledBorder("生成日志")
        mainPanel.add(scroll)

        // 按钮事件
        startBtn.addActionListener(java.awt.event.ActionListener { e: java.awt.event.ActionEvent? -> startGenerate() })
    }

    // 拖拽文件夹识别
    private fun enableDragDrop(field: JTextField) {
        DropTarget(field, DnDConstants.ACTION_COPY, object : DropTargetAdapter() {
            override fun drop(e: DropTargetDropEvent) {
                try  {
                    e.acceptDrop(DnDConstants.ACTION_COPY)
                    val files: kotlin.collections.List<java.io.File> = e.transferable.getTransferData(DataFlavor.javaFileListFlavor) as kotlin.collections.List<java.io.File>
                    if (!files.isEmpty()) {
                        val folder: java.io.File = files.get(0)
                        if (folder.isDirectory) {
                            field.text = folder.absolutePath
                        }
                    }
                }catch (ex: java.lang.Exception) {
                    log("拖拽失败：" + ex.message)
                }
            }
        })
    }

    // 开始生成
    private fun startGenerate() {
        customPrefix = prefixField!!.text.trim { it <= ' ' }
        savePath = pathField!!.text.trim { it <= ' ' }

        if (customPrefix.isEmpty()) {
            JOptionPane.showMessageDialog(/*~~zbcbti~~*/this, "前缀不能为空！")
            return
        }
        if (savePath.isEmpty()) {
            JOptionPane.showMessageDialog(/*~~ywygid~~*/this, "保存路径不能为空！")
            return
        }

        log("========================================")
        log("开始生成...")
        log("前缀：$customPrefix")
        log("保存路径：$savePath")
        log("========================================")

        java.lang.Thread(java.lang.Runnable {
            results.clear()
            createDictionaryFile(ProguardDictionaryTool.Companion.packageNums)
            createDictionaryFile(ProguardDictionaryTool.Companion.classNums)
            createDictionaryFile(ProguardDictionaryTool.Companion.methodNums)
            log("✅ 全部文件生成完成！")
            log("📂 生成目录：" + java.io.File(savePath).getAbsolutePath())

        }).start()
    }

    fun createDictionaryFile(obj: kotlin.Array<kotlin.Any>) {
        var count: Int = 0
        val fileName: kotlin.String = obj.get(0) as kotlin.String
        log("正在生成：$fileName")

        while (count < obj.get(1) as Int) {
            var rdString: kotlin.String?
            while (true) {
                rdString = createDictionaryChar(obj)
                if (rdString != null && !rdString.isEmpty())break
            }
            saveLogToCache(savePath, fileName, customPrefix + rdString)
            count++
        }
    }

    private fun createDictionaryChar(obj: kotlin.Array<kotlin.Any>): kotlin.String {
        val result: java.lang.StringBuilder = java.lang.StringBuilder()
        val list: kotlin.collections.List<kotlin.Char?> = upSet()
        val len: Int = obj.get(2) as Int

        for (i in len downTo 1)  {
            result.append(list.get(i))
        }

        val res: kotlin.String = result.toString()
        if (res.isEmpty() || (res.length != len) || results.contains(res)) {
            return ""
        }
        results.add(res)
        return res
    }

    private fun upSet(): kotlin.collections.List<kotlin.Char?> {
        val c: CharArray = ProguardDictionaryTool.Companion.KEY.toCharArray()
        val lst: kotlin.collections.MutableList<kotlin.Char?> = java.util.ArrayList<kotlin.Char?>()
        for (value: kotlin.Char in c) lst.add(value)
        java.util.Collections.shuffle(lst)
        return lst
    }

    fun saveLogToCache(path: kotlin.String?, name: kotlin.String?, content: kotlin.String) {
        var outStream: java.io.FileOutputStream? = null
        try  {
            val file: java.io.File = java.io.File(path, name)
            val parent: java.io.File = file.parentFile
            if (!parent.exists())parent.mkdirs()
            if (!file.exists())file.createNewFile()

            outStream = java.io.FileOutputStream(file, true)
            outStream.write(/*~~owhgqy~~*/(content + "\n").toByteArray())
            outStream.flush()
        }catch (e: java.lang.Exception) {
            log("写入失败：" + e.message)
        }finally  {
            try  {
                if (outStream != null)outStream.close()
            }catch (ignored: java.io.IOException) {}
        }
    }

    private fun log(msg: kotlin.String) {
        SwingUtilities.invokeLater(java.lang.Runnable { logArea!!.append(msg + "\n") })
    }

    companion object {
        // 固定配置
        val isApp: kotlin.Boolean = false
        val version: Int = 1
        private val packageFileName: kotlin.String = "packageDictionary.txt"
        private val classFileName: kotlin.String = "classDictionary.txt"
        private val methodFileName: kotlin.String = "methodDictionary.txt"
        private val packageCount: Int = if (ProguardDictionaryTool.Companion.isApp)1000 else 500
        private val classCount: Int = if (ProguardDictionaryTool.Companion.isApp)3000 else 1000
        private val methodCount: Int = 5000
        private val KEY: kotlin.String = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"
        private val packageNums: kotlin.Array<kotlin.Any> = kotlin.arrayOf<kotlin.Any>(ProguardDictionaryTool.Companion.packageFileName, ProguardDictionaryTool.Companion.packageCount, 5)
        private val classNums: kotlin.Array<kotlin.Any> = kotlin.arrayOf<kotlin.Any>(ProguardDictionaryTool.Companion.classFileName, ProguardDictionaryTool.Companion.classCount, 6)
        private val methodNums: kotlin.Array<kotlin.Any> = kotlin.arrayOf<kotlin.Any>(ProguardDictionaryTool.Companion.methodFileName, ProguardDictionaryTool.Companion.methodCount, 7)
        @JvmStatic fun main(args: kotlin.Array<kotlin.String>) {
            SwingUtilities.invokeLater(java.lang.Runnable { ProguardDictionaryTool().setVisible(true) })
        }
    }}