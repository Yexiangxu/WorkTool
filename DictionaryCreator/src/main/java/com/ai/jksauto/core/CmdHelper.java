package com.ai.jksauto.core;



import com.ai.jksauto.info.JksInfo;
import com.ai.jksauto.info.JksResultInfo;
import com.ai.jksauto.utils.CmdExecutor;
import com.ai.jksauto.utils.FileUtils;
import com.ai.jksauto.utils.Log;

import java.io.File;
import java.io.FileInputStream;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.Enumeration;

public class CmdHelper {

    public static void createJks(final JksInfo jksInfo, final String cmnName) {

        String cmdString = "keytool -genkey -v " +
                "-keystore " + jksInfo.getJksFilePath(cmnName)
                + " -alias " + jksInfo.alias
                + " -storepass " + jksInfo.keystorePwd
                + " -keypass " + jksInfo.keyPwd
                + " -keyalg RSA -validity 36500";
        Log.show("创建命令：" + cmdString);
        final CmdExecutor cmdExecutor = new CmdExecutor();
        cmdExecutor.doIt(cmdString, new CmdExecutor.CmdCallback() {
            @Override
            public void onCmdRead(String callbackCmd) throws Throwable{
                if(callbackCmd.contains("您的名字与姓氏")){
                    cmdExecutor.inputCmd(jksInfo.company);
                } else if(callbackCmd.contains("您的组织单位名称")){
                    cmdExecutor.inputCmd(jksInfo.company);
                } else if(callbackCmd.contains("您的组织名称")){
                    cmdExecutor.inputCmd(jksInfo.company);
                } else if(callbackCmd.contains("您所在的城市或区域名称")){
                    cmdExecutor.inputCmd(jksInfo.location);
                } else if(callbackCmd.contains("您所在的省")){
                    cmdExecutor.inputCmd(jksInfo.location);
                } else if(callbackCmd.contains("该单位的双字母国家")){
                    cmdExecutor.inputCmd(jksInfo.country);
                } else if(callbackCmd.contains("是否正确")){
                    cmdExecutor.inputCmd("y");
                }
            }

            @Override
            public void onCmdFinish(String result) {
//                Log.show("执行命令接收，结果：" + result) ;
                Log.show("签名文件：" + jksInfo.getJksFilePath(cmnName) + "生成成功");
                CmdHelper.jxJks(jksInfo, cmnName);
                FileUtils.zipFolder(new File(jksInfo.getFileDir(cmnName)));
                Log.show("签名信息：" + jksInfo.getFileDir(cmnName) + "构建完成");
            }

            @Override
            public void onCmdError(Throwable t) {
                Log.show("执行命令错误：" + t.getMessage()) ;
            }
        });
    }

    /**
     * 查看jks签名信息
     * @param jksInfo
     */
    public static void jxJks(final JksInfo jksInfo, String cpnName) {
        try {
            // 加载密钥库文件
            FileInputStream is = new FileInputStream(jksInfo.getJksFilePath(cpnName));
            KeyStore keystore = KeyStore.getInstance(KeyStore.getDefaultType());
            // 提供密钥库密码
            keystore.load(is, jksInfo.keystorePwd.toCharArray());
            // 获取密钥库中的所有别名
            Enumeration<String> enumeration = keystore.aliases();
            while (enumeration.hasMoreElements()) {
                String alias = enumeration.nextElement();
                Certificate certificate = keystore.getCertificate(alias);
                RSAPublicKey pub = (RSAPublicKey) certificate.getPublicKey();
                String modulus = pub.getModulus().toString(10);
                String md5 = getFingerprint(certificate, "MD5");
                String SHA1 = getFingerprint(certificate, "SHA-1");
                String wxMd5 = md5.replace(":", "").toLowerCase();
                JksResultInfo resultInfo = new JksResultInfo();
                resultInfo.modules = modulus;
                resultInfo.md5 = md5;
                resultInfo.SHA1 = SHA1;
                resultInfo.wxMd5 = wxMd5;
                CreateFileHelper.createInfoFile(jksInfo, resultInfo, cpnName);
                Log.show("备案信息：" + resultInfo.toString());
                break;
            }
            is.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String getFingerprint(Certificate certificate, String algorithm) {
        try {
            MessageDigest md = MessageDigest.getInstance(algorithm);
            byte[] publicKey = certificate.getEncoded();
            md.update(publicKey);
            byte[] digest = md.digest();

            // 将字节转换为十六进制表示形式，并在每两个字符之间插入冒号
            StringBuilder hexString = new StringBuilder();
            for (byte b : digest) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
                hexString.append(":");  // 添加冒号
            }
            // 移除最后一个冒号
            hexString.deleteCharAt(hexString.length() - 1);
            return hexString.toString().toUpperCase();  // 转换为大写
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    //TODO（TEST ONLY）
    @Deprecated
    public static void main(String[] args) {
        try{
            String path = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\NewAuto\\2024-11-19\\上海夜萤-xj005-快乐星球\\klyz.jks";
            // 加载密钥库文件
            FileInputStream is = new FileInputStream(path);
            KeyStore keystore = KeyStore.getInstance(KeyStore.getDefaultType());
            // 提供密钥库密码
            keystore.load(is, "qwertyuiop".toCharArray());
            // 获取密钥库中的所有别名
            Enumeration<String> enumeration = keystore.aliases();
            while (enumeration.hasMoreElements()) {
                String alias = enumeration.nextElement();
                Certificate certificate = keystore.getCertificate(alias);
                RSAPublicKey pub = (RSAPublicKey) certificate.getPublicKey();
                String modulus = pub.getModulus().toString(10);
                String md5 = getFingerprint(certificate, "MD5");
                String SHA1 = getFingerprint(certificate, "SHA-1");
                String wxMd5 = md5.replace(":", "").toLowerCase();
                Log.show("直接获取模数：" + modulus);
            }
        } catch (Throwable t){
            t.printStackTrace();
        }
    }
}

