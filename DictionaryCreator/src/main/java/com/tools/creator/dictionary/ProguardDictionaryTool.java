package com.tools.creator.dictionary;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.datatransfer.DataFlavor;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetAdapter;
import java.awt.dnd.DropTargetDropEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

public class ProguardDictionaryTool extends JFrame {

    // 初始前缀为空、默认路径改成 D:/zm混淆字典/
    private String customPrefix = "";
    private String savePath = new File("").getAbsolutePath() + File.separator + "zm混淆字典" + File.separator;

    // 固定配置
    public static final boolean isApp = false;
    public static final int version = 1;
    private static final String packageFileName = "packageDictionary.txt";
    private static final String classFileName = "classDictionary.txt";
    private static final String methodFileName = "methodDictionary.txt";
    private static final int packageCount = isApp ? 1000 : 500;
    private static final int classCount = isApp ? 3000 : 1000;
    private static final int methodCount = 5000;
    private static final String KEY = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final Object[] packageNums = {packageFileName, packageCount, 5};
    private static final Object[] classNums = {classFileName, classCount, 6};
    private static final Object[] methodNums = {methodFileName, methodCount, 7};
    private final ArrayList<String> results = new ArrayList<>();

    // Swing 组件
    private JTextField prefixField;
    private JTextField pathField;
    private JTextArea logArea;

    public ProguardDictionaryTool() {
        setTitle("Proguard 混淆字典生成工具");
        setSize(800, 600);  // 增大窗口尺寸
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        add(mainPanel);

        // 前缀设置
        JPanel prefixPanel = new JPanel(new BorderLayout(5, 5));
        prefixPanel.add(new JLabel("自定义前缀："), BorderLayout.WEST);
        // 输入框 + 占位提示 eg: zzhx
        prefixField = new HintTextField("请填写项目简称");
        prefixPanel.add(prefixField, BorderLayout.CENTER);
        mainPanel.add(prefixPanel);
        mainPanel.add(Box.createVerticalStrut(10));

        // 路径设置 + 拖拽
        JPanel pathPanel = new JPanel(new BorderLayout(5, 5));
        pathPanel.add(new JLabel("保存路径（可拖拽文件夹）："), BorderLayout.WEST);
        pathField = new JTextField(savePath);
        pathPanel.add(pathField, BorderLayout.CENTER);
        mainPanel.add(pathPanel);
        mainPanel.add(Box.createVerticalStrut(10));

        // 拖拽支持
        enableDragDrop(pathField);

        // 生成按钮
        JButton startBtn = new JButton("开始生成混淆字典");
        startBtn.setFont(new Font("微软雅黑", Font.BOLD, 14));
        startBtn.setBackground(new Color(56, 152, 229));
        startBtn.setForeground(Color.WHITE);
        startBtn.setBorderPainted(false);
        startBtn.setFocusPainted(false);

        // 按钮居中
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(startBtn);
        mainPanel.add(btnPanel);
        mainPanel.add(Box.createVerticalStrut(15));

        // 日志区域 - 白色背景黑色文字
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("宋体", Font.PLAIN, 12));
        logArea.setBackground(Color.WHITE);
        logArea.setForeground(Color.BLACK);
        logArea.setCaretColor(Color.BLACK);

        JScrollPane scroll = new JScrollPane(logArea);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(56, 152, 229), 2),
                "生成日志",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("微软雅黑", Font.BOLD, 12),
                new Color(56, 152, 229)
        ));

        // 设置滚动面板的首选大小，让日志区域占据更多空间
        scroll.setPreferredSize(new Dimension(750, 400));
        scroll.setMinimumSize(new Dimension(400, 300));

        mainPanel.add(scroll);

        // 按钮事件
        startBtn.addActionListener(e -> startGenerate());
    }

    // 拖拽文件夹识别
    private void enableDragDrop(JTextField field) {
        new DropTarget(field, DnDConstants.ACTION_COPY, new DropTargetAdapter() {
            @Override
            public void drop(DropTargetDropEvent e) {
                try {
                    e.acceptDrop(DnDConstants.ACTION_COPY);
                    List<File> files = (List<File>) e.getTransferable().getTransferData(DataFlavor.javaFileListFlavor);
                    if (!files.isEmpty()) {
                        File folder = files.get(0);
                        if (folder.isDirectory()) {
                            field.setText(folder.getAbsolutePath());
                        }
                    }
                } catch (Exception ex) {
                    log("拖拽失败：" + ex.getMessage());
                }
            }
        });
    }

    // 开始生成
    private void startGenerate() {
        customPrefix = prefixField.getText().trim();
        savePath = pathField.getText().trim();

        if (customPrefix.isEmpty()) {
            JOptionPane.showMessageDialog(this, "前缀不能为空！");
            return;
        }
        if (savePath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "保存路径不能为空！");
            return;
        }

        // 清空日志
        logArea.setText("");

        log("========================================");
        log("开始生成...");
        log("前缀：" + customPrefix);
        log("保存路径：" + savePath);
        log("========================================");

        new Thread(() -> {
            results.clear();
            createDictionaryFile(packageNums);
            createDictionaryFile(classNums);
            createDictionaryFile(methodNums);
            log("========================================");
            log("全部文件生成完成！");
            log("生成目录：" + new File(savePath).getAbsolutePath());
            log("========================================");
        }).start();
    }

    public void createDictionaryFile(final Object[] obj) {
        int count = 0;
        String fileName = (String) obj[0];
        log("正在生成：" + fileName);

        while (count < (Integer) obj[1]) {
            String rdString;
            while (true) {
                rdString = createDictionaryChar(obj);
                if (rdString != null && !rdString.isEmpty()) break;
            }
            saveLogToCache(savePath, fileName, customPrefix + rdString);
            count++;

            // 每生成100条显示一次进度
            if (count % 100 == 0) {
                log("  进度：" + count + "/" + obj[1]);
            }
        }
        log(fileName + " 生成完成，共 " + count + " 条");
    }

    private String createDictionaryChar(Object[] obj) {
        StringBuilder result = new StringBuilder();
        List<Character> list = upSet();
        int len = (Integer) obj[2];

        for (int i = len; i > 0; i--) {
            result.append(list.get(i));
        }

        String res = result.toString();
        if (res.isEmpty() || res.length() != len || results.contains(res)) {
            return "";
        }
        results.add(res);
        return res;
    }

    private List<Character> upSet() {
        char[] c = KEY.toCharArray();
        List<Character> lst = new ArrayList<>();
        for (char value : c) lst.add(value);
        Collections.shuffle(lst);
        return lst;
    }

    public void saveLogToCache(String path, String name, String content) {
        BufferedWriter writer = null;
        try {
            File file = new File(path, name);
            File parent = file.getParentFile();
            if (!parent.exists()) parent.mkdirs();
            if (!file.exists()) file.createNewFile();

            // 使用UTF-8编码写入，解决乱码问题
            writer = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(file, true), StandardCharsets.UTF_8));
            writer.write(content + "\n");
            writer.flush();
        } catch (Exception e) {
            log("写入失败：" + e.getMessage());
        } finally {
            try {
                if (writer != null) writer.close();
            } catch (IOException ignored) {
            }
        }
    }

    private void log(String msg) {
        SwingUtilities.invokeLater(() -> {
            logArea.append(msg + "\n");
            // 自动滚动到底部
            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }

    // 自定义带占位提示的输入框
    static class HintTextField extends JTextField {
        private final String hint;

        public HintTextField(String hint) {
            this.hint = hint;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getText().isEmpty()) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.GRAY);
                g2.drawString(hint, 8, getHeight() / 2 + 5);
            }
        }
    }

    public static void main(String[] args) {
        // 设置系统属性，解决可能的乱码问题
        System.setProperty("file.encoding", "UTF-8");
        SwingUtilities.invokeLater(() -> new ProguardDictionaryTool().setVisible(true));
    }
}