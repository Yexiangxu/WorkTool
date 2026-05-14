package com.tools.copy;

/**
 * 项目自动处理总入口（所有配置统一在这里）
 */
public class ProjectAutoRun {

    // ====================== 【全局统一配置】 ======================
    public static final String APP_NAME    = "zzhx";        // 模块名
    public static final String SOURCE_PATH = "D:\\work\\change\\pure1\\";  // 源项目
    public static final String TARGET_PATH = "D:\\work\\unified-k2\\";     // 目标项目

    public static void main(String[] args) {
        // 第一步：复制
        try {
            System.out.println("\n▶ 第一步：开始复制项目...");
            CopyPure1ToPure2.start(SOURCE_PATH, TARGET_PATH, APP_NAME);
        } catch (Exception e) {
            System.err.println("❌ 复制失败");
            e.printStackTrace();
            return;
        }

        // 第二步：替换
        try {
            System.out.println("\n▶ 第二步：开始代码替换...");
            CodeReplace.start(TARGET_PATH, APP_NAME);
        } catch (Exception e) {
            System.err.println("❌ 替换失败");
            e.printStackTrace();
            return;
        }

        System.out.println("\n✅ 所有任务全部执行完成！");
    }
}