package com.tools.copy;

/**
 * 项目自动处理总入口（支持批量多项目）
 */
public class ProjectAutoRun {

    // 多个项目用英文逗号分隔
    public static final String APP_NAMES = "huix,zzhx";
    public static final String SOURCE_PATH = "D:\\work\\change\\pure1";  // 源项目根目录
    public static final String TARGET_PATH = "D:\\work\\unified-k2";     // 目标项目根目录

    public static void main(String[] args) {
        // 拆分多个项目名
        String[] appNameArr = APP_NAMES.split(",");
        for (String appName : appNameArr) {
            String currApp = appName.trim();
            if (currApp.isEmpty()) continue;
            System.out.println("\n========== 开始处理项目：【" + currApp + "】 ==========");

            // 第一步：复制
            try {
                System.out.println("\n▶ 第一步：开始复制项目 " + currApp);
                CopyPure1ToPure2.start(SOURCE_PATH, TARGET_PATH, currApp);
            } catch (Exception e) {
                System.err.println("❌ " + currApp + " 复制失败");
                e.printStackTrace();
                continue;
            }

            // 第二步：替换
            try {
                System.out.println("\n▶ 第二步：开始代码替换 " + currApp);
                CodeReplace.start(TARGET_PATH, currApp);
            } catch (Exception e) {
                System.err.println("❌ " + currApp + " 替换失败");
                e.printStackTrace();
                continue;
            }

            System.out.println("\n✅ 项目【" + currApp + "】执行完成！");
        }
        System.out.println("\n==================== 所有批量项目全部执行完毕 ====================");
    }
}