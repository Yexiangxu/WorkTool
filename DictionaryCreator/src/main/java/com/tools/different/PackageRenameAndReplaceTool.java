package com.tools.different;

import java.io.*;
import java.net.URL;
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

public class PackageRenameAndReplaceTool {

    // ====================== 配置 ======================
    public static final String ROOT_PATH = "D:\\work\\unified-k2";
    public static final String VERSION = "1.9.3";

    // ✅【唯一正确】什么都不写死，纯获取当前类所在目录
    public static final String RULE_DIR = getSelfDir();

    public static final String ROOT_FOLDER = "ReplacePackageAndClass";
    public static final String DATE_FOLDER = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    public static final String OUTPUT_ROOT = System.getProperty("user.dir")
            + File.separator + ROOT_FOLDER
            + File.separator + VERSION
            + File.separator + DATE_FOLDER;

    private static final String[] EXCLUDE_DIRS = {".idea", ".gradle", "build", "gradle", "libs"};
    // ==================================================

    private static final Map<String, String> PACKAGE_REPLACE_MAP = new LinkedHashMap<>();
    private static final Map<String, String> FILE_NAME_REPLACE_MAP = new LinkedHashMap<>();

    // ==============================================
    // ✅ ✅ ✅ 【终极方法】
    // 纯获取：当前类 PackageRenameAndReplaceTool 所在目录
    // 不写死、不拼接、不替换、不硬编码！！！
    // ==============================================
    private static String getSelfDir() {
        URL url = PackageRenameAndReplaceTool.class.getResource("");
        File classFile = new File(url.getFile());
        return classFile.getAbsolutePath();
    }

    public static void main(String[] args) {
        System.out.println("当前类所在目录 = " + RULE_DIR);
        try {
            loadPackageRulesFromTxt();
            loadClassRulesFromTxt();
            batchRenamePackages(ROOT_PATH, PACKAGE_REPLACE_MAP);
            batchRenameFileNames(ROOT_PATH);
            replacePackageAndFileNameInFiles(ROOT_PATH);
            generateReplaceRuleFiles();
            System.out.println("✅ 完成");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // region 读取规则
    private static void loadPackageRulesFromTxt() throws Exception {
        List<String> before = readLines(RULE_DIR + "/package_before.txt");
        List<String> after = readLines(RULE_DIR + "/package_after.txt");
        for (int i = 0; i < before.size(); i++) {
            PACKAGE_REPLACE_MAP.put(before.get(i).trim(), after.get(i).trim());
        }
    }

    private static void loadClassRulesFromTxt() throws Exception {
        List<String> before = readLines(RULE_DIR + "/class_before.txt");
        List<String> after = readLines(RULE_DIR + "/class_after.txt");
        for (int i = 0; i < before.size(); i++) {
            FILE_NAME_REPLACE_MAP.put(before.get(i).trim(), after.get(i).trim());
        }
    }

    private static List<String> readLines(String path) throws Exception {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) lines.add(line);
        }
        return lines;
    }
    // endregion

    // region 重命名包
    public static void batchRenamePackages(String root, Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            renameSinglePackage(root, entry.getKey(), entry.getValue());
        }
    }

    private static void renameSinglePackage(String root, String oldPkg, String newPkg) {
        Path rootPath = Paths.get(root);
        String oldPath = oldPkg.replace('.', File.separatorChar);
        try {
            Files.walkFileTree(rootPath, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                    if (isExcluded(dir.toFile())) return FileVisitResult.SKIP_SUBTREE;
                    if (dir.endsWith(oldPath)) {
                        Path target = Paths.get(dir.toString().replace(oldPath, newPkg.replace('.', File.separatorChar)));
                        try {
                            Files.createDirectories(target.getParent());
                            Files.move(dir, target, StandardCopyOption.ATOMIC_MOVE);
                        } catch (Exception ignored) {}
                        return FileVisitResult.SKIP_SUBTREE;
                    }
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (Exception ignored) {}
    }

    private static boolean isExcluded(File f) {
        for (String s : EXCLUDE_DIRS) if (s.equals(f.getName())) return true;
        return f.getName().startsWith(".");
    }
    // endregion

    // region 重命名文件
    private static void batchRenameFileNames(String root) {
        scan(new File(root));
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
    // endregion

    // region 替换内容（已修复报错）
    private static void replacePackageAndFileNameInFiles(String root) {
        process(new File(root));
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
            String line; while ((line = br.readLine()) != null) sb.append(line).append("\n");
        }
        return sb.toString();
    }

    private static void write(File f, String c) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) {
            bw.write(c);
        }
    }
    // endregion

    private static void generateReplaceRuleFiles() {
        new File(OUTPUT_ROOT).mkdirs();
    }
}