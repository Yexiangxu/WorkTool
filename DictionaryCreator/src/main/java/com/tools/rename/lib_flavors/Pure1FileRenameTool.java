package com.tools.rename.lib_flavors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * 可视化工具
 */
public class Pure1FileRenameTool extends JFrame {
    private static final String DIR_HINT = "请选择要更换的lib_flavors项目地址";
    private static final String OLD_PREFIX_HINT = "请输入res下要更换的前缀 eg：zzhx_";
    private static final String NEW_PREFIX_HINT = "请输入res下更换后的前缀 eg：hqyd_";
    private static final String OLD_CLASS_HINT = "请输入java下class要更换的前缀 eg：Zzhx";
    private static final String NEW_CLASS_HINT = "请输入java下class更换后的前缀 eg：Hqyd";

    private String targetDir = "";
    private String oldPrefix = "";
    private String newPrefix = "";
    private String oldClass = "";
    private String newClass = "";

    private final int THREADS = Runtime.getRuntime().availableProcessors() * 2;
    private final Set<String> PROCESSED = new HashSet<>();
    private ExecutorService executor;

    private JTextField dirField;
    private JTextField oldPrefixField;
    private JTextField newPrefixField;
    private JTextField oldClassField;
    private JTextField newClassField;
    private JTextArea logArea;
    private JButton startBtn;

    public Pure1FileRenameTool() {
        // 全局设置 Swing 中文支持（最关键）
        try {
            UIManager.put("Label.font", new Font("微软雅黑", Font.PLAIN, 14));
            UIManager.put("Button.font", new Font("微软雅黑", Font.PLAIN, 14));
            UIManager.put("TextField.font", new Font("微软雅黑", Font.PLAIN, 14));
            UIManager.put("TextArea.font", new Font("微软雅黑", Font.PLAIN, 13));
            UIManager.put("TitledBorder.font", new Font("微软雅黑", Font.PLAIN, 13));
        } catch (Exception ignored) {}

        initUI();
    }

    private void initUI() {
        setTitle("Android lib_flavors 资源批量重命名工具");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(750, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(0, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        // 目录输入框（支持拖拽）
        JPanel dirPanel = new JPanel(new BorderLayout(5, 5));
        dirPanel.add(new JLabel("项目目录："), BorderLayout.WEST);
        dirField = new JTextField();
        dirField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        initHintField(dirField, DIR_HINT);
        enableDragDrop(dirField); // 启用拖拽

        JButton chooseBtn = new JButton("选择目录");
        chooseBtn.setPreferredSize(new Dimension(90, 32));
        chooseBtn.addActionListener(this::chooseDirectory);
        dirPanel.add(dirField, BorderLayout.CENTER);
        dirPanel.add(chooseBtn, BorderLayout.EAST);
        formPanel.add(dirPanel);
        formPanel.add(Box.createVerticalStrut(8));

        // 旧前缀
        JPanel oldPrefixPanel = new JPanel(new BorderLayout(5, 5));
        oldPrefixPanel.add(new JLabel("旧资源前缀："), BorderLayout.WEST);
        oldPrefixField = new JTextField();
        oldPrefixField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        initHintField(oldPrefixField, OLD_PREFIX_HINT);
        oldPrefixPanel.add(oldPrefixField, BorderLayout.CENTER);
        formPanel.add(oldPrefixPanel);
        formPanel.add(Box.createVerticalStrut(8));

        // 新前缀
        JPanel newPrefixPanel = new JPanel(new BorderLayout(5, 5));
        newPrefixPanel.add(new JLabel("新资源前缀："), BorderLayout.WEST);
        newPrefixField = new JTextField();
        newPrefixField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        initHintField(newPrefixField, NEW_PREFIX_HINT);
        newPrefixPanel.add(newPrefixField, BorderLayout.CENTER);
        formPanel.add(newPrefixPanel);
        formPanel.add(Box.createVerticalStrut(8));

        // 旧类名
        JPanel oldClassPanel = new JPanel(new BorderLayout(5, 5));
        oldClassPanel.add(new JLabel("旧类名前缀："), BorderLayout.WEST);
        oldClassField = new JTextField();
        oldClassField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        initHintField(oldClassField, OLD_CLASS_HINT);
        oldClassPanel.add(oldClassField, BorderLayout.CENTER);
        formPanel.add(oldClassPanel);
        formPanel.add(Box.createVerticalStrut(8));

        // 新类名
        JPanel newClassPanel = new JPanel(new BorderLayout(5, 5));
        newClassPanel.add(new JLabel("新类名前缀："), BorderLayout.WEST);
        newClassField = new JTextField();
        newClassField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        initHintField(newClassField, NEW_CLASS_HINT);
        newClassPanel.add(newClassField, BorderLayout.CENTER);
        formPanel.add(newClassPanel);
        formPanel.add(Box.createVerticalStrut(12));

        startBtn = new JButton("开始执行重命名");
        startBtn.setPreferredSize(new Dimension(0, 38));
        startBtn.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        startBtn.setBackground(new Color(51, 153, 255));
        startBtn.setForeground(Color.WHITE);
        startBtn.addActionListener(this::startRename);
        formPanel.add(startBtn);

        // 日志区域强制使用中文字体 + 抗锯齿
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("微软雅黑", Font.PLAIN, 13));
        logArea.setLineWrap(true);

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("执行日志"));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        setContentPane(mainPanel);
    }

    // ====================== 核心修复：输入框提示 ======================
    private void initHintField(JTextField field, String hint) {
        field.setText(hint);
        field.setForeground(Color.GRAY);
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (field.getText().equals(hint)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().trim().isEmpty()) {
                    field.setText(hint);
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

    // ====================== 核心修复：拖拽支持（自动清理提示、去掉file:） ======================
    private void enableDragDrop(JTextField field) {
        field.setDropTarget(new DropTarget() {
            @Override
            public synchronized void drop(DropTargetDropEvent evt) {
                try {
                    evt.acceptDrop(DnDConstants.ACTION_COPY);
                    List<File> files = (List<File>) evt.getTransferable().getTransferData(DataFlavor.javaFileListFlavor);
                    if (!files.isEmpty()) {
                        String path = files.get(0).getAbsolutePath();
                        field.setText(path); // 直接设置真实路径
                        field.setForeground(Color.BLACK);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }

    // ====================== 选择目录 ======================
    private void chooseDirectory(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            dirField.setText(path);
            dirField.setForeground(Color.BLACK);
        }
    }

    // ====================== 获取真实值（自动忽略提示） ======================
    private String getRealValue(JTextField field, String hint) {
        String t = field.getText().trim();
        return t.equals(hint) ? "" : t;
    }

    private void startRename(ActionEvent e) {
        targetDir = getRealValue(dirField, DIR_HINT);
        oldPrefix = getRealValue(oldPrefixField, OLD_PREFIX_HINT);
        newPrefix = getRealValue(newPrefixField, NEW_PREFIX_HINT);
        oldClass = getRealValue(oldClassField, OLD_CLASS_HINT);
        newClass = getRealValue(newClassField, NEW_CLASS_HINT);

        if (targetDir.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请选择项目目录");
            return;
        }
        if (oldPrefix.isEmpty() || newPrefix.isEmpty()) {
            JOptionPane.showMessageDialog(this, "资源前缀不能为空");
            return;
        }
        if (oldClass.isEmpty() || newClass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "类名前缀不能为空");
            return;
        }

        startBtn.setEnabled(false);
        startBtn.setText("执行中...");
        logArea.setText("");
        new Thread(this::doWork).start();
    }

    private void doWork() {
        File root = new File(targetDir);
        if (!root.exists()) {
            log("目录不存在：" + targetDir);
            finish();
            return;
        }

        log("===== 全局重命名开始 =====");
        log("资源：" + oldPrefix + " → " + newPrefix);
        log("类名：" + oldClass + " → " + newClass);

        PROCESSED.clear();
        executor = Executors.newFixedThreadPool(THREADS);
        scan(root);
        shutdown();

        log("\n===== ✅ 全局重命名 100% 完成 =====");
        finish();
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

            if (isCode || isXml) {
                String content = readFile(file);
                if (isCode) {
                    content = content.replace(oldPrefix, newPrefix);
                    content = content.replace(oldClass, newClass);
                    content = content.replace(oldClass + "Binding", newClass + "Binding");
                }
                if (isXml) {
                    content = content.replace("@layout/" + oldPrefix, "@layout/" + newPrefix);
                    content = content.replace("@drawable/" + oldPrefix, "@drawable/" + newPrefix);
                    content = content.replace("@mipmap/" + oldPrefix, "@mipmap/" + newPrefix);
                    content = content.replace("@color/" + oldPrefix, "@color/" + newPrefix);
                    content = content.replace("@dimen/" + oldPrefix, "@dimen/" + newPrefix);
                    content = content.replace("@style/" + oldPrefix, "@style/" + newPrefix);
                    content = content.replace("\"" + oldPrefix, "\"" + newPrefix);
                }
                writeFile(file, content);
                log("[已修改内容] " + name);
            }

            if (name.startsWith(oldPrefix) || name.startsWith(oldClass)) {
                String newName = name.replace(oldPrefix, newPrefix).replace(oldClass, newClass);
                File newFile = new File(file.getParentFile(), newName);
                Files.move(file.toPath(), newFile.toPath(), StandardCopyOption.ATOMIC_MOVE);
                log("[已重命名] " + name + " → " + newName);
            }

        } catch (Exception e) {
            log("失败：" + file.getName() + " → " + e.getMessage());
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
        } catch (InterruptedException ignored) {}
    }

    private void log(String msg) {
        SwingUtilities.invokeLater(() -> logArea.append(msg + "\n"));
    }

    private void finish() {
        SwingUtilities.invokeLater(() -> {
            startBtn.setEnabled(true);
            startBtn.setText("开始执行重命名");
        });
    }

    public static void main(String[] args) {
        // 强制设置文件编码为 UTF-8
        System.setProperty("file.encoding", "UTF-8");
        SwingUtilities.invokeLater(() -> new Pure1FileRenameTool().setVisible(true));
    }
}