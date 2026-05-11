package com.lazyxu.renamehelp.krename;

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
public class QRename203To416One {
        private static String folderPath = "D:\\work\\unified_clean\\ylzs";
//    private static String folderPath = "D:\\work\\unified_clean\\lib_flavors\\src\\ylzs";

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                HashMap<String, String> mapContent = new HashMap<String, String>();
                mapContent.put("dialog_backtop_bg.png", "dialog_backtop_cl_bg.png");
                mapContent.put("mine_usercenter_bg.webp", "mine_usercenter_cl_bg.webp");




                mapContent.put("nav_tab.xml", "nav_tencent_tab.xml");
                mapContent.put("sel_tab1.xml", "sel_tencent_tab1.xml");
                mapContent.put("sel_tab2.xml", "sel_tencent_tab2.xml");
                mapContent.put("sel_tab3.xml", "sel_tencent_tab3.xml");
                mapContent.put("svg_tab1_n.xml", "svg_tencent_tab1_n.xml");
                mapContent.put("svg_tab1_p.xml", "svg_tencent_tab1_p.xml");
                mapContent.put("svg_tab2_n.xml", "svg_tencent_tab2_n.xml");
                mapContent.put("svg_tab2_p.xml", "svg_tencent_tab2_p.xml");
                mapContent.put("svg_tab3_n.xml", "svg_tencent_tab3_n.xml");
                mapContent.put("svg_tab3_p.xml", "svg_tencent_tab3_p.xml");
                mapContent.put("dialog_launch_agreement.xml", "dialog_splash_agreement.xml");
                mapContent.put("xxxxxxxx.xml", "fragment_splash_first.xml");
                mapContent.put("fragment_launch_two.xml", "fragment_splash_second.xml");
                mapContent.put("fragment_zhu.xml", "fragment_tencent_zhu.xml");
                mapContent.put("xxxxxxxx.xml", "menu_nav.xml");
                mapContent.put("animator_end_enter.xml", "anim_end_enter.xml");
                mapContent.put("animator_end_exit.xml", "anim_end_exit.xml");
                mapContent.put("animator_start_enter.xml", "anim_start_enter.xml");
                mapContent.put("animator_start_exit.xml", "anim_start_exit.xml");
                mapContent.put("xxxxxxxx.xml", "pb_launch_main.xml");
                mapContent.put("pb_launch_bg.xml", "pb_tencent_launch_bg.xml");
                mapContent.put("pb_launch_front.xml", "pb_splash_front.xml");
                mapContent.put("shape_black_6dp.xml", "shape_black_dp6.xml");
                mapContent.put("shape_btn_gray.xml", "shape_cl_btn_gray.xml");
                mapContent.put("shape_btn_main.xml", "shape_cl_btn_main.xml");
                mapContent.put("shape_btn_mine_border.xml", "shape_cl_btn_mine_border.xml");
                mapContent.put("shape_btn_sendcode.xml", "shape_cl_btn_sdcode.xml");
                mapContent.put("shape_dark_corner5dp.xml", "shape_dark_5dp.xml");
                mapContent.put("shape_dialog_btn_exit_bg.xml", "shape_dialog_btn_out_bg.xml");
                mapContent.put("shape_dialog_btn_unexit_bg.xml", "shape_dialog_btn_unout_bg.xml");
                mapContent.put("shape_main_top1.xml", "shape_main_1top.xml");
                mapContent.put("shape_main_top2.xml", "shape_main_2top.xml");
                mapContent.put("shape_white_corner8dp.xml", "shape_white_dp8.xml");
                mapContent.put("svg_back_white.xml", "svg_backout_white.xml");
                mapContent.put("svg_close_black.xml", "svg_closeout_black.xml");
                mapContent.put("svg_close_white.xml", "svg_closeout_white.xml");
                mapContent.put("svg_delete.xml", "svg_cl_delete.xml");
                mapContent.put("svg_network_error.xml", "svg_net_error.xml");
                mapContent.put("svg_setting.xml", "svg_mine_setting.xml");
                mapContent.put("svg_tb_back_black.xml", "svg_backout_black.xml");
                mapContent.put("svg_tb_back_gray.xml", "svg_backout_gray.xml");
                mapContent.put("slide_bottom_in.xml", "slide_anim_bottom_in.xml");
                mapContent.put("slide_bottom_out.xml", "slide_anim_bottom_out.xml");
                mapContent.put("slide_top_in.xml", "slide_anim_top_in.xml");
                mapContent.put("slide_top_out.xml", "slide_anim_top_out.xml");
                mapContent.put("launch_bg.xml", "launch_cl_bg.xml");
                mapContent.put("selector_backdialog_close1.xml", "selector_dialogback_close1.xml");
                mapContent.put("selector_backdialog_close2.xml", "selector_dialogback_close2.xml");
                mapContent.put("shape_backdialog_bg.xml", "shape_dialogback_bg.xml");
                mapContent.put("shape_backdialog_close1.xml", "shape_dialogback_closeone.xml");
                mapContent.put("shape_backdialog_close2.xml", "shape_dialogback_closetwo.xml");
                mapContent.put("shape_backdialog_countdown.xml", "shape_dialogback_downcount.xml");
                mapContent.put("shape_cursor.xml", "shape_cl_cursor.xml");
                mapContent.put("shape_btn_permission.xml", "shape_btn_cl_permis.xml");
                mapContent.put("svg_file_unknown.xml", "svg_cl_file_unknown.xml");
                mapContent.put("svg_permission_device.xml", "svg_permis_device.xml");
                mapContent.put("svg_permission_location.xml", "svg_permis_location.xml");
                mapContent.put("svg_permission_storage.xml", "svg_permis_storage.xml");
                mapContent.put("dialog_home_back.xml", "dialog_cl_home_back.xml");
                mapContent.put("dialog_main_permission.xml", "dialog_cl_main_permis.xml");
                mapContent.put("dialog_suspend.xml", "dialog_cl_suspend.xml");
                mapContent.put("notification_main.xml", "notificate_cl_main.xml");
                mapContent.put("file_g_path.xml", "file_gt_path.xml");
                mapContent.put("accessibe_resource.xml", "access_service_resource.xml");
                mapContent.put("anim_clean_main.zip", "anim_cleaned_main.zip");
                mapContent.put("anim_main_cleaning.zip", "anim_main_detail_cleaning.zip");
                mapContent.put("anim_main_uncheck.json", "anim_cl_main_uncheck.json");
                mapContent.put("anim_main_uninstall_remain.zip", "anim_cl_main_uninstall.zip");
                mapContent.put("anim_netspeed_succ.zip", "anim_cl_netspeed_suc.zip");
                mapContent.put("anim_phoneadd.zip", "anim_cl_phoneadd.zip");
                mapContent.put("xxxxxxxx.zip", "anim_qq_wechat_main.zip");
                mapContent.put("anim_qq_wechat_bg.json", "anim_cl_qq_wechat_bg.json");
                mapContent.put("anim_scan_virus.zip", "anim_cl_scanvirus.zip");
                mapContent.put("anim_securitycenter_account.zip", "anim_cl_securitycenter_account.zip");
                mapContent.put("xxxxxxxx.zip", "anim_cl_securitycenter_battery_main.zip");
                mapContent.put("anim_securitycenter_battery_opt.zip", "anim_cl_securitycenter_battery_opt.zip");
                mapContent.put("anim_securitycenter_pay.zip", "anim_cl_securitycenter_pay.zip");
                mapContent.put("anim_securitycenter_soft.zip", "anim_cl_securitycenter_soft.zip");
                mapContent.put("xxxxxxxx.zip", "anim_cl_securitycenter_wifi_main.zip");
                mapContent.put("anim_securitycenter_wifi_speed.zip", "anim_cl_securitycenter_wifi_speed.zip");
                mapContent.put("anim_securitycenter_wififinished.json", "anim_cl_securitycenter_wifi_finished.json");
                mapContent.put("xxxxxxxx.txt", "remote_compose.txt");
                mapContent.put("anim_loading.xml", "anim_cl_loading.xml");
                mapContent.put("anim_wifi_loading.xml", "anim_cl_wifi_loading.xml");
                mapContent.put("selector_bg_garbage_btn_doclean.xml", "selector_btn_docleangarbage_bg.xml");
                mapContent.put("selector_file_select.xml", "selector_cl_file_select.xml");
                mapContent.put("selector_password.xml", "selector_cl_password.xml");
                mapContent.put("shape_bg_blue_20.xml", "shape_cl_blue_bg_20.xml");
                mapContent.put("shape_bg_btn_green_5.xml", "shape_cl_btn_bg_green5.xml");
                mapContent.put("shape_bg_garbage_btn_doclean_normal.xml", "shape_btn_docleangarbage_bg_normal.xml");
                mapContent.put("shape_bg_garbage_btn_doclean_selected.xml", "shape_btn_docleangarbage_bg_selected.xml");
                mapContent.put("shape_bg_item_garbage_detail.xml", "shape_item_garbage_detail_bg.xml");
                mapContent.put("xxxxxxxx.xml", "shape_btn_maintop_clean_bg.xml");
                mapContent.put("shape_bg_maintop_btn_cleaned.xml", "shape_btn_maintop_cleaned_bg.xml");
                mapContent.put("shape_bg_netspeed.xml", "shape_cl_netspeed_bg.xml");
                mapContent.put("shape_black_oval_8dp.xml", "shape_black_circle_8dp.xml");
                mapContent.put("shape_blue_border_18dp.xml", "shape_blue_border_dp18.xml");
                mapContent.put("shape_btn_search.xml", "shape_cl_btn_search.xml");
                mapContent.put("shape_green_5dp.xml", "shape_cl_green_5dp.xml");
                mapContent.put("shape_green_15dp.xml", "shape_cl_green_15dp.xml");
                mapContent.put("shape_green_border_5dp.xml", "shape_cl_green_border_5dp.xml");
                mapContent.put("shape_green_oval_8dp.xml", "shape_green_circle_8dp.xml");
                mapContent.put("shape_halfwhite_5dp.xml", "shape_cl_halfwhite_5dp.xml");
                mapContent.put("shape_progressbar.xml", "shape_cl_pb.xml");
                mapContent.put("shape_white_5dp.xml", "shape_white_dp5.xml");
                mapContent.put("shape_white_border_5dp.xml", "shape_white_border_dp5.xml");
                mapContent.put("svg_android_logo.xml", "svg_cl_android_logo.xml");
                mapContent.put("svg_arrow_down.xml", "svg_jian_down.xml");
                mapContent.put("svg_arrow_up.xml", "svg_jian_up.xml");
                mapContent.put("svg_battery_capacity.xml", "svg_battery_cl_capacity.xml");
                mapContent.put("svg_battery_craft.xml", "svg_battery_cl_craft.xml");
                mapContent.put("svg_battery_current_capacity.xml", "svg_battery_current_cl_capacity.xml");
                mapContent.put("svg_battery_state.xml", "svg_battery_cl_state.xml");
                mapContent.put("svg_battery_temperature.xml", "svg_battery_cl_temperature.xml");
                mapContent.put("svg_battery_voltage.xml", "svg_battery_cl_voltage.xml");
                mapContent.put("svg_check_account.xml", "svg_check_cl_account.xml");
                mapContent.put("svg_check_camera.xml", "svg_check_cl_camera.xml");
                mapContent.put("svg_clean_assistant.xml", "svg_clean_cl_assistant.xml");
                mapContent.put("svg_clean_complete.xml", "svg_clean_cl_complete.xml");
                mapContent.put("svg_dustbin.xml", "svg_cl_dustbin.xml");
                mapContent.put("svg_fast_clean.xml", "svg_clean_cl_fast.xml");
                mapContent.put("svg_garbage_clean__checked.xml", "svg_garbclean_cl_checked.xml");
                mapContent.put("svg_garbage_clean_uncheck.xml", "svg_garbclean_cl_uncheck.xml");
                mapContent.put("svg_gold_bg.xml", "svg_gold_cl_bg.xml");
                mapContent.put("svg_green_main_bg.xml", "svg_greenmain_cl_bg.xml");
                mapContent.put("svg_net_safe.xml", "svg_network_cl_safe.xml");
                mapContent.put("svg_online_phone.xml", "svg_online_cl_phone.xml");
                mapContent.put("svg_opt_battery.xml", "svg_battery_cl_opt.xml");
                mapContent.put("svg_phone_antivirus.xml", "svg_phone_cl_antivirus.xml");
                mapContent.put("svg_private_warn.xml", "svg_private_cl_warn.xml");
                mapContent.put("svg_security.xml", "svg_cl_security.xml");
                mapContent.put("svg_selected.xml", "svg_cl_selected.xml");
                mapContent.put("svg_sw_check.xml", "svg_softw_check.xml");
                mapContent.put("svg_sw_manager.xml", "svg_softw_manager.xml");
                mapContent.put("svg_tabcenter_bg.xml", "svg_centertab_bg.xml");
                mapContent.put("svg_unselect.xml", "svg_cl_unselect.xml");
                mapContent.put("xxxxxxxx.xml", "svg_virus_main.xml");
                mapContent.put("svg_virus_close.xml", "svg_virus_cl_close.xml");
                mapContent.put("svg_virused.xml", "svg_cl_virused.xml");
                mapContent.put("shape_virusitem_default.xml", "shape_virus_cl_default.xml");
                mapContent.put("dialog_connect_confirm.xml", "dialog_connected_cl_confirm.xml");
                mapContent.put("dialog_wifi_connected.xml", "dialog_wifi_cl_connected.xml");
                mapContent.put("fragment_account_check.xml", "fragment_check_cl_account.xml");
                mapContent.put("xxxxxxxx.xml", "fragment_battery_opting.xml");
                mapContent.put("fragment_battery_opted.xml", "fragment_battery_cl_opted.xml");
                mapContent.put("fragment_clean_nettest.xml", "fragment_cl_nettest.xml");
                mapContent.put("fragment_clean_scan.xml", "fragment_cl_scan.xml");
                mapContent.put("fragment_clean_suc.xml", "fragment_cl_suc.xml");
                mapContent.put("fragment_garbage_chose.xml", "fragment_garb_cl_chose.xml");
                mapContent.put("xxxxxxxx.xml", "fragment_cl_home.xml");
                mapContent.put("fragment_home_completed.xml", "fragment_home_cl_completed.xml");
                mapContent.put("fragment_net_express.xml", "fragment_network_cl_express.xml");
                mapContent.put("fragment_net_speedup.xml", "fragment_network_cl_speedup.xml");
                mapContent.put("fragment_phone_killvirus.xml", "fragment_phone_cl_kill_virus.xml");
                mapContent.put("fragment_phone_speedup.xml", "fragment_phone_cl_speedup.xml");
                mapContent.put("fragment_sw_detection.xml", "fragment_softw_cl_detection.xml");
                mapContent.put("fragment_sw_manager.xml", "fragment_softw_cl_manager.xml");
                mapContent.put("fragment_tab_clean.xml", "fragment_tab_cl_clean.xml");
                mapContent.put("xxxxxxxx.xml", "item_account_main.xml");
                mapContent.put("item_child_garbage.xml", "item_child_cl_garb.xml");
                mapContent.put("item_clean.xml", "item_cl_clean.xml");
                mapContent.put("xxxxxxxx.xml", "item_garb_main.xml");
                mapContent.put("item_sw_manager.xml", "item_softw_manager.xml");
                mapContent.put("item_wifi.xml", "item_cl_wifi.xml");
                mapContent.put("layout_bottom_virus.xml", "layout_bottom_cl_virus.xml");
                mapContent.put("view_kill_virus.xml", "view_cl_killvirus.xml");
                mapContent.put("view_net_speed.xml", "view_network_cl_speed.xml");
                mapContent.put("shape_mine_feedback.xml", "shape_mine_cl_feedback.xml");
                mapContent.put("shape_mine_login_btn.xml", "shape_btn_mine_login.xml");
                mapContent.put("shape_mine_sendcode.xml", "shape_mine_cl_sendcode.xml");
                mapContent.put("shape_mine_user_bg.xml", "shape_mine_userbg.xml");
                mapContent.put("shape_sendcode.xml", "shape_sendcode_main.xml");
                mapContent.put("svg_login_weixin.xml", "svg_login_cl_weixin.xml");
                mapContent.put("svg_mine_cellphone.xml", "svg_mine_cl_cellphone.xml");
                mapContent.put("svg_mine_feedback.xml", "svg_mine_cl_feedback.xml");
                mapContent.put("svg_mine_message.xml", "svg_mine_cl_message.xml");
                mapContent.put("svg_tab_mine_bg.xml", "svg_tab_cl_minebg.xml");
                mapContent.put("dialog_login_out.xml", "dialog_cl_loginout.xml");
                mapContent.put("fragment_mine_aboutus.xml", "fragment_mine_cl_aboutus.xml");
                mapContent.put("fragment_mine_login.xml", "fragment_mine_cl_login.xml");
                mapContent.put("fragment_mine_main.xml", "fragment_mine_cl_main.xml");
                mapContent.put("fragment_mine_mycenter.xml", "fragment_mine_cl_mycenter.xml");
                mapContent.put("fragment_mine_phone_login.xml", "fragment_mine_cl_phonelogin.xml");
                mapContent.put("fragment_mine_secrets.xml", "fragment_mine_cl_secrets.xml");
                mapContent.put("fragment_mine_setting.xml", "fragment_mine_cl_setting.xml");
                mapContent.put("item_mine.xml", "item_cl_mine.xml");
                mapContent.put("sh_selector_tab_color.xml", "shcl_selector_tab_color.xml");
                mapContent.put("sh_selector_menu1.xml", "shcl_selec_menu1.xml");
                mapContent.put("sh_selector_menu2.xml", "shcl_selec_menu2.xml");
                mapContent.put("sh_selector_menu3.xml", "shcl_selec_menu3.xml");
                mapContent.put("sh_selector_menu4.xml", "shcl_selec_menu4.xml");
                mapContent.put("sh_shape_nav_bg.xml", "shcl_shape_navbg.xml");
                mapContent.put("sh_shape_white_7dp.xml", "shcl_shape_white_7dp.xml");
                mapContent.put("sh_svg_about_us.xml", "shcl_svg_about_us.xml");
                mapContent.put("sh_svg_clear_cache.xml", "shcl_svg_clear_cache.xml");
                mapContent.put("sh_svg_contact_us.xml", "shcl_svg_contact_us.xml");
                mapContent.put("sh_svg_tab1.xml", "shcl_svg_tab1_n.xml");
//                mapContent.put("sh_svg_tab1_p.xml", "shcl_svg_tab1_p.xml");
                mapContent.put("sh_svg_tab2.xml", "shcl_svg_tab2_n.xml");
//                mapContent.put("sh_svg_tab2_p.xml", "shcl_svg_tab2_p.xml");
                mapContent.put("sh_svg_tab3.xml", "shcl_svg_tab3_n.xml");
//                mapContent.put("sh_svg_tab3_p.xml", "shcl_svg_tab3_p.xml");
                mapContent.put("sh_svg_tab4.xml", "shcl_svg_tab4_n.xml");
//                mapContent.put("sh_svg_tab4_p.xml", "shcl_svg_tab4_p.xml");
                mapContent.put("sh_fragment_main.xml", "shcl_fragment_main.xml");
                mapContent.put("sh_fragment_user_mine.xml", "shcl_fragment_usermine.xml");
                mapContent.put("sh_fragment_webview.xml", "shcl_fragment_webview.xml");
                mapContent.put("sh_layout_neterror.xml", "shcl_layout_net_error.xml");
                mapContent.put("dialog_back_top.webp", "back_top_dialog.webp");
                mapContent.put("dialog_light_bg.png", "light_bg_dialog.png");
                mapContent.put("bg_security_center_soft_one.webp", "security_centersoft_one_bg.webp");
                mapContent.put("home_circle.png", "home_cl_circle.png");
                mapContent.put("icon_wifi.webp", "icon_cl_wifi.webp");
                mapContent.put("line_netspeed.webp", "line_cl_netspeed.webp");
                mapContent.put("network_safe.webp", "network_cl_safe.webp");
                mapContent.put("network_test.webp", "network_cl_test.webp");
                mapContent.put("notify_head_suc.webp", "notify_cl_headsuc.webp");
                mapContent.put("sw_check_bg.webp", "sw_check_cl_bg.webp");
                mapContent.put("wifi_connected_bg.png", "wifi_connected_cl_bg.png");
                mapContent.put("wifi_connected_error.png", "wifi_connected_cl_error.png");
                mapContent.put("wifi_connected_suc.png", "wifi_connected_cl_suc.png");
                mapContent.put("wifi_connecting.png", "wifi_cl_connecting.png");
                mapContent.put("wifi_finding.png", "wifi_cl_finding.png");
                mapContent.put("wifi_lev1.png", "wifi_cl_lev1_main.png");
//                mapContent.put("wifi_lev1_lock.png", "wifi_cl_lev1_lock.png");
                mapContent.put("wifi_lev2.png", "wifi_cl_lev2_main.png");
//                mapContent.put("wifi_lev2_lock.png", "wifi_cl_lev2_lock.png");
                mapContent.put("wifi_lev3.png", "wifi_cl_lev3_main.png");
//                mapContent.put("wifi_lev3_key.png", "wifi_cl_lev3_key.png");
                mapContent.put("wifi_lev3_lock.png", "wifi_cl_lev3_lock.png");
                mapContent.put("wifi_main_refresh.webp", "wifi_main_cl_refresh.webp");
                mapContent.put("wifi_nopermission.webp", "wifi_cl_nopermission.webp");
                mapContent.put("wifi_pointer_netspeed.webp", "wifi_pointer_cl_netspeed.webp");
                mapContent.put("wifi_rotating.png", "wifi_cl_rotating.png");
                mapContent.put("wifi_uncon_key.png", "wifi_uncon_cl_key.png");
                mapContent.put("wifi_uncon_search.png", "wifi_uncon_cl_search.png");
                mapContent.put("dialog_connect_close.webp", "dialog_connection_cl_close.webp");
                mapContent.put("menu_next.webp", "menu_cl_next.webp");
                mapContent.put("net_pointer.png", "net_cl_pointer.png");
//                mapContent.put("xxxxxxxx.png", "net_cl_speed_main.png");
                mapContent.put("password_close.png", "password_cl_close.png");
                mapContent.put("password_open.png", "password_cl_open.png");
                mapContent.put("user_man.webp", "user_cl_man.webp");
                mapContent.put("user_woman.webp", "user_cl_woman.webp");
                mapContent.put("wifi_chose_false.png", "wifi_chose_cl_false.png");
                mapContent.put("wifi_chose_true.png", "wifi_chose_cl_true.png");
                for (Map.Entry<String, String> entry : mapContent.entrySet()) {
                    String key = entry.getValue();
                    String value = entry.getKey();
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

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                HashMap<String, String> mapTxt = new HashMap<String, String>();
//                mapTxt.put("tab_title", "shcl_tab_title");
                mapTxt.put("sh_tab_icon", "shcl_tab_icon");
                mapTxt.put("sh_fragment_name", "shcl_fragment_name");
                mapTxt.put("default_pic_bg", "default_cl_pic_bg");
                mapTxt.put("color_completed", "color_cl_completed");
                mapTxt.put("color_green_light", "color_green_cl_light");
                mapTxt.put("title_tab2", "title_cl_tab2");
                mapTxt.put("click_reload", "click_cl_reload");
                mapTxt.put("net_cut", "net_cl_cut");
                mapTxt.put("net_error_tryagain", "neterror_cl_tryagain");
                mapTxt.put("title_tab1", "title_cl_tab1");
                mapTxt.put("title_tab_mine", "title_tab_cl_mine");
                mapTxt.put("protect_content", "protect_cl_content");
                mapTxt.put("install_descrip", "install_cl_descrip");
                mapTxt.put("pls_input_numb", "pls_input_cl_numb");
                mapTxt.put("pls_input_code", "pls_input_cl_code");
//        这些通用的可以不改，改了还容易出错
//        mapTxttest.put("send_code", "send_code");
//        mapTxttest.put("phone_login", "phone_login");
//        mapTxttest.put("bind", "bind");
//        mapTxttest.put("bind_phone", "bind_phone");
//        mapTxttest.put("user_agreement", "user_agreement");
//        mapTxttest.put("about_us", "about_us");
                mapTxt.put("phone_style_error", "phone_style_cl_error");
                mapTxt.put("code_style_error", "code_style_cl_error");
                mapTxt.put("colorMainUnSelect", "color_main_unselect");
//                mapTxt.put("colorMain", "color_cl_main");

                mapTxt.put("AroundMoveLayout", "AroundClMoveLayout");
                mapTxt.put("TvDiscoloration", "TvClDiscoloration");
                mapTxt.put("TbNavBtnTheme", "TbNavClBtnTheme");
                mapTxt.put("AppHomeTheme", "AppClHomeTheme");
                mapTxt.put("DialogNoBackground", "DialogClNoBackground");
                mapTxt.put("DialogCommonStyle", "DialogClCommonStyle");
                mapTxt.put("DialogBottomEnterStyle", "DialogBottomClEnterStyle");
                mapTxt.put("DialogBottomEnterAnimation", "DialogBottomClEnterAnim");
                mapTxt.put("AppbarMain", "AppbarClMain");
                mapTxt.put("OutsideOneStyle", "OutsideClOneStyle");
                mapTxt.put("CleanBatteryStyle", "CleanClBatteryStyle");
                mapTxt.put("CbPasswordStyle", "CbClPasswordStyle");
                for (Map.Entry<String, String> entry : mapTxt.entrySet()) {
                    String key = entry.getValue();
                    String value = entry.getKey();
                    Log.show("查找需要替换的txt内容，替换前: " + key + ", 替换后: " + value);
                    FileUtils.replaceTextInFile(folderPath, key, value);
                }
            }
        });

        if(false)
            executorService.execute(new Runnable() {
            @Override
            public void run() {
                HashMap<String, String> fileMap = new HashMap<String, String>();
                fileMap.put("com.songh.lib_sy", "com.hengcl.lib_profit");
                fileMap.put("com.songh.sh", "com.hengcl.shcl");
                fileMap.put("com.songh.share", "com.hengcl.sharecl");
                fileMap.put("com.songh.module.mine", "com.hengcl.module.minecl");
                fileMap.put("com.songh.module.clean", "com.hengcl.module.cleancl");
                fileMap.put("com.songh.lib_setting", "com.heng.setcl");
                fileMap.put("com.songh.lib_common", "com.heng.commoncl");
                fileMap.put("com.songh.common", "com.heng.commoncl");

                fileMap.put("com.songh.baseres", "com.hengcl.baseclres");
                fileMap.put("com.songh.repres", "com.hengcl.repres");
                fileMap.put("com.songh.clean", "com.hengcl.cleanc");


                for (Map.Entry<String, String> fileEntry : fileMap.entrySet()) {
                    String key = fileEntry.getValue();
                    String value = fileEntry.getKey();
                    Log.show("查找需要替换的txt内容，替换前: " + key + ", 替换后: " + value);
                    FileUtils.replaceTextInFile(folderPath, key, value);
//                    DirectoryUtil.renameAndDeletePackageDirectory(folderPath, key, value);
                }
            }
        });
        Log.show("关闭线程池，不再接受新任务，但会执行完所有已提交的任务");
        executorService.shutdown();
    }
}
