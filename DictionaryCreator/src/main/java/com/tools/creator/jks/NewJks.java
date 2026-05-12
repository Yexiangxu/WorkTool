package com.tools.creator.jks;

import com.tools.creator.jks.utils.LocationUtils;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetAdapter;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.event.ActionEvent;
import java.io.*;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

public class NewJks extends JFrame {

    private static final Logger LOGGER = Logger.getLogger(NewJks.class.getName());

    private static final String DEFAULT_OUT_PATH = new File("").getAbsolutePath() + File.separator + "zm签名文件" + File.separator;
    private static final String DEFAULT_CONFIG_PATH = new File("").getAbsolutePath() + File.separator + "jks_info.txt" ;

    private static final String STORE_PASSWORD = "qwertyuiop";
    private static final String KEY_PASSWORD = "qwertyuiop";
    private static final int VALIDITY_DAYS = 36500;
    private static final String KEY_ALGORITHM = "RSA";
    private static final String SIGNATURE_ALGORITHM = "SHA256withRSA";
    private static final int KEY_SIZE = 2048;

    private static final int RANDOM_NAME_MIN = 3;
    private static final int RANDOM_NAME_MAX = 5;
    private static final Random RANDOM = new Random();

    // 全局只注册一次BC提供者，大幅提速
    static {
        if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
            Security.addProvider(new BouncyCastleProvider());
        }
    }

    static class ProjectItem {
        String projectFull;
        String projectCode;
        public ProjectItem(String full, String code) {
            this.projectFull = full;
            this.projectCode = code;
        }
    }

    private JTextField tfConfigPath;
    private JTextField tfOutPath;

    public NewJks() {
//        try {
//            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        setTitle("JKS批量签名生成工具");
        setSize(680, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        Font labelFont = new Font("微软雅黑", Font.PLAIN, 14);
        Font tfFont = new Font("微软雅黑", Font.PLAIN, 14);

        JLabel labConfig = new JLabel("签名配置文件（可直接拖拽txt到输入框）");
        labConfig.setFont(labelFont);
        tfConfigPath = new JTextField(DEFAULT_CONFIG_PATH);
        tfConfigPath.setFont(tfFont);
        tfConfigPath.setMaximumSize(new Dimension(600, 35));
        enableDrag(tfConfigPath);

        JLabel labOut = new JLabel("输出目录");
        labOut.setFont(labelFont);
        tfOutPath = new JTextField(DEFAULT_OUT_PATH);
        tfOutPath.setFont(tfFont);
        tfOutPath.setMaximumSize(new Dimension(600, 35));

        JButton btnGen = new JButton("批量生成 JKS + 签名信息");
        btnGen.setFont(new Font("微软雅黑", Font.BOLD, 15));
        btnGen.setBackground(new Color(33, 150, 243));
        btnGen.setForeground(Color.WHITE);
        btnGen.setOpaque(true);
        btnGen.setContentAreaFilled(true);
        btnGen.setBorderPainted(false);
        btnGen.setMaximumSize(new Dimension(600, 45));
        btnGen.addActionListener(this::doGenerate);

        mainPanel.add(labConfig);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(tfConfigPath);
        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(labOut);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(tfOutPath);
        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(btnGen);

        add(mainPanel);
    }

    private void enableDrag(JTextField tf) {
        tf.setDropTarget(new DropTarget(this, new DropTargetAdapter() {
            @Override
            public void drop(DropTargetDropEvent e) {
                try {
                    e.acceptDrop(DnDConstants.ACTION_COPY);
                    java.util.List<File> files = (java.util.List<File>) e.getTransferable().getTransferData(DataFlavor.javaFileListFlavor);
                    if (!files.isEmpty()) {
                        tf.setText(files.get(0).getAbsolutePath());
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }));
    }

    private void readSingleTxt(File file, List<ProjectItem> list) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = line.split("\\s+");
                if (parts.length < 2) continue;
                String full = parts[0];
                String code = parts[1];
                if (full.contains("-")) list.add(new ProjectItem(full, code));
            }
        }
    }

    private List<ProjectItem> readAllConfig(String path) throws IOException {
        List<ProjectItem> list = new ArrayList<>();
        File target = new File(path);
        if (!target.exists()) throw new IOException("路径不存在：" + path);

        if (target.isDirectory()) {
            File[] files = target.listFiles((f, n) -> n.toLowerCase().endsWith(".txt"));
            if (files == null || files.length == 0) throw new IOException("文件夹内无txt文件");
            for (File f : files) readSingleTxt(f, list);
        } else {
            readSingleTxt(target, list);
        }
        return list;
    }

    private void doGenerate(ActionEvent e) {
        String config = tfConfigPath.getText().trim();
        String out = tfOutPath.getText().trim();
        if (config.isEmpty()) config = DEFAULT_CONFIG_PATH;
        if (out.isEmpty()) out = DEFAULT_OUT_PATH;
        if (!out.endsWith(File.separator)) out += File.separator;

        try {
            List<ProjectItem> items = readAllConfig(config);
            if (items.isEmpty()) {
                JOptionPane.showMessageDialog(this, "未读取到有效项目");
                return;
            }

            int total = items.size();
            int skip = 0;
            int succ = 0;

            for (ProjectItem item : items) {
                String dir = out + item.projectFull + File.separator;
                File projectDir = new File(dir);
                File jksFile = new File(dir + item.projectCode + ".jks");

                if (projectDir.exists() && jksFile.exists()) {
                    skip++;
                    continue;
                }

                projectDir.mkdirs();
                String dn = getDefaultDn(item.projectCode);

                KeyPairGenerator gen = KeyPairGenerator.getInstance(KEY_ALGORITHM);
                gen.initialize(KEY_SIZE);
                KeyPair pair = gen.generateKeyPair();
                PrivateKey pri = pair.getPrivate();
                X509Certificate cert = generateCertificate(dn, pair);

                KeyStore ks = KeyStore.getInstance("JKS");
                ks.load(null, null);
                ks.setKeyEntry(item.projectCode, pri, KEY_PASSWORD.toCharArray(), new X509Certificate[]{cert});
                try (FileOutputStream fos = new FileOutputStream(jksFile)) {
                    ks.store(fos, STORE_PASSWORD.toCharArray());
                }

                RSAPublicKey rsaPub = (RSAPublicKey) pair.getPublic();
                generateSignInfoFile(item.projectFull, item.projectCode, dn, dir, cert, rsaPub.getModulus());
                succ++;
            }

            JOptionPane.showMessageDialog(this,
                    "✅ 生成完成\n" +
                            "总项目数：" + total + "\n" +
                            "已生成：" + succ + "\n" +
                            "已跳过（重复）：" + skip);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "失败：" + ex.getMessage());
            LOGGER.log(Level.SEVERE, "error", ex);
        }
    }

    private String getDefaultDn(String alias) {
        String ou = randomLowercase(RANDOM_NAME_MIN, RANDOM_NAME_MAX);
        String o = randomLowercase(RANDOM_NAME_MIN, RANDOM_NAME_MAX);
        Object[] provinces = LocationUtils.PROVINCE_CITY_MAP.keySet().toArray();
        String province = (String) provinces[RANDOM.nextInt(provinces.length)];
        String[] cities = LocationUtils.PROVINCE_CITY_MAP.get(province);
        String city = cities[RANDOM.nextInt(cities.length)];
        // 标准ST字段，BC不报错
        return "CN=" + alias + ", OU=" + ou + ", O=" + o + ", L=" + city + ", ST=" + province + ", C=CN";
    }

    private static String randomLowercase(int min, int max) {
        int len = min + RANDOM.nextInt(max - min + 1);
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) sb.append((char) ('a' + RANDOM.nextInt(26)));
        return sb.toString();
    }

    private X509Certificate generateCertificate(String dn, KeyPair keyPair) throws Exception {
        long now = System.currentTimeMillis();
        Date start = new Date(now);
        Date end = new Date(now + (long) VALIDITY_DAYS * 86400000L);
        BigInteger serial = BigInteger.valueOf(now);

        X500Name x500Name = new X500Name(dn);
        SubjectPublicKeyInfo pubKeyInfo = SubjectPublicKeyInfo.getInstance(keyPair.getPublic().getEncoded());

        JcaX509v3CertificateBuilder builder = new JcaX509v3CertificateBuilder(
                x500Name, serial, start, end, x500Name, keyPair.getPublic()
        );

        // 指定BC提供者，不自动探测，提速
        ContentSigner signer = new JcaContentSignerBuilder(SIGNATURE_ALGORITHM)
                .setProvider(BouncyCastleProvider.PROVIDER_NAME)
                .build(keyPair.getPrivate());

        return new JcaX509CertificateConverter()
                .setProvider(BouncyCastleProvider.PROVIDER_NAME)
                .getCertificate(builder.build(signer));
    }

    private String bytes2Hex(byte[] bytes, boolean upper, boolean colon) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            String s = String.format("%02x", b);
            if (upper) s = s.toUpperCase();
            sb.append(s);
            if (colon) sb.append(":");
        }
        if (colon && sb.length() > 0) sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    private void generateSignInfoFile(String full, String code, String dn, String path,
                                      X509Certificate cert, BigInteger modulus) throws IOException {
        String md5 = "";
        String sha1 = "";
        String sha256 = "";
        String wxSign = "";
        try {
            byte[] certEncoded = cert.getEncoded();

            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] md5Bytes = md.digest(certEncoded);
            md5 = bytes2Hex(md5Bytes, true, true);
            wxSign = bytes2Hex(md5Bytes, false, false);

            MessageDigest sh1 = MessageDigest.getInstance("SHA-1");
            sha1 = bytes2Hex(sh1.digest(certEncoded), true, true);

            MessageDigest sh256 = MessageDigest.getInstance("SHA-256");
            sha256 = bytes2Hex(sh256.digest(certEncoded), true, true);

        } catch (Exception e) {
            e.printStackTrace();
        }

        String txtPath = path + "签名信息（" + full + "）.txt";
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(txtPath), "UTF-8"), true)) {
            pw.println("========== 签名信息（" + full + "） ==========");
            pw.println("项目全称      ：" + full);
            pw.println("项目代号      ：" + code);
            pw.println("JKS文件名     ：" + code + ".jks");
            pw.println("存储密码      ：" + STORE_PASSWORD);
            pw.println("密钥密码      ：" + KEY_PASSWORD);
            pw.println("证书DN        ：" + dn);
            pw.println("密钥算法      ：" + KEY_ALGORITHM);
            pw.println("签名算法      ：" + SIGNATURE_ALGORITHM);
            pw.println("密钥长度      ：" + KEY_SIZE);
            pw.println("有效期        ：" + VALIDITY_DAYS + " 天");
            pw.println();
            pw.println("模数          ：" + modulus.toString());
            pw.println("MD5 签名      ：" + md5);
            pw.println("SHA-1 签名    ：" + sha1);
            pw.println("SHA-256 签名  ：" + sha256);
            pw.println("微信签名(MD5) ：" + wxSign);
            pw.println();
            pw.println("生成时间      ：" + new Date());
        }
    }

    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");
        try {
            Field field = System.class.getDeclaredField("encoding");
            field.setAccessible(true);
            field.set(null, "UTF-8");
        } catch (Exception e) { }

        SwingUtilities.invokeLater(() -> new NewJks().setVisible(true));
    }
}