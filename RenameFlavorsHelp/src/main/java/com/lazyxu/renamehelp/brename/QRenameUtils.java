package com.lazyxu.renamehelp.brename;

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
public class QRenameUtils {
    private static String folderPath = "D:\\work\\unified-walk";

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                HashMap<String, String> mapContent = new HashMap<String, String>();
//                mapContent.put("rt_menu0.xml", "main_b_tab1.xml");
//                mapContent.put("rt_menu1.xml", "main_b_tab2.xml");
//                mapContent.put("rt_menu2.xml", "main_b_tab3.xml");
//                mapContent.put("rt_menu3.xml", "main_b_tab4.xml");
//                mapContent.put("rt_navigation.xml", "menu_b_navigation.xml");
//                mapContent.put("hw_ic_tab0_p.xml", "svg_b_tab1_checked.xml");
//                mapContent.put("rt_ic_tab1_p.xml", "svg_b_tab2_checked.xml");
//                mapContent.put("rt_ic_tab2_p.xml", "svg_b_tab3_checked.xml");
//                mapContent.put("hw_ic_tab3_p.xml", "svg_b_tab4_checked.xml");
//                mapContent.put("hw_ic_tab0.xml", "svg_b_tab1_unchecked.xml");
//                mapContent.put("rt_ic_tab1.xml", "svg_b_tab2_unchecked.xml");
//                mapContent.put("rt_ic_tab2.xml", "svg_b_tab3_unchecked.xml");
//                mapContent.put("hw_ic_tab3.xml", "svg_b_tab4_unchecked.xml");
//                mapContent.put("color_main_tab.xml", "color_home_b_nav.xml");
//                mapContent.put("rt_review_user_center_fragment.xml", "fragment_b_mine.xml");
                mapContent.put("rt_mine_shape_violet.xml", "shape_mine_head.xml");
                mapContent.put("set_mine_menu_arrow.webp", "b_item_arrow.webp");
                mapContent.put("rt_svg_back_white.xml", "svg_back_white.xml");

                for (Map.Entry<String, String> entry : mapContent.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    boolean hasTargetFile = FileUtils.renameFileTxt(folderPath, key, value);
                    int keyIndex = key.lastIndexOf(".");
                    int valueIndex = value.lastIndexOf(".");
                    if (keyIndex == -1 || valueIndex == -1) {
                        Log.show("格式有问题，key=" + key + ",value=" + value);
                        return; // 文件没有扩展名
                    }
                    //遍历查找有没有相同的key或value
                    String keyname = key.substring(0, keyIndex);
                    String valuename = value.substring(0, valueIndex);
                    FileUtils.replaceTextInFile(folderPath, keyname, valuename);
                }
            }
        });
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

//        executorService.execute(new Runnable() {
//            @Override
//            public void run() {
//                HashMap<String, String> fileMap = new HashMap<String, String>();
//                fileMap.put("com.eastf.money", "com.hengcl.lib_profit");
//                fileMap.put("com.eastf.rensh", "com.hengcl.shcl");
//                fileMap.put("com.eastf.share", "com.hengcl.sharecl");
//                fileMap.put("com.eastf.mod.renmine", "com.hengcl.module.minecl");
//                fileMap.put("com.eastf.mod.renclean", "com.hengcl.module.cleancl");
//                fileMap.put("com.eastf.renset", "com.heng.setcl");
//                fileMap.put("com.eastf.rencommon", "com.heng.commoncl");
//                fileMap.put("com.eastf.renbaseres", "com.hengcl.baseclres");
//                fileMap.put("com.eastf.renchares", "com.hengcl.repres");
//                fileMap.put("com.eastf.cleaneast", "com.hengcl.cleanc");
//
//
//                for (Map.Entry<String, String> fileEntry : fileMap.entrySet()) {
//                    String key = fileEntry.getValue();
//                    String value = fileEntry.getKey();
//                    Log.show("查找需要替换的txt内容，替换前: " + key + ", 替换后: " + value);
//                    FileUtils.replaceTextInFile(folderPath, key, value);
//                    DirectoryUtil.renameAndDeletePackageDirectory(folderPath, key, value);
//                }
//            }
//        });
        Log.show("关闭线程池，不再接受新任务，但会执行完所有已提交的任务");
        executorService.shutdown();
    }
}
