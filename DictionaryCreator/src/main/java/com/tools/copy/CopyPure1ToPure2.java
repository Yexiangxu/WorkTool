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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CopyPure1ToPure2 {
    private static String project = "hksm";//zzhx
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

            // ========== 【你要的新功能】同步 dependencies 中项目专属依赖 ==========
            syncProjectDependencies(sourcePath, targetPath, project);

            System.out.println("✅ 全部执行完成！");
            CodeReplace.main(null);
        } catch (Exception e) {
            System.err.println("❌ 执行失败：" + e.getMessage());
            e.printStackTrace();
        }
    }

    // ====================== 【新增核心方法】同步 dependencies 里的项目专属依赖 ======================
    private static void syncProjectDependencies(String sourceRoot, String targetRoot, String projectName) throws Exception {
        System.out.println("\n------------------- 开始同步 dependencies 项目专属依赖 -------------------");
        File aBuild = new File(sourceRoot + "app", "build.gradle");
        File bBuild = new File(targetRoot + "app", "build.gradle");

        if (!aBuild.exists() || !bBuild.exists()) {
            System.err.println("⚠️ app/build.gradle 文件不存在，跳过依赖同步");
            return;
        }

        // 1. 提取 A 中 以 projectNameImplementation / projectNameApi 开头的依赖行
        List<String> dependencyLines = extractProjectDependencies(aBuild, projectName);
        if (dependencyLines.isEmpty()) {
            System.out.println("⚠️ 未找到 " + projectName + " 相关依赖，跳过");
            return;
        }
        System.out.println("✅ 找到 " + projectName + " 依赖共 " + dependencyLines.size() + " 行：");
        dependencyLines.forEach(System.out::println);

        // 2. 插入到 B 的 dependencies 中
        insertProjectDependenciesToB(bBuild, projectName, dependencyLines);
        System.out.println("✅ dependencies 项目依赖同步完成！");
    }

    /**
     * 提取 A 中 以 项目名+Implementation / 项目名+Api 开头的依赖
     */
    private static List<String> extractProjectDependencies(File buildGradle, String projectName) throws Exception {
        List<String> result = new ArrayList<>();
        List<String> lines = Files.readAllLines(buildGradle.toPath());
        boolean inDependencies = false;

        for (String line : lines) {
            String trim = line.trim();
            if (trim.startsWith("dependencies {")) {
                inDependencies = true;
                continue;
            }
            if (inDependencies && trim.startsWith("}")) {
                break;
            }
            if (inDependencies) {
                // 匹配：hksmImplementation  /  hksmApi  /  hksmApi
                if (trim.startsWith(projectName + "Implementation") || trim.startsWith(projectName + "Api") || trim.startsWith(projectName + "api")) {
                    result.add(line); // 保留原始缩进和格式
                }
            }
        }
        return result;
    }

    /**
     * 终极安全版：插入到 dependencies { 下面第一行（绝对不会乱）
     */
    private static void insertProjectDependenciesToB(File bBuild, String projectName, List<String> insertLines) throws Exception {
        List<String> lines = Files.readAllLines(bBuild.toPath());

        // 检查是否已存在
        for (String line : lines) {
            String trim = line.trim();
            if (trim.startsWith(projectName + "Implementation") || trim.startsWith(projectName + "Api")) {
                System.out.println("✅ dependencies 已存在，跳过");
                return;
            }
        }

        // 找到 dependencies { 这一行
        int insertPos = -1;
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).trim().startsWith("dependencies {")) {
                insertPos = i + 1; // 插入到下一行 = 第一行
                break;
            }
        }

        if (insertPos == -1) {
            System.err.println("⚠️ 找不到 dependencies");
            return;
        }

        // 插入：空行 + 依赖
        lines.add(insertPos, "");
        for (String s : insertLines) {
            lines.add(insertPos + 1, s);
        }

        Files.write(bBuild.toPath(), lines);
        System.out.println("✅ 成功插入到 dependencies 第一行！");
    }


    // ====================== 以下是你原有代码，完全不动 ======================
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
            System.out.println("✅ 成功提取 sourceSetBlock：\n" + sourceSetBlock);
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

    private static String extractSourceSetBlock(File buildGradle, String flavorName) throws Exception {

        List<String> lines = Files.readAllLines(buildGradle.toPath());

        boolean inSourceSets = false;

        boolean collecting = false;

        int sourceSetsDepth = 0;

        int blockDepth = 0;

        StringBuilder block = new StringBuilder();

        for (String line : lines) {

            String trim = line.trim();

            // =============================
            // 进入 sourceSets
            // =============================
            if (!inSourceSets && trim.startsWith("sourceSets")) {

                inSourceSets = true;

                sourceSetsDepth = 0;
            }

            // sourceSets 深度
            if (inSourceSets) {

                for (char c : line.toCharArray()) {

                    if (c == '{') sourceSetsDepth++;

                    if (c == '}') sourceSetsDepth--;
                }

                // sourceSets 已结束
                if (sourceSetsDepth == 0) {

                    inSourceSets = false;
                }
            }

            // =============================
            // 找到目标 block
            // =============================
            if (inSourceSets
                    && !collecting
                    && trim.matches(flavorName + "\\s*\\{")) {

                collecting = true;

                blockDepth = 0;
            }

            // =============================
            // 收集 block
            // =============================
            if (collecting) {

                block.append(line).append("\n");

                for (char c : line.toCharArray()) {

                    if (c == '{') blockDepth++;

                    if (c == '}') blockDepth--;
                }

                if (blockDepth == 0) {

                    return block.toString().trim();
                }
            }
        }

        return null;
    }
    private static void insertSourceSetToBuildGradle(
            File bBuild,
            String name,
            String block
    ) throws Exception {

        List<String> lines = Files.readAllLines(bBuild.toPath());

        boolean inSourceSets = false;

        int braceDepth = 0;

        int insertPosition = -1;

        boolean alreadyExists = false;

        for (int i = 0; i < lines.size(); i++) {

            String original = lines.get(i);

            String trim = original.trim();

            // =============================
            // 进入 sourceSets
            // =============================
            if (!inSourceSets && trim.startsWith("sourceSets")) {

                inSourceSets = true;

                braceDepth = 0;
            }

            // =============================
            // sourceSets 内部
            // =============================
            if (inSourceSets) {

                for (char c : original.toCharArray()) {

                    if (c == '{') braceDepth++;

                    if (c == '}') braceDepth--;
                }

                // 已存在
                if (trim.matches(name + "\\s*\\{")) {

                    alreadyExists = true;
                }

                // sourceSets 结束
                if (braceDepth == 0) {

                    insertPosition = i;

                    inSourceSets = false;
                }
            }
        }

        // =============================
        // 已存在
        // =============================
        if (alreadyExists) {

            System.out.println("✅ sourceSets 内已存在 " + name);

            return;
        }

        // =============================
        // 找不到
        // =============================
        if (insertPosition == -1) {

            System.err.println("⚠️ 找不到 sourceSets");

            return;
        }

        // =============================
        // 保持原始格式插入
        // =============================

        List<String> insertLines = new ArrayList<>();

        insertLines.add("");

        String[] blockLines = block.split("\n");

        for (String line : blockLines) {

            // 保留原始缩进
            insertLines.add(line);
        }

        lines.addAll(insertPosition, insertLines);

        Files.write(bBuild.toPath(), lines);

        System.out.println("✅ sourceSets 插入完成（完美保留格式）");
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