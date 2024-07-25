package com.lazyxu.renamehelp;

import com.lazyxu.renamehelp.qrenameback.Log;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;

public class DirectoryUtil {

    public synchronized static void renameAndDeletePackageDirectory(String folderPath, String targetFileName, String newName) {
        Path startPath = Paths.get(folderPath);
        String oldPath = targetFileName.replace('.', File.separatorChar);
        String newPath = newName.replace('.', File.separatorChar);

        try {
            Files.walkFileTree(startPath, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                    // 检查路径是否包含 com/songh/lib_sy
                    Path relativePath = startPath.relativize(dir);
                    if (relativePath.toString().endsWith(oldPath)) {
                        Path newDir = startPath.resolve(relativePath.toString().replace(oldPath, newPath));
                        Files.createDirectories(newDir.getParent());
                        Files.move(dir, newDir, StandardCopyOption.REPLACE_EXISTING);
                        deleteDirectoryRecursively(dir); // 删除旧的文件夹
                        return FileVisitResult.SKIP_SUBTREE; // 跳过重命名的文件夹的子目录
                    }
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private synchronized static void deleteDirectoryRecursively(Path path) throws IOException {
        try {
            Files.walkFileTree(path, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    Files.delete(file);
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                    Files.delete(dir);
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (IOException e) {
        }
    }
}
