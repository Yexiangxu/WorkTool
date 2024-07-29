package com.lazyxu.renamehelp.qrename;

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
public class QRenameUtils {
    private static String folderPath = "D:\\work\\unified_clean";

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
//        executorService.execute(new Runnable() {
//            @Override
//            public void run() {
//                HashMap<String, String> mapContent = new HashMap<String, String>();
//                mapContent.put("nav_tencent_sq_tab.xml", "nav_tencent_tab.xml");
//                mapContent.put("sel_tencent_sq_tab1.xml", "sel_tencent_tab1.xml");
//                mapContent.put("sel_tencent_sq_tab2.xml", "sel_tencent_tab2.xml");
//                mapContent.put("sel_tencent_sq_tab3.xml", "sel_tencent_tab3.xml");
//                mapContent.put("svg_sq_tencent_tab1_n.xml", "svg_tencent_tab1_n.xml");
//                mapContent.put("svg_sq_tencent_tab1_p.xml", "svg_tencent_tab1_p.xml");
//                mapContent.put("svg_sq_tencent_tab2_n.xml", "svg_tencent_tab2_n.xml");
//                mapContent.put("svg_sq_tencent_tab2_p.xml", "svg_tencent_tab2_p.xml");
//                mapContent.put("svg_sq_tencent_tab3_n.xml", "svg_tencent_tab3_n.xml");
//                mapContent.put("svg_sq_tencent_tab3_p.xml", "svg_tencent_tab3_p.xml");
//                mapContent.put("dialog_splash_sq_agreement.xml", "dialog_splash_agreement.xml");
//                mapContent.put("fragment_splash_sq_first.xml", "fragment_splash_first.xml");
//                mapContent.put("fragment_splash_sq_second.xml", "fragment_splash_second.xml");
//                mapContent.put("fragment_sq_tencent_zhu.xml", "fragment_tencent_zhu.xml");
//                mapContent.put("menu_sq_nav.xml", "menu_nav.xml");
//                mapContent.put("anim_sq_end_enter.xml", "anim_end_enter.xml");
//                mapContent.put("anim_sq_end_exit.xml", "anim_end_exit.xml");
//                mapContent.put("anim_sq_start_enter.xml", "anim_start_enter.xml");
//                mapContent.put("anim_sq_start_exit.xml", "anim_start_exit.xml");
//                mapContent.put("pb_launch_sq_main.xml", "pb_launch_main.xml");
//                mapContent.put("pb_sq_tencent_launch_bg.xml", "pb_tencent_launch_bg.xml");
//                mapContent.put("pb_splash_sq_front.xml", "pb_splash_front.xml");
//                mapContent.put("shape_sq_black_dp6.xml", "shape_black_dp6.xml");
//                mapContent.put("shape_sq_cl_btn_gray.xml", "shape_cl_btn_gray.xml");
//                mapContent.put("shape_sq_cl_btn_main.xml", "shape_cl_btn_main.xml");
//                mapContent.put("shape_sq_cl_btn_mine_border.xml", "shape_cl_btn_mine_border.xml");
//                mapContent.put("shape_sq_cl_btn_sdcode.xml", "shape_cl_btn_sdcode.xml");
//                mapContent.put("shape_sq_dark_5dp.xml", "shape_dark_5dp.xml");
//                mapContent.put("shape_sq_dialog_btn_out_bg.xml", "shape_dialog_btn_out_bg.xml");
//                mapContent.put("shape_sq_dialog_btn_unout_bg.xml", "shape_dialog_btn_unout_bg.xml");
//                mapContent.put("shape_sq_main_1top.xml", "shape_main_1top.xml");
//                mapContent.put("shape_sq_main_2top.xml", "shape_main_2top.xml");
//                mapContent.put("shape_sq_white_dp8.xml", "shape_white_dp8.xml");
//                mapContent.put("svg_sq_backout_white.xml", "svg_backout_white.xml");
//                mapContent.put("svg_sq_closeout_black.xml", "svg_closeout_black.xml");
//                mapContent.put("svg_sq_closeout_white.xml", "svg_closeout_white.xml");
//                mapContent.put("svg_sq_cl_delete.xml", "svg_cl_delete.xml");
//                mapContent.put("svg_sq_net_error.xml", "svg_net_error.xml");
//                mapContent.put("svg_sq_mine_setting.xml", "svg_mine_setting.xml");
//                mapContent.put("svg_sq_backout_black.xml", "svg_backout_black.xml");
//                mapContent.put("svg_sq_backout_gray.xml", "svg_backout_gray.xml");
//                mapContent.put("slide_anim_sq_bottom_in.xml", "slide_anim_bottom_in.xml");
//                mapContent.put("slide_anim_sq_bottom_out.xml", "slide_anim_bottom_out.xml");
//                mapContent.put("slide_anim_sq_top_in.xml", "slide_anim_top_in.xml");
//                mapContent.put("slide_anim_sq_top_out.xml", "slide_anim_top_out.xml");
//                mapContent.put("launch_sq_cl_bg.xml", "launch_cl_bg.xml");
//                mapContent.put("selector_sq_dialogback_close1.xml", "selector_dialogback_close1.xml");
//                mapContent.put("selector_sq_dialogback_close2.xml", "selector_dialogback_close2.xml");
//                mapContent.put("shape_sq_dialogback_bg.xml", "shape_dialogback_bg.xml");
//                mapContent.put("shape_sq_dialogback_closeone.xml", "shape_dialogback_closeone.xml");
//                mapContent.put("shape_sq_dialogback_closetwo.xml", "shape_dialogback_closetwo.xml");
//                mapContent.put("shape_sq_dialogback_downcount.xml", "shape_dialogback_downcount.xml");
//                mapContent.put("shape_sq_cl_cursor.xml", "shape_cl_cursor.xml");
//                mapContent.put("shape_sq_btn_cl_permis.xml", "shape_btn_cl_permis.xml");
//                mapContent.put("svg_sq_cl_file_unknown.xml", "svg_cl_file_unknown.xml");
//                mapContent.put("svg_sq_permis_device.xml", "svg_permis_device.xml");
//                mapContent.put("svg_sq_permis_location.xml", "svg_permis_location.xml");
//                mapContent.put("svg_sq_permis_storage.xml", "svg_permis_storage.xml");
//                mapContent.put("dialog_sq_cl_home_back.xml", "dialog_cl_home_back.xml");
//                mapContent.put("dialog_sq_cl_main_permis.xml", "dialog_cl_main_permis.xml");
//                mapContent.put("dialog_sq_cl_suspend.xml", "dialog_cl_suspend.xml");
//                mapContent.put("notificate_sq_cl_main.xml", "notificate_cl_main.xml");
//                mapContent.put("file_sq_gt_path.xml", "file_gt_path.xml");
//                mapContent.put("accessibe_sq_resource.xml", "access_service_resource.xml");
//                mapContent.put("anim_sq_clean_main.zip", "anim_cleaned_main.zip");
//                mapContent.put("anim_sq_main_cleaning.zip", "anim_main_detail_cleaning.zip");
//                mapContent.put("anim_sq_main_uncheck.json", "anim_cl_main_uncheck.json");
//                mapContent.put("anim_sq_main_uninstall_remain.zip", "anim_cl_main_uninstall.zip");
//                mapContent.put("anim_sq_netspeed_succ.zip", "anim_cl_netspeed_suc.zip");
//                mapContent.put("anim_sq_phoneadd.zip", "anim_cl_phoneadd.zip");
//                mapContent.put("anim_sq_qq_wechat_main.zip", "anim_qq_wechat_main.zip");
//                mapContent.put("anim_sq_qq_wechat_bg.json", "anim_cl_qq_wechat_bg.json");
//                mapContent.put("anim_sq_scan_virus.zip", "anim_cl_scanvirus.zip");
//                mapContent.put("anim_sq_securitycenter_account.zip", "anim_cl_securitycenter_account.zip");
//                mapContent.put("anim_sq_securitycenter_battery_main.zip", "anim_cl_securitycenter_battery_main.zip");
//                mapContent.put("anim_sq_securitycenter_battery_opt.zip", "anim_cl_securitycenter_battery_opt.zip");
//                mapContent.put("anim_sq_securitycenter_pay.zip", "anim_cl_securitycenter_pay.zip");
//                mapContent.put("anim_sq_securitycenter_soft.zip", "anim_cl_securitycenter_soft.zip");
//                mapContent.put("anim_sq_securitycenter_wifi_main.zip", "anim_cl_securitycenter_wifi_main.zip");
//                mapContent.put("anim_sq_securitycenter_wifi_speed.zip", "anim_cl_securitycenter_wifi_speed.zip");
//                mapContent.put("anim_sq_securitycenter_wififinished.json", "anim_cl_securitycenter_wifi_finished.json");
//                mapContent.put("remote_sq_compose.txt", "remote_compose.txt");
//                mapContent.put("anim_sq_loading.xml", "anim_cl_loading.xml");
//                mapContent.put("anim_sq_wifi_loading.xml", "anim_cl_wifi_loading.xml");
//                mapContent.put("selector_sq_docleangarbage_bg.xml", "selector_btn_docleangarbage_bg.xml");
//                mapContent.put("selector_sq_file_select.xml", "selector_cl_file_select.xml");
//                mapContent.put("selector_sq_password.xml", "selector_cl_password.xml");
//                mapContent.put("shape_sq_blue_bg_20.xml", "shape_cl_blue_bg_20.xml");
//                mapContent.put("shape_sq_btn_bg_green5.xml", "shape_cl_btn_bg_green5.xml");
//                mapContent.put("shape_sq_docleangarbage_bg_normal.xml", "shape_btn_docleangarbage_bg_normal.xml");
//                mapContent.put("shape_sq_docleangarbage_bg_selected.xml", "shape_btn_docleangarbage_bg_selected.xml");
//                mapContent.put("shape_sq_item_garbage_detail_bg.xml", "shape_item_garbage_detail_bg.xml");
//                mapContent.put("shape_sq_btn_maintop_clean_bg.xml", "shape_btn_maintop_clean_bg.xml");
//                mapContent.put("shape_sq_btn_maintop_cleaned_bg.xml", "shape_btn_maintop_cleaned_bg.xml");
//                mapContent.put("shape_sq_netspeed_bg.xml", "shape_cl_netspeed_bg.xml");
//                mapContent.put("shape_sq_black_circle_8dp.xml", "shape_black_circle_8dp.xml");
//                mapContent.put("shape_sq_blue_border_dp18.xml", "shape_blue_border_dp18.xml");
//                mapContent.put("shape_sq_btn_search.xml", "shape_cl_btn_search.xml");
//                mapContent.put("shape_sq_green_5dp.xml", "shape_cl_green_5dp.xml");
//                mapContent.put("shape_sq_green_15dp.xml", "shape_cl_green_15dp.xml");
//                mapContent.put("shape_sq_green_border_5dp.xml", "shape_cl_green_border_5dp.xml");
//                mapContent.put("shape_sq_green_circle_8dp.xml", "shape_green_circle_8dp.xml");
//                mapContent.put("shape_sq_halfwhite_5dp.xml", "shape_cl_halfwhite_5dp.xml");
//                mapContent.put("shape_sq_pb.xml", "shape_cl_pb.xml");
//                mapContent.put("shape_sq_white_dp5.xml", "shape_white_dp5.xml");
//                mapContent.put("shape_sq_white_border_dp5.xml", "shape_white_border_dp5.xml");
//                mapContent.put("svg_sq_android_logo.xml", "svg_cl_android_logo.xml");
//                mapContent.put("svg_sq_jian_down.xml", "svg_jian_down.xml");
//                mapContent.put("svg_sq_jian_up.xml", "svg_jian_up.xml");
//                mapContent.put("svg_battery_sq_capacity.xml", "svg_battery_cl_capacity.xml");
//                mapContent.put("svg_battery_sq_craft.xml", "svg_battery_cl_craft.xml");
//                mapContent.put("svg_battery_current_sq_capacity.xml", "svg_battery_current_cl_capacity.xml");
//                mapContent.put("svg_battery_sq_state.xml", "svg_battery_cl_state.xml");
//                mapContent.put("svg_battery_sq_temperature.xml", "svg_battery_cl_temperature.xml");
//                mapContent.put("svg_battery_sq_voltage.xml", "svg_battery_cl_voltage.xml");
//                mapContent.put("svg_check_sq_account.xml", "svg_check_cl_account.xml");
//                mapContent.put("svg_check_sq_camera.xml", "svg_check_cl_camera.xml");
//                mapContent.put("svg_clean_sq_assistant.xml", "svg_clean_cl_assistant.xml");
//                mapContent.put("svg_clean_sq_complete.xml", "svg_clean_cl_complete.xml");
//                mapContent.put("svg_sq_dustbin.xml", "svg_cl_dustbin.xml");
//                mapContent.put("svg_clean_sq_fast.xml", "svg_clean_cl_fast.xml");
//                mapContent.put("svg_garbclean_sq_checked.xml", "svg_garbclean_cl_checked.xml");
//                mapContent.put("svg_garbclean_sq_uncheck.xml", "svg_garbclean_cl_uncheck.xml");
//                mapContent.put("svg_gold_sq_bg.xml", "svg_gold_cl_bg.xml");
//                mapContent.put("svg_greenmain_sq_bg.xml", "svg_greenmain_cl_bg.xml");
//                mapContent.put("svg_network_sq_safe.xml", "svg_network_cl_safe.xml");
//                mapContent.put("svg_online_sq_phone.xml", "svg_online_cl_phone.xml");
//                mapContent.put("svg_battery_sq_opt.xml", "svg_battery_cl_opt.xml");
//                mapContent.put("svg_phone_sq_antivirus.xml", "svg_phone_cl_antivirus.xml");
//                mapContent.put("svg_private_sq_warn.xml", "svg_private_cl_warn.xml");
//                mapContent.put("svg_sq_security.xml", "svg_cl_security.xml");
//                mapContent.put("svg_sq_selected.xml", "svg_cl_selected.xml");
//                mapContent.put("svg_sq_softw_check.xml", "svg_softw_check.xml");
//                mapContent.put("svg_sq_softw_manager.xml", "svg_softw_manager.xml");
//                mapContent.put("svg_sq_centertab_bg.xml", "svg_centertab_bg.xml");
//                mapContent.put("svg_sq_unselect.xml", "svg_cl_unselect.xml");
//                mapContent.put("svg_sq_virus_main.xml", "svg_virus_main.xml");
//                mapContent.put("svg_virus_sq_close.xml", "svg_virus_cl_close.xml");
//                mapContent.put("svg_sq_virused.xml", "svg_cl_virused.xml");
//                mapContent.put("shape_virus_sq_default.xml", "shape_virus_cl_default.xml");
//                mapContent.put("dialog_connected_sq_confirm.xml", "dialog_connected_cl_confirm.xml");
//                mapContent.put("dialog_wifi_sq_connected.xml", "dialog_wifi_cl_connected.xml");
//                mapContent.put("fragment_check_sq_account.xml", "fragment_check_cl_account.xml");
//                mapContent.put("fragment_sq_battery_opting.xml", "fragment_battery_opting.xml");
//                mapContent.put("fragment_battery_sq_opted.xml", "fragment_battery_cl_opted.xml");
//                mapContent.put("fragment_sq_nettest.xml", "fragment_cl_nettest.xml");
//                mapContent.put("fragment_sq_scan.xml", "fragment_cl_scan.xml");
//                mapContent.put("fragment_sq_suc.xml", "fragment_cl_suc.xml");
//                mapContent.put("fragment_garb_sq_chose.xml", "fragment_garb_cl_chose.xml");
//                mapContent.put("fragment_sq_home.xml", "fragment_cl_home.xml");
//                mapContent.put("fragment_home_sq_completed.xml", "fragment_home_cl_completed.xml");
//                mapContent.put("fragment_network_sq_express.xml", "fragment_network_cl_express.xml");
//                mapContent.put("fragment_network_sq_speedup.xml", "fragment_network_cl_speedup.xml");
//                mapContent.put("fragment_phone_sq_kill_virus.xml", "fragment_phone_cl_kill_virus.xml");
//                mapContent.put("fragment_phone_sq_speedup.xml", "fragment_phone_cl_speedup.xml");
//                mapContent.put("fragment_softw_sq_detection.xml", "fragment_softw_cl_detection.xml");
//                mapContent.put("fragment_softw_sq_manager.xml", "fragment_softw_cl_manager.xml");
//                mapContent.put("fragment_tab_sq_clean.xml", "fragment_tab_cl_clean.xml");
//                mapContent.put("item_sq_account_main.xml", "item_account_main.xml");
//                mapContent.put("item_child_sq_garb.xml", "item_child_cl_garb.xml");
//                mapContent.put("item_sq_clean.xml", "item_cl_clean.xml");
//                mapContent.put("item_sq_garb_main.xml", "item_garb_main.xml");
//                mapContent.put("item__sqsoftw_manager.xml", "item_softw_manager.xml");
//                mapContent.put("item_sq_wifi.xml", "item_cl_wifi.xml");
//                mapContent.put("layout_bottom_sq_virus.xml", "layout_bottom_cl_virus.xml");
//                mapContent.put("view_sq_killvirus.xml", "view_cl_killvirus.xml");
//                mapContent.put("view_network_sq_speed.xml", "view_network_cl_speed.xml");
//                mapContent.put("shape_mine_sq_feedback.xml", "shape_mine_cl_feedback.xml");
//                mapContent.put("shape_sq_btn_mine_login.xml", "shape_btn_mine_login.xml");
//                mapContent.put("shape_mine_sq_sendcode.xml", "shape_mine_cl_sendcode.xml");
//                mapContent.put("shape_sq_mine_userbg.xml", "shape_mine_userbg.xml");
//                mapContent.put("shape_sq_sendcode_main.xml", "shape_sendcode_main.xml");
//                mapContent.put("svg_login_sq_weixin.xml", "svg_login_cl_weixin.xml");
//                //下面我改
//                mapContent.put("svg_mine_sq_cl_cellphone.xml", "svg_mine_cl_cellphone.xml");
//                mapContent.put("svg_mine_cl_sq_feedback.xml", "svg_mine_cl_feedback.xml");
//                mapContent.put("svg_mine_sq_cl_message.xml", "svg_mine_cl_message.xml");
//                mapContent.put("svg_tab_cl_sq_minebg.xml", "svg_tab_cl_minebg.xml");
//                mapContent.put("dialog_cl_sq_loginout.xml", "dialog_cl_loginout.xml");
//                mapContent.put("fragment_sq_mine_cl_aboutus.xml", "fragment_mine_cl_aboutus.xml");
//                mapContent.put("fragment_mine_cl_sq_login.xml", "fragment_mine_cl_login.xml");
//                mapContent.put("fragment_mine_sq_cl_main.xml", "fragment_mine_cl_main.xml");
//                mapContent.put("fragment_sq_mine_cl_mycenter.xml", "fragment_mine_cl_mycenter.xml");
//                mapContent.put("fragment_mine_cl_sq_phonelogin.xml", "fragment_mine_cl_phonelogin.xml");
//                mapContent.put("fragment_sq_mine_cl_secrets.xml", "fragment_mine_cl_secrets.xml");
//                mapContent.put("fragment_sq_mine_cl_setting.xml", "fragment_mine_cl_setting.xml");
//                mapContent.put("item_cl_sq_mine.xml", "item_cl_mine.xml");
//                mapContent.put("shcl_selector_sq_tab_color.xml", "shcl_selector_tab_color.xml");
//                mapContent.put("shcl_sq_selec_menu1.xml", "shcl_selec_menu1.xml");
//                mapContent.put("shcl_sq_selec_menu2.xml", "shcl_selec_menu2.xml");
//                mapContent.put("shcl_sq_selec_menu3.xml", "shcl_selec_menu3.xml");
//                mapContent.put("shcl_sq_selec_menu4.xml", "shcl_selec_menu4.xml");
//                mapContent.put("shcl_sq_shape_navbg.xml", "shcl_shape_navbg.xml");
//                mapContent.put("shcl_sq_shape_white_7dp.xml", "shcl_shape_white_7dp.xml");
//                mapContent.put("shcl_svg_sq_about_us.xml", "shcl_svg_about_us.xml");
//                mapContent.put("shcl_svg_sq_clear_cache.xml", "shcl_svg_clear_cache.xml");
//                mapContent.put("shcl_svg_sq_contact_us.xml", "shcl_svg_contact_us.xml");
//                mapContent.put("shcl_sq_svg_tab1_n.xml", "shcl_svg_tab1_n.xml");
//                mapContent.put("shcl_svg_sq_tab1_p.xml", "shcl_svg_tab1_p.xml");
//                mapContent.put("shcl_svg_sq_tab2_n.xml", "shcl_svg_tab2_n.xml");
//                mapContent.put("shcl_svg_sq_tab2_p.xml", "shcl_svg_tab2_p.xml");
//                mapContent.put("shcl_svg_sq_tab3_n.xml", "shcl_svg_tab3_n.xml");
//                mapContent.put("shcl_svg_sq_tab3_p.xml", "shcl_svg_tab3_p.xml");
//                mapContent.put("shcl_svg_sq_tab4_n.xml", "shcl_svg_tab4_n.xml");
//                mapContent.put("shcl_svg_sq_tab4_p.xml", "shcl_svg_tab4_p.xml");
//                mapContent.put("shcl_fragment_sq_main.xml", "shcl_fragment_main.xml");
//                mapContent.put("shcl_fragment_sq_usermine.xml", "shcl_fragment_usermine.xml");
//                mapContent.put("shcl_fragment_sq_webview.xml", "shcl_fragment_webview.xml");
//                mapContent.put("shcl_layout_net_sq_error.xml", "shcl_layout_net_error.xml");
//                mapContent.put("back_top_sq_dialog.webp", "back_top_dialog.webp");
//                mapContent.put("light_bg_sq_dialog.png", "light_bg_dialog.png");
//                mapContent.put("security_sq_centersoft_one_bg.webp", "security_centersoft_one_bg.webp");
//                mapContent.put("home_cl_sq_circle.png", "home_cl_circle.png");
//                mapContent.put("icon_cl_sq_wifi.webp", "icon_cl_wifi.webp");
//                mapContent.put("line_cl_sq_netspeed.webp", "line_cl_netspeed.webp");
//                mapContent.put("network_cl_sq_safe.webp", "network_cl_safe.webp");
//                mapContent.put("network_cl_sq_test.webp", "network_cl_test.webp");
//                mapContent.put("notify_cl_sq_headsuc.webp", "notify_cl_headsuc.webp");
//                mapContent.put("sw_check_sq_cl_bg.webp", "sw_check_cl_bg.webp");
//                mapContent.put("wifi_connected_sq_cl_bg.png", "wifi_connected_cl_bg.png");
//                mapContent.put("wifi_connected_sq_cl_error.png", "wifi_connected_cl_error.png");
//                mapContent.put("wifi_connected_sq_cl_suc.png", "wifi_connected_cl_suc.png");
//                mapContent.put("wifi_cl_sq_connecting.png", "wifi_cl_connecting.png");
//                mapContent.put("wifi_sq_cl_finding.png", "wifi_cl_finding.png");
//                mapContent.put("wifi_cl_sq_lev1_main.png", "wifi_cl_lev1_main.png");
//                mapContent.put("wifi_sq_cl_lev1_lock.png", "wifi_cl_lev1_lock.png");
//                mapContent.put("wifi_cl_sq_lev2_main.png", "wifi_cl_lev2_main.png");
//                mapContent.put("wifi_cl_sq_lev2_lock.png", "wifi_cl_lev2_lock.png");
//                mapContent.put("wifi_cl_sq_lev3_main.png", "wifi_cl_lev3_main.png");
//                mapContent.put("wifi_sq_cl_lev3_key.png", "wifi_cl_lev3_key.png");
//                mapContent.put("wifi_wt_sq_lev3_lock.png", "wifi_cl_lev3_lock.png");
//                mapContent.put("wifi_main_sq_wt_refresh.webp", "wifi_main_cl_refresh.webp");
//                mapContent.put("wifi_wt_sq_nopermission.webp", "wifi_cl_nopermission.webp");
//                mapContent.put("wifi_pointer_sq_wt_netspeed.webp", "wifi_pointer_cl_netspeed.webp");
//                mapContent.put("wifi_sq_cl_rotating.png", "wifi_cl_rotating.png");
//                mapContent.put("wifi_uncon_sq_cl_key.png", "wifi_uncon_cl_key.png");
//                mapContent.put("wifi_uncon_cl_sq_search.png", "wifi_uncon_cl_search.png");
//                mapContent.put("dialog_backtop_sq_cl_bg.png", "dialog_backtop_cl_bg.png");
//                mapContent.put("dialog_connection_sq_cl_close.webp", "dialog_connection_cl_close.webp");
//                mapContent.put("menu_cl_sq_next.webp", "menu_cl_next.webp");
//                mapContent.put("net_cl_sq_pointer.png", "net_cl_pointer.png");
//                mapContent.put("net_cl_sq_speed_main.png", "net_cl_speed_main.png");
//                mapContent.put("password_cl_sq_close.png", "password_cl_close.png");
//                mapContent.put("password_cl_sq_open.png", "password_cl_open.png");
//                mapContent.put("user_cl_sq_man.webp", "user_cl_man.webp");
//                mapContent.put("user_cl_sq_woman.webp", "user_cl_woman.webp");
//                mapContent.put("wifi_chose_sq_cl_false.png", "wifi_chose_cl_false.png");
//                mapContent.put("wifi_chose_sq_cl_true.png", "wifi_chose_cl_true.png");
//                mapContent.put("mine_usercenter_sq_hj_bg.webp", "mine_usercenter_cl_bg.webp");
//                for (Map.Entry<String, String> entry : mapContent.entrySet()) {
//                    String key = entry.getValue();
//                    String value = entry.getKey();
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
                fileMap.put("com.eastf.money", "com.hengcl.lib_profit");
                fileMap.put("com.eastf.rensh", "com.hengcl.shcl");
                fileMap.put("com.eastf.share", "com.hengcl.sharecl");
                fileMap.put("com.eastf.mod.renmine", "com.hengcl.module.minecl");
                fileMap.put("com.eastf.mod.renclean", "com.hengcl.module.cleancl");
                fileMap.put("com.eastf.renset", "com.heng.setcl");
                fileMap.put("com.eastf.rencommon", "com.heng.commoncl");
                fileMap.put("com.eastf.renbaseres", "com.hengcl.baseclres");
                fileMap.put("com.eastf.renchares", "com.hengcl.repres");
                fileMap.put("com.eastf.cleaneast", "com.hengcl.cleanc");


                for (Map.Entry<String, String> fileEntry : fileMap.entrySet()) {
                    String key = fileEntry.getValue();
                    String value = fileEntry.getKey();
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
