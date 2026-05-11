package com.lazyxu.renamehelp.drename;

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
public class DRename339 {
    private static final String folderPath = "D:\\work\\unified-cd";

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

//        executorService.execute(new Runnable() {
//            @Override
//            public void run() {
//                HashMap<String, String> mapContent = new HashMap<String, String>();
//
//                // app
//                mapContent.put("app_selector_tab_1.xml", "de_selector_tab_1.xml");
//                mapContent.put("app_selector_tab_2.xml", "de_selector_tab_2.xml");
//                mapContent.put("app_selector_tab_3.xml", "de_selector_tab_3.xml");
//                mapContent.put("app_svg_tab1_checked.xml", "de_svg_tab1_checked.xml");
//                mapContent.put("app_svg_tab2_checked.xml", "de_svg_tab2_checked.xml");
//                mapContent.put("app_svg_tab3_checked.xml", "de_svg_tab3_checked.xml");
//                mapContent.put("app_svg_tab4_checked.xml", "de_svg_tab4_checked.xml");
////                mapContent.put("app_svg_tab1.xml", "de_svg_tab1_unchecked.xml");
////                mapContent.put("app_svg_tab2.xml", "de_svg_tab2_unchecked.xml");
////                mapContent.put("app_svg_tab3.xml", "de_svg_tab3_unchecked.xml");
////                mapContent.put("app_svg_tab4.xml", "de_svg_tab4_unchecked.xml");
//
//                // sport
//                mapContent.put("bg_me_icon.xml", "bg_me_de_icon.xml");
//                mapContent.put("bg_white_r7.xml", "bg_de_white_r7.xml");
//                mapContent.put("sel_main_tab1.xml", "de_main_tab1.xml");
//                mapContent.put("sel_main_tab2.xml", "de_main_tab2.xml");
//                mapContent.put("sel_main_tab3.xml", "de_main_tab3.xml");
//                mapContent.put("sel_main_tab4.xml", "de_main_tab4.xml");
//                mapContent.put("svg_pure_tab1_checked.xml", "svg_de_tab1_checked.xml");
//                mapContent.put("svg_pure_tab2_checked.xml", "svg_de_tab2_checked.xml");
//                mapContent.put("svg_pure_tab3_checked.xml", "svg_de_tab3_checked.xml");
//                mapContent.put("svg_pure_tab4_checked.xml", "svg_de_tab4_checked.xml");
////                mapContent.put("svg_pure_tab1.xml", "svg_de_tab1_unchecked.xml");
////                mapContent.put("svg_pure_tab2.xml", "svg_de_tab2_unchecked.xml");
////                mapContent.put("svg_pure_tab3.xml", "svg_de_tab3_unchecked.xml");
////                mapContent.put("svg_pure_tab4.xml", "svg_de_tab4_unchecked.xml");
//
//                // mine
//                mapContent.put("mine_bg_login_btn.xml", "mine_de_bg_login_btn.xml");
//                mapContent.put("mine_bg_rect.xml", "mine_de_bg_rect.xml");
////                mapContent.put("mine_bg_send_code.xml", "mine_de_send_code_bg.xml");
//                mapContent.put("mine_bg_send_code_click.xml", "mine_de_bg_send_code_click.xml");
//                mapContent.put("mine_bg_user_head.xml", "mine_de_bg_user_head.xml");
//                mapContent.put("mine_bg_white_r5.xml", "mine_bg_de_white_r5.xml");
//                mapContent.put("mine_svg_cellphone.xml", "mine_de_svg_cellphone.xml");
//                mapContent.put("mine_svg_msg.xml", "mine_de_svg_msg.xml");
//                mapContent.put("mine_svg_weixin.xml", "mine_de_svg_weixin.xml");
//
//                // rescource
//                mapContent.put("bg_2cae40_r20.xml", "bg_de_2cae40_r20.xml");
//                mapContent.put("bg_333333_r6.xml", "bg_de_333333_r6.xml");
//                mapContent.put("bg_button_border.xml", "bg_de_button_border.xml");
//                mapContent.put("bg_button_copy.xml", "bg_de_button_copy.xml");
//                mapContent.put("bg_button_login.xml", "bg_de_button_login.xml");
//                mapContent.put("bg_dialog_button.xml", "bg_de_dialog_button.xml");
//                mapContent.put("bg_dialog_button_quit.xml", "bg_de_dialog_button_quit.xml");
//                mapContent.put("bg_home_top.xml", "bg_home_de_top.xml");
//                mapContent.put("bg_walk_button.xml", "bg_de_walk_button.xml");
//                mapContent.put("bg_walk_card.xml", "bg_de_walk_card.xml");
//                mapContent.put("bg_walk_share_button.xml", "bg_de_walk_share_button.xml");
//                mapContent.put("layer_list_launch.xml", "layer_list_de_launch.xml");
//                mapContent.put("layer_list_launch_bg.xml", "layer_list_de_launch_bg.xml");
//                mapContent.put("layer_list_launch_front.xml", "layer_list_de_launch_front.xml");
//                mapContent.put("svg_back_white.xml", "svg_de_back_white.xml");
//                mapContent.put("svg_close_white.xml", "svg_de_close_white.xml");
//                mapContent.put("svg_delete_red.xml", "svg_de_delete_red.xml");
//                mapContent.put("svg_net_failure.xml", "svg_de_net_failure.xml");
//                mapContent.put("svg_phone_information.xml", "svg_de_phone_information.xml");
//                mapContent.put("svg_request_location.xml", "svg_de_request_location.xml");
//                mapContent.put("svg_request_storage.xml", "svg_de_request_storage.xml");
//                mapContent.put("svg_setting_orange.xml", "svg_de_setting_orange.xml");
//                mapContent.put("svg_write_info.xml", "svg_de_write_info.xml");
//
//                // setting
//                mapContent.put("bg_252525_r6.xml", "bg_de_252525_r6.xml");
//                mapContent.put("bg_333333_r2.xml", "bg_de_333333_r2.xml");
//                mapContent.put("bg_btn_primary.xml", "bg_de_btn_primary.xml");
//                mapContent.put("bg_cursor.xml", "bg_de_cursor.xml");
//                mapContent.put("bg_splash.xml", "bg_de_splash.xml");
//                mapContent.put("bg_white_r6.xml", "bg_de_white_r6.xml");
//                mapContent.put("bg_white_stroke_b8b8b8.xml", "bg_de_white_stroke_b8b8b8.xml");
//                mapContent.put("oval_4a4a4a_r21.xml", "oval_de_4a4a4a_r21.xml");
////                mapContent.put("sel_close.xml", "sel_de_close_first.xml");
//                mapContent.put("sel_close_2.xml", "sel_de_close_sec.xml");
//                mapContent.put("svg_back_gray_icon.xml", "svg_de_back_gray_icon.xml");
//                mapContent.put("svg_back_icon.xml", "svg_de_back_icon.xml");
////                mapContent.put("svg_close.xml", "svg_de_close_first.xml");
//                mapContent.put("svg_close_2.xml", "svg_de_close_sec.xml");
//
//                // clean
//                mapContent.put("bg_10ba5c_r5.xml", "bg_de_10ba5c_r5.xml");
//                mapContent.put("bg_13ca00_r5.xml", "bg_de_13ca00_r5.xml");
//                mapContent.put("bg_13ca00_r18.xml", "bg_de_13ca00_r18.xml");
//                mapContent.put("bg_33ffffff_r5.xml", "bg_de_33ffffff_r5.xml");
//                mapContent.put("bg_35c600_r5.xml", "bg_de_35c600_r5.xml");
//                mapContent.put("bg_netspeed.xml", "bg_de_netspeed.xml");
//                mapContent.put("bg_phone_speed.xml", "bg_de_phone_speed.xml");
//                mapContent.put("bg_progress_bar.xml", "bg_de_progress_bar.xml");
//                mapContent.put("bg_set_ring.xml", "bg_de_set_ring.xml");
//                mapContent.put("bg_stroke_10ba5c_r5.xml", "bg_de_stroke_10ba5c_r5.xml");
//                mapContent.put("bg_stroke_white_r5.xml", "bg_de_stroke_white_r5.xml");
////                mapContent.put("bg_white_r5.xml", "bg_de_white_r5.xml");
//                mapContent.put("circle_000000_r8.xml", "circle_de_000000_r8.xml");
//                mapContent.put("circle_36b36e_r8.xml", "circle_de_36b36e_r8.xml");
//                mapContent.put("cl_svg_account.xml", "cl_svg_de_account.xml");
//                mapContent.put("cl_svg_add.xml", "cl_svg_de_add.xml");
//                mapContent.put("cl_svg_anti_virus.xml", "cl_svg_de_anti_virus.xml");
//                mapContent.put("cl_svg_arrow_top.xml", "cl_svg_de_arrow_top.xml");
//                mapContent.put("cl_svg_battery_craft.xml", "cl_svg_de_battery_craft.xml");
//                mapContent.put("cl_svg_battery_current_volume.xml", "cl_svg_de_battery_current_volume.xml");
//                mapContent.put("cl_svg_battery_level.xml", "cl_svg_de_battery_level.xml");
//                mapContent.put("cl_svg_battery_optimize.xml", "cl_svg_de_battery_optimize.xml");
//                mapContent.put("cl_svg_battery_temp.xml", "cl_svg_de_battery_temp.xml");
//                mapContent.put("cl_svg_battery_vm.xml", "cl_svg_de_battery_vm.xml");
//                mapContent.put("cl_svg_battery_volume.xml", "cl_svg_de_battery_volume.xml");
//                mapContent.put("cl_svg_bg_black.xml", "cl_svg_de_bg_black.xml");
//                mapContent.put("cl_svg_camera_money.xml", "cl_svg_de_camera_money.xml");
//                mapContent.put("cl_svg_eye_close.xml", "cl_svg_de_eye_close.xml");
//                mapContent.put("cl_svg_green.xml", "cl_svg_de_green.xml");
//                mapContent.put("cl_svg_hook_selected.xml", "cl_svg_de_hook_selected.xml");
//                mapContent.put("cl_svg_logo.xml", "cl_svg_de_logo.xml");
//                mapContent.put("cl_svg_network_secure.xml", "cl_svg_de_network_secure.xml");
//                mapContent.put("cl_svg_phone_anti_virus.xml", "cl_svg_de_phone_anti_virus.xml");
//                mapContent.put("cl_svg_play.xml", "cl_svg_de_play.xml");
//                mapContent.put("cl_svg_rocket.xml", "cl_svg_de_rocket.xml");
//                mapContent.put("cl_svg_security_hook.xml", "cl_svg_de_security_hook.xml");
//                mapContent.put("cl_svg_shine.xml", "cl_svg_de_shine.xml");
//                mapContent.put("cl_svg_software_manage.xml", "cl_svg_de_software_manage.xml");
//                mapContent.put("cl_svg_software_statistics.xml", "cl_svg_de_software_statistics.xml");
//                mapContent.put("cl_svg_unselect.xml", "cl_svg_de_unselect.xml");
//                mapContent.put("cl_svg_virus.xml", "cl_svg_de_virus.xml");
//                mapContent.put("cl_svg_virus_item.xml", "cl_svg_de_virus_item.xml");
//                mapContent.put("cl_svg_virus_state_no.xml", "cl_svg_de_virus_state_no.xml");
//                mapContent.put("cl_svg_virus_state_yes.xml", "cl_svg_de_virus_state_yes.xml");
//                mapContent.put("sel_check_state.xml", "sel_check_de_state.xml");
//                mapContent.put("sel_file_state.xml", "sel_file_de_state.xml");
//                mapContent.put("sel_pwd_state.xml", "sel_pwd_de_state.xml");
//                mapContent.put("cl_svg_phone_module.xml", "cl_svg_de_phone_module.xml");
//
//
//                // lib
//                mapContent.put("icon_ball_deco.png", "icon_ball_de_deco.png");
//                mapContent.put("icon_checkbox_checked.png", "icon_de_checkbox_checked.png");
//                mapContent.put("icon_checkbox_unchecked.png", "icon_de_checkbox_unchecked.png");
//                mapContent.put("icon_congratulation.png", "icon_de_congratulation.png");
//                mapContent.put("icon_me_top.webp", "icon_de_me_top.webp");
//                mapContent.put("icon_pwd_not_visible.png", "icon_de_pwd_not_visible.png");
//                mapContent.put("icon_pwd_visible.png", "icon_de_pwd_visible.png");
//                mapContent.put("icon_velometer.png", "icon_de_velometer.png");
//                mapContent.put("icon_white_pointer.png", "icon_de_white_pointer.png");
//
////                mapContent.put("icon_close.webp", "icon_de_close_first.webp");
//                mapContent.put("icon_home_tab2.webp", "icon_de_home_tab2.webp");
//                mapContent.put("icon_home_tab3.webp", "icon_de_home_tab3.webp");
//                mapContent.put("icon_home_tab4.webp", "icon_de_home_tab4.webp");
//                mapContent.put("icon_me_item_arrow.webp", "icon_de_me_item_arrow.webp");
//                mapContent.put("icon_pic_man.webp", "icon_de_pic_man.webp");
//                mapContent.put("icon_pic_woman.webp", "icon_de_pic_woman.webp");
//                mapContent.put("icon_take_photo.webp", "icon_de_take_photo.webp");
//
//                mapContent.put("bg_dark_green.webp", "bg_de_dark_green.webp");
//                mapContent.put("bg_enter_feedback.webp", "bg_de_enter_feedback.webp");
//                mapContent.put("bg_home_battery_deco.webp", "bg_home_de_battery_deco.webp");
//                mapContent.put("bg_home_shape1.webp", "bg_home_de_shape1.webp");
//                mapContent.put("bg_home_shape2.webp", "bg_home_de_shape2.webp");
//                mapContent.put("bg_home_shape3.webp", "bg_home_de_shape3.webp");
//                mapContent.put("bg_home_shape4.webp", "bg_home_de_shape4.webp");
//                mapContent.put("bg_home_wifi.webp", "bg_home_de_wifi.webp");
//                mapContent.put("bg_notice_item.webp", "bg_notice_de_item.webp");
//                mapContent.put("bg_round_filled.webp", "bg_round_de_filled.webp");
//                mapContent.put("bg_round_unfilled.webp", "bg_round_de_unfilled.webp");
//                mapContent.put("bg_security_center.webp", "bg_de_security_center.webp");
//                mapContent.put("bg_sweep_wifi.png", "bg_de_sweep_wifi.png");
//                mapContent.put("bg_wifi_sweep_rotate.png", "bg_de_wifi_sweep_rotate.png");
//                mapContent.put("icon_clean_green.webp", "icon_de_clean_green.webp");
//                mapContent.put("icon_clean_white.webp", "icon_de_clean_white.webp");
//                mapContent.put("icon_close_black.webp", "icon_de_de_close_black.webp");
//                mapContent.put("icon_fail_without_permission.webp", "icon_de_fail_without_permission.webp");
//                mapContent.put("icon_feedback_edit.webp", "icon_de_feedback_edit.webp");
//                mapContent.put("icon_gold_coin.webp", "icon_de_gold_coin.webp");
//                mapContent.put("icon_guard.webp", "icon_de_guard.webp");
//                mapContent.put("icon_head_user.webp", "icon_de_head_user.webp");
//                mapContent.put("icon_login.webp", "icon_de_login.webp");
//                mapContent.put("icon_main_net_test.webp", "icon_de_main_net_test.webp");
//                mapContent.put("icon_main_ring.webp", "icon_de_main_ring.webp");
//                mapContent.put("icon_main_secure.webp", "icon_de_main_secure.webp");
////                mapContent.put("icon_main_wifi.webp", "icon_de_main_wifi_fir.webp");
//                mapContent.put("icon_main_wifi_rocket.webp", "icon_de_main_wifi_rocket.webp");
//                mapContent.put("icon_medal.png", "icon_de_medal.png");
//                mapContent.put("icon_net_speed_divider.webp", "icon_de_net_speed_divider.webp");
//                mapContent.put("icon_network_4g.png", "icon_de_network_4g.png");
//                mapContent.put("icon_no_rubbish.webp", "icon_de_no_rubbish.webp");
//                mapContent.put("icon_play_video.png", "icon_de_play_video.png");
//                mapContent.put("icon_pointer_net_speed.webp", "icon_de_pointer_net_speed.webp");
//                mapContent.put("icon_ring1.webp", "icon_de_ring1.webp");
//                mapContent.put("icon_ring2.webp", "icon_de_ring2.webp");
//                mapContent.put("icon_ring3.webp", "icon_de_ring3.webp");
//                mapContent.put("icon_ring_beat.webp", "icon_de_ring_beat.webp");
//                mapContent.put("icon_round_green.png", "icon_de_round_green.png");
//                mapContent.put("icon_set_ring_success.webp", "icon_de_set_ring_success.webp");
//                mapContent.put("icon_software_manage.webp", "icon_de_software_manage.webp");
//                mapContent.put("icon_wifi_key.png", "icon_de_wifi_key.png");
//                mapContent.put("icon_wifi_level_1_with_lock.png", "icon_de_wifi_level_1_with_lock.png");
//                mapContent.put("icon_wifi_level_2_with_lock.png", "icon_de_wifi_level_2_with_lock.png");
//                mapContent.put("icon_wifi_level_3_with_key.png", "icon_de_wifi_level_3_with_key.png");
//                mapContent.put("icon_wifi_level_3_with_lock.png", "icon_de_wifi_level_3_with_lock.png");
////                mapContent.put("icon_wifi_level_1.png", "icon_wifi_de_level_1_open.png");
////                mapContent.put("icon_wifi_level_2.png", "icon_wifi_de_level_2_open.png");
////                mapContent.put("icon_wifi_level_3.png", "icon_wifi_de_level_3_open.png");
////                mapContent.put("icon_wifi_link.png", "icon_de_wifi_link_first.png");
//                mapContent.put("icon_wifi_link_fail.png", "icon_de_wifi_link_fail.png");
//                mapContent.put("icon_wifi_link_success.png", "icon_de_wifi_link_success.png");
//                mapContent.put("icon_wifi_linking.png", "icon_de_wifi_linking.png");
//                mapContent.put("icon_wifi_refresh.webp", "icon_de_wifi_refresh.webp");
//                mapContent.put("icon_wifi_search.png", "icon_de_wifi_search.png");
//
//                mapContent.put("bg_golden_box.webp", "bg_de_golden_box.webp");
//                mapContent.put("icon_radiate_deco.png", "icon_de_radiate_deco.png");
//
//                /*mapContent.clear();
//                mapContent.put("app_svg_tab1.xml", "de_svg_tab1_unchecked.xml");
//                mapContent.put("app_svg_tab2.xml", "de_svg_tab2_unchecked.xml");
//                mapContent.put("app_svg_tab3.xml", "de_svg_tab3_unchecked.xml");
//                mapContent.put("app_svg_tab4.xml", "de_svg_tab4_unchecked.xml");
//                mapContent.put("svg_pure_tab1.xml", "svg_de_tab1_unchecked.xml");
//                mapContent.put("svg_pure_tab2.xml", "svg_de_tab2_unchecked.xml");
//                mapContent.put("svg_pure_tab3.xml", "svg_de_tab3_unchecked.xml");
//                mapContent.put("svg_pure_tab4.xml", "svg_de_tab4_unchecked.xml");
//                mapContent.put("mine_bg_send_code.xml", "mine_de_send_code_bg.xml");
//                mapContent.put("sel_close.xml", "sel_de_close_first.xml");
//                mapContent.put("svg_close.xml", "svg_de_close_first.xml");
//                mapContent.put("bg_white_r5.xml", "bg_de_white_r5.xml");
//                mapContent.put("icon_close.webp", "icon_de_close_first.webp");
//                mapContent.put("icon_main_wifi.webp", "icon_de_main_wifi_fir.webp");
//                mapContent.put("icon_wifi_level_1.png", "icon_wifi_de_level_1_open.png");
//                mapContent.put("icon_wifi_level_2.png", "icon_wifi_de_level_2_open.png");
//                mapContent.put("icon_wifi_level_3.png", "icon_wifi_de_level_3_open.png");
//                mapContent.put("icon_wifi_link.png", "icon_de_wifi_link_first.png");*/
//
//
//                mapContent.clear();
//
//
//
//                // layout anim
//                mapContent.put("app_color_tab.xml", "app_de_color_tab.xml");
//                mapContent.put("app_dialog_privacy_agreement.xml", "app_de_dialog_privacy_agreement.xml");
//                mapContent.put("app_fragment_home.xml", "app_fragment_de_home.xml");
////                mapContent.put("app_fragment_splash.xml", "app_fragment_de_splash_fir.xml");
//                mapContent.put("app_fragment_splash_ad.xml", "app_fragment_de_splash_ad.xml");
//                mapContent.put("dialog_agreement_tip.xml", "dialog_de_agreement_tip.xml");
//                mapContent.put("app_main_menu.xml", "app_main_de_menu.xml");
//
//                mapContent.put("co_anim_left_2_right.xml", "de_anim_left_2_right.xml");
//                mapContent.put("co_anim_right_2_left.xml", "de_anim_right_2_left.xml");
//                mapContent.put("co_animator_end_in.xml", "de_animator_end_in.xml");
//                mapContent.put("co_animator_end_out.xml", "de_animator_end_out.xml");
//                mapContent.put("co_animator_start_in.xml", "de_animator_start_in.xml");
//                mapContent.put("co_animator_start_out.xml", "de_animator_start_out.xml");
//
//                mapContent.put("st_anim_to_bottom.xml", "st_de_anim_to_bottom.xml");
//                mapContent.put("st_anim_to_top.xml", "st_de_anim_to_top.xml");
//                mapContent.put("st_dialog_clear_garbage.xml", "st_dialog_de_clear_garbage.xml");
//                mapContent.put("st_dialog_coin_prompt.xml", "st_dialog_de_coin_prompt.xml");
//                mapContent.put("st_dialog_convert_prompt.xml", "st_dialog_de_convert_prompt.xml");
//                mapContent.put("st_dialog_not_go.xml", "st_dialog_de_not_go.xml");
//                mapContent.put("st_dialog_permission_prompt.xml", "st_dialog_de_permission_prompt.xml");
//                mapContent.put("st_view_notification.xml", "de_st_view_notification.xml");
//
//                mapContent.put("cl_view__battery_optimize.xml", "cl_de_view__battery_optimize.xml");
//                mapContent.put("cl_view_account.xml", "cl_de_view_account.xml");
//                mapContent.put("cl_view_account_or_pay.xml", "cl_de_view_account_or_pay.xml");
//                mapContent.put("cl_view_battery_doctor.xml", "cl_de_view_battery_doctor.xml");
//                mapContent.put("cl_view_bottom_virus.xml", "cl_de_view_bottom_virus.xml");
//                mapContent.put("cl_view_clean_list.xml", "cl_de_view_clean_list.xml");
//                mapContent.put("cl_view_clean_success.xml", "cl_de_view_clean_success.xml");
//                mapContent.put("cl_view_item_clean.xml", "cl_de_view_item_clean.xml");
//                mapContent.put("cl_view_item_soft_manage.xml", "cl_de_view_item_soft_manage.xml");
//                mapContent.put("cl_view_item_voice.xml", "cl_de_view_item_voice.xml");
//                mapContent.put("cl_view_item_wifi.xml", "cl_de_view_item_wifi.xml");
////                mapContent.put("cl_view_kill_virus.xml", "cl_de_view_kill_virus_fir.xml");
//                mapContent.put("cl_view_kill_virus_state.xml", "cl_de_view_kill_virus_state.xml");
//                mapContent.put("cl_view_mobile_add_speed.xml", "cl_de_view_mobile_add_speed.xml");
//                mapContent.put("cl_view_net_speed.xml", "cl_de_view_net_speed.xml");
//                mapContent.put("cl_view_net_test.xml", "cl_de_view_net_test.xml");
//                mapContent.put("cl_view_network_speed.xml", "cl_de_view_network_speed.xml");
//                mapContent.put("cl_view_software_detection.xml", "cl_de_view_software_detection.xml");
//                mapContent.put("cl_view_software_manage.xml", "cl_de_view_software_manage.xml");
////                mapContent.put("cl_view_voice.xml", "cl_de_view_voice_fir.xml");
//                mapContent.put("cl_view_voice_set.xml", "cl_de_view_voice_set.xml");
////                mapContent.put("cl_view_wifi.xml", "cl_de_view_wifi_fir.xml");
//                mapContent.put("cl_view_wifi_confirm.xml", "cl_de_view_wifi_confirm.xml");
//                mapContent.put("cl_view_wifi_finish.xml", "cl_de_view_wifi_finish.xml");
//                mapContent.put("cl_view_wifi_pwd.xml", "cl_de_view_wifi_pwd.xml");
//                mapContent.put("cl_view_wifi_safe.xml", "cl_de_view_wifi_safe.xml");
//
//                mapContent.put("mine_view_about_us.xml", "mine_de_view_about_us.xml");
//                mapContent.put("mine_view_delete_tip.xml", "mine_de_view_delete_tip.xml");
//                mapContent.put("mine_view_dialog_feedback.xml", "mine_de_view_dialog_feedback.xml");
//                mapContent.put("mine_view_divider.xml", "mine_de_view_divider.xml");
//                mapContent.put("mine_view_feedback.xml", "mine_de_view_feedback.xml");
//                mapContent.put("mine_view_item_me.xml", "mine_de_view_item_me.xml");
//                mapContent.put("mine_view_login.xml", "mine_de_view_login.xml");
//                mapContent.put("mine_view_me.xml", "mine_de_view_me.xml");
//                mapContent.put("mine_view_mobile_login.xml", "mine_de_view_mobile_login.xml");
////                mapContent.put("mine_view_msg.xml", "mine_de_view_msg_fir.xml");
//                mapContent.put("mine_view_msg_user.xml", "mine_de_view_msg_user.xml");
//                mapContent.put("mine_view_my_center.xml", "mine_de_view_my_center.xml");
//                mapContent.put("mine_view_privacy_policy.xml", "mine_de_view_privacy_policy.xml");
//                mapContent.put("mine_view_send_feedback.xml", "mine_de_view_send_feedback.xml");
//                mapContent.put("mine_view_sys_setting.xml", "mine_de_view_sys_setting.xml");
//
//                mapContent.put("color_home_navigation.xml", "color_home_de_navigation.xml");
//                mapContent.put("view_fragment_main.xml", "view_fragment_de_main.xml");
//                mapContent.put("view_fragment_me.xml", "view_fragment_de_me.xml");
//                mapContent.put("view_net_failure.xml", "view_de_net_failure.xml");
//                mapContent.put("view_web.xml", "view_de_web.xml");
//                mapContent.put("menu_navigation.xml", "de_menu_navigation.xml");
//
//
//                /*mapContent.clear();
//                mapContent.put("app_fragment_splash.xml", "app_fragment_de_splash_fir.xml");
//                mapContent.put("cl_view_kill_virus.xml", "cl_de_view_kill_virus_fir.xml");
//                mapContent.put("cl_view_voice.xml", "cl_de_view_voice_fir.xml");
//                mapContent.put("cl_view_wifi.xml", "cl_de_view_wifi_fir.xml");
//                mapContent.put("mine_view_msg.xml", "mine_de_view_msg_fir.xml");*/
//
//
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
//
//            }
//        });

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                HashMap<String, String> mapTxt = new HashMap<String, String>();
                mapTxt.put("GenericDialogDeStyle", "GenericDialogffdStyle");
                mapTxt.put("tab_name_de_tools", "tab_name_ffd_tools");
                mapTxt.put("tab_name_de_home", "tab_name_ffd_home");
                mapTxt.put("tab_name_de_me", "tab_name_ffd_me");
                mapTxt.put("click_de_retry", "click_ffd_retry");
//                mapTxt.put("net_disconnection", "net_de_disconnection_first");
                mapTxt.put("net_de_disconnection_desc", "net_ffd_disconnection_desc");

                mapTxt.put("DeLampLayout", "FfdLampLayout");
                mapTxt.put("StyleableDeTextView", "StyleableFfdTextView");
                mapTxt.put("text_de_optimization_app_speed", "text_ffd_optimization_app_speed");
                mapTxt.put("NavigationDeButtonStyle", "NavigationFfdButtonStyle");
                mapTxt.put("AppDeLightTheme", "AppFfdLightTheme");
                mapTxt.put("AppDeNormalDialogStyle", "AppFfdNormalDialogStyle");
                mapTxt.put("GeneralDeDialogStyle", "GeneralFfdDialogStyle");
//                mapTxt.put("DialogAnimationStyle", "DialogDeAnimationStyle");
                mapTxt.put("CustomDeAppBarLayoutStyle", "CustomFfdAppBarLayoutStyle");
                mapTxt.put("TopPromptDeDialogStyle", "TopPromptFfdDialogStyle");
                mapTxt.put("BottomDeDialogStyle", "BottomFfdDialogStyle");
                mapTxt.put("BottomDeDialogAnimationStyle", "BottomFfdDialogAnimationStyle");
                mapTxt.put("StubDeActivityStyle", "StubFfdActivityStyle");
                mapTxt.put("tip_de_reject_permission", "tip_ffd_reject_permission");
                mapTxt.put("DeBatteryStyle", "FfdBatteryStyle");
                mapTxt.put("PwdDeStyle", "PwdFfdStyle");
                mapTxt.put("LoadDeStyle", "LoadFfdStyle");
                mapTxt.put("tip_de_enter_mobile", "tip_ffd_enter_mobile");
                mapTxt.put("tip_de_enter_code", "tip_ffd_enter_code");
                mapTxt.put("send_sms_de_code", "send_sms_ffd_code");
                mapTxt.put("phone_number_de_login", "phone_number_ffd_login");
                mapTxt.put("abous_us_de", "abous_us_ffd");
                mapTxt.put("mobile_num_de_incorrect_format", "mobile_num_ffd_incorrect_format");
                mapTxt.put("code_incorrec_det_format", "code_incorrec_ffd_format");
                mapTxt.put("contact_infos_de", "contact_infos_ffd");
                mapTxt.put("click_right_de_to_upload", "click_right_ffd_to_upload");

             /*   mapTxt.clear();
                mapTxt.put("net_disconnection", "net_de_disconnection_first");
                mapTxt.put("DialogAnimationStyle", "DialogDeAnimationStyle");
             */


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
                fileMap.put("com.eastf.renset", "com.sonffd.setffd");
                fileMap.put("com.eastf.rencommon", "com.sonffd.ffdcommon");

                fileMap.put("com.desun.libsent", "com.sonffd.fflkin");
                fileMap.put("com.desun.shareper", "com.sonffd.share");
                fileMap.put("com.desun.module.self", "com.sonffd.mod.mine");


                fileMap.put("com.desun.sweep", "com.sonffd.appfdl");
                fileMap.put("com.gwncp.lib_ad", "com.sonffd.fdlprofit");
                fileMap.put("com.desun.assent", "com.sonffd.resfdl");
                fileMap.put("com.heng.reproduce_res", "com.sonffd.refdlres");
                fileMap.put("com.desun.shareper.clean", "com.sonffd.modf.fdlclea");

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
