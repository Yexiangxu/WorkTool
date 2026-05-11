package com.tools.dictionary.creator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Random;
import java.util.Map;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

import sun.security.x509.*;

/**
 * 可视化 JKS 批量生成工具
 * 输入：abc,cdg 自动生成 abc.jks, cdg.jks
 * 基于用户提供的 NewJks 实现
 * 【已更新：中国大陆全部省份 + 对应城市随机】
 */
public class NewJks extends JFrame {

    private static final Logger LOGGER = Logger.getLogger(NewJks.class.getName());

    // ==================== 【你的原配置 完全保留】 ====================
    private static final String OUTPUT_PATH = "D:/jks_keys/";
    private static final String STORE_PASSWORD = "qwertyuiop";
    private static final String KEY_PASSWORD = "qwertyuiop";
    private static final int VALIDITY_DAYS = 36500;
    private static final String KEY_ALGORITHM = "RSA";
    private static final String SIGNATURE_ALGORITHM = "SHA256withRSA";
    private static final int KEY_SIZE = 2048;

    // 随机生成 OU/O 的小写字母长度范围
    private static final int RANDOM_NAME_MIN = 3;
    private static final int RANDOM_NAME_MAX = 5;

    // 【已更新】中国大陆全部省份 + 对应主要城市
    private static final Map<String, String[]> PROVINCE_CITY_MAP = new HashMap<>();
    private static final Random RANDOM = new Random();

    static {
        // 华北地区
        PROVINCE_CITY_MAP.put("Beijing", new String[]{"Beijing"});
        PROVINCE_CITY_MAP.put("Tianjin", new String[]{"Tianjin"});
        PROVINCE_CITY_MAP.put("Hebei", new String[]{"Shijiazhuang", "Tangshan", "Baoding", "Handan", "Xingtai"});
        PROVINCE_CITY_MAP.put("Shanxi", new String[]{"Taiyuan", "Datong", "Xinzhou", "Lvliang", "Changzhi"});
        PROVINCE_CITY_MAP.put("Nei Mongol", new String[]{"Hohhot", "Baotou", "Ordos", "Chifeng", "Hulunbuir"});

        // 东北地区
        PROVINCE_CITY_MAP.put("Liaoning", new String[]{"Shenyang", "Dalian", "Anshan", "Fushun", "Benxi"});
        PROVINCE_CITY_MAP.put("Jilin", new String[]{"Changchun", "Jilin", "Yanji", "Siping", "Baishan"});
        PROVINCE_CITY_MAP.put("Heilongjiang", new String[]{"Harbin", "Daqing", "Qiqihaer", "Mudanjiang", "Jiamusi"});

        // 华东地区
        PROVINCE_CITY_MAP.put("Shanghai", new String[]{"Shanghai"});
        PROVINCE_CITY_MAP.put("Jiangsu", new String[]{"Nanjing", "Suzhou", "Wuxi", "Changzhou", "Xuzhou"});
        PROVINCE_CITY_MAP.put("Zhejiang", new String[]{"Hangzhou", "Ningbo", "Wenzhou", "Shaoxing", "Jinhua"});
        PROVINCE_CITY_MAP.put("Anhui", new String[]{"Hefei", "Wuhu", "Maanshan", "Bengbu", "Huainan"});
        PROVINCE_CITY_MAP.put("Fujian", new String[]{"Fuzhou", "Xiamen", "Quanzhou", "Zhangzhou", "Putian"});
        PROVINCE_CITY_MAP.put("Jiangxi", new String[]{"Nanchang", "Jiujiang", "Ganzhou", "Jingdezhen", "Shangrao"});
        PROVINCE_CITY_MAP.put("Shandong", new String[]{"Jinan", "Qingdao", "Yantai", "Weifang", "Zibo"});

        // 华中地区
        PROVINCE_CITY_MAP.put("Henan", new String[]{"Zhengzhou", "Luoyang", "Kaifeng", "Xinxiang", "Anyang"});
        PROVINCE_CITY_MAP.put("Hubei", new String[]{"Wuhan", "Yichang", "Xiangyang", "Huangshi", "Jingzhou"});
        PROVINCE_CITY_MAP.put("Hunan", new String[]{"Changsha", "Zhuzhou", "Xiangtan", "Hengyang", "Yueyang"});

        // 华南地区
        PROVINCE_CITY_MAP.put("Guangdong", new String[]{"Guangzhou", "Shenzhen", "Dongguan", "Foshan", "Zhuhai"});
        PROVINCE_CITY_MAP.put("Guangxi", new String[]{"Nanning", "Liuzhou", "Guilin", "Beihai", "Qinzhou"});
        PROVINCE_CITY_MAP.put("Hainan", new String[]{"Haikou", "Sanya", "Sansha", "Danzhou"});

        // 西南地区
        PROVINCE_CITY_MAP.put("Chongqing", new String[]{"Chongqing"});
        PROVINCE_CITY_MAP.put("Sichuan", new String[]{"Chengdu", "Mianyang", "Deyang", "Leshan", "Panzhihua"});
        PROVINCE_CITY_MAP.put("Guizhou", new String[]{"Guiyang", "Zunyi", "Liupanshui", "Anshun", "Bijie"});
        PROVINCE_CITY_MAP.put("Yunnan", new String[]{"Kunming", "Qujing", "Dali", "Lijiang", "Xishuangbanna"});
        PROVINCE_CITY_MAP.put("Xizang", new String[]{"Lhasa", "Xigaze", "Qamdo", "Nyingchi", "Shannan"});

        // 西北地区
        PROVINCE_CITY_MAP.put("Shaanxi", new String[]{"Xi'an", "Baoji", "Xianyang", "Weinan", "Hanzhong"});
        PROVINCE_CITY_MAP.put("Gansu", new String[]{"Lanzhou", "Tianshui", "Jiuquan", "Zhangye", "Pingliang"});
        PROVINCE_CITY_MAP.put("Qinghai", new String[]{"Xining", "Haibei", "Golog", "Yushu", "Haixi"});
        PROVINCE_CITY_MAP.put("Ningxia", new String[]{"Yinchuan", "Shizuishan", "Wuzhong", "Guyuan", "Zhongwei"});
        PROVINCE_CITY_MAP.put("Xinjiang", new String[]{"Urumqi", "Kashgar", "Korla", "Shihezi", "Altay"});
    }

    // 界面组件
    private JTextField inputField;

    public NewJks() {
        setTitle("JKS 可视化批量生成工具（全国省份城市版）");
        setSize(550, 220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 标题
        JLabel titleLabel = new JLabel("请输入JKS名称（逗号分隔，例如：abc,cdg,test）", JLabel.CENTER);
        titleLabel.setFont(new Font("微软雅黑", Font.PLAIN, 16));

        // 输入框
        inputField = new JTextField();
        inputField.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        inputField.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // 生成按钮
        JButton btnGenerate = new JButton("开始生成 JKS 文件");
        btnGenerate.setFont(new Font("微软雅黑", Font.BOLD, 16));
        btnGenerate.setBackground(new Color(33, 150, 243));
        btnGenerate.setForeground(Color.WHITE);
        btnGenerate.addActionListener(this::doGenerate);

        // 面板
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(inputField, BorderLayout.CENTER);
        mainPanel.add(btnGenerate, BorderLayout.SOUTH);

        add(mainPanel);
    }

    // 生成逻辑
    private void doGenerate(ActionEvent e) {
        String text = inputField.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入名称！");
            return;
        }

        // 按逗号切割
        String[] names = text.split(",");
        int success = 0;

        for (String name : names) {
            String alias = name.trim();
            if (alias.isEmpty()) continue;

            try {
                generateJks(alias, getDefaultDn(alias));
                success++;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "生成失败：" + alias + "\n" + ex.getMessage());
                LOGGER.log(Level.SEVERE, "生成失败：" + alias, ex);
            }
        }

        JOptionPane.showMessageDialog(this,
                "生成完成！\n成功：" + success + " 个\n保存路径：" + OUTPUT_PATH);
    }

    // ==================== 【你原来的方法 完全不动】 ====================
    private void generateJks(String jksFileName, String dn) throws Exception {
        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance(KEY_ALGORITHM);
        keyPairGen.initialize(KEY_SIZE);
        KeyPair keyPair = keyPairGen.generateKeyPair();
        PrivateKey privateKey = keyPair.getPrivate();

        X509Certificate cert = generateCertificate(dn, keyPair);

        KeyStore keyStore = KeyStore.getInstance("JKS");
        keyStore.load(null, null);

        keyStore.setKeyEntry(
                jksFileName,
                privateKey,
                KEY_PASSWORD.toCharArray(),
                new X509Certificate[]{cert}
        );

        String jksPath = OUTPUT_PATH + jksFileName + ".jks";
        File outDir = new File(OUTPUT_PATH);
        if (!outDir.exists()) {
            boolean created = outDir.mkdirs();
            if (!created && !outDir.exists()) {
                throw new IOException("无法创建输出目录: " + OUTPUT_PATH);
            }
        }

        try (FileOutputStream fos = new FileOutputStream(jksPath)) {
            keyStore.store(fos, STORE_PASSWORD.toCharArray());
        }

        System.out.println("✅ 生成成功：" + jksPath);
    }

    // ==================== 【你原来的方法 完全不动】 ====================
    private X509Certificate generateCertificate(String dn, KeyPair keyPair) throws Exception {
        X500Name x500Name = new X500Name(dn);
        Date startDate = new Date();
        long expireTime = startDate.getTime() + (long) VALIDITY_DAYS * 24 * 60 * 60 * 1000;
        Date endDate = new Date(expireTime);

        CertificateValidity validity = new CertificateValidity(startDate, endDate);
        CertificateSerialNumber serial = new CertificateSerialNumber(java.math.BigInteger.valueOf(startDate.getTime()));
        AlgorithmId algorithmId = AlgorithmId.get(SIGNATURE_ALGORITHM);

        X509CertInfo certInfo = new X509CertInfo();
        certInfo.set(X509CertInfo.VERSION, new CertificateVersion(CertificateVersion.V3));
        certInfo.set(X509CertInfo.SERIAL_NUMBER, serial);
        certInfo.set(X509CertInfo.SUBJECT, x500Name);
        certInfo.set(X509CertInfo.ISSUER, x500Name);
        certInfo.set(X509CertInfo.VALIDITY, validity);
        certInfo.set(X509CertInfo.KEY, new CertificateX509Key(keyPair.getPublic()));
        certInfo.set(X509CertInfo.ALGORITHM_ID, new CertificateAlgorithmId(algorithmId));

        X509CertImpl cert = new X509CertImpl(certInfo);
        cert.sign(keyPair.getPrivate(), SIGNATURE_ALGORITHM);

        return cert;
    }

    // 自动生成DN信息（和你原来格式一致）
    private String getDefaultDn(String alias) {
        // 随机生成 OU 和 O（3-5位小写字母）
        String ou = randomLowercase(RANDOM_NAME_MIN, RANDOM_NAME_MAX);
        String o = randomLowercase(RANDOM_NAME_MIN, RANDOM_NAME_MAX);

        // 随机选择省份 S
        Object[] provinces = PROVINCE_CITY_MAP.keySet().toArray();
        String province = (String) provinces[RANDOM.nextInt(provinces.length)];

        // 从省份下随机选择城市 L
        String[] cities = PROVINCE_CITY_MAP.get(province);
        String city = cities[RANDOM.nextInt(cities.length)];

        return "CN=" + alias + ", OU=" + ou + ", O=" + o + ", L=" + city + ", S=" + province + ", C=CN";
    }

    private static String randomLowercase(int minLen, int maxLen) {
        int len = minLen + RANDOM.nextInt(maxLen - minLen + 1);
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            char c = (char) ('a' + RANDOM.nextInt(26));
            sb.append(c);
        }
        return sb.toString();
    }

    // 启动
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new NewJks().setVisible(true);
        });
    }
}