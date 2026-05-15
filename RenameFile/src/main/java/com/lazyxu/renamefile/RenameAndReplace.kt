package com.lazyxu.renamefile


import java.io.File
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

object RenameAndReplace {

    private val renameMap = ConcurrentHashMap<String, String>()
    fun renameAndReplace(folderPath: String, oldPrefix: String, newPrefix: String) {
        val rootDir = File(folderPath)
        if (!rootDir.exists() || !rootDir.isDirectory) {
            println("无效路径：$folderPath")
            return
        }
        // 使用固定线程池
        val threadPool = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors())

        // Step 1: 收集并重命名文件
        val filesToRename = rootDir.walkTopDown()
            .filter { it.isFile && it.name.startsWith(oldPrefix) }
            .toList()

        for (file in filesToRename) {
            threadPool.execute {
                val newName = file.name.replaceFirst(oldPrefix, newPrefix)
                val newFile = File(file.parentFile, newName)
                val success = file.renameTo(newFile)
                if (success) {
                    renameMap[file.nameWithoutExtension] = newFile.nameWithoutExtension
                    println("✅ 重命名文件: ${file.name} -> ${newFile.name}")
                } else {
                    println("❌ 重命名失败: ${file.name}")
                }
            }
        }

        threadPool.shutdown()
        threadPool.awaitTermination(5, TimeUnit.MINUTES)

        // Step 2: 替换文件内容中的引用
        val allFiles =
            rootDir.walkTopDown().filter { it.isFile && it.canRead() && it.canWrite() }.toList()
        val contentThreadPool =
            Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors())

        for (file in allFiles) {
            contentThreadPool.execute {
                var content = file.readText()
                var modified = false
                renameMap.forEach { (oldName, newName) ->
                    if (content.contains(oldName)) {
                        content = content.replace(oldName, newName)
                        modified = true
                    }
                }
                if (modified) {
                    file.writeText(content)
                    println("✏️ 更新内容: ${file.name}")
                }
            }
        }
        contentThreadPool.shutdown()
        contentThreadPool.awaitTermination(10, TimeUnit.MINUTES)
        println("所有操作完成！")
    }
}
