package com.ai.jksauto.core;



import com.ai.jksauto.info.JksInfo;
import com.ai.jksauto.info.JksResultInfo;
import com.ai.jksauto.utils.Log;

import java.io.File;
import java.io.FileOutputStream;

public class CreateFileHelper {

    public static void createInfoFile(JksInfo info, JksResultInfo jksResultInfo, String cpnName) {
        String text = "模数：" + jksResultInfo.modules + "\n"
                + "SHA-1：" + jksResultInfo.SHA1 + "\n"
                + "MD5 签名：" + jksResultInfo.md5 + "\n"
                + "微信签名：" + jksResultInfo.wxMd5;
        File file = new File(info.getInfoFilePath(cpnName));
        createFile(file, text);
        createSigningProperties(info, cpnName);
    }

    public static void createSigningProperties(JksInfo info, String cpnName) {
        String text = "KEYSTORE_FILE=" + info.jksFileName + "\n" +
                "KEY_ALIAS=" + info.alias + "\n" +
                "KEYSTORE_PWD=" + info.keystorePwd + "\n" +
                "KEY_PWD=" + info.keyPwd + "\n" +
                "\n" +
                "DEBUG_KEYSTORE=" + info.jksFileName + "\n" +
                "DEBUG_ALIAS=" + info.alias + "\n" +
                "DEBUG_KEYSTORE_PWD=" + info.keystorePwd + "\n" +
                "DEBUG_KEY_PWD=" + info.keyPwd;
        File file = new File(info.getSignFilePath(cpnName));
        createFile(file, text);
    }

    public static void createDir(JksInfo info, String cmnName){
        File file = new File(info.getFileDir(cmnName));
        if (!file.exists()) {
            Log.show("创建目录："+  file.getAbsolutePath() + " 是否成功：" + file.mkdirs());
        }
    }

    public static void createFile(File file, String text) {
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(text.getBytes("utf-8"));
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
