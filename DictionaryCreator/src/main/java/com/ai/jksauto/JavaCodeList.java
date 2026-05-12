package com.ai.jksauto;


import com.ai.jksauto.info.JksInfo;

import java.util.ArrayList;
import java.util.HashMap;

public class JavaCodeList {

//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\长沙朝雨青青\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\长沙时光暮雪\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\Auto\\2024\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\test\\";
//    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\test\\1\\";
    public static final String DIR_PATH = "C:\\Users\\Administrator\\Desktop\\提前准备的签名信息\\NewAuto\\2024-08-12\\";

    public static HashMap<String, ArrayList<JksInfo>> cpnMap = new HashMap<>();

    static {
//        CompanyInfo companyInfo2 = new CompanyInfo();
//        companyInfo2.companyName = "jsy";
//        companyInfo2.location = "nanjing";
//        companyInfo2.appInfoArrayList.add(new AppInfo("cd035", "雪苹电池大师", "xpdc"));
//        companyInfo2.appInfoArrayList.add(new AppInfo("cl065", "世盛手机大师", "ssds"));
//        companyInfo2.appInfoArrayList.add(new AppInfo("cl066", "优扬手机卫士", "yysw"));
//        cpnMap.put("南京锦书云", getJksInfoList(companyInfo2));
//
//        CompanyInfo companyInfo3 = new CompanyInfo();
//        companyInfo3.companyName = "hjx";
//        companyInfo3.location = "nanjing";
//        companyInfo3.appInfoArrayList.add(new AppInfo("cd033", "春林电池助手", "cldc"));
//        companyInfo3.appInfoArrayList.add(new AppInfo("cl062", "虹越手机大师", "hysd"));
//        companyInfo3.appInfoArrayList.add(new AppInfo("cl063", "智然手机卫士", "zrws"));
//        cpnMap.put("南京寒江雪", getJksInfoList(companyInfo3));
//
//        CompanyInfo companyInfo4 = new CompanyInfo();
//        companyInfo4.companyName = "yslm";
//        companyInfo4.location = "nanjing";
//        companyInfo4.appInfoArrayList.add(new AppInfo("cd032", "美莉充电助手", "mlcd"));
//        companyInfo4.appInfoArrayList.add(new AppInfo("cl060", "泽林手机优化", "zlyh"));
//        companyInfo4.appInfoArrayList.add(new AppInfo("cl061", "羽裳手机卫士", "ycws"));
//        cpnMap.put("南京云深鹿鸣", getJksInfoList(companyInfo4));
//
//        CompanyInfo companyInfo5 = new CompanyInfo();
//        companyInfo5.companyName = "llqc";
//        companyInfo5.location = "nanjing";
//        companyInfo5.appInfoArrayList.add(new AppInfo("cd031", "帝壹电池助手", "dydc"));
//        companyInfo5.appInfoArrayList.add(new AppInfo("cl058", "阳光手机助手", "ygzs"));
//        companyInfo5.appInfoArrayList.add(new AppInfo("cl059", "凌皓手机卫士", "lhws"));
//        cpnMap.put("南京历历晴川", getJksInfoList(companyInfo5));
//
//        CompanyInfo companyInfo6 = new CompanyInfo();
//        companyInfo6.companyName = "csy";
//        companyInfo6.location = "nanjing";
//        companyInfo6.appInfoArrayList.add(new AppInfo("cd036", "川夏充电助手", "cxcd"));
//        companyInfo6.appInfoArrayList.add(new AppInfo("cl067", "欣杰手机大师", "xjds"));
//        companyInfo6.appInfoArrayList.add(new AppInfo("cl068", "宗福手机卫士", "zfws"));
//        cpnMap.put("南京春山远", getJksInfoList(companyInfo6));
//
//        CompanyInfo companyInfo = new CompanyInfo();
//        companyInfo.companyName = "ygl";
//        companyInfo.location = "changsha";
//        companyInfo.appInfoArrayList.add(new AppInfo("cd037", "舒仪充电助手", "sycd"));
//        companyInfo.appInfoArrayList.add(new AppInfo("cl069", "乐桐手机助手", "ltzs"));
//        companyInfo.appInfoArrayList.add(new AppInfo("cl070", "万雄手机卫士", "wxws"));
//        cpnMap.put("长沙燕归来", getJksInfoList(companyInfo));
    }

    private static ArrayList<JksInfo> getJksInfoList(CompanyInfo companyInfo){
        ArrayList<JksInfo> jksInfos = new ArrayList<>();

        //长沙朝雨青青网络科技有限公司
//        companyInfo.companyName = "cyqq";
//        companyInfo.location = "changsha";
//        companyInfo.appInfoArrayList.add(new AppInfo("cd028", "先锋电池大师", "xfdc"));
//        companyInfo.appInfoArrayList.add(new AppInfo("cl052", "前卫手机助手", "qwsj"));
//        companyInfo.appInfoArrayList.add(new AppInfo("cl053", "冲锋手机卫士", "cfsj"));


        //长沙时光暮雪网络科技有限公司
//        companyInfo.companyName = "sgmx";
//        companyInfo.location = "changsha";
//        companyInfo.appInfoArrayList.add(new AppInfo("cd029", "彩红充电助手", "chcd"));
//        companyInfo.appInfoArrayList.add(new AppInfo("cl054", "天宇手机大师", "tysj"));
//        companyInfo.appInfoArrayList.add(new AppInfo("cl055", "逐风手机帮手", "zfsj"));

        //上海谈琴赋网络科技有限公司
//        companyInfo.companyName = "tqf";
//        companyInfo.appInfoArrayList.add(new AppInfo("cd030", "哲宇电池助手", "zydc"));
//        companyInfo.appInfoArrayList.add(new AppInfo("cl056", "瑞安手机优化", "rasj"));
//        companyInfo.appInfoArrayList.add(new AppInfo("cl057", "云晓手机卫士", "yxsw"));

//        companyInfo.appInfoArrayList.add(new AppInfo("", "", "", ""));

        for(AppInfo appInfo : companyInfo.appInfoArrayList){
            JksInfo jksInfo = new JksInfo();
            jksInfo.mjb = appInfo.xlName;
            jksInfo.projName = appInfo.projectCode + "-" + appInfo.projectName;
            jksInfo.jksFileName = appInfo.projectAlias + ".jks";
            jksInfo.alias = appInfo.projectAlias;
            jksInfo.company = companyInfo.companyName;
            jksInfo.location = companyInfo.location;
            jksInfos.add(jksInfo);
        }
        return jksInfos;
    }


    public static class CompanyInfo{
        public String location = "shanghai";//武汉 默认上海
        public String companyName;//zhc
        public ArrayList<AppInfo> appInfoArrayList = new ArrayList<>();
    }

    public static class AppInfo{
        public String projectCode;//cl026
        public String projectName;//得久电量助手
        public String projectAlias;//djdl
        public String xlName = "";//清理系列

        public AppInfo(String projectCode, String projectName, String projectAlias){
//            if(projectCode.startsWith("cl")){
//                this.xlName = "清理系列";
//            } else if(projectCode.startsWith("cd")){
//                this.xlName = "充电系列";
//            } else if(projectCode.startsWith("xj")){
//                this.xlName = "相机系列";
//            } else if(projectCode.startsWith("xy")){
//                this.xlName = "血糖系列";
//            } else if(projectCode.startsWith("jb")){
//                this.xlName = "计步系列";
//            }  else if(projectCode.startsWith("an")){
//                this.xlName = "答题系列";
//            } else {
//                this.xlName = "wifi系列";
//            }
            this.projectCode = projectCode;
            this.projectName = projectName;
            this.projectAlias = projectAlias;
        }
    }
}
