package com.ai.jksauto.utils;


import com.ai.jksauto.JavaCodeList;
import com.ai.jksauto.info.JksInfo;
import com.hankcs.hanlp.dictionary.py.Pinyin;
import com.hankcs.hanlp.dictionary.py.PinyinDictionary;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ReadCompanyInfoWithFile {

    public static HashMap<String, ArrayList<JksInfo>> cpnMap = new HashMap<>();
    private static String cpnKey = "";
    private static String location = "";
    private static String cpnName = "";

    public static String strToPinyingFirst(String str) {
        StringBuilder sb = new StringBuilder();
        List<Pinyin> pinyins = PinyinDictionary.convertToPinyin(str);
        for (Pinyin pinyin : pinyins) {
            Log.show(pinyin.toString() + ":" + pinyin.getPinyinWithoutTone());
            sb.append(pinyin.getPinyinWithoutTone().charAt(0));
        }
        Log.show(str + "转为拼音首字母：" + sb);
        return sb.toString();
    }

    public static String strToPinying(String str) {
        StringBuilder sb = new StringBuilder();
        //拼音库
//        HanyuPinyinOutputFormat format = new HanyuPinyinOutputFormat();
//        format.setCaseType(HanyuPinyinCaseType.LOWERCASE);
//        format.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
//        format.setVCharType(HanyuPinyinVCharType.WITH_V);
//        for(char ch : str.toCharArray()) {
//            try {
//                String[] result = PinyinHelper.toHanyuPinyinStringArray(ch, format);
//                Log.show(ch + ":" + Arrays.asList(result));
//                sb.append(result[0]);
//            } catch (Throwable e) {
//                e.printStackTrace();
//            }
//        }

        //语义库
        List<Pinyin> pinyins = PinyinDictionary.convertToPinyin(str);
        for (Pinyin pinyin : pinyins) {
            Log.show(pinyin.toString() + ":" + pinyin.getPinyinWithoutTone());
            sb.append(pinyin.getPinyinWithoutTone());
        }

        Log.show(str + "转为拼音：" + sb);
        return sb.toString();
    }

    /**
     * 自动解析公司简称和地区简称
     *
     * @param path
     * @return
     */
    public static HashMap<String, ArrayList<JksInfo>> read1(String path) {
        BufferedReader in = null;
        try {
            in = new BufferedReader(new FileReader(path));
            String str;
            ArrayList<JksInfo> jksInfoArrayList = new ArrayList<>();
            while ((str = in.readLine()) != null) {
                Log.show(str);
                if (str.contains("公司") || str.contains("个人")) {//存公司信息
                    String[] result = str.split(" ");
                    List<String> list = new ArrayList<>();
                    for (String s : result) {
                        if (s != null && !s.isEmpty()) {
                            list.add(s);
                        }
                    }
                    String[] strs = list.toArray(new String[0]);

                    str = strs[0].replace("网络科技有限公司", "")
                            .replace("科技有限公司", "").replace("-个人", "");
                    if (!cpnKey.isEmpty()) {
                        cpnMap.put(cpnKey, jksInfoArrayList);
                        jksInfoArrayList = new ArrayList<>();
                    }

                    cpnKey = str;
                    location = strs[1];//strToPinying(str.substring(0, 2));
                    cpnName = strs[2];//strToPinyingFirst(str.substring(2));
                } else {//写jks
                    jksInfoArrayList.add(getJksInfo(str.replaceAll("\\s+", " ")));
                }
            }
            cpnMap.put(cpnKey, jksInfoArrayList);//加入最后一个
            in.close();
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return cpnMap;
    }

    /**
     * 手动解析公司简称和地域简称
     *
     * @param path
     * @return
     */
    public static HashMap<String, ArrayList<JksInfo>> read(String path) {
        BufferedReader in = null;
        try {
            in = new BufferedReader(new FileReader(path));
            String str;
            ArrayList<JksInfo> jksInfoArrayList = new ArrayList<>();
            while ((str = in.readLine()) != null) {
                Log.show(str);
                if (str.contains("公司")) {//存公司信息
                    String[] strs = str.split(" ");
                    str = strs[0].replace("网络科技有限公司", "")
                            .replace("科技有限公司", "");
                    if (!cpnKey.isEmpty()) {
                        cpnMap.put(cpnKey, jksInfoArrayList);
                        jksInfoArrayList = new ArrayList<>();
                    }
                    cpnKey = str;
                    location = strs[1];
                    cpnName = strs[2];
                } else {//写jks
                    jksInfoArrayList.add(getJksInfo(str.replaceAll("\\s+", " ")));
                }
            }
            cpnMap.put(cpnKey, jksInfoArrayList);//加入最后一个
            in.close();
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return cpnMap;
    }

    private static JksInfo getJksInfo(String str) {
        String[] strings = str.split(" ");
        JavaCodeList.AppInfo appInfo = new JavaCodeList.AppInfo(strings[0], strings[1], strings[2]);
        JksInfo jksInfo = new JksInfo();
        jksInfo.mjb = appInfo.xlName;
        jksInfo.projName = appInfo.projectCode + "-" + appInfo.projectName;
        jksInfo.jksFileName = appInfo.projectAlias + ".jks";
        jksInfo.alias = appInfo.projectAlias;
        jksInfo.company = cpnName;
        jksInfo.location = location;
        return jksInfo;
    }
}
