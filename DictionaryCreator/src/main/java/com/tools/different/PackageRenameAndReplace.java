package com.tools.different;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 一键完成：
 * 1. 重命名包目录（文件夹）
 * 2. 替换文件内包名
 * 3. 重命名文件名
 * 4. 替换所有文件中对旧文件名的引用
 * 5. 自动生成替换规则txt文件 + 按日期版本创建文件夹
 */
public class PackageRenameAndReplace {

    public static final String ROOT_PATH = "D:\\work\\unified-k2";//项目根目录
    public static final String VERSION = "1.9.2";//版本号（输出文件夹名）
    private static final Map<String, String> PACKAGE_REPLACE_MAP = new LinkedHashMap<>();//包名替换规则：旧包名 → 新包名
    static {
        // 包名替换（文件夹）
        PACKAGE_REPLACE_MAP.put("com.larg.argrg.erg", "com.aebe.ntsh.rthh");
    }

    private static final Map<String, String> FILE_NAME_REPLACE_MAP = new LinkedHashMap<>();//文件名替换规则：不带后缀 / 带后缀 都支持
    static {
        // 在这里配置要重命名的文件
        FILE_NAME_REPLACE_MAP.put("KarActivity", "KnewActivity");
        FILE_NAME_REPLACE_MAP.put("KarApplication", "KnewApplication");
        FILE_NAME_REPLACE_MAP.put("KarFragment", "KnewFragment");
    }

    public static final String ROOT_FOLDER = "ReplacePackageAndClass";


    /**
     * 获取当前日期 年月日
     */
    public static final String DATE_FOLDER = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

    // 最终输出目录：工具同级/ReplacePackageAndClass/1.9.2/20251231
    public static final String OUTPUT_ROOT = System.getProperty("user.dir")
            + File.separator + ROOT_FOLDER
            + File.separator + VERSION
            + File.separator + DATE_FOLDER;



    /**
     * 需要跳过的目录（不重命名、不替换内容）
     */
    private static final String[] EXCLUDE_DIRS = {
            ".idea", ".gradle", "build", "gradle", "libs", "ssp_default_config_tool"
    };
    // ========================================================================

    public static void main(String[] args) {
        System.out.println("========== 开始执行：包目录 + 文件名 + 代码引用 一键替换 ==========\n");

        // 1. 重命名包目录
        System.out.println("===== 【1/4】批量重命名包目录结构 =====");
        batchRenamePackages(ROOT_PATH, PACKAGE_REPLACE_MAP);

        // 2. 重命名文件名
        System.out.println("\n===== 【2/4】批量重命名文件名 =====");
        batchRenameFileNames(ROOT_PATH);

        // 3. 替换文件内 包名 + 文件名引用
        System.out.println("\n===== 【3/4】批量替换文件内包名 + 文件名引用 =====");
        replacePackageAndFileNameInFiles(ROOT_PATH);

        // 4. 生成替换规则txt文件 + 自动创建文件夹
        System.out.println("\n===== 【4/4】生成替换规则文件 =====");
        generateReplaceRuleFiles();

        System.out.println("\n========== ✅ 全部执行完成 ==========");
    }

    // region ====================== 一、批量重命名包目录 ======================
    public static void batchRenamePackages(String rootDir, Map<String, String> packageMap) {
        for (Map.Entry<String, String> entry : packageMap.entrySet()) {
            String oldPackage = entry.getKey();
            String newPackage = entry.getValue();
            System.out.println("\n【处理目录】" + oldPackage + " → " + newPackage);
            renameSinglePackage(rootDir, oldPackage, newPackage);
        }
    }

    private static void renameSinglePackage(String rootDir, String oldPackage, String newPackage) {
        Path rootPath = Paths.get(rootDir);
        String oldPackagePath = oldPackage.replace('.', File.separatorChar);

        try {
            Files.walkFileTree(rootPath, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                    if (isExcludedFolder(dir.toFile())) {
                        return FileVisitResult.SKIP_SUBTREE;
                    }

                    if (dir.endsWith(oldPackagePath)) {
                        Path targetDir = Paths.get(dir.toString().replace(oldPackagePath,
                                newPackage.replace('.', File.separatorChar)));

                        System.out.println("找到目录：" + dir);
                        System.out.println("重命名为 → " + targetDir);

                        if (!Files.exists(targetDir)) {
                            Files.createDirectories(targetDir.getParent());
                            Files.move(dir, targetDir, StandardCopyOption.ATOMIC_MOVE);
                            deleteEmptyParentDirs(dir, rootPath);
                        } else {
                            System.out.println("目标已存在，跳过");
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
        for (String ex : EXCLUDE_DIRS) {
            if (ex.equals(name)) return true;
        }
        return name.startsWith(".");
    }

    private static void deleteEmptyParentDirs(Path path, Path root) throws IOException {
        Path parent = path.getParent();
        while (parent != null && !parent.equals(root)) {
            if (isDirectoryEmpty(parent)) {
                Files.delete(parent);
            } else {
                break;
            }
            parent = parent.getParent();
        }
    }

    private static boolean isDirectoryEmpty(Path dir) throws IOException {
        List<Path> files = new ArrayList<>();
        Files.list(dir).forEach(files::add);
        return files.isEmpty();
    }
    // endregion

    // region ====================== 二、批量重命名文件名 ======================
    private static void batchRenameFileNames(String rootPath) {
        File rootFile = new File(rootPath);
        if (rootFile.exists()) {
            scanAndRenameFiles(rootFile);
        }
    }

    private static void scanAndRenameFiles(File dir) {
        if (isExcludedDir(dir)) return;

        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                scanAndRenameFiles(file);
            } else {
                renameSingleFile(file);
            }
        }
    }

    private static void renameSingleFile(File file) {
        String fileName = file.getName();
        String parentPath = file.getParentFile().getAbsolutePath();

        for (Map.Entry<String, String> entry : FILE_NAME_REPLACE_MAP.entrySet()) {
            String oldName = entry.getKey();
            String newName = entry.getValue();

            // 匹配规则：完全匹配 或 带后缀匹配
            if (fileName.equals(oldName) || fileName.equals(oldName + ".java") || fileName.equals(oldName + ".kt")) {
                String newFileName = fileName.replace(oldName, newName);
                File newFile = new File(parentPath + File.separator + newFileName);

                if (!newFile.exists()) {
                    boolean success = file.renameTo(newFile);
                    if (success) {
                        System.out.println("文件重命名：" + fileName + " → " + newFileName);
                    }
                } else {
                    System.out.println("文件已存在，跳过：" + newFileName);
                }
            }
        }
    }
    // endregion

    // region ====================== 三、批量替换：包名 + 文件名引用 ======================
    private static void replacePackageAndFileNameInFiles(String rootPath) {
        File rootFile = new File(rootPath);
        if (rootFile.exists()) {
            processDirectory(rootFile);
        }
    }

    private static void processDirectory(File dir) {
        if (isExcludedDir(dir)) return;

        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                processDirectory(file);
            } else {
                if (isTargetFile(file)) {
                    replaceFileContent(file);
                }
            }
        }
    }

    private static boolean isExcludedDir(File dir) {
        String name = dir.getName();
        for (String ex : EXCLUDE_DIRS) {
            if (ex.equals(name)) return true;
        }
        return false;
    }

    private static boolean isTargetFile(File file) {
        String name = file.getName();
        return name.endsWith(".java")
                || name.endsWith(".kt")
                || name.endsWith(".xml")
                || name.contains("AndroidManifest");
    }

    /**
     * 同时替换：包名 + 文件名引用
     */
    private static void replaceFileContent(File file) {
        try {
            String content = readFile(file);
            String newContent = content;
            boolean changed = false;

            // 1. 替换包名
            for (Map.Entry<String, String> entry : PACKAGE_REPLACE_MAP.entrySet()) {
                if (newContent.contains(entry.getKey())) {
                    newContent = newContent.replace(entry.getKey(), entry.getValue());
                    changed = true;
                }
            }

            // 2. 替换文件名引用（核心新增）
            for (Map.Entry<String, String> entry : FILE_NAME_REPLACE_MAP.entrySet()) {
                if (newContent.contains(entry.getKey())) {
                    newContent = newContent.replace(entry.getKey(), entry.getValue());
                    changed = true;
                }
            }

            if (changed) {
                writeFile(file, newContent);
                System.out.println("已替换引用：" + file.getAbsolutePath());
            }
        } catch (Exception e) {
            System.err.println("处理文件失败：" + file.getAbsolutePath());
            e.printStackTrace();
        }
    }

    private static String readFile(File file) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }
        return sb.toString();
    }

    private static void writeFile(File file, String content) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            bw.write(content);
        }
    }
    // endregion

    // region ====================== 四、生成替换规则txt文件（新增合并） ======================
    /**
     * 生成替换规则文件：packagename.txt + classname.txt
     */
    private static void generateReplaceRuleFiles() {
        // 创建输出目录
        File outputDir = new File(OUTPUT_ROOT);
        if (!outputDir.exists()) {
            boolean mkdirs = outputDir.mkdirs();
            if (mkdirs) {
                System.out.println("创建输出目录：" + OUTPUT_ROOT);
            }
        }

        // 保存新包名
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(OUTPUT_ROOT + "/packagename.txt"), StandardCharsets.UTF_8))) {
            for (Map.Entry<String, String> e : PACKAGE_REPLACE_MAP.entrySet()) {
                bw.write(e.getValue() + "\n");
            }
            System.out.println("✅ 生成包名文件：packagename.txt");
        } catch (Exception e) {
            System.err.println("生成包名文件失败");
            e.printStackTrace();
        }

        // 保存新类名
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(OUTPUT_ROOT + "/classname.txt"), StandardCharsets.UTF_8))) {
            for (Map.Entry<String, String> e : FILE_NAME_REPLACE_MAP.entrySet()) {
                bw.write(e.getValue() + "\n");
            }
            System.out.println("✅ 生成类名文件：classname.txt");
        } catch (Exception e) {
            System.err.println("生成类名文件失败");
            e.printStackTrace();
        }
    }
    // endregion
}