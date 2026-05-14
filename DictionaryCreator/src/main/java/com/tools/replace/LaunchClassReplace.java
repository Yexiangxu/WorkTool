//package com.tools;
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//import java.nio.charset.StandardCharsets;
//import java.util.LinkedHashMap;
//import java.util.Map;
//public class LaunchClassReplace {
//    private static final Map<String, String> REPLACE_MAP = new LinkedHashMap<>();
//
//    static {
//        // ========== 导入包替换 ==========
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMBaseFragment", "com.google.mate.push.utils.PuFragment");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMBaseActivity", "com.google.mate.push.utils.PuActivity");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMBaseApplication", "com.google.mate.push.utils.PuApplication");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMLogUtils", "com.google.mate.push.utils.LogUtils");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMScreenUtils", "com.google.mate.push.utils.ScreenUtils");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMKueRouter", "com.google.mate.push.utils.KueRouter");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMLauncherSP", "com.google.mate.push.utils.LauncherSP");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.data.CMTabJumpEvent", "com.google.mate.push.utils.data.TabJumpEvent");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMImmersiveModeUtil", "com.google.mate.push.utils.ImmersiveModeUtil");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMResUtils", "com.google.mate.push.utils.ResUtils");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMMaketHelper", "com.google.mate.push.utils.MaketHelper");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMDateUtils", "com.google.mate.push.utils.DateUtils");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMBaseCommonReport", "com.google.mate.push.utils.BaseCommonReport");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMBridgeRegisterHelper", "com.google.mate.push.utils.BridgeRegisterHelper");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.CMBaseDeviceInfoUtil", "com.google.mate.push.utils.BaseDeviceInfoUtil");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.data.CMCommonJumpEvent", "com.google.mate.push.utils.data.CommonJumpEvent");
//        REPLACE_MAP.put("com.m.sdk.CMProgressView", "com.google.mate.push.ui.WebProgressView");
//        REPLACE_MAP.put("com.mm.pp.vv.ui.utils.data.CMRejectTab", "com.google.mate.push.utils.data.BaseRejectTab");
//
//        // ========== 类名使用全局替换（所有代码里的 CMXXX → XXX） ==========
//        REPLACE_MAP.put("CMBaseFragment", "PuFragment");
//        REPLACE_MAP.put("CMBaseActivity", "PuActivity");
//        REPLACE_MAP.put("CMBaseApplication", "PuApplication");
//        REPLACE_MAP.put("CMLogUtils", "LogUtils");
//        REPLACE_MAP.put("CMScreenUtils", "ScreenUtils");
//        REPLACE_MAP.put("CMKueRouter", "KueRouter");
//        REPLACE_MAP.put("CMLauncherSP", "LauncherSP");
//        REPLACE_MAP.put("CMTabJumpEvent", "TabJumpEvent");
//        REPLACE_MAP.put("CMImmersiveModeUtil", "ImmersiveModeUtil");
//        REPLACE_MAP.put("CMResUtils", "ResUtils");
//        REPLACE_MAP.put("CMMaketHelper", "MaketHelper");
//        REPLACE_MAP.put("CMDateUtils", "DateUtils");
//        REPLACE_MAP.put("CMBaseCommonReport", "BaseCommonReport");
//        REPLACE_MAP.put("CMBridgeRegisterHelper", "BridgeRegisterHelper");
//        REPLACE_MAP.put("CMBaseDeviceInfoUtil", "BaseDeviceInfoUtil");
//        REPLACE_MAP.put("CMCommonJumpEvent", "CommonJumpEvent");
//        REPLACE_MAP.put("CMProgressView", "WebProgressView");
//        REPLACE_MAP.put("CMRejectTab", "BaseRejectTab");
//
//        // ========== 你要求保留的两个，不替换 ==========
//         REPLACE_MAP.put("com.android.base.BuildConfig", "com.google.helper.BuildConfig");
//         REPLACE_MAP.put("com.mm.pp.vv.ui.configs", "com.google.mate.push.configs");
//    }
//
//    // 你的项目 java 源码目录（自行改成真实路径）
//    private static final File JAVA_ROOT_DIR = new File(System.getProperty("user.dir"), "lib_flavors/src/sgxq/java");
//
//    public static void main(String[] args) {
//        System.out.println("开始全局替换所有 CMXXX → 目标类名...");
//        traverseAndReplace(JAVA_ROOT_DIR);
//        System.out.println("替换完成！");
//    }
//
//    private static void traverseAndReplace(File file) {
//        if (file.isDirectory()) {
//            File[] files = file.listFiles();
//            if (files != null) {
//                for (File f : files) traverseAndReplace(f);
//            }
//            return;
//        }
//
//        String name = file.getName();
//        if (!name.endsWith(".kt") && !name.endsWith(".java")) return;
//
//        try {
//            String content = new String(new FileInputStream(file).readAllBytes(), StandardCharsets.UTF_8);
//
//            for (Map.Entry<String, String> entry : REPLACE_MAP.entrySet()) {
//                content = content.replace(entry.getKey(), entry.getValue());
//            }
//
//            try (FileOutputStream out = new FileOutputStream(file)) {
//                out.write(content.getBytes(StandardCharsets.UTF_8));
//            }
//
//            System.out.println("已替换：" + file.getPath());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
