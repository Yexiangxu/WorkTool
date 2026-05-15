package com.tools.creator.jks.utils;



import java.util.HashMap;
import java.util.Map;

public class LocationUtils {

    // 只加载一次！
    public static final Map<String, String[]> PROVINCE_CITY_MAP = new HashMap<>();

    static {
        PROVINCE_CITY_MAP.put("Beijing", new String[]{"Beijing"});
        PROVINCE_CITY_MAP.put("Tianjin", new String[]{"Tianjin"});
        PROVINCE_CITY_MAP.put("Shanghai", new String[]{"Shanghai"});
        PROVINCE_CITY_MAP.put("Chongqing", new String[]{"Chongqing"});
        PROVINCE_CITY_MAP.put("Hebei", new String[]{"Shijiazhuang","Tangshan","Qinhuangdao","Handan","Xingtai","Baoding","Zhangjiakou","Chengde","Cangzhou","Langfang","Hengshui"});
        PROVINCE_CITY_MAP.put("Shanxi", new String[]{"Taiyuan","Datong","Yangquan","Changzhi","Jincheng","Shuozhou","Jinzhong","Yuncheng","Xinzhou","Linfen","Lvliang"});
        PROVINCE_CITY_MAP.put("InnerMongolia", new String[]{"Hohhot","Baotou","Wuhai","Chifeng","Tongliao","Ordos","Hulunbuir","Bayannur","Ulanqab"});
        PROVINCE_CITY_MAP.put("Liaoning", new String[]{"Shenyang","Dalian","Anshan","Fushun","Benxi","Dandong","Jinzhou","Yingkou","Fuxin","Liaoyang","Panjin","Tieling","Chaoyang","Huludao"});
        PROVINCE_CITY_MAP.put("Jilin", new String[]{"Changchun","Jilin","Siping","Liaoyuan","Tonghua","Baishan","Songyuan","Baicheng"});
        PROVINCE_CITY_MAP.put("Heilongjiang", new String[]{"Harbin","Qiqihaer","Jiamusi","Daqing","Mudanjiang","Heihe","Jixi","Hegang","Shuangyashan","Qitaihe","Daxinganling"});
        PROVINCE_CITY_MAP.put("Jiangsu", new String[]{"Nanjing","Suzhou","Wuxi","Changzhou","Zhenjiang","Nantong","Yancheng","Lianyungang","Huai'an","Yangzhou","Taizhou","Xuzhou","Suqian"});
        PROVINCE_CITY_MAP.put("Zhejiang", new String[]{"Hangzhou","Ningbo","Wenzhou","Jiaxing","Huzhou","Shaoxing","Jinhua","Quzhou","Zhoushan","Taizhou","Lishui"});
        PROVINCE_CITY_MAP.put("Anhui", new String[]{"Hefei","Wuhu","Bengbu","Huainan","Maanshan","Huaibei","Tongling","Anqing","Huangshan","Chuzhou","Fuyang","Suzhou","Lu'an","Bozhou","Chizhou","Xuancheng"});
        PROVINCE_CITY_MAP.put("Fujian", new String[]{"Fuzhou","Xiamen","Putian","Sanming","Quanzhou","Zhangzhou","Nanping","Longyan","Ningde"});
        PROVINCE_CITY_MAP.put("Jiangxi", new String[]{"Nanchang","Jingdezhen","Pingxiang","Jiujiang","Xinyu","Yingtan","Ganzhou","Ji'an","Yichun","Fuzhou","Shangrao"});
        PROVINCE_CITY_MAP.put("Shandong", new String[]{"Jinan","Qingdao","Zibo","Zaozhuang","Dongying","Yantai","Weifang","Jining","Tai'an","Weihai","Rizhao","Linyi","Dezhou","Liaocheng","Binzhou","Heze"});
        PROVINCE_CITY_MAP.put("Henan", new String[]{"Zhengzhou","Kaifeng","Luoyang","Pingdingshan","Anyang","Hebi","Xinxiang","Jiaozuo","Puyang","Xuchang","Luohe","Sanmenxia","Nanyang","Shangqiu","Xinyang","Zhoukou","Zhumadian"});
        PROVINCE_CITY_MAP.put("Hubei", new String[]{"Wuhan","Huangshi","Shiyan","Yichang","Xiangyang","Ezhou","Jingmen","Xiaogan","Jingzhou","Huanggang","Xianning","Suizhou"});
        PROVINCE_CITY_MAP.put("Hunan", new String[]{"Changsha","Zhuzhou","Xiangtan","Hengyang","Shaoyang","Yueyang","Changde","Zhangjiajie","Yiyang","Chenzhou","Yongzhou","Huaihua","Loudi"});
        PROVINCE_CITY_MAP.put("Guangdong", new String[]{"Guangzhou","Shaoguan","Shenzhen","Zhuhai","Shantou","Foshan","Jiangmen","Zhanjiang","Maoming","Zhaoqing","Huizhou","Meizhou","Shanwei","Heyuan","Yangjiang","Dongguan","Zhongshan","Chaozhou","Jieyang","Yunfu"});
        PROVINCE_CITY_MAP.put("Guangxi", new String[]{"Nanning","Liuzhou","Guilin","Wuzhou","Beihai","Fangchenggang","Qinzhou","Guigang","Yulin","Baise","Hezhou","Hechi","Laibin","Chongzuo"});
        PROVINCE_CITY_MAP.put("Hainan", new String[]{"Haikou","Sanya","Sansha","Danzhou"});
        PROVINCE_CITY_MAP.put("Sichuan", new String[]{"Chengdu","Zigong","Panzhihua","Luzhou","Deyang","Mianyang","Guangyuan","Suining","Neijiang","Leshan","Nanchong","Meishan","Yibin","Guang'an","Dazhou","Ya'an","Bazhong","Ziyang"});
        PROVINCE_CITY_MAP.put("Guizhou", new String[]{"Guiyang","Liupanshui","Zunyi","Anshun","Bijie","Qiannan"});
        PROVINCE_CITY_MAP.put("Yunnan", new String[]{"Kunming","Qujing","Yuxi","Baoshan","Zhaotong","Lijiang","Pu'er","Lincang","Chuxiong","Honghe","Wenshan","Xishuangbanna","Dali","Dehong","Nujiang","Diqing"});
        PROVINCE_CITY_MAP.put("Xizang", new String[]{"Lhasa","Xigaze","Qamdo","Nyingchi","Shannan","Naqu","Ali"});
        PROVINCE_CITY_MAP.put("Shaanxi", new String[]{"Xi'an","Baoji","Xianyang","Tongchuan","Weinan","Yan'an","Hanzhong","Yulin","Ankang","Shangluo"});
        PROVINCE_CITY_MAP.put("Gansu", new String[]{"Lanzhou","Jiayuguan","Jinchang","Baiyin","Tianshui","Wuwei","Zhangye","Pingliang","Jiuquan","Qingyang","Dingxi","Longnan"});
        PROVINCE_CITY_MAP.put("Qinghai", new String[]{"Xining","Haidong","Haibei","Huangnan","Hainan","Guoluo","Yushu","Haixi"});
        PROVINCE_CITY_MAP.put("Ningxia", new String[]{"Yinchuan","Shizuishan","Wuzhong","Guyuan","Zhongwei"});
        PROVINCE_CITY_MAP.put("Xinjiang", new String[]{"Urumqi","Karamay","Turpan","Hami","Changji","Bayingolin","Aksu","Kashgar","Hetian","Ili","Altay","Bortala"});
    }
}
