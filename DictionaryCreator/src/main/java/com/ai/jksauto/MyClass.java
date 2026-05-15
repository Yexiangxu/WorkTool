package com.ai.jksauto;


import com.ai.jksauto.core.CmdHelper;
import com.ai.jksauto.core.CreateFileHelper;
import com.ai.jksauto.info.JksInfo;
import com.ai.jksauto.utils.Log;
import com.ai.jksauto.utils.ReadCompanyInfoWithFile;

import java.io.File;

public class MyClass {

//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\南京冰须泮\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\武汉云起时\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\上海卧松云\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\上海颂期\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\南京尽相逢\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\上海数枝雪\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\南京来时燕\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\武汉晴雪香\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\武汉越溪寒\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\上海成群乙\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\长沙佳期如梦\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\上海漱石休\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\上海海元信\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\上海醉和春\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\上海逐青泉\\";

//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\";

    public static String fileName = "test.txt";
    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\NewAuto\\2026-05-11\\";


    public static void maina(String[] aa) {
        Log.show("读取结果：" + ReadCompanyInfoWithFile.read("C:\\Users\\Administrator\\Desktop\\test\\testjks.txt"));
//        ReadCompanyInfoWithFile.strToPinying("长沙");
//        ReadCompanyInfoWithFile.strToPinyingFirst("夜如梦");
    }

    public static void main(String[] args) {

        new Thread() {
            @Override
            public void run() {
                try {
//                    for(String cmnName : JavaCodeList.cpnMap.keySet()){
                    for (String cmnName : ReadCompanyInfoWithFile.read1(DIR_PATH + fileName).keySet()) {
                        if (new File(DIR_PATH + cmnName).exists()) {
                            Log.show(cmnName + "主体信息已经存在，不可重复创建！！！！！");
                            continue;
                        }
                        for (JksInfo jksInfo : ReadCompanyInfoWithFile.cpnMap.get(cmnName)) {
                            Log.show("jksInfo info:" + jksInfo);
                            File file = new File(jksInfo.getJksFilePath(cmnName));
                            if (file != null && file.exists()) {
                                Log.show("jksInfo.fileFir:" + jksInfo.getFileDir(cmnName));
                                Log.show("jksInfo.jksFilePath:" + jksInfo.getJksFilePath(cmnName));
                                Log.show("jksInfo.jksFileName:" + jksInfo.jksFileName);
                                Log.show("签名文件已经存在，无须创建：" + file.getAbsolutePath());
                                continue;
                            }
                            Log.show("\n\n开始创建签名文件：" + file.getAbsolutePath());
                            CreateFileHelper.createDir(jksInfo, cmnName);
                            CmdHelper.createJks(jksInfo, cmnName);
                        }
//                        sleep(300);
//                        FileUtils.zipFolder(new File(JavaCodeList.DIR_PATH + cmnName));
                    }
                } catch (Throwable t) {
                    t.printStackTrace();
                }
            }
        }.start();
    }

}