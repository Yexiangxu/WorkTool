package com.lazyxu.renamehelp.brename;

import com.lazyxu.renamehelp.DirectoryUtil;
import com.lazyxu.renamehelp.FileUtils;
import com.lazyxu.renamehelp.qrenameback.Log;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * User:Lazy_xu
 * Date:2024/05/21
 * Description:
 * FIXME
 */
public class ZxRenameUtils {
    private static String folderPath = "D:\\work\\unified-walk";

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
//        executorService.execute(new Runnable() {
//            @Override
//            public void run() {
//                HashMap<String, String> mapContent = new HashMap<String, String>();
//                mapContent.put("main_b_tab1.xml", "main_zx_tab1.xml");
//                mapContent.put("main_b_tab2.xml", "main_zx_tab2.xml");
//                mapContent.put("main_b_tab3.xml", "main_zx_tab3.xml");
//                mapContent.put("main_b_tab4.xml", "main_zx_tab4.xml");
//                mapContent.put("svg_b_tab1_checked.xml", "svg_tab1_zx_checked.xml");
//                mapContent.put("svg_b_tab1_unchecked.xml", "svg_tab1_zx_unchecked.xml");
//                mapContent.put("svg_b_tab2_checked.xml", "svg_tab2_zx_checked.xml");
//                mapContent.put("svg_b_tab2_unchecked.xml", "svg_tab2_zx_unchecked.xml");
//                mapContent.put("svg_b_tab3_checked.xml", "svg_tab3_zx_checked.xml");
//                mapContent.put("svg_b_tab3_unchecked.xml", "svg_tab3_zx_unchecked.xml");
//                mapContent.put("svg_b_tab4_checked.xml", "svg_tab4_zx_checked.xml");
//                mapContent.put("svg_b_tab4_unchecked.xml", "svg_tab4_zx_unchecked.xml");
//                mapContent.put("b_head_man.webp", "head_zx_man.webp");
//                mapContent.put("b_head_woman.webp", "head_zx_woman.webp");
//                mapContent.put("b_item_arrow.webp", "item_zx_arrow.webp");
//
//                mapContent.put("color_home_b_nav.xml", "color_home_zx_nav.xml");
//                mapContent.put("menu_b_navigation.xml", "menu_zx_nav.xml");
//                mapContent.put("fragment_b_mine.xml", "fragment_zx_mine.xml");
//
//
//                for (Map.Entry<String, String> entry : mapContent.entrySet()) {
//                    String key = entry.getKey();
//                    String value = entry.getValue();
//                    boolean hasTargetFile = FileUtils.renameFileTxt(folderPath, key, value);
//                    int keyIndex = key.lastIndexOf(".");
//                    int valueIndex = value.lastIndexOf(".");
//                    if (keyIndex == -1 || valueIndex == -1) {
//                        Log.show("格式有问题，key=" + key + ",value=" + value);
//                        return; // 文件没有扩展名
//                    }
//                    //遍历查找有没有相同的key或value
//                    String keyname = key.substring(0, keyIndex);
//                    String valuename = value.substring(0, valueIndex);
//                    FileUtils.replaceTextInFile(folderPath, keyname, valuename);
//                }
//            }
//        });
//        executorService.execute(new Runnable() {
//            @Override
//            public void run() {
//                HashMap<String, String> mapTxt = new HashMap<String, String>();
//                mapTxt.put("shcl_tab_wt_title", "shcl_tab_title");
//                mapTxt.put("shcl_tab_wt_icon", "shcl_tab_icon");
//                mapTxt.put("shcl_fragment_wt_name", "shcl_fragment_name");
//                mapTxt.put("default_wt_cl_pic_bg", "default_cl_pic_bg");
//                mapTxt.put("color_cl_wt_completed", "color_cl_completed");
//                mapTxt.put("color_green_cl_light", "color_green_cl_light");
//                mapTxt.put("title_cl_wt_tab2", "title_cl_tab2");
//                mapTxt.put("click_cl_wt_reload", "click_cl_reload");
//                mapTxt.put("net_cl_wt_cut", "net_cl_cut");
//                mapTxt.put("neterror_cl_wt_tryagain", "neterror_cl_tryagain");
//                mapTxt.put("title_cl_wt_tab1", "title_cl_tab1");
//                mapTxt.put("title_tab_wt_cl_mine", "title_tab_cl_mine");
//                mapTxt.put("protect_cl_wt_content", "protect_cl_content");
//                mapTxt.put("install_cl_wt_descrip", "install_cl_descrip");
//                mapTxt.put("pls_input_wt_cl_numb", "pls_input_cl_numb");
//                mapTxt.put("pls_input_wt_cl_code", "pls_input_cl_code");
////        这些通用的可以不改，改了还容易出错
//
//                mapTxt.put("phone_style_wt_cl_error", "phone_style_cl_error");
//                mapTxt.put("code_style_wt_cl_error", "code_style_cl_error");
//                mapTxt.put("color_main_wt_unselect", "color_main_unselect");
//                mapTxt.put("color_cl_wt_main", "color_cl_main");
//
//                mapTxt.put("AroundWtMoveLayout", "AroundClMoveLayout");
//                mapTxt.put("TvWtDiscoloration", "TvClDiscoloration");
//                mapTxt.put("TbNavClWtBtnTheme", "TbNavClBtnTheme");
//                mapTxt.put("AppClWtHomeTheme", "AppClHomeTheme");
//                mapTxt.put("DialogWtNoBackground", "DialogClNoBackground");
//                mapTxt.put("DialogClWtCommonStyle", "DialogClCommonStyle");
//                mapTxt.put("DialogWtBottomClEnterStyle", "DialogBottomClEnterStyle");
//                mapTxt.put("DialogBottomClWtEnterAnim", "DialogBottomClEnterAnim");
//                mapTxt.put("AppbarWtClMain", "AppbarClMain");
//                mapTxt.put("OutsideWtClOneStyle", "OutsideClOneStyle");
//                mapTxt.put("CleanClWtBatteryStyle", "CleanClBatteryStyle");
//                mapTxt.put("CbWtClPasswordStyle", "CbClPasswordStyle");
//                for (Map.Entry<String, String> entry : mapTxt.entrySet()) {
//                    String key = entry.getValue();
//                    String value = entry.getKey();
//                    Log.show("查找需要替换的txt内容，替换前: " + key + ", 替换后: " + value);
//                    FileUtils.replaceTextInFile(folderPath, key, value);
//                }
//            }
//        });

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                HashMap<String, String> fileMap = new HashMap<String, String>();
                fileMap.put("com.gl.lib_ad", "com.sonmc.libprof");
                fileMap.put("com.zm.module_common", "com.sonmc.libcom");
                fileMap.put("com.zm.reproduce_res", "com.sonmc.mxredres");
                fileMap.put("com.zm.lib_res", "com.hengcl.mxres");
                fileMap.put("com.zm.libSettings", "com.sonmc.libset");
                fileMap.put("com.fen.module.mine", "com.sonmc.mod.mine");
                fileMap.put("com.zm.sport_zy", "com.sonmc.mking");

                for (Map.Entry<String, String> fileEntry : fileMap.entrySet()) {
                    String key = fileEntry.getKey();
                    String value = fileEntry.getValue();
                    Log.show("查找需要替换的txt内容，替换前: " + key + ", 替换后: " + value);
                    FileUtils.replaceTextInFile(folderPath, key, value);
                    DirectoryUtil.renameAndDeletePackageDirectory(folderPath, key, value);
                }
            }
        });
        Log.show("关闭线程池，不再接受新任务，但会执行完所有已提交的任务");
        executorService.shutdown();
    }
}
