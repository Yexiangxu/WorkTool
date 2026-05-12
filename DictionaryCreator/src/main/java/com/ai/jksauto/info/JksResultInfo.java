package com.ai.jksauto.info;

public class JksResultInfo {

    public String modules = "";
    public String SHA1 = "";
    public String md5 = "";
    public String wxMd5 = "";

    @Override
    public String toString() {
        return "JksResultInfo{" +
                "modules='" + modules + '\'' +
                ", SHA1='" + SHA1 + '\'' +
                ", md5='" + md5 + '\'' +
                ", wxMd5='" + wxMd5 + '\'' +
                '}';
    }
}
