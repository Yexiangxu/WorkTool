//package com.tools;
//
//import java.io.File;
//import java.nio.charset.StandardCharsets;
//import java.nio.file.Files;
//import java.util.regex.Pattern;
//
//public class RenamePackage {
//
//
//    private static final String OLD_PACKAGE = "com.dm.mecbx";
//    private static final String NEW_PACKAGE = "com.hs.tquxisg";
//
//
//    private static final String OLD_CLASS_PREFIX = "Mcbx";
//    private static final String NEW_CLASS_PREFIX = "Tqsg";
//
//
//
//    private static final String OLD_PATH = OLD_PACKAGE.replace(".", "/");
//    private static final String NEW_PATH = NEW_PACKAGE.replace(".", "/");
//    private static final File APP_ROOT = new File(System.getProperty("user.dir"), "app");
//
//    // 同时支持 java 和 javaDef 目录
//    private static final File SRC_MAIN_JAVA = new File(APP_ROOT, "src/main/java");
//    private static final File SRC_MAIN_JAVADEF = new File(APP_ROOT, "src/main/javaDef");
//
//    public static void main(String[] args) {
//        System.out.println("===== 安卓包名一键替换 + 文件夹自动清理 =====");
//
//        // 两个目录都执行移动、重命名、替换
//        processDirectory(SRC_MAIN_JAVA);
//        processDirectory(SRC_MAIN_JAVADEF);
//
//        replaceAllContent();    // 全局替换所有代码/XML/引用
//
//    }
//
//    // 统一处理一个目录（java 或 javaDef）
//    private static void processDirectory(File baseDir) {
//        movePackageFolder(baseDir);    // 移动代码包 + 删除旧包文件夹
//        renameClassFiles(baseDir);     // 重命名类文件
//    }
//
//    // ====================== 移动包目录 + 自动删除原文件夹 ======================
//    private static void movePackageFolder(File baseDir) {
//        System.out.println("  移动包目录并删除旧文件夹...");
//
//        File oldPackageDir = new File(baseDir, OLD_PATH);
//        File newPackageDir = new File(baseDir, NEW_PATH);
//
//        if (!oldPackageDir.exists()) {
//            System.out.println("  旧包目录不存在：" + oldPackageDir);
//            return;
//        }
//
//        // 创建新包目录
//        if (!newPackageDir.exists()) {
//            newPackageDir.mkdirs();
//        }
//
//        // 移动所有文件到新目录
//        File[] files = oldPackageDir.listFiles();
//        if (files != null) {
//            for (File file : files) {
//                File target = new File(newPackageDir, file.getName());
//                file.renameTo(target);
//                System.out.println("  移动：" + file.getName());
//            }
//        }
//
//        // 删除原文件夹 com\tl\xchicx
//        deleteDir(oldPackageDir);
//        System.out.println("  ✅ 已删除原包目录：" + oldPackageDir);
//
//        // 清理空目录 com\tl
//        cleanEmptyParentDirs(oldPackageDir.getParentFile());
//    }
//
//    // ====================== 强制删除文件夹 ======================
//    private static void deleteDir(File dir) {
//        if (dir.isDirectory()) {
//            File[] children = dir.listFiles();
//            if (children != null) {
//                for (File child : children) {
//                    deleteDir(child);
//                }
//            }
//        }
//        dir.delete();
//    }
//
//    // ====================== 清理空的父目录（tl → com） ======================
//    private static void cleanEmptyParentDirs(File dir) {
//        if (dir == null || !dir.isDirectory()) return;
//        File[] list = dir.listFiles();
//        if (list == null || list.length == 0) {
//            System.out.println("  清理空目录：" + dir);
//            dir.delete();
//            cleanEmptyParentDirs(dir.getParentFile());
//        }
//    }
//
//    // ====================== 重命名类文件 ======================
//    private static void renameClassFiles(File baseDir) {
//        System.out.println("  重命名类文件...");
//        File targetDir = new File(baseDir, NEW_PATH);
//        if (!targetDir.exists()) return;
//
//        try {
//            Files.walk(targetDir.toPath())
//                    .filter(p -> p.toFile().isFile())
//                    .forEach(p -> {
//                        File file = p.toFile();
//                        String name = file.getName();
//                        if (name.endsWith(".java") || name.endsWith(".kt")) {
//                            if (name.startsWith(OLD_CLASS_PREFIX)) {
//                                String newName = name.replaceFirst(
//                                        "^" + Pattern.quote(OLD_CLASS_PREFIX),
//                                        NEW_CLASS_PREFIX
//                                );
//                                File newFile = new File(file.getParentFile(), newName);
//                                file.renameTo(newFile);
//                                System.out.println("    " + name + " → " + newName);
//                            }
//                        }
//                    });
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    // ====================== 全局替换所有内容 ======================
//    private static void replaceAllContent() {
//        System.out.println("\n✏️ 全局替换代码 & XML 内容...");
//        String[] exts = {"java", "kt", "xml", "gradle", "manifest"};
//        walkAndReplace(APP_ROOT, exts);
//    }
//
//    private static void walkAndReplace(File dir, String[] exts) {
//        File[] files = dir.listFiles();
//        if (files == null) return;
//
//        for (File f : files) {
//            String name = f.getName();
//            if (name.equals("build") || name.equals(".gradle") || name.equals(".idea"))
//                continue;
//
//            if (f.isDirectory()) {
//                walkAndReplace(f, exts);
//            } else {
//                String ext = getExtension(f.getName());
//                for (String e : exts) {
//                    if (e.equals(ext)) {
//                        replaceContent(f);
//                        break;
//                    }
//                }
//            }
//        }
//    }
//
//    private static void replaceContent(File file) {
//        try {
//            String content = Files.readString(file.toPath(), StandardCharsets.UTF_8);
//
//            // 替换包名
//            content = content.replace(OLD_PACKAGE, NEW_PACKAGE);
//            content = content.replace(OLD_PATH, NEW_PATH);
//
//            // 替换类名
//            content = content.replace(OLD_CLASS_PREFIX, NEW_CLASS_PREFIX);
//
//            Files.writeString(file.toPath(), content, StandardCharsets.UTF_8);
//        } catch (Exception e) {
//            // 忽略无法读取的文件
//        }
//    }
//
//    private static String getExtension(String fileName) {
//        int dot = fileName.lastIndexOf('.');
//        return dot == -1 ? "" : fileName.substring(dot + 1).toLowerCase();
//    }
//}