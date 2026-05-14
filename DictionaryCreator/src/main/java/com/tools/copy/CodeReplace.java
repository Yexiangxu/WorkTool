package com.tools.copy;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

public class CodeReplace {
    private static final String appName = "hksm";
    private static final File rootPath = new File("D:\\work\\unified-k2");
    //按顺序执行
    private static final Map<String, String> REPLACE_MAP = new LinkedHashMap<>();

    // 需要删除的文件名单
    private static final String[] DELETE_FILES = {
            "dialog_again_police_view.xml",
            "dialog_private_police_view.xml"
    };

    static {
        //兼容以前的纯净包,必须放在最前面
        REPLACE_MAP.put("com.google.mate.push.PurApplication", "com.larg.argrg.erg.utils.KarApplication");
        REPLACE_MAP.put("PurApplication", "KarApplication");
        REPLACE_MAP.put(".constant.Constants.MODULE_MINE_ABOUT", ".configs.MODULE_MINE_ABOUT");//lib_base文件夹名
        REPLACE_MAP.put(".constant.H5", ".configs.H5");
        REPLACE_MAP.put(".constant.H5", ".configs.H5");
        REPLACE_MAP.put(".constant.H5", ".configs.H5");
        //  =====================

        REPLACE_MAP.put("PuFragment", "KarFragment");//BaseFragment
        REPLACE_MAP.put("PuBaseApplication", "KarApplication");
        REPLACE_MAP.put("com.google.mate.push", "com.larg.argrg.erg");//lib_base文件夹名
        REPLACE_MAP.put("com.google.helper", "com.google.takecare");//
        REPLACE_MAP.put("com.hyx.hxxji", "com.xwc.huiqyd");//A项目app下包名，B项目App下包名(有的项目投放包和纯净包app下包名不一样)
    }

    public static void main(String[] args) {
        // 项目根目录
        // 需要扫描的目录（严格按你要求）
        String[] scanDirs = {
                rootPath + "/app/src",
                rootPath + "/sport_zy/src",
                rootPath + "/vest_base/src",
                rootPath + "/lib_flavors/src/" + appName
        };

        System.out.println("===== 开始批量替换代码 =====");
        for (String dir : scanDirs) {
            File file = new File(dir);
            if (file.exists()) {
                System.out.println("扫描目录：" + dir);
                processDirectory(file);
            } else {
                System.out.println("目录不存在，跳过：" + dir);
            }
        }
        System.out.println("===== 替换 + 删除文件完成！=====");
    }

    // 遍历文件夹
    private static void processDirectory(File dir) {
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                processDirectory(file);
            } else {
                // 先执行删除逻辑
                deleteTargetFile(file);

                // 再执行替换逻辑
                if (isTargetFile(file)) {
                    replaceFileContent(file);
                }
            }
        }
    }

    // ===================== 独立提取的删除文件方法 =====================

    /**
     * 独立方法：删除指定名称的文件
     */
    private static void deleteTargetFile(File file) {
        String fileName = file.getName();
        // 遍历需要删除的文件名
        for (String deleteFile : DELETE_FILES) {
            if (fileName.equals(deleteFile)) {
                try {
                    boolean deleted = file.delete();
                    if (deleted) {
                        System.out.println("✅ 已删除文件：" + file.getAbsolutePath());
                    } else {
                        System.err.println("❌ 删除失败：" + file.getAbsolutePath());
                    }
                } catch (Exception e) {
                    System.err.println("❌ 删除异常：" + file.getAbsolutePath() + " 错误：" + e.getMessage());
                }
            }
        }
    }
    // ================================================================

    // 只处理 Java / Kotlin / XML
    private static boolean isTargetFile(File file) {
        String name = file.getName();
        return name.endsWith(".java") || name.endsWith(".kt") || name.endsWith(".xml")||
                name.endsWith("AndroidManifest.xml");
    }

    // 核心替换逻辑（Java 8 兼容）
    private static void replaceFileContent(File file) {
        try {
            // Java 8 读取文件（兼容所有版本）
            String content = readFileToString(file);
            String newContent = content;

            boolean changed = false;
            for (Map.Entry<String, String> entry : REPLACE_MAP.entrySet()) {
                String oldStr = entry.getKey();
                String newStr = entry.getValue();

                if (newContent.contains(oldStr)) {
                    newContent = newContent.replace(oldStr, newStr);
                    changed = true;
                    System.out.println("替换成功：" + file.getPath());
                    System.out.println("  ↳ " + oldStr + " → " + newStr);
                }
            }

            if (changed) {
                writeStringToFile(file, newContent);
            }

        } catch (Exception e) {
            System.err.println("处理失败：" + file.getPath() + " 错误：" + e.getMessage());
        }
    }

    // Java 8 读取文件
    private static String readFileToString(File file) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }
        return sb.toString();
    }

    // Java 8 写入文件
    private static void writeStringToFile(File file, String content) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            bw.write(content);
        }
    }
}