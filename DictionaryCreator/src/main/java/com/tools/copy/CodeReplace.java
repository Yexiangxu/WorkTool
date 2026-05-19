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

    private static final Map<String, String> REPLACE_MAP = new LinkedHashMap<>();
    private static final String[] DELETE_FILES = {
            "dialog_again_police_view.xml",
            "dialog_private_police_view.xml"
    };

    static {
        //=============兼容纯净包 和投放包 类所在目录不同问题==================
        REPLACE_MAP.put("com.google.mate.push.PurApplication", "com.larg.argrg.erg.utils.KarApplication");
        REPLACE_MAP.put(".constant.Constants.MODULE_MINE_ABOUT", ".configs.MODULE_MINE_ABOUT");
        REPLACE_MAP.put(".constant.H5", ".configs.H5");
        REPLACE_MAP.put("POLICY_DOMAIN_NAME", "POLICY_AGREEMENT_DOMAIN_NAME");
        REPLACE_MAP.put("H5_BASE_DOMAIN_NAME", "H5_BASE_BUSINESS_DOMAIN_NAME");
        REPLACE_MAP.put(".router.", ".utils.");

        //===================================================
        //正常纯净包都是从主分支复制过来，所以com.hyx.hxxji为固定包名，如果是_xxx分支拉过来的，要将 com.hyx.hxxji替换为xxx项目的包名
        //要替换的包名更换为你当前分支的包名

        REPLACE_MAP.put("com.hyx.hxxji", "com.tl.xchicx");

         //========================下面正常左边都是纯净包的，不需要更换，右边换成 新项目的 ========================
        REPLACE_MAP.put("PurApplication", "KarApplication");
        REPLACE_MAP.put("PuFragment", "KarFragment");
        REPLACE_MAP.put("PuActivity", "KarActivity");
        REPLACE_MAP.put("PuBaseApplication", "KarApplication");
        REPLACE_MAP.put("ZFRouter", "KueRouter");

        REPLACE_MAP.put("com.google.mate.push", "com.larg.argrg.erg");//base下文件夹名路径
        REPLACE_MAP.put("com.google.helper", "com.google.takecare");//base下包名
    }

    // 【对外方法】
    public static void start(String rootPath, String appName) {
        String[] scanDirs = {
//                rootPath + "/app/src",
//                rootPath + "/sport_zy/src",
//                rootPath + "/vest_base/src",
                //只能修改lib_flavors里面的文件
                rootPath + "/lib_flavors/src/" + appName
        };
        replace(scanDirs);

    }
    private static void replace(String[] scanDirs){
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

    private static void processDirectory(File dir) {
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                processDirectory(file);
            } else {
                deleteTargetFile(file);
                if (isTargetFile(file)) {
                    replaceFileContent(file);
                }
            }
        }
    }

    private static void deleteTargetFile(File file) {
        String fileName = file.getName();
        for (String deleteFile : DELETE_FILES) {
            if (fileName.equals(deleteFile)) {
                try {
                    boolean deleted = file.delete();
                    if (deleted)
                        System.out.println("✅ 已删除：" + file.getAbsolutePath());
                } catch (Exception e) {
                    // ignore
                }
            }
        }
    }

    private static boolean isTargetFile(File file) {
        String name = file.getName();
        return name.endsWith(".java") || name.endsWith(".kt") || name.endsWith(".xml") || name.endsWith("AndroidManifest.xml");
    }

    private static void replaceFileContent(File file) {
        try {
            String content = readFileToString(file);
            String newContent = content;
            boolean changed = false;

            for (Map.Entry<String, String> entry : REPLACE_MAP.entrySet()) {
                if (newContent.contains(entry.getKey())) {
                    newContent = newContent.replace(entry.getKey(), entry.getValue());
                    changed = true;
                }
            }

            if (changed) {
                writeStringToFile(file, newContent);
            }
        } catch (Exception e) {
            // ignore
        }
    }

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

    private static void writeStringToFile(File file, String content) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            bw.write(content);
        }
    }
}