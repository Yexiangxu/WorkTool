package com.lazyxu.renamehelp.drename;

import com.lazyxu.renamehelp.FileUtils;
import com.lazyxu.renamehelp.qrenameback.Log;

import java.util.HashMap;
import java.util.Map;

/**
 * 传入一个路径，路径下面全部文件名，统一添加，统一换成特定前缀
 */
public class New_D {

    // 文件夹名称
//    private static final String FOLDER_PATH = "E:\\AndroidProjects\\unified-cd\\ysdc\\king\\res";
    private static final String FOLDER_PATH = "D:\\work\\unified-cd\\ffdl";

    // 是否是从 老名称 到 新名称
//    private static final boolean OLD_TO_NEW = true;

    // d系列 差异化图片修改名称
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<String, String>();

//        // -------------------  drawable  -------------------------------------
        map.put("bg_mine_top.webp", "icon_me_top.webp");
        map.put("bg_red_point.png", "icon_ball_deco.png");
        map.put("ic_cb_checked.png", "icon_checkbox_checked.png");
        map.put("ic_cb_normal.png", "icon_checkbox_unchecked.png");
        map.put("ic_indicator.png", "icon_white_pointer.png");
        map.put("ic_password_hide.png", "icon_pwd_not_visible.png");
        map.put("ic_password_show.png", "icon_pwd_visible.png");
        map.put("ic_speedometer.png", "icon_velometer.png");
        map.put("ic_task_finished.png", "icon_congratulation.png");
        // -------------------  drawable-xhdpi  -------------------------------------
        map.put("ic_camera.webp", "icon_take_photo.webp");
        map.put("ic_close.webp", "icon_close.webp");
        map.put("ic_head_man.webp", "icon_pic_man.webp");
        map.put("ic_head_woman.webp", "icon_pic_woman.webp");
        map.put("ic_main_tab2.webp", "icon_home_tab2.webp");
        map.put("ic_main_tab3.webp", "icon_home_tab3.webp");
        map.put("ic_main_tab4.webp", "icon_home_tab4.webp");
        map.put("ic_mine_menu_arrow.webp", "icon_me_item_arrow.webp");
        // -------------------  drawable-xxhdpi  -------------------------------------
        map.put("bg_circle_left.webp", "bg_round_unfilled.webp");
        map.put("bg_circle_top.webp", "bg_round_filled.webp");
        map.put("bg_close_black.webp", "icon_close_black.webp");
        map.put("bg_green_main.webp", "bg_dark_green.webp");
        map.put("bg_main_battery_below.webp", "bg_home_battery_deco.webp");
        map.put("bg_main_entry1.webp", "bg_home_shape1.webp");
        map.put("bg_main_entry2.webp", "bg_home_shape2.webp");
        map.put("bg_main_entry3.webp", "bg_home_shape3.webp");
        map.put("bg_main_entry4.webp", "bg_home_shape4.webp");
        map.put("bg_notify_manager.webp", "bg_notice_item.webp");
        map.put("bg_report_input.webp", "bg_enter_feedback.webp");
        map.put("bg_safe_center.webp", "bg_security_center.webp");
        map.put("bg_wifi_home.webp", "bg_home_wifi.webp");
        map.put("bg_wifi_scan_whirl.png", "bg_wifi_sweep_rotate.png");
        map.put("bg_wifi_search.png", "bg_sweep_wifi.png");
        map.put("ic_badge.png", "icon_medal.png");
        map.put("ic_clean_white.webp", "icon_clean_white.webp");
        map.put("ic_clean_green.webp", "icon_clean_green.webp");
        map.put("ic_failed_no_permission.webp", "icon_fail_without_permission.webp");
        map.put("ic_gold_coin.webp", "icon_gold_coin.webp");
        map.put("ic_guard_network_speed.webp", "icon_net_speed_divider.webp");
        map.put("ic_head_login.webp", "icon_head_user.webp");
        map.put("ic_home_network_test.webp", "icon_main_net_test.webp");
        map.put("ic_home_ring.webp", "icon_main_ring.webp");
        map.put("ic_home_security_check.webp", "icon_main_secure.webp");
        map.put("ic_home_wifi.webp", "icon_main_wifi.webp");
        map.put("ic_home_wifi_fast.webp", "icon_main_wifi_rocket.webp");
        map.put("ic_icon_login.webp", "icon_login.webp");
        map.put("ic_indicator_network_speed.webp", "icon_pointer_net_speed.webp");
        map.put("ic_net_type_4g.png", "icon_network_4g.png");
        map.put("ic_no_garbage.webp", "icon_no_rubbish.webp");
        map.put("ic_play_video.png", "icon_play_video.png");
        map.put("ic_real_guard.webp", "icon_guard.webp");
        map.put("ic_report_edit.webp", "icon_feedback_edit.webp");
        map.put("ic_ring_modify_success.webp", "icon_set_ring_success.webp");
        map.put("ic_ring_top_1.webp", "icon_ring1.webp");
        map.put("ic_ring_top_2.webp", "icon_ring2.webp");
        map.put("ic_ring_top_3.webp", "icon_ring3.webp");
        map.put("ic_ring_voice.webp", "icon_ring_beat.webp");
        map.put("ic_software_manager.webp", "icon_software_manage.webp");
        map.put("ic_wifi_circle_green.png", "icon_round_green.png");
        map.put("ic_wifi_key.png", "icon_wifi_key.png");
        map.put("ic_wifi_link_back.png", "icon_wifi_link.png");
        map.put("ic_wifi_link_failed.png", "icon_wifi_link_fail.png");
        map.put("ic_wifi_link_success.png", "icon_wifi_link_success.png");
        map.put("ic_wifi_linking.png", "icon_wifi_linking.png");
        map.put("ic_wifi_refresh.webp", "icon_wifi_refresh.webp");
        map.put("ic_wifi_search.png", "icon_wifi_search.png");
        map.put("ic_wifi_state_1.png", "icon_wifi_level_1.png");
        map.put("ic_wifi_state_2.png", "icon_wifi_level_2.png");
        map.put("ic_wifi_state_3.png", "icon_wifi_level_3.png");
        map.put("ic_wifi_state_3_key.png", "icon_wifi_level_3_with_key.png");
        map.put("ic_wifi_state_lock_1.png", "icon_wifi_level_1_with_lock.png");
        map.put("ic_wifi_state_lock_2.png", "icon_wifi_level_2_with_lock.png");
        map.put("ic_wifi_state_lock_3.png", "icon_wifi_level_3_with_lock.png");

        // -------------------  drawable-xxxhdpi  -------------------------------------
        map.put("bg_treasure_chest.webp", "bg_golden_box.webp");
        map.put("ic_fireworks.png", "icon_radiate_deco.png");

        // -------------------  sport_zy  -------------------------------------

        // color
//        map.put("color_main_tab.xml", "color_home_navigation.xml");

        // drawable
//        map.put("main_menu1.xml", "sel_main_tab1.xml");
//        map.put("main_menu2.xml", "sel_main_tab2.xml");
//        map.put("main_menu3.xml", "sel_main_tab3.xml");
//        map.put("main_menu4.xml", "sel_main_tab4.xml");
//        map.put("shape_circle_r7.xml", "bg_white_r7.xml");
//        map.put("shape_mine_icon.xml", "bg_me_icon.xml");
//        map.put("svg_main_tab1.xml", "svg_pure_tab1.xml");
//        map.put("svg_main_tab1_pressed.xml", "svg_pure_tab1_checked.xml");
//        map.put("svg_main_tab2.xml", "svg_pure_tab2.xml");
//        map.put("svg_main_tab2_pressed.xml", "svg_pure_tab2_checked.xml");
//        map.put("svg_main_tab3.xml", "svg_pure_tab3.xml");
//        map.put("svg_main_tab3_pressed.xml", "svg_pure_tab3_checked.xml");
//        map.put("svg_main_tab4.xml", "svg_pure_tab4.xml");
//        map.put("svg_main_tab4_pressed.xml", "svg_pure_tab4_checked.xml");

        // layout
//        map.put("layout_fragment_main.xml", "view_fragment_main.xml");
//        map.put("layout_fragment_user_center.xml", "view_fragment_me.xml");
//        map.put("layout_network_error.xml", "view_net_failure.xml");
//        map.put("layout_web_view.xml", "view_web.xml");

        // menu
//        map.put("main_navigation_pure.xml", "menu_navigation.xml");


        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            boolean hasTargetFile = FileUtils.renameFileTxt(FOLDER_PATH, key, value);
            int keyIndex = key.lastIndexOf(".");
            int valueIndex = value.lastIndexOf(".");
            if (keyIndex == -1 || valueIndex == -1) {
                Log.show("格式有问题，key=" + key + ",value=" + value);
                return; // 文件没有扩展名
            }
            //遍历查找有没有相同的key或value
            String keyname = key.substring(0, keyIndex);
            String valuename = value.substring(0, valueIndex);
            FileUtils.replaceTextInFile(FOLDER_PATH, keyname, valuename);
        }
    }
}