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
import java.util.regex.Pattern;

public class CopyPure1ToPure2 {

    // 【对外方法】从总入口调用
    public static void start(String sourcePath, String targetPath, String project) {
        sourcePath = appendSeparator(sourcePath);
        targetPath = appendSeparator(targetPath);

        String sourceFullPath = sourcePath + project;
        String targetFullPath = targetPath + project;
        String projectJsonPath = targetPath + "project.json";
        String flavorsPath = sourcePath + "lib_flavors\\src\\" + project;
        String flavorsTargetPath = targetPath + "lib_flavors\\src\\" + project;

        try {
            System.out.println("\n------------------- 开始 copy 项目 -------------------");
            copyAnyFileOrFolder(sourceFullPath, targetFullPath);
            addProjectToJson(projectJsonPath, project);
            addProjectToDevEnv(targetPath, project);
            syncJenkinsNameMap(sourcePath, targetPath, project);
            syncBuildGradleConfig(sourcePath, targetPath, project);
            System.out.println("\n------------------- 开始 copy lib_flavors -------------------");
            copyAnyFileOrFolder(flavorsPath, flavorsTargetPath);
            syncProjectDependencies(sourcePath, targetPath, project);
            System.out.println("\n✅ 复制任务全部完成！");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ====================== 下面所有代码保持原样 ======================
    private static void syncProjectDependencies(String sourceRoot, String targetRoot, String projectName) throws Exception {
        System.out.println("\n------------------- 开始同步 dependencies 项目专属依赖 -------------------");
        File aBuild = new File(sourceRoot + "app", "build.gradle");
        File bBuild = new File(targetRoot + "app", "build.gradle");
        System.out.println("aBuild="+aBuild);
        System.out.println("bBuild="+bBuild);
        if (!aBuild.exists() || !bBuild.exists()) {
            System.err.println("⚠️ app/build.gradle 文件不存在，跳过依赖同步");
            return;
        }

        List<String> dependencyLines = extractProjectDependencies(aBuild, projectName);
        if (dependencyLines.isEmpty()) {
            System.out.println("⚠️ 未找到 " + projectName + " 相关依赖，跳过");
            return;
        }
        System.out.println("✅ 找到 " + projectName + " 依赖共 " + dependencyLines.size() + " 行：");
        dependencyLines.forEach(System.out::println);

        insertProjectDependenciesToB(bBuild, projectName, dependencyLines);
        System.out.println("✅ dependencies 项目依赖同步完成！");
    }

    private static List<String> extractProjectDependencies(File buildGradle, String projectName) throws Exception {

        System.out.println("✅ dependencies projectName=" + projectName +
                ", buildGradle=" + buildGradle.getAbsolutePath());

        List<String> result = new ArrayList<>();
        List<String> lines = Files.readAllLines(buildGradle.toPath());

        boolean inDependencies = false;
        int braceDepth = 0;

        for (String line : lines) {

            String trim = line.trim();

            // 精准进入 dependencies
            if (!inDependencies && trim.matches("^dependencies\\s*\\{\\s*$")) {
                inDependencies = true;
                braceDepth = 1;
                continue;
            }

            if (inDependencies) {

                // 统计 {}
                for (char c : line.toCharArray()) {
                    if (c == '{') braceDepth++;
                    if (c == '}') braceDepth--;
                }

                // dependencies 结束
                if (braceDepth <= 0) {
                    break;
                }

                /*
                 * 匹配：
                 * zzhxImplementation
                 * zzhxApi
                 * zzhxCompileOnly
                 * zzhxRuntimeOnly
                 * zzhxKapt
                 */
                String regex =
                        "^" + Pattern.quote(projectName)
                                + "(Implementation|Api|Compile|CompileOnly|Runtime|RuntimeOnly|Kapt)"
                                + "\\s+.*";

                if (trim.matches(regex)) {
                    result.add(line);
                    System.out.println("✅ 匹配到依赖: " + trim);
                }
            }
        }

        System.out.println("📊 共找到 " + result.size() + " 行依赖");

        return result;
    }
    private static void insertProjectDependenciesToB(File bBuild, String projectName, List<String> insertLines) throws Exception {
        List<String> lines = Files.readAllLines(bBuild.toPath());

        for (String line : lines) {
            String trim = line.trim();
            if (trim.startsWith(projectName + "Implementation") || trim.startsWith(projectName + "Api")) {
                System.out.println("✅ dependencies 已存在，跳过");
                return;
            }
        }

        int insertPos = -1;
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).trim().startsWith("dependencies {")) {
                insertPos = i + 1;
                break;
            }
        }

        if (insertPos == -1) {
            System.err.println("⚠️ 找不到 dependencies");
            return;
        }

        lines.add(insertPos, "");
        for (String s : insertLines) {
            lines.add(insertPos + 1, s);
        }

        Files.write(bBuild.toPath(), lines);
        System.out.println("✅ 成功插入到 dependencies 第一行！");
    }

    private static void syncBuildGradleConfig(String sourceRoot, String targetRoot, String projectName) throws Exception {
        System.out.println("\n------------------- 开始同步 build.gradle 配置 -------------------");
        File aBuild = new File(sourceRoot + "app", "build.gradle");
        File bBuild = new File(targetRoot + "app", "build.gradle");
        if (!aBuild.exists()) {
            System.err.println("⚠️ A 项目 build.gradle 不存在 " + sourceRoot);
            return;
        }
        if (!bBuild.exists()) {
            System.err.println("⚠️ B 项目 build.gradle 不存在 " + targetRoot);
            return;
        }
        System.out.println("✅ 读取 A 项目配置...");

        String flavorBlock = extractFlavorBlock(aBuild, projectName);
        String sourceSetBlock = extractSourceSetBlock(aBuild, projectName);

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

            if (!inSourceSets && trim.startsWith("sourceSets")) {
                inSourceSets = true;
                sourceSetsDepth = 0;
            }

            if (inSourceSets) {
                for (char c : line.toCharArray()) {
                    if (c == '{') sourceSetsDepth++;
                    if (c == '}') sourceSetsDepth--;
                }
                if (sourceSetsDepth == 0) {
                    inSourceSets = false;
                }
            }

            if (inSourceSets && !collecting && trim.matches(flavorName + "\\s*\\{")) {
                collecting = true;
                blockDepth = 0;
            }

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

    private static void insertSourceSetToBuildGradle(File bBuild, String name, String block) throws Exception {
        List<String> lines = Files.readAllLines(bBuild.toPath());
        boolean inSourceSets = false;
        int braceDepth = 0;
        int insertPosition = -1;
        boolean alreadyExists = false;

        for (int i = 0; i < lines.size(); i++) {
            String original = lines.get(i);
            String trim = original.trim();

            if (!inSourceSets && trim.startsWith("sourceSets")) {
                inSourceSets = true;
                braceDepth = 0;
            }

            if (inSourceSets) {
                for (char c : original.toCharArray()) {
                    if (c == '{') braceDepth++;
                    if (c == '}') braceDepth--;
                }
                if (trim.matches(name + "\\s*\\{")) {
                    alreadyExists = true;
                }
                if (braceDepth == 0) {
                    insertPosition = i;
                    inSourceSets = false;
                }
            }
        }

        if (alreadyExists) {
            System.out.println("✅ sourceSets 内已存在 " + name);
            return;
        }
        if (insertPosition == -1) {
            System.err.println("⚠️ 找不到 sourceSets");
            return;
        }

        List<String> insertLines = new ArrayList<>();
        insertLines.add("");
        String[] blockLines = block.split("\n");
        for (String line : blockLines) {
            insertLines.add(line);
        }

        lines.addAll(insertPosition, insertLines);
        Files.write(bBuild.toPath(), lines);
        System.out.println("✅ sourceSets 插入完成（完美保留格式）");
    }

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

    private static void insertFlavorToBuildGradle(File bBuild, String name, String block) throws Exception {
        List<String> lines = Files.readAllLines(bBuild.toPath());
        for (String line : lines) {
            if (line.trim().startsWith(name + " {")) {
                System.out.println("✅ productFlavors 已存在，跳过");
                return;
            }
        }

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

    private static void syncJenkinsNameMap(String sourceRoot, String targetRoot, String projectName) throws Exception {
        System.out.println("\n------------------- 开始同步 jenkins.gradle -------------------");
        File aGradle = new File(sourceRoot, "jenkins.gradle");
        File bGradle = new File(targetRoot, "jenkins.gradle");
        if (!aGradle.exists()) {
            System.err.println("⚠️ A 项目无 jenkins.gradle，跳过同步");
            return;
        }
        if (!bGradle.exists()) {
            System.err.println("⚠️ B 项目无 jenkins.gradle，跳过同步");
            return;
        }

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
            System.err.println("⚠️ A 中未找到 jkNameMap.put 配置，跳过");
            return;
        }
        System.out.println("✅ 从A找到行：" + targetLine.trim());

        boolean alreadyExists = false;
        StringBuilder newContent = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(bGradle))) {
            String line;
            while ((line = br.readLine()) != null) {
                newContent.append(line).append("\n");
                String trim = line.trim();
                if (trim.contains("jkNameMap.put") && trim.contains("\"" + projectName + "\"")) {
                    alreadyExists = true;
                }
            }
        }
        if (alreadyExists) {
            System.out.println("✅ B 中已存在该项目配置，不做任何操作！");
            return;
        }

        String content = newContent.toString();
        int insertIndex = -1;
        String[] lines = content.split("\n");
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.contains("jkNameMap.put")) {
                insertIndex = i;
            }
        }
        if (insertIndex == -1) {
            for (int i = 0; i < lines.length; i++) {
                if (lines[i].contains("jkNameMap = new HashMap")) {
                    insertIndex = i;
                    break;
                }
            }
        }

        StringBuilder newFileContent = new StringBuilder();
        for (int i = 0; i < lines.length; i++) {
            newFileContent.append(lines[i]).append("\n");
            if (i == insertIndex) {
                newFileContent.append(targetLine).append("\n");
                System.out.println("✅ 已将项目配置添加到 B 的 jkNameMap 中");
            }
        }
        try (FileWriter fw = new FileWriter(bGradle)) {
            fw.write(newFileContent.toString());
        }
        System.out.println("✅ jenkins.gradle 同步完成！");
    }

    private static String appendSeparator(String path) {
        if (path == null || path.isEmpty()) return path;
        if (!path.endsWith("\\") && !path.endsWith("/")) {
            return path + File.separator;
        }
        return path;
    }

    public static void copyAnyFileOrFolder(String source, String target) throws IOException {
        Path src = Paths.get(source);
        Path dest = Paths.get(target);
        if (!Files.exists(src)) {
            throw new IOException("源路径不存在：" + source);
        }
        if (Files.exists(dest)) {
            System.out.println("⏭️ 目标已存在，跳过复制：" + target);
            return;
        }
        if (Files.isRegularFile(src)) {
            Files.createDirectories(dest.getParent());
            Files.copy(src, dest, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("✅ 文件复制完成：" + target);
            return;
        }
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

    public static void addProjectToJson(String jsonPath, String newProject) throws IOException {
        System.out.println("\n------------------- 开始同步 project.json -------------------");
        File jsonFile = new File(jsonPath);
        if (!jsonFile.exists()) {
            System.err.println("⚠️ project.json 不存在：" + jsonPath);
            return;
        }
        ObjectMapper mapper = new ObjectMapper();
        List<String> projectList = Arrays.asList(mapper.readValue(jsonFile, String[].class));
        if (projectList.contains(newProject)) {
            System.out.println("⏭️ JSON 已存在该项目名，跳过插入：" + newProject);
            return;
        }
        String[] newArray = new String[projectList.size() + 1];
        newArray[0] = newProject;
        int index = 1;
        for (String item : projectList) {
            newArray[index++] = item;
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, newArray);
        System.out.println("✅ project.json 已添加：" + newProject);
    }
    public static void addProjectToDevEnv(String gradlePath, String newProject) throws IOException {

        System.out.println("\n------------------- 开始同步 dev_env.gradle -------------------");
        File gradleFile = new File(gradlePath + "app", "dev_env.gradle");
        System.out.println("\n dev_env.gradle="+gradleFile.getAbsolutePath());
        if (!gradleFile.exists()) {
            System.err.println("⚠️ dev_env.gradle 不存在：" + gradleFile.getAbsolutePath());
            return;
        }

        List<String> lines = Files.readAllLines(gradleFile.toPath());
        boolean modified = false;

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);

            if (line.contains("String name")) {
                // 替换引号里面的内容
                String newLine = line.replaceAll("\".*?\"", "\"" + newProject + "\"");
                lines.set(i, newLine);
                modified = true;
                System.out.println("✅ 已将 name 修改为：" + newProject);
                break;
            }
        }

        if (!modified) {
            System.err.println("⚠️ 未找到 'String name' 行，无法修改 dev_env.gradle");
            return;
        }

        Files.write(gradleFile.toPath(), lines);
        System.out.println("✅ dev_env.gradle 同步完成！");
    }
}