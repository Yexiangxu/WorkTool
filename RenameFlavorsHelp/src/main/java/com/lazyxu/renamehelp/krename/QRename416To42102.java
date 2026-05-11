package com.lazyxu.renamehelp.krename;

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
public class QRename416To42102 {
    private static String folderPath = "D:\\work\\unified_clean";

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                HashMap<String, String> mapTxt = new HashMap<String, String>();
                mapTxt.put("shcl_tab_wt_title", "shcl_tab_yws_title");
                mapTxt.put("shcl_tab_wt_icon", "shcl_tab_yws_icon");
                mapTxt.put("shcl_fragment_wt_name", "shcl_fragment_yws_name");
                mapTxt.put("default_wt_cl_pic_bg", "default_yws_cl_pic_bg");
                mapTxt.put("color_cl_wt_completed", "color_cl_yws_completed");
                mapTxt.put("color_green_cl_light", "color_green_yws_light");
                mapTxt.put("title_cl_wt_tab2", "title_yws_wt_tab2");
                mapTxt.put("click_cl_wt_reload", "click_yws_wt_reload");
                mapTxt.put("net_cl_wt_cut", "net_cl_yws_cut");
                mapTxt.put("neterror_cl_wt_tryagain", "neterror_cl_yws_tryagain");
                mapTxt.put("title_cl_wt_tab1", "title_cl_yws_tab1");
                mapTxt.put("title_tab_wt_cl_mine", "title_tab_yws_cl_mine");
                mapTxt.put("protect_cl_wt_content", "protect_cl_yws_content");
                mapTxt.put("install_cl_wt_descrip", "install_cl_yws_descrip");
                mapTxt.put("pls_input_wt_cl_numb", "pls_input_wt_yws_numb");
                mapTxt.put("pls_input_wt_cl_code", "pls_input_wt_yws_code");
//        这些通用的可以不改，改了还容易出错

                mapTxt.put("phone_style_wt_cl_error", "phone_style_yws_cl_error");
                mapTxt.put("code_style_wt_cl_error", "code_style_yws_cl_error");
                mapTxt.put("color_main_wt_unselect", "color_main_yws_unselect");
                mapTxt.put("color_cl_wt_main", "color_cl_yws_main");

                mapTxt.put("AroundWtMoveLayout", "AroundywsMoveLayout");
                mapTxt.put("TvWtDiscoloration", "TvywsDiscoloration");
                mapTxt.put("TbNavClWtBtnTheme", "TbNavClywsBtnTheme");
                mapTxt.put("AppClWtHomeTheme", "AppClywsHomeTheme");
                mapTxt.put("DialogWtNoBackground", "DialogywsNoBackground");
                mapTxt.put("DialogClWtCommonStyle", "DialogClywsCommonStyle");
                mapTxt.put("DialogWtBottomClEnterStyle", "DialogywsBottomClEnterStyle");
                mapTxt.put("DialogBottomClWtEnterAnim", "DialogBottomClywsEnterAnim");
                mapTxt.put("AppbarWtClMain", "AppbarWtywsMain");
                mapTxt.put("OutsideWtClOneStyle", "OutsideWtywsOneStyle");
                mapTxt.put("CleanClWtBatteryStyle", "CleanywsWtBatteryStyle");
                mapTxt.put("CbWtClPasswordStyle", "CbWtywsPasswordStyle");
                for (Map.Entry<String, String> entry : mapTxt.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    Log.show("查找需要替换的txt内容，替换前: " + key + ", 替换后: " + value);
                    FileUtils.replaceTextInFile(folderPath, key, value);
                }
            }
        });

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                HashMap<String, String> fileMap = new HashMap<String, String>();
                fileMap.put("com.eastf.money", "com.eywsta.sprofit");
                fileMap.put("com.eastf.rensh", "com.eywsta.ywssh");
                fileMap.put("com.eastf.share", "com.eywsta.share");
                fileMap.put("com.eastf.mod.renmine", "com.eywsta.mody.mine");
                fileMap.put("com.eastf.mod.renclean", "com.eywsta.mody.cleaq");
                fileMap.put("com.eastf.renset", "com.eywsta.ywssset");
                fileMap.put("com.eastf.rencommon", "com.eywsta.xcommonz");
                fileMap.put("com.eastf.renbaseres", "com.eywsta.ywsres");
                fileMap.put("com.eastf.renchares", "com.eywsta.renchanywres");
                fileMap.put("com.eastf.cleaneast", "com.eywsta.ywssapp");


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
