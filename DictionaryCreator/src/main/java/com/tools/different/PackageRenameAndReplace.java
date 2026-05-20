package com.tools.different;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

public class PackageRenameAndReplace {

    public static final String ROOT_PATH = "D:\\work\\unified-k2";//项目根目录
    public static final String VERSION = "1.0.920-2.0.001";//马甲包版本号
    public static final String BEGIN = "Knw";//类名前缀

    private static final Map<String, String> PACKAGE_REPLACE_MAP = new LinkedHashMap<>();

    static {
        PACKAGE_REPLACE_MAP.put("com.google.takecare", "com.google.feedback");
        PACKAGE_REPLACE_MAP.put("com.android.ui.commo", "com.android.uibase.common");
        PACKAGE_REPLACE_MAP.put("com.larg.argrg.erg", "com.arge.bbagr.plrgd");

    }

    private static final Map<String, String> FILE_NAME_REPLACE_MAP = new LinkedHashMap<>();

    static {
        FILE_NAME_REPLACE_MAP.put("CMBitmapToGalleryEvent", BEGIN + "BitmapToGalleryEvent");
        FILE_NAME_REPLACE_MAP.put("SysNotifyReceiver", BEGIN +"NotifyReceiver");
        FILE_NAME_REPLACE_MAP.put("ZmWebViewClient", BEGIN +"WebViewClient");

        FILE_NAME_REPLACE_MAP.put("KarActivity", BEGIN + "Activity");
        FILE_NAME_REPLACE_MAP.put("KarApplication", BEGIN + "Application");
        FILE_NAME_REPLACE_MAP.put("KarFragment", BEGIN + "Fragment");
        FILE_NAME_REPLACE_MAP.put("ZyMainFragment", BEGIN + "SzMainFragment");
    }

    public static final String ROOT_FOLDER = "ReplacePackageAndClass";
    public static final String DATE_FOLDER = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    public static final String OUTPUT_ROOT = System.getProperty("user.dir")
            + File.separator + ROOT_FOLDER
            + File.separator + VERSION
            + File.separator + DATE_FOLDER;

    private static final String[] EXCLUDE_DIRS = {".idea", ".gradle", "build", "gradle", "libs", "ssp_default_config_tool"};

    public static void main(String[] args) {
        System.out.println("========== 开始执行：包目录 + 文件名 + 代码引用 一键替换 ==========\n");

        System.out.println("===== 【1/4】批量重命名包目录结构 =====");
        batchRenamePackages(ROOT_PATH, PACKAGE_REPLACE_MAP);
        System.out.println("\n===== 【2/4】批量重命名文件名 =====");
        batchRenameFileNames(ROOT_PATH);
        System.out.println("\n===== 【3/4】批量替换文件内包名 + 文件名引用 =====");
        replacePackageAndFileNameInFiles(ROOT_PATH);
        System.out.println("\n===== 【4/4】生成替换规则文件 =====");
        generateReplaceRuleFiles();
        System.out.println("\n========== ✅ 全部执行完成 ==========");
    }

    // ====================== 一、批量重命名包目录 ======================
    public static void batchRenamePackages(String rootDir, Map<String, String> packageMap) {
        for (Map.Entry<String, String> entry : packageMap.entrySet()) {
            renameSinglePackage(rootDir, entry.getKey(), entry.getValue());
        }
    }

    private static void renameSinglePackage(String rootDir, String oldPackage, String newPackage) {
        Path rootPath = Paths.get(rootDir);
        String oldPackagePath = oldPackage.replace('.', File.separatorChar);

        try {
            Files.walkFileTree(rootPath, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                    if (isExcludedFolder(dir.toFile())) return FileVisitResult.SKIP_SUBTREE;

                    if (dir.endsWith(oldPackagePath)) {
                        Path targetDir = Paths.get(dir.toString().replace(oldPackagePath,
                                newPackage.replace('.', File.separatorChar)));
                        if (!Files.exists(targetDir)) {
                            Files.createDirectories(targetDir.getParent());
                            Files.move(dir, targetDir, StandardCopyOption.ATOMIC_MOVE);
                            deleteEmptyParentDirs(dir, rootPath);
                        }
                        return FileVisitResult.SKIP_SUBTREE;
                    }
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (Exception e) {
            System.err.println("❌ 重命名失败：" + oldPackage);
            e.printStackTrace();
        }
    }

    private static boolean isExcludedFolder(File folder) {
        String name = folder.getName();
        for (String ex : EXCLUDE_DIRS) if (ex.equals(name)) return true;
        return name.startsWith(".");
    }

    private static void deleteEmptyParentDirs(Path path, Path root) throws IOException {
        Path parent = path.getParent();
        while (parent != null && !parent.equals(root)) {
            try (DirectoryStream<Path> ds = Files.newDirectoryStream(parent)) {
                if (!ds.iterator().hasNext()) {
                    Files.delete(parent);
                } else break;
            }
            parent = parent.getParent();
        }
    }

    // ====================== 二、批量重命名文件名 ======================
    private static void batchRenameFileNames(String rootPath) {
        scanAndRenameFiles(new File(rootPath));
    }

    private static void scanAndRenameFiles(File dir) {
        if (isExcludedDir(dir)) return;

        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) scanAndRenameFiles(file);
            else renameSingleFile(file);
        }
    }

    private static void renameSingleFile(File file) {
        String fileName = file.getName();
        String parentPath = file.getParentFile().getAbsolutePath();

        for (Map.Entry<String, String> entry : FILE_NAME_REPLACE_MAP.entrySet()) {
            String oldName = entry.getKey();
            String newName = entry.getValue();
            if (fileName.equals(oldName) || fileName.equals(oldName + ".java") || fileName.equals(oldName + ".kt")) {
                File newFile = new File(parentPath + File.separator + fileName.replace(oldName, newName));
                if (!newFile.exists()) file.renameTo(newFile);
            }
        }
    }

    private static boolean isExcludedDir(File dir) {
        String name = dir.getName();
        for (String ex : EXCLUDE_DIRS) if (ex.equals(name)) return true;
        return false;
    }

    // ====================== 三、批量替换文件内容 ======================
    private static void replacePackageAndFileNameInFiles(String rootPath) {
        processDirectory(new File(rootPath));
    }

    private static void processDirectory(File dir) {
        if (isExcludedDir(dir)) return;
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) processDirectory(file);
            else if (isTargetFile(file)) replaceFileContent(file);
        }
    }

    private static boolean isTargetFile(File file) {
        String name = file.getName();
        return name.endsWith(".java") || name.endsWith(".kt") || name.endsWith(".xml") || name.contains("AndroidManifest");
    }

    private static void replaceFileContent(File file) {
        try {
            String content = readFile(file);
            String newContent = content;
            boolean changed = false;

            for (Map.Entry<String, String> e : PACKAGE_REPLACE_MAP.entrySet()) {
                if (newContent.contains(e.getKey())) {
                    newContent = newContent.replace(e.getKey(), e.getValue());
                    changed = true;
                }
            }

            for (Map.Entry<String, String> e : FILE_NAME_REPLACE_MAP.entrySet()) {
                if (newContent.contains(e.getKey())) {
                    newContent = newContent.replace(e.getKey(), e.getValue());
                    changed = true;
                }
            }

            if (changed) writeFile(file, newContent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String readFile(File file) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line).append("\n");
        }
        return sb.toString();
    }

    private static void writeFile(File file, String content) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            bw.write(content);
        }
    }

    // ====================== 四、生成替换规则txt文件 ======================
    private static void generateReplaceRuleFiles() {
        File outputDir = new File(OUTPUT_ROOT);
        if (!outputDir.exists()) {
            boolean mkdirs = outputDir.mkdirs();
            if (mkdirs) {
                System.out.println("创建输出目录：" + OUTPUT_ROOT);
            }
        }

        // ---------------- 包名 ----------------
        // 1. package_before.txt
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(OUTPUT_ROOT + "/package_before.txt"), StandardCharsets.UTF_8))) {
            for (Map.Entry<String, String> e : PACKAGE_REPLACE_MAP.entrySet()) {
                bw.write(e.getKey() + "\n"); // 写入修改前
            }
            System.out.println("✅ 生成包名文件：package_before.txt");
        } catch (Exception e) {
            System.err.println("生成 package_before.txt 失败");
            e.printStackTrace();
        }

        // 2. package_after.txt
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(OUTPUT_ROOT + "/package_after.txt"), StandardCharsets.UTF_8))) {
            for (Map.Entry<String, String> e : PACKAGE_REPLACE_MAP.entrySet()) {
                bw.write(e.getValue() + "\n"); // 写入修改后
            }
            System.out.println("✅ 生成包名文件：package_after.txt");
        } catch (Exception e) {
            System.err.println("生成 package_after.txt 失败");
            e.printStackTrace();
        }

        // ---------------- 类名 ----------------
        // 3. class_before.txt
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(OUTPUT_ROOT + "/class_before.txt"), StandardCharsets.UTF_8))) {
            for (Map.Entry<String, String> e : FILE_NAME_REPLACE_MAP.entrySet()) {
                bw.write(e.getKey() + "\n"); // 写入修改前
            }
            System.out.println("✅ 生成类名文件：class_before.txt");
        } catch (Exception e) {
            System.err.println("生成 class_before.txt 失败");
            e.printStackTrace();
        }

        // 4. class_after.txt
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(OUTPUT_ROOT + "/class_after.txt"), StandardCharsets.UTF_8))) {
            for (Map.Entry<String, String> e : FILE_NAME_REPLACE_MAP.entrySet()) {
                bw.write(e.getValue() + "\n"); // 写入修改后
            }
            System.out.println("✅ 生成类名文件：class_after.txt");
        } catch (Exception e) {
            System.err.println("生成 class_after.txt 失败");
            e.printStackTrace();
        }
    }
}