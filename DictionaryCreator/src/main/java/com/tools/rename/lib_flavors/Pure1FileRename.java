package com.tools.rename.lib_flavors;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Pure1FileRename {
    // ====================== 你的配置（直接用这个）======================
    private static final String TARGET_DIR = "D:\\work\\change\\pure1\\lib_flavors\\src\\zzhx"; // 改成你的项目路径
    private static final String OLD_PREFIX = "abhx_";    // 旧资源前缀
    private static final String NEW_PREFIX = "zzhx_";    // 新资源前缀
    private static final String OLD_CLASS = "Abhx";     // 旧类名
    private static final String NEW_CLASS = "Zzhx";     // 新类名

    private static final int THREADS = Runtime.getRuntime().availableProcessors() * 2;
    private final Set<String> PROCESSED = new HashSet<>();
    private final ExecutorService executor = Executors.newFixedThreadPool(THREADS);

    public static void main(String[] args) {
        new Pure1FileRename().start();
    }

    public void start() {
        File root = new File(TARGET_DIR);
        if (!root.exists()) {
            System.err.println("目录不存在：" + TARGET_DIR);
            return;
        }
        System.out.println("===== 全局重命名开始 =====");
        System.out.println("资源：" + OLD_PREFIX + " → " + NEW_PREFIX);
        System.out.println("类名：" + OLD_CLASS + " → " + NEW_CLASS);

        scan(root);
        shutdown();
    }

    private void scan(File file) {
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null) for (File f : files) scan(f);
        } else {
            executor.submit(() -> process(file));
        }
    }

    private synchronized void process(File file) {
        String path = file.getAbsolutePath();
        if (PROCESSED.contains(path)) return;
        PROCESSED.add(path);

        try {
            String name = file.getName();
            boolean isCode = name.endsWith(".kt") || name.endsWith(".java");
            boolean isXml = name.endsWith(".xml");
            boolean isManifest = "AndroidManifest.xml".equals(name); // ✅ 新增识别清单文件

            // ==============================================
            // 第一步：修改文件内部所有引用（最关键）
            // ==============================================
            if (isCode || isXml || isManifest) { // ✅ 这里加入 Manifest
                String content = readFile(file);

                if (isCode) {
                    // 代码：替换 前缀 + 类名 + ViewBinding
                    content = content.replace(OLD_PREFIX, NEW_PREFIX);
                    content = content.replace(OLD_CLASS, NEW_CLASS);
                    content = content.replace(OLD_CLASS + "Binding", NEW_CLASS + "Binding");
                }

                if (isXml || isManifest) { // ✅ XML + 清单一起替换
                    // 替换所有资源引用
                    content = content.replace("@layout/" + OLD_PREFIX, "@layout/" + NEW_PREFIX);
                    content = content.replace("@drawable/" + OLD_PREFIX, "@drawable/" + NEW_PREFIX);
                    content = content.replace("@mipmap/" + OLD_PREFIX, "@mipmap/" + NEW_PREFIX);
                    content = content.replace("@color/" + OLD_PREFIX, "@color/" + NEW_PREFIX);
                    content = content.replace("@dimen/" + OLD_PREFIX, "@dimen/" + NEW_PREFIX);
                    content = content.replace("@style/" + OLD_PREFIX, "@style/" + NEW_PREFIX);
                    content = content.replace("\"" + OLD_PREFIX, "\"" + NEW_PREFIX);

                    // ✅ 关键：清单文件里的类名全量替换
                    content = content.replace(OLD_CLASS, NEW_CLASS);
                    // 替换全包名格式（如 .AbhxSplashActivity → .ZzhxSplashActivity）
                    content = content.replace("." + OLD_CLASS, "." + NEW_CLASS);
                }

                writeFile(file, content);
                System.out.println("[已修改内容] " + name);
            }

            // ==============================================
            // 第二步：重命名文件本身
            // ==============================================
            if (name.startsWith(OLD_PREFIX) || name.startsWith(OLD_CLASS)) {
                String newName = name.replace(OLD_PREFIX, NEW_PREFIX).replace(OLD_CLASS, NEW_CLASS);
                File newFile = new File(file.getParentFile(), newName);
                Files.move(file.toPath(), newFile.toPath(), StandardCopyOption.ATOMIC_MOVE);
                System.out.println("[已重命名] " + name + " → " + newName);
            }

        } catch (Exception e) {
            System.err.println("失败：" + file.getName() + " → " + e.getMessage());
        }
    }

    private String readFile(File file) throws IOException {
        return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
    }

    private void writeFile(File file, String content) throws IOException {
        Files.write(file.toPath(), content.getBytes(StandardCharsets.UTF_8));
    }

    private void shutdown() {
        executor.shutdown();
        try {
            executor.awaitTermination(30, TimeUnit.MINUTES);
            System.out.println("\n===== ✅ 全局重命名 100% 完成 =====");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}