package com.tools.copy;

/**
 * 项目自动处理总入口（完全解耦）
 * 先执行复制，再执行代码替换
 */
public class ProjectAutoRun {

    public static void main(String[] args) {
        try {
            System.out.println("\n▶ 第一步：开始复制项目...");
            CopyPure1ToPure2.main(null);
        } catch (Exception e) {
            System.err.println("❌ 复制任务执行失败：" + e.getMessage());
            e.printStackTrace();
            return;
        }
        try {
            System.out.println("\n▶ 第二步：开始代码替换...");
            CodeReplace.main(null);
        } catch (Exception e) {
            System.err.println("❌ 替换任务执行失败：" + e.getMessage());
            e.printStackTrace();
            return;
        }

        System.out.println("  ✅ 所有任务全部执行完成！");

    }
}