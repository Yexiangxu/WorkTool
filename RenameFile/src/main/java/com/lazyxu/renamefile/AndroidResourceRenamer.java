package com.lazyxu.renamefile;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;

public class AndroidResourceRenamer {

    private static final String[] RESOURCE_TYPES = {
            "layout", "drawable", "animator", "anim", "color", "mipmap",
            "menu", "raw", "xml", "string", "dimen", "arrays", "style", "attr"
    };

    //    private static final Color PIXEL_COLOR = Color.RED;
    private static final int PIXEL_COLOR = 0x00000000;
    private static final SecureRandom random = new SecureRandom();
    private static final Map<String, String> resourceMap = new HashMap<>();
    private static final Map<String, String> resourceTypeMap = new HashMap<>();

    public static void main(String[] args) throws Exception {
//        if (args.length == 0) {
//            System.out.println("Usage: java AndroidResourceRenamer <project_root>");
//            return;
//        }
//        String path = "F:\\ZMGit\\scan\\unified_scan\\";
        String path = "D:\\work\\unified-k2";

        File projectRoot = new File(path);
        if (!projectRoot.exists()) {
            System.err.println("Project path not found.");
            return;
        }

        // 获取所有资源文件
        List<File> allResourceFiles = new ArrayList<File>();
        collectFiles(projectRoot, allResourceFiles);

        // 生成资源重命名映射
        generateResourceMapping(allResourceFiles);

        // 输出映射到控制台
        System.out.println("=== Resource   Mapping ===");
        for (Map.Entry<String, String> entry : resourceMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // 保存映射到 txt
        saveMappingToFile(projectRoot);

        // 处理资源文件
        for (File file : allResourceFiles) {
            String resType = getResourceType(file);
            if (resType != null) {
                String baseName = getBaseName(file.getName());
                if (!resourceMap.containsKey(baseName)) continue;

                if ((resType.equals("drawable") || resType.equals("mipmap")) && !file.getName().endsWith("xml")) {
//                    String md5Old = Data.MD5(file);
                    processImageResource(file, baseName);
                    System.out.println("处理图片文件md5：" + file.getAbsolutePath());
//                    System.out.println("处理图片文件md5：" + file.getAbsolutePath()
//                            + " 结果：" + !md5Old.equalsIgnoreCase(Data.MD5(file)));
                } else if (isWhiteDir(file, "\\res\\")) {
//                    String md5Old = Data.MD5(file);
                    processTextResource(file, baseName);
                    System.out.println("处理文本文件md5：" + file.getAbsolutePath());
//                    System.out.println("处理文本文件md5：" + file.getAbsolutePath()
//                            + " 结果：" + !md5Old.equalsIgnoreCase(Data.MD5(file)));
                }
            }
        }

        // 更新项目中引用
        updateReferences(projectRoot);

        System.out.println("Resource renaming and reference update completed.");
    }

    // 递归收集所有文件
    private static void collectFiles(File dir, List<File> fileList) {
        File[] files = dir.listFiles();
        if (files == null) return;
        for (File f : files) {
            if (f.isDirectory()) {
                collectFiles(f, fileList);
            } else {
                fileList.add(f);
            }
        }
    }

    private static void generateResourceMapping(List<File> files) {
        for (File file : files) {
            String resType = getResourceType(file);
            if (resType != null) {
                String baseName = getBaseName(file.getName());
                if (!resourceMap.containsKey(baseName)) {
                    String newName = generateRandomName(6 + random.nextInt(4));
                    System.out.println("资源文件：" + file.getAbsolutePath() + " 新名字：" + newName);
                    resourceMap.put(baseName, newName);
                    resourceTypeMap.put(baseName, resType);
                }
            }
        }
    }

    private static String generateRandomName(int length) {
        String chars = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        if (Character.isDigit(sb.charAt(0))) sb.setCharAt(0, 'a'); // 首字母不能是数字
        return sb.toString();
    }

    private static String getResourceType(File file) {
        File parent = file.getParentFile();
        if (parent != null) {
            String parentName = parent.getName();
            for (String type : RESOURCE_TYPES) {
                if (parentName.startsWith(type) && !isBlackDir(file, "\\king\\")) {
                    return type;
                }
            }
        }
        return null;
    }

    private static boolean isWhiteDir(File file, String key) {
        String path = file.getAbsolutePath();
        if (path.contains(key)) {
            return true;
        }
        return false;
    }

    private static boolean isBlackDir(File file, String key) {
        String path = file.getAbsolutePath();
        if (path.contains(key)) {
            return true;
        }
        return false;
    }

    private static void processTextResource(File file, String baseName) throws IOException {
        String content = readFile(file);
        content += " "; // 尾部加空格
        if (!isBlackDir(file, "\\raw\\")) {
            writeFile(file, content);
        }

        String newName = resourceMap.get(baseName) + getExtension(file.getName());
        File newFile = new File(file.getParentFile(), newName);
        file.renameTo(newFile);
    }

    private static void processImageResource(File file, String baseName) throws IOException {
        BufferedImage image = ImageIO.read(file);
        if (image != null) {
            int x = image.getWidth() - 1;
            int y = image.getHeight() - 1;
            image.setRGB(x, y, PIXEL_COLOR);
            ImageIO.write(image, getExtension(file.getName()).substring(1), file);
        }

        String timeStamp = String.valueOf(System.currentTimeMillis());
        FileOutputStream fos = new FileOutputStream(file, true); // append 模式
        fos.write(timeStamp.getBytes("UTF-8"));
        fos.close();

        String newName = resourceMap.get(baseName) + getExtension(file.getName());
        File newFile = new File(file.getParentFile(), newName);
        file.renameTo(newFile);
    }

    private static void updateReferences(File projectRoot) throws IOException {
        List<File> codeFiles = new ArrayList<File>();
        collectFiles(projectRoot, codeFiles);
        for (File file : codeFiles) {
            String ext = getExtension(file.getName());
            if (!(ext.equals(".kt") || ext.equals(".java") || ext.equals(".xml"))) {
                continue;
            }

            String content = readFile(file);
            for (Map.Entry<String, String> entry : resourceMap.entrySet()) {
                String oldName = entry.getKey();
                String newName = entry.getValue();
                String type = resourceTypeMap.get(oldName);


                // Java/Kotlin R.TYPE.OLD_NAME
                content = content.replaceAll("\\bR\\." + type + "\\." + oldName + "\\b", "R." + type + "." + newName);
//                content = content.replaceAll("R\\." + type + "\\." + oldName + "(?=\\W)", "R." + type + "." + newName);
//                content = content.replaceAll("R\\." + type + "\\." + oldName, "R\\." + type + "\\." + newName);

                content = content.replaceAll("\"" + oldName + "\"", "\"" + newName + "\"");

                // XML @type/OLD_NAME
                content = content.replaceAll("@" + type + "/" + oldName + "\\b", "@" + type + "/" + newName);

                // Style parent 替换
                content = content.replaceAll("parent=\"@style/" + oldName + "\"", "parent=\"@style/" + newName + "\"");

                // Attr 替换
                content = content.replaceAll("\\?attr/" + oldName + "\\b", "?attr/" + newName);

                // Kotlin synthetic import
                content = content.replaceAll("import kotlinx\\.android\\.synthetic\\.main\\." + oldName,
                        "import kotlinx.android.synthetic.main." + newName);

                // --------------------
                // DataBinding 替换
                // --------------------
                // 布局绑定类名，例如 ActivityMainBinding -> 新的 layout 名称 + Binding
                if ("layout".equals(type)) {
                    String oldBinding = toBindingClassName(oldName);
                    String newBinding = toBindingClassName(newName);

//                    if(file.getAbsolutePath().contains("LydtLoginActivity")) {
//                        System.out.println("LydtLoginActivity oldBinding:" + oldBinding);
//                        System.out.println("LydtLoginActivity newBinding:" + newBinding);
//                    }
//
                    content = content.replaceAll("\\." + oldBinding, "\\." + newBinding);
                    content = content.replaceAll(" " + oldBinding, " " + newBinding);
                    content = content.replaceAll("=" + oldBinding, "=" + newBinding);
                    content = content.replaceAll(":" + oldBinding, ":" + newBinding);
                    content = content.replaceAll("\\(" + oldBinding, "\\(" + newBinding);
//                    content = content.replaceAll( oldBinding + "\\.", newBinding + "\\.");

//                    content = content.replaceAll("(?m)^[ \\t]*" + oldBinding, newBinding);
//
//                    // DataBinding import
//                    content = content.replaceAll("import ([\\w\\.]+\\.databinding\\.)" + oldBinding,
//                            "import $1" + newBinding);
//                    content = replaceDataBindingReferences(content, oldBinding, newBinding);
                }
            }
            System.out.println("检查文件：" + file.getAbsolutePath());
            writeFile(file, content);
        }
    }

    private static String replaceDataBindingReferences(String content, String oldName, String newName) {

        // 1. import 语句：import xxx.databinding.OldBinding;
        content = content.replaceAll(
                "(import\\s+[a-zA-Z0-9_\\.]+\\.databinding\\.)" + oldName + "(;)",
                "$1" + newName + "$2");

        // 2. 变量声明 / 返回值 / 参数：OldBinding xxx;
        content = content.replaceAll("(?<![A-Za-z0-9_])" + oldName + "(?![A-Za-z0-9_])",
                newName);

        // 3. DataBindingUtil.inflate(LayoutInflater,...)
        content = content.replaceAll(
                "DataBindingUtil\\.inflate\\([^\\)]*\\b" + oldName + "\\b",
                "DataBindingUtil.inflate(" + newName);

        // 4. BindingClass.inflate()
        content = content.replaceAll(oldName + "\\.inflate\\(", newName + ".inflate(");

        // 5. BindingClass.bind()
        content = content.replaceAll(oldName + "\\.bind\\(", newName + ".bind(");

        return content;
    }

    private static void contentReplaceRegex(StringBuilder content, String pattern, String replacement) {
        content.replace(0, content.length(), content.toString().replaceAll(pattern, replacement));
    }

    // 将 layout 文件名转换为 DataBinding 类名
    private static String toBindingClassName(String layoutName) {
        StringBuilder sb = new StringBuilder();
        boolean nextUpper = true;
        for (int i = 0; i < layoutName.length(); i++) {
            char c = layoutName.charAt(i);
            if (c == '_' || c == '-') {
                nextUpper = true;
            } else {
                if (nextUpper) {
                    sb.append(Character.toUpperCase(c));
                    nextUpper = false;
                } else {
                    sb.append(c);
                }
            }
        }
        sb.append("Binding");
        return sb.toString();
    }

    private static String getBaseName(String fileName) {
        int index = fileName.lastIndexOf('.');
        if (index == -1) return fileName;
        return fileName.substring(0, index);
    }

    private static String getExtension(String fileName) {
        int index = fileName.lastIndexOf('.');
        if (index == -1) return "";
        return fileName.substring(index);
    }

    private static String readFile(File file) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line = null;
        while ((line = reader.readLine()) != null) {
            sb.append(line).append("\n");
        }
        reader.close();
        return sb.toString();
    }

    private static void writeFile(File file, String content) throws IOException {
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"));
        writer.write(content);
        writer.close();
    }

    private static void saveMappingToFile(File projectRoot) {
        File mapFile = new File(projectRoot, "resource_mapping.txt");
        try {
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(mapFile), "UTF-8"));
            for (Map.Entry<String, String> entry : resourceMap.entrySet()) {
                writer.write(entry.getKey() + " -> " + entry.getValue());
                writer.newLine();
            }
            writer.close();
            System.out.println("Resource mapping saved to: " + mapFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}