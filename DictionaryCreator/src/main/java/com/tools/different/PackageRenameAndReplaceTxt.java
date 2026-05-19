package com.tools.different;

import java.io.*;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class PackageRenameAndReplaceTxt {

    // ====================== 配置 ======================
    public static final String ROOT_PATH = "D:\\work\\unified-k2"; // 项目根目录
    public static final String VERSION = "1.9.2-2.0.001";           // 马甲包版本

    //四个txt文件目录
    public static final String RULE_DIR = "D:\\workperson\\WorkTool\\DictionaryCreator\\src\\main\\java\\com\\tools\\different";

    public static final String ROOT_FOLDER = "ReplacePackageAndClass";
    public static final String DATE_FOLDER = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    public static final String OUTPUT_ROOT = System.getProperty("user.dir")
            + File.separator + ROOT_FOLDER
            + File.separator + VERSION
            + File.separator + DATE_FOLDER;

    private static final String[] EXCLUDE_DIRS = {".idea", ".gradle", "build", "gradle", "libs"};

    private static final Map<String, String> PACKAGE_REPLACE_MAP = new LinkedHashMap<>();
    private static final Map<String, String> FILE_NAME_REPLACE_MAP = new LinkedHashMap<>();


    public static void main(String[] args) {
        System.out.println("当前类所在目录 = " + RULE_DIR);
        try {
            loadPackageRulesFromTxt();
            loadClassRulesFromTxt();
            System.out.println("==== PACKAGE_REPLACE_MAP ====");
            PACKAGE_REPLACE_MAP.forEach((k, v) -> System.out.println(k + " -> " + v));

            System.out.println("==== FILE_NAME_REPLACE_MAP ====");
            FILE_NAME_REPLACE_MAP.forEach((k, v) -> System.out.println(k + " -> " + v));

            System.out.println("===== 【1/4】批量重命名包目录结构 =====");
            batchRenamePackages(ROOT_PATH, PACKAGE_REPLACE_MAP);
            System.out.println("\n===== 【2/4】批量重命名文件名 =====");
            batchRenameFileNames(ROOT_PATH);
            System.out.println("\n===== 【3/4】批量替换文件内包名 + 文件名引用 =====");
            replacePackageAndFileNameInFiles(ROOT_PATH);
            System.out.println("\n===== 【4/4】生成替换规则文件 =====");
            generateReplaceRuleFiles();
            System.out.println("\n========== ✅ 全部执行完成 ==========");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    // ====================== 读取规则 ======================
    private static void loadPackageRulesFromTxt() throws Exception {
        List<String> before = readLinesFromSameDir("package_before.txt");
        List<String> after = readLinesFromSameDir("package_after.txt");
        for (int i = 0; i < before.size(); i++) {
            PACKAGE_REPLACE_MAP.put(before.get(i).trim(), after.get(i).trim());
        }
    }

    private static void loadClassRulesFromTxt() throws Exception {
        List<String> before = readLinesFromSameDir("class_before.txt");
        List<String> after = readLinesFromSameDir("class_after.txt");
        for (int i = 0; i < before.size(); i++) {
            FILE_NAME_REPLACE_MAP.put(before.get(i).trim(), after.get(i).trim());
        }
    }

    private static List<String> readLinesFromSameDir(String fileName) throws IOException {
        File file = new File(RULE_DIR, fileName);
        if (!file.exists()) throw new RuntimeException(file.getAbsolutePath() + " 文件不存在");
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) lines.add(line);
        }
        return lines;
    }



    private static boolean isExcluded(File f) {
        for (String s : EXCLUDE_DIRS) if (s.equals(f.getName())) return true;
        return f.getName().startsWith(".");
    }


    private static void scan(File dir) {
        if (isExcluded(dir)) return;
        File[] files = dir.listFiles();
        if (files == null) return;
        for (File f : files) {
            if (f.isDirectory()) scan(f);
            else rename(f);
        }
    }

    private static void rename(File file) {
        String name = file.getName();
        for (Map.Entry<String, String> entry : FILE_NAME_REPLACE_MAP.entrySet()) {
            if (name.contains(entry.getKey())) {
                file.renameTo(new File(file.getParent(), name.replace(entry.getKey(), entry.getValue())));
            }
        }
    }


    private static void process(File dir) {
        if (isExcluded(dir)) return;
        File[] files = dir.listFiles();
        if (files == null) return;
        for (File f : files) {
            if (f.isDirectory()) process(f);
            else if (target(f)) replace(f);
        }
    }

    private static boolean target(File f) {
        String n = f.getName();
        return n.endsWith(".java") || n.endsWith(".kt") || n.endsWith(".xml") || n.contains("AndroidManifest");
    }

    private static void replace(File file) {
        try {
            String content = read(file);
            String tmp = content;

            for (Map.Entry<String, String> e : PACKAGE_REPLACE_MAP.entrySet()) {
                tmp = tmp.replace(e.getKey(), e.getValue());
            }
            for (Map.Entry<String, String> e : FILE_NAME_REPLACE_MAP.entrySet()) {
                tmp = tmp.replace(e.getKey(), e.getValue());
            }

            if (!content.equals(tmp)) {
                write(file, tmp);
                System.out.println("替换：" + file.getName());
            }
        } catch (Exception ignored) {}
    }

    private static String read(File f) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line).append("\n");
        }
        return sb.toString();
    }

    private static void write(File f, String c) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) {
            bw.write(c);
        }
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

