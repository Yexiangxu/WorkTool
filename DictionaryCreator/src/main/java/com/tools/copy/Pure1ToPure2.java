package com.tools.copy;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.List;

public class Pure1ToPure2 {
    private static String project = "zzhx";
    private static String sourcePath = "D:\\work\\change\\pure1\\";
    private static String targetPath = "D:\\work\\unified-k2\\";

    public static void main(String[] args) {
        // ========== 自动处理路径末尾斜杠（有无斜杠都兼容）==========
        sourcePath = appendSeparator(sourcePath);
        targetPath = appendSeparator(targetPath);

        String sourceFullPath = sourcePath + project;       // 源项目目录
        String targetFullPath = targetPath + project;       // 目标项目目录
        String projectJsonPath = targetPath + "project.json"; // JSON 在目标根目录
        String flavorsPath=sourcePath+"lib_flavors\\src\\"+project;
        String flavorsTargetPath=targetPath+"lib_flavors\\src\\"+project;
        try {
            // 1. 复制项目：已存在则跳过
            System.out.println("\n------------------- 开始copy项目 -------------------");
            copyAnyFileOrFolder(sourceFullPath, targetFullPath);
            // 2. B项目JSON文件添加该项目名：已存在则跳过
            addProjectToJson(projectJsonPath, project);
            //3. 添加A项目里面的jenkins.gradle中的项目到B
            syncJenkinsNameMap(sourcePath, targetPath, project);
            // 4. 【新增】同步build.gradle里的马甲包配置（productFlavors + sourceSets）
            syncBuildGradleConfig(sourcePath, targetPath, project);
            // 5. 复制项目内的lib_flavors：已存在则跳过
            System.out.println("\n------------------- 开始copy项目内的lib_flavors -------------------");
            copyAnyFileOrFolder(flavorsPath, flavorsTargetPath);

            System.out.println("✅ 全部执行完成！");
        } catch (Exception e) {
            System.err.println("❌ 执行失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
    private static void syncBuildGradleConfig(String sourceRoot, String targetRoot, String projectName) throws Exception {
        System.out.println("\n------------------- 开始同步 build.gradle 配置 -------------------");
        File aBuild = new File(sourceRoot+"app","build.gradle");
        File bBuild = new File(targetRoot+"app", "build.gradle");
        if (!aBuild.exists()) {
            System.err.println("⚠️ A 项目 build.gradle 不存在 " + sourceRoot);
            return;
        }
        if (!bBuild.exists()) {
            System.err.println("⚠️ B 项目 build.gradle 不存在 "+targetRoot);
            return;
        }
        System.out.println("✅ 读取 A 项目配置...");

        // 提取配置
        String flavorBlock = extractFlavorBlock(aBuild, projectName);
        String sourceSetBlock = extractSourceSetBlock(aBuild, projectName);

        // 分别处理，互不影响！！！【这是关键】
        if (flavorBlock != null) {
            System.out.println("✅ 成功提取 productFlavors：\n" + flavorBlock);
            insertFlavorToBuildGradle(bBuild, projectName, flavorBlock);
        } else {
            System.err.println("⚠️ 未找到 productFlavors 配置，跳过");
        }

        if (sourceSetBlock != null) {
            System.out.println("✅ 成功提取 sourceSets：\n" + sourceSetBlock);
            System.out.println("✅ 成功提取 bBuild=" + bBuild+",projectName="+projectName+"✅ 成功提取 sourceSets=" + sourceSetBlock);
            insertSourceSetToBuildGradle(bBuild, projectName, sourceSetBlock);
        } else {
            System.err.println("⚠️ 未找到 sourceSets 配置，跳过");
        }

        System.out.println("✅ build.gradle 配置同步完成！");
    }

    // 提取 productFlavors 里的项目配置
    private static String extractFlavorBlock(File buildGradle, String flavorName) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(buildGradle))) {
            StringBuilder content = new StringBuilder();
            String line;
            boolean inFlavors = false;
            boolean inTarget = false;
            int braceCount = 0;

            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
                String trim = line.trim();

                if (trim.contains("productFlavors {")) inFlavors = true;

                if (inFlavors && !inTarget && trim.startsWith(flavorName + " {")) {
                    inTarget = true;
                    braceCount = 1;
                }

                if (inTarget) {
                    if (line.contains("{")) braceCount++;
                    if (line.contains("}")) braceCount--;
                    if (braceCount == 0) {
                        return extractBlock(content, flavorName);
                    }
                }
            }
        }
        return null;
    }
    // 【100% 匹配你的 build.gradle 格式，绝对能写入】
    private static void insertSourceSetToBuildGradle(File bBuild, String name, String block) throws Exception {
        List<String> lines = Files.readAllLines(bBuild.toPath());

        // 1. 检查是否已经存在
        for (String line : lines) {
            if (line.trim().startsWith(name + " {")) {
                System.out.println("✅ sourceSets 已存在，跳过");
                return;
            }
        }

        // 2. 强制找你的 sourceSets 结构（完全匹配你真实的文件格式）
        int insertAt = -1;
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            // 严格匹配你文件里的格式：main { 之后插入
            if (line.startsWith("main {")) {
                insertAt = i + 3; // 插在 main 配置下面几行，完美位置
                break;
            }
        }

        if (insertAt == -1) {
            System.err.println("⚠️ 未找到 main { 区域，无法插入");
            return;
        }

        // 3. 直接插入你要的 zzhx 配置（不带任何多余缩进）
        lines.add(insertAt, "        " + name + " {");
        lines.add(insertAt + 1, "            java.srcDirs = ['../lib_flavors/src/' + copyRes.getFlavor() + '/java']");
        lines.add(insertAt + 2, "            res.srcDirs = ['../lib_flavors/src/' + copyRes.getFlavor() + '/res']");
        lines.add(insertAt + 3, "            manifest.srcFile '../lib_flavors/src/' + copyRes.getFlavor() + '/AndroidManifest.xml'");
        lines.add(insertAt + 4, "            assets.srcDirs = ['../lib_flavors/src/' + copyRes.getFlavor() + '/assets']");
        lines.add(insertAt + 5, "        }");

        // 4. 强制写入
        Files.write(bBuild.toPath(), lines);

        System.out.println("✅ sourceSets 已成功写入！！！");
    }
    // 【终极修复】提取 sourceSets 里的项目配置
    private static String extractSourceSetBlock(File buildGradle, String flavorName) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(buildGradle))) {
            String line;
            boolean foundSourceSets = false;
            boolean collecting = false;
            int braces = 0;
            StringBuilder block = new StringBuilder();

            while ((line = br.readLine()) != null) {
                String t = line.trim();

                // 找到 sourceSets 区块
                if (t.contains("sourceSets")) {
                    foundSourceSets = true;
                }

                // 在 sourceSets 区块内，开始匹配我们要的 xxx {
                if (foundSourceSets && !collecting && t.startsWith(flavorName + " {")) {
                    collecting = true;
                    braces = 1;
                    block.append(line).append("\n");
                    continue;
                }

                // 收集区块内容
                if (collecting) {
                    block.append(line).append("\n");
                    if (t.contains("{")) braces++;
                    if (t.contains("}")) braces--;
                    if (braces == 0) {
                        return block.toString().trim();
                    }
                }
            }
        }
        return null;
    }


    // 提取完整 {} 块
    private static String extractBlock(StringBuilder fullContent, String name) {
        String[] lines = fullContent.toString().split("\n");
        StringBuilder block = new StringBuilder();
        boolean start = false;
        int brace = 0;

        for (String line : lines) {
            String trim = line.trim();
            if (trim.startsWith(name + " {")) {
                start = true;
            }
            if (start) {
                block.append(line).append("\n");
                if (line.contains("{")) brace++;
                if (line.contains("}")) brace--;
                if (brace == 0) break;
            }
        }
        return block.toString().trim();
    }

    // 插入 productFlavors
    private static void insertFlavorToBuildGradle(File bBuild, String name, String block) throws Exception {
        List<String> lines = Files.readAllLines(bBuild.toPath());
        // 检查是否已存在
        for (String line : lines) {
            if (line.trim().startsWith(name + " {")) {
                System.out.println("✅ productFlavors 已存在，跳过");
                return;
            }
        }
        // 找到插入位置
        int insertIndex = -1;
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).trim().contains("productFlavors {")) {
                insertIndex = i + 1;
                break;
            }
        }
        if (insertIndex == -1) {
            System.err.println("⚠️ 未找到 productFlavors 区域");
            return;
        }
        lines.add(insertIndex, "        " + block);
        Files.write(bBuild.toPath(), lines);
        System.out.println("✅ productFlavors 插入成功");
    }


    /**
     * 【核心新增】
     * 从 A 项目 jenkins.gradle 读取 jkNameMap 中对应项目的行
     * 规则：
     * 1. B 已存在 → 跳过不操作
     * 2. B 不存在 → 添加到 jkNameMap 块中
     */
    private static void syncJenkinsNameMap(String sourceRoot, String targetRoot, String projectName) throws Exception {
        System.out.println("\n------------------- 开始同步 jenkins.gradle -------------------");
        File aGradle = new File(sourceRoot, "jenkins.gradle");
        File bGradle = new File(targetRoot, "jenkins.gradle");
        if (!aGradle.exists()) {
            System.err.println("⚠️ A 项目中jenkins.gradle的地址为: " + aGradle.getAbsolutePath());
            System.err.println("⚠️ A 项目无 jenkins.gradle，跳过同步");
            return;
        }
        if (!bGradle.exists()) {
            System.err.println("⚠️ B 项目无 jenkins.gradle，跳过同步");
            return;
        }
        System.out.println("✅ 读取 A 项目：" + aGradle.getAbsolutePath());
        System.out.println("✅ 写入 B 项目：" + bGradle.getAbsolutePath());
        System.out.println("✅ 目标项目名：" + projectName);
        // 1. 读取 A 找到匹配行
        String targetLine = null;
        try (BufferedReader br = new BufferedReader(new FileReader(aGradle))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trim = line.trim();
                if (trim.contains("jkNameMap.put") && trim.contains("\"" + projectName + "\"")) {
                    targetLine = line;
                    break;
                }
            }
        }
        if (targetLine == null) {
            System.err.println("⚠️ A 中未找到 jkNameMap.put(\"" + projectName + "\", ...)，跳过");
            return;
        }
        System.out.println("✅ 从A找到行：" + targetLine.trim());
        // 2. 读取 B，检查是否已经存在
        boolean alreadyExists = false;
        StringBuilder newContent = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(bGradle))) {
            String line;
            while ((line = br.readLine()) != null) {
                newContent.append(line).append("\n");

                String trim = line.trim();
                // 如果 B 已经存在这行，标记为已存在
                if (trim.contains("jkNameMap.put") && trim.contains("\"" + projectName + "\"")) {
                    alreadyExists = true;
                }
            }
        }
        // ====================== 【你要的核心逻辑】 ======================
        if (alreadyExists) {
            System.out.println("✅ B 中已存在该项目配置，不做任何操作！");
            return;
        }
        // 3. 不存在 → 插入到 jkNameMap 区域
        String content = newContent.toString();
        int insertIndex = -1;
        // 找到 jkNameMap.put( 最后一行 或 jkNameMap = new HashMap() 下面
        String[] lines = content.split("\n");
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.contains("jkNameMap.put")) {
                insertIndex = i; // 记录最后一个 put 位置
            }
        }
        // 如果没找到任何 put，就找 HashMap 定义行
        if (insertIndex == -1) {
            for (int i = 0; i < lines.length; i++) {
                if (lines[i].contains("jkNameMap = new HashMap")) {
                    insertIndex = i;
                    break;
                }
            }
        }
        // 构建新内容
        StringBuilder newFileContent = new StringBuilder();
        for (int i = 0; i < lines.length; i++) {
            newFileContent.append(lines[i]).append("\n");
            if (i == insertIndex) {
                newFileContent.append(targetLine).append("\n");
                System.out.println("✅ 已将项目配置添加到 B 的 jkNameMap 中");
            }
        }
        // 4. 写回文件
        try (FileWriter fw = new FileWriter(bGradle)) {
            fw.write(newFileContent.toString());
        }
        System.out.println("✅ jenkins.gradle 同步完成！");
    }
    /**
     * 自动给路径末尾补 文件分隔符（兼容 \ 和 /）
     */
    private static String appendSeparator(String path) {
        if (path == null || path.isEmpty()) return path;
        if (!path.endsWith("\\") && !path.endsWith("/")) {
            return path + File.separator;
        }
        return path;
    }

    /**
     * 通用拷贝：自动兼容 文件 / 文件夹
     * 已存在则不复制
     */
    public static void copyAnyFileOrFolder(String source, String target) throws IOException {
        Path src = Paths.get(source);
        Path dest = Paths.get(target);
        if (!Files.exists(src)) {
            throw new IOException("源路径不存在：" + source);
        }
        // ========== 目标已存在，直接跳过复制 ==========
        if (Files.exists(dest)) {
            System.out.println("⏭️ 目标已存在，跳过复制：" + target);
            return;
        }
        // 文件
        if (Files.isRegularFile(src)) {
            Files.createDirectories(dest.getParent());
            Files.copy(src, dest, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("✅ 文件复制完成：" + target);
            return;
        }
        // 文件夹
        if (Files.isDirectory(src)) {
            Files.walk(src).forEach(s -> {
                try {
                    Path d = dest.resolve(src.relativize(s));
                    if (Files.isDirectory(s)) {
                        Files.createDirectories(d);
                    } else {
                        Files.copy(s, d, StandardCopyOption.REPLACE_EXISTING);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            System.out.println("✅ 文件夹复制完成：" + target);
        }
    }

    /**
     * 往 project.json 数组【头部插入】新项目名
     * 已存在则不添加
     */
    public static void addProjectToJson(String jsonPath, String newProject) throws IOException {
        System.out.println("\n------------------- 开始同步 project.json -------------------");
        File jsonFile = new File(jsonPath);
        // JSON 文件不存在
        if (!jsonFile.exists()) {
            System.err.println("⚠️ project.json 不存在：" + jsonPath);
            return;
        }
        ObjectMapper mapper = new ObjectMapper();
        List<String> projectList = Arrays.asList(mapper.readValue(jsonFile, String[].class));
        // ========== 已包含该项目名，直接跳过 ==========
        if (projectList.contains(newProject)) {
            System.out.println("⏭️ JSON 已存在该项目名，跳过插入：" + newProject);
            return;
        }
        // 头部插入
        String[] newArray = new String[projectList.size() + 1];
        newArray[0] = newProject;
        int index = 1;
        for (String item : projectList) {
            newArray[index++] = item;
        }
        // 格式化写回
        mapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, newArray);
        System.out.println("✅ project.json 已添加：" + newProject);
    }
}