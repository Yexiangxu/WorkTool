package com.ai.jksauto.info;


import com.ai.jksauto.MyClass;

import java.io.File;

public class JksInfo {

    public String mjb = "";//系列 例：充电系列
    public String projName = "";//项目名字 例：cd001-幸运充电
    public String jksFileName = "";//文件名字 例：hwcd001.jks
    public String alias = "";//签名文件别名，例如：hwcd001
    public String keystorePwd = "qwertyuiop";//jks密码
    public String keyPwd = "qwertyuiop";//jks密码

    public String company = "";//个人、组织单位、组织、公司名称缩写

    public String location = "shanghai";//省、市

    public String country = "CN";//国家、区域

    public String getParentPath(String cpnName){
//        return getPathWithCpnName(cpnName) + mjb + File.separator;//按主体划分
        return getPathWithCpnName(cpnName) + "-";//按应用划分
    }

    public String getPathWithCpnName(String cpnName){
//        return MyClass.DIR_PATH + cpnName + "\\";//按主体划分
        return MyClass.DIR_PATH + cpnName;//按应用划分
    }

    public String getFileDir(String cpnName){
        return getParentPath(cpnName) + projName + File.separator;
    }

    public String getJksFilePath(String cpnName){
        return getFileDir(cpnName) + jksFileName;
    }

    public String getInfoFilePath(String cpnName){
        return getFileDir(cpnName) + "签名信息（" + projName + "）.txt";
    }

    public String getSignFilePath(String cpnName){
        return getFileDir(cpnName) + "signing.properties";
    }

    @Override
    public String toString() {
        return "JksInfo{" +
                "mjb='" + mjb + '\'' +
                ", projName='" + projName + '\'' +
                ", jksFileName='" + jksFileName + '\'' +
                ", alias='" + alias + '\'' +
                ", keystorePwd='" + keystorePwd + '\'' +
                ", keyPwd='" + keyPwd + '\'' +
                ", company='" + company + '\'' +
                ", location='" + location + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}
