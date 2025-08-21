package com.snaptube.premium.configs;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Environment;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.common.util.GmsVersion;
import com.google.gson.reflect.TypeToken;
import com.phoenix.slog.SnapTubeLogger;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.downloader.data.DLGuideData;
import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
import com.snaptube.musicPlayer.PlayMode;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.activity.YoutubeVideoWebViewActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.download.StorageStatus$CleanEntranceType;
import com.snaptube.premium.fragment.moweb.moutils.SecondTabWebData;
import com.snaptube.premium.fragment.moweb.moutils.WebOuterJumpData;
import com.snaptube.premium.playback.window.PIPConfig;
import com.snaptube.premium.settings.LanguageListFragment;
import com.snaptube.premium.utils.BatchDownloadUtil;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.rpc.d;
import com.wandoujia.download.storage.DownloadRootDirStore;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.text.Regex;
import o.ac5;
import o.ai;
import o.ap7;
import o.cp5;
import o.d03;
import o.di2;
import o.fk5;
import o.fm;
import o.hq6;
import o.jd3;
import o.nb6;
import o.ng4;
import o.nh7;
import o.rz3;
import o.sb2;
import o.vv7;
import o.x06;
import o.x21;
/* loaded from: classes4.dex */
public class Config {
    public static SharedPreferences b;
    public static SharedPreferences c;
    public static Boolean s;
    public static final String a = x21.a.a("back#door.add_debug#_param_in##_request");
    public static String d = null;
    public static String e = null;
    public static String f = null;
    public static String g = null;
    public static boolean h = false;
    public static String i = "USER_TICKETS";
    public static String j = "first_use_video_subscribe";
    public static Class k = ExploreActivity.class;
    public static boolean l = true;
    public static boolean m = true;
    public static String n = "https://www.snaptube.in/_sites-page/index.html";

    /* renamed from: o  reason: collision with root package name */
    public static boolean f426o = true;
    public static boolean p = true;
    public static Boolean q = null;
    public static final int r = (int) TimeUnit.HOURS.toMinutes(12);
    public static long t = 0;
    public static boolean u = false;
    public static boolean v = true;
    public static boolean w = true;
    public static int x = -1;
    public static boolean y = false;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface APP_GUIDE_KEYS {
    }

    public static int A() {
        return i1().getInt("key.collection_ads_video_page_size", 6);
    }

    public static int A0() {
        return c0().getInt("key_copy_version_code ", -1);
    }

    public static int A1() {
        return GlobalConfig.getGenericSharedPrefs().getInt("key.record_version_code", 0);
    }

    public static String A2() {
        return c0().getString(GlobalConfig.KEY_LANGUAGE_CODE_YOUTUBE, LanguageListFragment.c3().getLanguage());
    }

    public static boolean A3() {
        return c0().getBoolean("key.has_guide_login_a", false);
    }

    public static boolean A4() {
        return m1().getBoolean("key.enable_upgrade_feedback_faq", false);
    }

    public static void A5(long j2) {
        c0().edit().putLong("first_launch_app_time", j2).apply();
    }

    public static void A6(String str, int i2) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putInt("key_successful_install_count_" + str, i2).apply();
    }

    public static String B() {
        return l1("key.web_configured_user_agent", null);
    }

    public static String B0() {
        return c0().getString("key_copy_file_name", null);
    }

    public static long B1() {
        return i1().getInt("key.retry_check_plugin_duration", 1) * 3600000;
    }

    public static String B2() {
        return l1("key.youtube_home_web_url", null);
    }

    public static boolean B3(boolean z) {
        return m1().getBoolean("key.is_hot_splash_ads_enabled", z);
    }

    public static boolean B4() {
        return m1().getBoolean("key.pop_upgrade_dialog_directly", true);
    }

    public static void B5() {
        SharedPreferences.Editor edit = c0().edit();
        edit.putBoolean("key.has_guide_login_a", true);
        Y6(edit);
    }

    public static void B6(int i2) {
        c0().edit().putInt("key.unread_task_finish_count", i2).apply();
    }

    public static String C() {
        return c0().getString("KEY_LOCATION_CODE", "");
    }

    public static long C0() {
        long D0 = D0();
        if (D0 == 0) {
            return 0L;
        }
        return (long) Math.ceil((System.currentTimeMillis() - D0) / 8.64E7d);
    }

    public static long C1(String str) {
        SharedPreferences c0 = c0();
        return c0.getLong("KEY_HOST_BACK_OFF_PREFIX_" + str, 0L);
    }

    public static String C2() {
        return i1().getString("key.youtube_music_channel_url", "https://www.youtube.com/channel/UC-9-kyTW8ZkZNDHQJ6FgpwQ/featured");
    }

    public static boolean C3() {
        return m1().getBoolean("key.is_ignore_profile_date_limit_enabled", true);
    }

    public static boolean C4() {
        return m1().getBoolean("key.enable_download_quick_mode", true);
    }

    public static void C5() {
        c5("key.has_scan_download_media", true);
    }

    public static void C6(boolean z) {
        c0().edit().putBoolean("KEY_USE_DEFAULT_LANGUAGE", z).apply();
    }

    public static int D() {
        return c0().getInt("CRASH_COUNT", 0);
    }

    public static long D0() {
        return c0().getLong("key.last_guide_time_b", 0L);
    }

    public static long D1(String str) {
        return c0().getLong(g2(str), 0L);
    }

    public static String D2() {
        return l1("key.ytb_video_details_web_url", null);
    }

    public static boolean D3() {
        return m1().getBoolean("key.is_webview_ignore_ssl_error", true);
    }

    public static boolean D4() {
        return m1().getBoolean("key.use_legacy_insufficient_storage_solution", false);
    }

    public static void D5() {
        c0().edit().putBoolean("has_show_launch_guide_743", true).apply();
    }

    public static void D6(boolean z) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putBoolean("USER_EXTERNAL_STORAGE_FOR_CACHE", z);
        Y6(edit);
    }

    public static String E() {
        return VideoWebViewActivity.class.getSimpleName() + "|" + YoutubeVideoWebViewActivity.class.getSimpleName();
    }

    public static String E0() {
        return c0().getString("last_online_audia_media_id", "");
    }

    public static int E1() {
        return i1().getInt("key.scan_service_interval_time", 43200000);
    }

    public static int E2() {
        return i1().getInt("key.ytb_batch_download_size", 5000);
    }

    public static boolean E3() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.is_immersive_hash_tag_list_enabled", true);
    }

    public static boolean E4() {
        return m1().getBoolean("key.enable_use_build_in_search_plugin", false);
    }

    public static void E5(boolean z, boolean z2) {
        String str;
        if (z) {
            str = "KEY_VIDEO_PLAYER_USED";
        } else {
            str = "KEY_MUSIC_PLAYER_USED";
        }
        SharedPreferences.Editor edit = c0().edit();
        edit.putBoolean(str, z2);
        Y6(edit);
    }

    public static void E6(boolean z) {
        c0().edit().putBoolean("KEY_USER_MOBILE_NET_DOWN_FFMPEG_PLUGIN_ENABLE", z).apply();
    }

    public static int F() {
        return i1().getInt("key.default_converting_count", 3);
    }

    public static String F0() {
        return c0().getString("key_last_playing_music_id", "");
    }

    public static String F1() {
        if (f426o) {
            return Z0("KEY_SEARCH_HINT");
        }
        return null;
    }

    public static boolean F2() {
        if (c0().getInt("key_has_fetched_plugin_info_successfully_vc", 0) != 74550110) {
            return false;
        }
        return true;
    }

    public static boolean F3() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.is_immersive_playback_enabled", true);
    }

    public static boolean F4() {
        return c0().getBoolean("KEY_USER_MOBILE_NET_DOWN_FFMPEG_PLUGIN_ENABLE", false);
    }

    public static void F5() {
        c0().edit().putBoolean("has_insert_default_sites", true).apply();
    }

    public static void F6(boolean z) {
        c0().edit().putBoolean("KEY_USER_WINDOW_PERMISSION_SWITCH", z).apply();
    }

    public static int G() {
        return i1().getInt("key.default_downloading_count", 2);
    }

    public static long G0() {
        return c0().getLong("key.click_push_notification_time_millis", 0L);
    }

    public static int G1() {
        return i1().getInt("key.search_tab_response_cache_expired_minutes", 1440);
    }

    public static boolean G2(boolean z) {
        String str;
        if (z) {
            str = "KEY_VIDEO_PLAYER_USED";
        } else {
            str = "KEY_MUSIC_PLAYER_USED";
        }
        return c0().getBoolean(str, false);
    }

    public static boolean G3() {
        return m1().getBoolean("key.is_ins_extract_by_local", true);
    }

    public static boolean G4() {
        return m1().getBoolean("key.video_cover_write_enabled", true);
    }

    public static void G5(String str) {
        c0().edit().putString(GlobalConfig.KEY_LANGUAGE_CODE, str).apply();
    }

    public static void G6(long j2) {
        c0().edit().putLong("key.vip_no_ad_success_time_millis", j2).apply();
    }

    public static boolean H() {
        return c0().getBoolean("KEY_DETAIL_AUTO_PLAY", true);
    }

    public static String H0() {
        return c0().getString("last_report_copylink_url", "");
    }

    public static String H1() {
        return l1("key.search_video_web_url", null);
    }

    public static boolean H2() {
        return c0().getBoolean("has_insert_default_sites", false);
    }

    public static boolean H3() {
        return m1().getBoolean("key.is_instagram_native_search_enabled", true);
    }

    public static boolean H4() {
        return m1().getBoolean("key.video_nav_2_webview_enabled", false);
    }

    public static void H5(long j2) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putLong("key_last_apk_install_time", j2);
        Y6(edit);
    }

    public static void H6(int i2) {
        PhoenixApplication.y().getSharedPreferences("pref.switches", 0).edit().putInt("key_webm_crash_count", i2).apply();
    }

    public static int I() {
        return i1().getInt("key.download_extract_timeout_in_seconds", 120);
    }

    public static long I0() {
        return c0().getLong("key_last_scan_media_store_time", -1L);
    }

    public static SecondTabWebData I1() {
        String l1 = l1("key.second_tab_web", null);
        if (TextUtils.isEmpty(l1)) {
            return null;
        }
        try {
            return (SecondTabWebData) d03.b(l1, SecondTabWebData.class);
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging(e2);
            return null;
        }
    }

    public static boolean I2() {
        return c0().getBoolean("key.has_play_feed_video_on_first_launch", false);
    }

    public static boolean I3() {
        return m1().getBoolean("key.instagram_webview_reload_enable", true);
    }

    public static boolean I4() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.ytb_webview_search_enable", false);
    }

    public static void I5(int i2) {
        c0().edit().putInt("key_last_apk_install_version", i2).apply();
    }

    public static void I6(boolean z) {
        y = z;
    }

    public static long J() {
        return i1().getLong("key.download_outside_reward_request_time_out", 3L);
    }

    public static long J0() {
        return c0().getLong("key.click_send_time_millis", 0L);
    }

    public static String J1() {
        return b(y1(), GlobalConfig.CONTENT_DIRS[GlobalConfig.ContentDir.NEW_SECRET.ordinal()]);
    }

    public static boolean J2() {
        return b0("key.has_scan_download_media", false);
    }

    public static boolean J3() {
        return m1().getBoolean("key.is_intercept_web_search_result", true);
    }

    public static boolean J4() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.intercept_youtube_webview_video", false);
    }

    public static void J5(long j2) {
        c0().edit().putLong("last_app_start_time", j2).apply();
    }

    public static void J6(boolean z) {
        c0().edit().putBoolean("key.key_should_show_wa_permission_dialog", z).apply();
    }

    public static String K() {
        return DownloadRootDirStore.a.e();
    }

    public static long K0() {
        return c0().getLong("key.latest_song_silent_download_mills", 0L);
    }

    public static String K1() {
        return b(z1(), GlobalConfig.CONTENT_DIRS[GlobalConfig.ContentDir.NEW_SECRET.ordinal()]);
    }

    public static boolean K2() {
        return b0("key.has_show_download_all_guide", false);
    }

    public static boolean K3() {
        return m1().getBoolean("key.intercept_youtube_web_playlist", true);
    }

    public static boolean K4() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("youtube_webview_playlist_batch_download_enabled", true);
    }

    public static void K5(long j2) {
        c0().edit().putLong("key.last_ask_open_push", j2).apply();
    }

    public static void K6(boolean z) {
        c0().edit().putBoolean("key.key_should_show_wa_refresh_tip", z).apply();
    }

    public static long L() {
        return c0().getLong("key_download_speed_limit", -1L);
    }

    public static String L0() {
        return c0().getString("latest_download_url", "");
    }

    public static String L1() {
        return l1("key.sensor_sample", null);
    }

    public static boolean L2() {
        return c0().getBoolean("has_show_launch_guide_743", false);
    }

    public static boolean L3() {
        return m1().getBoolean("key.intercept_youtube_web_search", true);
    }

    public static boolean L4() {
        return m1().getBoolean("key.youtube_50k_mp3_enable", false);
    }

    public static void L5(long j2, boolean z) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putLong("key_last_check_plugin_info_time", j2);
        edit.putBoolean("key_last_check_plugin_info_result", z);
        if (z) {
            edit.putInt("key_has_fetched_plugin_info_successfully_vc", 74550110);
        }
        Y6(edit);
    }

    public static void L6(boolean z) {
        c0().edit().putBoolean("key.should_show_wa_status_anim", z).apply();
    }

    public static DLGuideData M() {
        try {
            return (DLGuideData) d03.b(l1("key.downloader_guide_data_v2", null), DLGuideData.class);
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging(e2);
            return null;
        }
    }

    public static int M0() {
        return c0().getInt("KEY_LAUNCH_COUNT", 0);
    }

    public static String M1(String str) {
        return l1("sensor_analytic_configure_server", str);
    }

    public static boolean M2() {
        return c0().getBoolean("key.spf_scanned", false);
    }

    public static boolean M3() {
        return m1().getBoolean("key.intercept_youtube_web_video_detail", true);
    }

    public static boolean M4() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return true;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.youtube_format_webm_audio_enable", true);
    }

    public static void M5(String str) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putString("key_copy_last_apk_from", str);
        Y6(edit);
    }

    public static void M6(int i2) {
        c0().edit().putInt("wifi_download_thread", i2).apply();
    }

    public static int N() {
        return i1().getInt("key.enable_tls_max_version", 22);
    }

    public static String N0() {
        return c0().getString("KEY_LOGGED_FIRST_LAUNCH_VERSION", null);
    }

    public static String N1(String str) {
        return l1("sensor_analytic_server", str);
    }

    public static boolean N2() {
        return c0().getBoolean("KEY_HAS_WINDOW_PERMISSION", true);
    }

    public static boolean N3() {
        return c0().getBoolean("key_last_check_plugin_info_result", false);
    }

    public static boolean N4() {
        return !TextUtils.isEmpty(B2());
    }

    public static void N5(String str) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putString("key_copy_last_apk_position_source", str);
        Y6(edit);
    }

    public static void N6(boolean z) {
        c0().edit().putBoolean("KEY_HAS_WINDOW_PERMISSION", z).apply();
    }

    public static String O() {
        String string = c0().getString("root_dir", null);
        if (TextUtils.isEmpty(string)) {
            return Q2();
        }
        return string;
    }

    public static String O0() {
        return c0().getString("KEY_LOGGED_SECOND_LAUNCH_VERSION", null);
    }

    public static String O1() {
        return c0().getString("KEY_SERVER_LOCATION_CODE", "");
    }

    public static long O2() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.hot_start_refresh_interval", 0) * 60 * 1000;
    }

    public static boolean O3() {
        return m1().getBoolean("key.is_livechat_enabled_in_clean", true);
    }

    public static boolean O4() {
        return m1().getBoolean("key.youtube_mock_256k_mp3_enable", false);
    }

    public static void O5(String str) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putString("key_copy_file_name", str);
        Y6(edit);
    }

    public static void O6(String str) {
        c0().edit().putString(GlobalConfig.KEY_YOUTUBE_EX_LANGUAGE, str).apply();
    }

    public static String P() {
        return i1().getString("key.faq_article_id_new_feature", "");
    }

    public static int P0() {
        return i1().getInt("key.max_clean_scan_active_time", GmsVersion.VERSION_PARMESAN);
    }

    public static String P1(String str) {
        return l1("key.share_audio_link_subtitle", str);
    }

    public static long P2() {
        long S;
        synchronized (Config.class) {
            S = S() + 1;
            SharedPreferences.Editor edit = c0().edit();
            edit.putLong("finished_task_count", S);
            Y6(edit);
        }
        return S;
    }

    public static boolean P3() {
        return m1().getBoolean("key.is_livechat_enabled_in_me", true);
    }

    public static boolean P4() {
        return m1().getBoolean("key.youtube_mock_320k_mp3_enable", false);
    }

    public static void P5(long j2) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putLong("key_copy_size ", j2);
        Y6(edit);
    }

    public static void P6(String str) {
        c0().edit().putString(GlobalConfig.KEY_LANGUAGE_CODE_YOUTUBE, str).apply();
    }

    public static String Q() {
        return c0().getString("key.feedback_extract_failed_url", "");
    }

    public static int Q0() {
        return i1().getInt("key.max_scan_foreground_time", 300000);
    }

    public static String Q1(String str) {
        return l1("key.share_video_link_subtitle", str);
    }

    public static String Q2() {
        String b2 = b(y1(), GlobalConfig.CONTENT_DIRS[GlobalConfig.ContentDir.DOWNLOAD.ordinal()]);
        if (!TextUtils.isEmpty(b2)) {
            DownloadRootDirStore.a.w(b2);
        }
        return b2;
    }

    public static boolean Q3() {
        return m1().getBoolean("key.is_livechat_enabled_in_vault", true);
    }

    public static boolean Q4() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return true;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.ytb_region_search_keyboard_enable", true);
    }

    public static void Q5(long j2) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putLong("key_copy_time ", j2);
        Y6(edit);
    }

    public static boolean Q6() {
        return c0().getBoolean(a, false);
    }

    public static int R() {
        return i1().getInt("key.files_tip_max_junk", 500);
    }

    public static String[] R0() {
        String string = PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.miui_bitmap_crash_class", null);
        if (TextUtils.isEmpty(string)) {
            return cp5.e;
        }
        return string.split("\\|");
    }

    public static SharedPreferences R1(String str) {
        return PhoenixApplication.y().getSharedPreferences(str, 0);
    }

    public static void R2() {
        SharedPreferences c0 = c0();
        if (!c0.getBoolean("DOWNLOAD_DIR_RESET", false)) {
            Q2();
            c0.edit().putBoolean("DOWNLOAD_DIR_RESET", true).apply();
        }
        k();
    }

    public static boolean R3() {
        return c0().getBoolean("KEY_LOCKER_MUSIC_PLAYER_ENABLED", true);
    }

    public static boolean R4() {
        return !TextUtils.isEmpty(D2());
    }

    public static void R5(int i2) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putInt("key_copy_version_code ", i2);
        Y6(edit);
    }

    public static boolean R6() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.download_infomobi_plugin", false);
    }

    public static long S() {
        return c0().getLong("finished_task_count", 0L);
    }

    public static PlayMode S0() {
        return PlayMode.fromInt(c0().getInt("key_music_play_mode", PlayMode.DEFAULT_PLAY_MODE.getCode()));
    }

    public static String S1() {
        return i1().getString("key.social_config", null);
    }

    public static boolean S2() {
        return c0().getBoolean("key.enable_ad", true);
    }

    public static boolean S3() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.mars_daemon_enable", false);
    }

    public static String S4(Context context) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("channel.mf")));
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                jd3.b(bufferedReader);
                return "debug-for-local";
            }
            jd3.b(bufferedReader);
            return readLine;
        } catch (Exception e3) {
            e = e3;
            bufferedReader2 = bufferedReader;
            ProductionEnv.debugLog("Config", e.getMessage());
            jd3.b(bufferedReader2);
            return "debug-for-local";
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            jd3.b(bufferedReader2);
            throw th;
        }
    }

    public static void S5() {
        SharedPreferences.Editor edit = c0().edit();
        edit.putLong("key.last_guide_time_b", System.currentTimeMillis());
        Y6(edit);
    }

    public static boolean S6() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.ignore_gms_crash", true);
    }

    public static synchronized String T() {
        String str;
        String S4;
        synchronized (Config.class) {
            try {
                if (TextUtils.isEmpty(d)) {
                    SharedPreferences c0 = c0();
                    String string = c0.getString("first_channel", "");
                    d = string;
                    if (TextUtils.isEmpty(string)) {
                        if (fm.N(PhoenixApplication.y())) {
                            S4 = "tube_apk_share";
                        } else {
                            S4 = S4(PhoenixApplication.y());
                        }
                        d = S4;
                        e = S4;
                        Y6(c0.edit().putString("first_channel", d));
                    }
                }
                str = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static long T0() {
        return i1().getInt("key.next_check_plugin_duration", 2) * 3600000;
    }

    public static String T1() {
        return i1().getString("key.social_guide_config", null);
    }

    public static boolean T2() {
        return m1().getBoolean("key.is_animeflv_extract_by_local", false);
    }

    public static boolean T3() {
        return c0().getBoolean("is_mini_bar_hide_by_local_play", false);
    }

    public static boolean T4() {
        return c0().getBoolean("key.key_should_show_wa_permission_dialog", true);
    }

    public static void T5(String str) {
        String E0 = E0();
        if (TextUtils.isEmpty(str) || !TextUtils.equals(str, E0)) {
            f5(0L, 0L);
        }
        c0().edit().putString("last_online_audia_media_id", str).apply();
    }

    public static boolean T6() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.ignore_miui_bitmap_crash", true);
    }

    public static long U() {
        long V = V();
        if (V == 0) {
            return 0L;
        }
        return (long) Math.ceil((System.currentTimeMillis() - V) / (TimeUnit.DAYS.toMillis(1L) * 1.0d));
    }

    public static int U0() {
        return c0().getInt("KEY_NO_WINDOW_PERMISSION_PLAY_COUNT", Integer.MAX_VALUE);
    }

    public static String U1(String str) {
        return i1().getString(str, nh7.g.a(str));
    }

    public static boolean U2() {
        return m1().getBoolean("key.app_deep_link_enabled", true);
    }

    public static Boolean U3() {
        return Boolean.valueOf(c0().getBoolean("is_mini_bar_show", false));
    }

    public static boolean U4() {
        return c0().getBoolean("key.should_show_wa_status_anim", false);
    }

    public static void U5(String str) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putString("key_last_playing_music_id", str);
        Y6(edit);
    }

    public static boolean U6() {
        return m1().getBoolean("key.should_load_search_plugin_in_main_activity", true);
    }

    public static long V() {
        return c0().getLong("first_launch_app_time", 0L);
    }

    public static String V0() {
        return l1("key.no_fatal_sample", null);
    }

    public static String V1() {
        return c0().getString("key_speeddial_version", "");
    }

    public static boolean V2(String str) {
        SharedPreferences c0 = c0();
        return c0.getBoolean("key.app_guide_tnb_share_close" + str, false);
    }

    public static boolean V3() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.enable_minify_btn", false);
    }

    public static boolean V4() {
        return m1().getBoolean("key.should_song_silent_download", false);
    }

    public static void V5(long j2) {
        c0().edit().putLong("key.click_push_notification_time_millis", j2).apply();
    }

    public static boolean V6() {
        return m1().getBoolean("key.should_remove_outdated_upgrade_apk_file", true);
    }

    public static long W() {
        return c0().getLong("auto_follow_snaptube", 0L);
    }

    public static int W0() {
        return i1().getInt("key.notification_timeout_in_minutes", 480);
    }

    public static int W1(String str) {
        SharedPreferences c0 = c0();
        return c0.getInt("key_successful_install_count_" + str, 0);
    }

    public static boolean W2() {
        return m1().getBoolean("key.is_app_installed_receiver_dynamic_enabled", true);
    }

    public static boolean W3() {
        boolean z;
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext != null) {
            z = appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.mobile_net_down_ffmpeg_plugin_enable", true);
        } else {
            z = true;
        }
        if (!z && !F4()) {
            return false;
        }
        return true;
    }

    public static boolean W4() {
        if (vv7.P(GlobalConfig.getAppContext()) != c0().getInt("key.current_version_code", -1)) {
            return true;
        }
        return false;
    }

    public static void W5(String str) {
        c0().edit().putString("last_report_copylink_url", str).apply();
    }

    public static boolean W6() {
        if (i3()) {
            ProductionEnv.debugLog("Config", "can`t show push permission as disable the feature");
            return false;
        } else if (!j4()) {
            ProductionEnv.debugLog("Config", "request push permission as have no permission");
            return true;
        } else {
            GlobalConfig.getAppContext();
            if (ac5.h()) {
                return false;
            }
            ProductionEnv.debugLog("Config", "request push permission as download channel disable");
            return true;
        }
    }

    public static int X() {
        return i1().getInt("key.gp_link_extras_fetch_interval", 900000);
    }

    public static long X0() {
        return c0().getLong("online_music_last_position", 0L);
    }

    public static String X1() {
        String str = null;
        long j2 = 0;
        for (String str2 : ap7.n().l()) {
            long y2 = di2.y(str2);
            if (j2 < y2) {
                str = str2;
                j2 = y2;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            return b(str, GlobalConfig.CONTENT_DIRS[GlobalConfig.ContentDir.DOWNLOAD.ordinal()]);
        }
        return str;
    }

    public static boolean X2() {
        return m1().getBoolean("key.enable_append_install_version_on_utm", true);
    }

    public static boolean X3() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return true;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.judge_space_before_convert_enable", true);
    }

    public static void X4() {
        c0();
        a1();
    }

    public static void X5(long j2) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putLong("key_last_scan_media_store_time", j2);
        Y6(edit);
    }

    public static boolean X6() {
        if (!j4()) {
            ProductionEnv.debugLog("Config", "request push permission as have no permission");
            return true;
        }
        GlobalConfig.getAppContext();
        if (!ac5.j()) {
            ProductionEnv.debugLog("Config", "request push permission as general channel disable");
            return true;
        }
        return false;
    }

    public static String Y() {
        return i1().getString("key.gp_link_extras_url", "");
    }

    public static int Y0() {
        return c0().getInt("online_music_waitting_for_exposure", 0);
    }

    public static int Y1() {
        return i1().getInt("key.super_strong_upgrade_md5_error_num", 2);
    }

    public static boolean Y2() {
        return m1().getBoolean("key.enable_append_udid_on_utm", true);
    }

    public static boolean Y3(Context context) {
        return false;
    }

    public static void Y4(long j2) {
        c0().edit().putLong("auto_follow_snaptube", j2).apply();
    }

    public static void Y5(long j2) {
        c0().edit().putLong("key.click_send_time_millis", j2).apply();
    }

    public static void Y6(SharedPreferences.Editor editor) {
        editor.apply();
    }

    public static String Z() {
        return l1("key.game_backup_online_url", null);
    }

    public static String Z0(String str) {
        return a1().getString(str, "");
    }

    public static int Z1() {
        return c0().getInt("key.switch_storage_junk_size_threshold_in_mb", 1024);
    }

    public static boolean Z2() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.disable_audio_256k_batch_download", false);
    }

    public static boolean Z3() {
        return m1().getBoolean("key.use_new_upgrade_popup_window", true);
    }

    public static boolean Z4() {
        return R1("pref.switches").getBoolean("key.refresh_on_back_pressed", false);
    }

    public static void Z5(long j2) {
        c0().edit().putLong("key.latest_song_silent_download_mills", j2).apply();
    }

    public static void Z6() {
        int i2 = c0().getInt("key.current_version_code", -1);
        if (!x3() && i2 == -1) {
            i2 = 0;
        }
        int P = vv7.P(GlobalConfig.getAppContext());
        SharedPreferences.Editor edit = c0().edit();
        edit.putInt("key.last_version_code", i2);
        edit.putInt("key.current_version_code", P);
        edit.apply();
    }

    public static void a() {
        b6(M0() + 1);
    }

    public static String a0() {
        return l1("key.game_launch_package_name", null);
    }

    public static synchronized SharedPreferences a1() {
        SharedPreferences sharedPreferences;
        synchronized (Config.class) {
            try {
                if (c == null) {
                    c = R1(fk5.b);
                }
                sharedPreferences = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }

    public static synchronized String a2() {
        String str;
        synchronized (Config.class) {
            try {
                if (f == null) {
                    SharedPreferences c0 = c0();
                    String string = c0.getString("utm_campaign", "");
                    f = string;
                    if (TextUtils.isEmpty(string)) {
                        String D = fm.D(PhoenixApplication.y());
                        if (!TextUtils.isEmpty(D)) {
                            f = D;
                            Y6(c0.edit().putString("utm_campaign", f));
                        }
                    }
                }
                str = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static boolean a3() {
        return m1().getBoolean("key.auto_switch_dir_when_no_enough_space_enabled", false);
    }

    public static boolean a4() {
        return m1().getBoolean("key.notification_direct_play_enabled", true);
    }

    public static void a5(String str) {
        c0().edit().remove(g2(str)).apply();
    }

    public static void a6(String str) {
        c0().edit().putString("latest_download_url", str).apply();
    }

    public static boolean a7() {
        return m1().getBoolean("key.use_lazy_load_mode_on_bottom_tab", true);
    }

    public static String b(String str, String str2) {
        File file = new File(new File(str, "/snaptube"), str2);
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
        } catch (Throwable th) {
            ProductionEnv.logException("CreateRootDieException", new Throwable("path:" + str + str2, th));
        }
        return file.getAbsolutePath();
    }

    public static boolean b0(String str, boolean z) {
        return c0().getBoolean(str, z);
    }

    public static String b1() {
        return i1().getString("key.outside_update_apk_url", "");
    }

    public static int b2() {
        return c0().getInt("key.unread_task_finish_count", 0);
    }

    public static boolean b3() {
        return m1().getBoolean("key.is_batch_download_subtile_enable", true);
    }

    public static boolean b4() {
        return c0().getBoolean(GlobalConfig.KEY_IS_OPEN_AD_TOAST_DEBUG, false);
    }

    public static void b5(StorageStatus$CleanEntranceType storageStatus$CleanEntranceType) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putLong("clean_entrance_last_shown_time_" + storageStatus$CleanEntranceType.name().toLowerCase(), System.currentTimeMillis()).apply();
    }

    public static void b6(int i2) {
        c0().edit().putInt("KEY_LAUNCH_COUNT", i2).apply();
    }

    public static boolean b7() {
        return m1().getBoolean("key.use_range_in_query_param", false);
    }

    public static boolean c() {
        return c0().getBoolean("KEY_CAN_SHOW_PERMISSION_DIALOG", true);
    }

    public static SharedPreferences c0() {
        if (b == null) {
            b = R1(fk5.a);
        }
        return b;
    }

    public static PIPConfig c1() {
        PIPConfig pIPConfig = null;
        try {
            pIPConfig = (PIPConfig) d03.b(l1("key.pip_play_config", null), PIPConfig.class);
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging(e2);
        }
        if (pIPConfig == null) {
            return new PIPConfig();
        }
        return pIPConfig;
    }

    public static int c2() {
        return i1().getInt("key.apk_not_download_upgrade_check_day", 7);
    }

    public static boolean c3() {
        return c0().getBoolean("key.is_campaign_extra_tracked", false);
    }

    public static boolean c4() {
        return m1().getBoolean("key.enable_open_website_in_search_result", false);
    }

    public static void c5(String str, boolean z) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putBoolean(str, z);
        Y6(edit);
    }

    public static void c6(boolean z) {
        c0().edit().putBoolean("is_local_play_hide_mini_bar", z).apply();
    }

    public static boolean d() {
        if (d4() && V4()) {
            return true;
        }
        return false;
    }

    public static String[] d0() {
        String string = PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.gms_crash_class", null);
        if (TextUtils.isEmpty(string)) {
            return cp5.d;
        }
        return string.split("\\|");
    }

    public static int d1() {
        return i1().getInt("key.phone_boost_interval_time", 300000);
    }

    public static int d2(Context context) {
        return i1().getInt("key.upgrade_check_interval", (int) TimeUnit.HOURS.toMillis(8L));
    }

    public static boolean d3() {
        return m1().getBoolean("key.check_allocatable_bytes_before_install", true);
    }

    public static boolean d4() {
        if (System.currentTimeMillis() - K0() > TimeUnit.HOURS.toMillis(i1().getInt("key.song_silence_download_interval", 168))) {
            return true;
        }
        return false;
    }

    public static void d5(int i2) {
        c0().edit().putInt("install_version_code", i2).apply();
    }

    public static void d6(boolean z) {
        c0().edit().putBoolean("KEY_LOCKER_MUSIC_PLAYER_ENABLED", z).apply();
    }

    public static boolean e() {
        File[] fileArr;
        File file = new File(K());
        if (!vv7.a0(file)) {
            return true;
        }
        String str = null;
        try {
            fileArr = ap7.k();
        } catch (NullPointerException | SecurityException e2) {
            e2.printStackTrace();
            fileArr = null;
        }
        if (fileArr != null && fileArr.length != 0) {
            String absolutePath = file.getAbsolutePath();
            long j2 = 0;
            for (File file2 : fileArr) {
                if (file2 != null && vv7.a0(file2)) {
                    String absolutePath2 = file2.getAbsolutePath();
                    if (TextUtils.equals(absolutePath, absolutePath2)) {
                        return true;
                    }
                    long y2 = di2.y(absolutePath2);
                    if (j2 < y2 && di2.d(file2)) {
                        str = absolutePath2;
                        j2 = y2;
                    }
                }
            }
            if (!TextUtils.isEmpty(str)) {
                u5(str);
                return true;
            }
        }
        return false;
    }

    public static int e0(int i2) {
        return k1("key.guide_apk_dir_max_size", i2);
    }

    public static int e1() {
        return i1().getInt("key.play_next_queue_max_count", 9999);
    }

    public static String e2() {
        return i1().getString("key.upgrade_popup_window_install_text", "");
    }

    public static boolean e3() {
        return m1().getBoolean("key.is_check_clip_service_enabled", true);
    }

    public static boolean e4() {
        return m1().getBoolean("key.is_pre_extract_reuse_enabled", true);
    }

    public static void e5(long j2) {
        c0().edit().putLong("key.last_app_uninstallsurvey_show_time", j2).apply();
    }

    public static void e6() {
        if (!TextUtils.isEmpty("7.45.0.74550110")) {
            c0().edit().putString("KEY_LOGGED_FIRST_LAUNCH_VERSION", "7.45.0.74550110").apply();
        }
    }

    public static boolean f() {
        return m1().getBoolean("key.check_is_family_safe_before_push", false);
    }

    public static int f0() {
        return i1().getInt("key.guide_max_apk_install_times", 99);
    }

    public static String f1() {
        String l1 = l1("key.policy_guide_url", hq6.c());
        return Uri.parse(l1).buildUpon().appendQueryParameter(GuardianManager.LANG, rz3.b(rz3.a()).getLanguage()).toString();
    }

    public static String f2() {
        return i1().getString("key.upgrade_popup_window_title", "");
    }

    public static boolean f3() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.clean_app_cache", true);
    }

    public static boolean f4() {
        return m1().getBoolean("key.enable_app_upgrade_download_in_wifi_prefer", false);
    }

    public static void f5(long j2, long j3) {
        if (j2 != 0 && !x06.a(j2, j3)) {
            c0().edit().putLong("online_music_last_position", j2).apply();
        } else {
            c0().edit().remove("online_music_last_position").apply();
        }
    }

    public static void f6() {
        if (!TextUtils.isEmpty("7.45.0.74550110")) {
            c0().edit().putString("KEY_LOGGED_SECOND_LAUNCH_VERSION", "7.45.0.74550110").apply();
        }
    }

    public static void g() {
        SharedPreferences.Editor edit = c0().edit();
        edit.putBoolean("key.feed_login_disable", true);
        Y6(edit);
    }

    public static String g0() {
        return l1("key.guide_youtube_login", "");
    }

    public static int g1() {
        return i1().getInt("key.poor_network_overlay_time_out", AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
    }

    public static String g2(String str) {
        try {
            str = ng4.e(str);
        } catch (NoSuchAlgorithmException e2) {
            SnapTubeLogger.e(e2);
        }
        return "KEY_URL_BACK_OFF_PREFIX_" + str;
    }

    public static boolean g3() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.clean_app_data", true);
    }

    public static boolean g4() {
        if (q == null) {
            q = Boolean.valueOf(h4());
        }
        return q.booleanValue();
    }

    public static void g5(int i2) {
        c0().edit().putInt("online_music_waitting_for_exposure", i2).apply();
    }

    public static void g6(boolean z) {
        c0().edit().putBoolean("is_mini_bar_hide_by_local_play", z).apply();
    }

    public static boolean h() {
        return c0().contains("USER_EXTERNAL_STORAGE_FOR_CACHE");
    }

    public static int h0() {
        return c0().getInt("install_version_code", -1);
    }

    public static String h1() {
        return c0().getString("key.copy_link_str", "");
    }

    public static boolean h2() {
        return c0().getBoolean("KEY_USE_DEFAULT_LANGUAGE", true);
    }

    public static boolean h3() {
        return "debug-for-local".equalsIgnoreCase(T());
    }

    public static boolean h4() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.preload_before_splash_ad_close", false);
    }

    public static void h5() {
        c0().edit().putBoolean("key.spf_scanned", true).apply();
    }

    public static void h6(boolean z) {
        c0().edit().putBoolean("is_mini_bar_show", z).apply();
    }

    public static boolean i() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.enable_report_night_mode_log", true);
    }

    public static boolean i0() {
        return i1().getBoolean("key.intercept_ad_url_guide", true);
    }

    public static SharedPreferences i1() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
    }

    public static boolean i2() {
        return c0().getBoolean("USER_EXTERNAL_STORAGE_FOR_CACHE", false);
    }

    public static boolean i3() {
        return b.getBoolean("key.not_show_push_permission_dialog_again", false);
    }

    public static boolean i4() {
        return m1().getBoolean("key.is_preload_task_stoppable", false);
    }

    public static void i5(String str) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putBoolean("key.app_guide_tnb_share_close" + str, true).apply();
    }

    public static void i6() {
        c0().edit().putBoolean("key.my_files_sub_action_or_multi_select_clicked", true).apply();
    }

    public static boolean j() {
        return m1().getBoolean("key.enable_video_play_in_background", false);
    }

    public static boolean j0() {
        return c0().getBoolean(sb2.c, false);
    }

    public static boolean j1(String str, boolean z) {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return z;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean(str, z);
    }

    public static boolean j2() {
        return j1("key.task_db_provider_enable", true);
    }

    public static boolean j3() {
        return c0().getBoolean("user_changed_download_dir", false);
    }

    public static boolean j4() {
        return NotificationManagerCompat.from(GlobalConfig.getAppContext()).areNotificationsEnabled();
    }

    public static void j5(String str) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putString("key_bookmark_version ", str);
        Y6(edit);
    }

    public static void j6(int i2) {
        c0().edit().putInt("KEY_NO_WINDOW_PERMISSION_PLAY_COUNT", i2).apply();
    }

    public static void k() {
        if (!ai.h()) {
            return;
        }
        SharedPreferences c0 = c0();
        if (c0.getBoolean("DOWNLOAD_DIR_SET_TO_MEDIA", false) || !e()) {
            return;
        }
        c0.edit().putBoolean("DOWNLOAD_DIR_SET_TO_MEDIA", true).apply();
    }

    public static String k0() {
        int i2 = c0().getInt(sb2.e, 0);
        if (i2 > 0) {
            return "ENABLE";
        }
        if (i2 < 0) {
            return "DISABLE";
        }
        return "UNKNOWN";
    }

    public static int k1(String str, int i2) {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return i2;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt(str, i2);
    }

    public static boolean k2() {
        return j1("key.whatsapp_gallery_enable", true);
    }

    public static boolean k3() {
        return m1().getBoolean("key.is_download_disk_extract_cache_enabled", true);
    }

    public static boolean k4() {
        return m1().getBoolean("key.is_resume_task_by_last_request_url_enabled", true);
    }

    public static void k5() {
        c0().edit().putBoolean("key.is_campaign_extra_tracked", true).apply();
    }

    public static void k6(boolean z) {
        c0().edit().putBoolean(GlobalConfig.KEY_IS_OPEN_AD_TOAST_DEBUG, z).apply();
    }

    public static boolean l() {
        return m1().getBoolean("key.force_youtube_push_preload_enable", true);
    }

    public static String l0() {
        return i1().getString("key.lp_official_url", "https://www.larkplayer.com");
    }

    public static String l1(String str, String str2) {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return str2;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString(str, str2);
    }

    public static boolean l2() {
        return c0().getBoolean("KEY_USER_WINDOW_PERMISSION_SWITCH", true);
    }

    public static boolean l3() {
        return m1().getBoolean("key.download_succ_share_enabled", false);
    }

    public static boolean l4() {
        return !TextUtils.isEmpty(H1());
    }

    public static void l5(boolean z) {
        c0().edit().putBoolean("KEY_CAN_SHOW_PERMISSION_DIALOG", z).apply();
    }

    public static void l6(boolean z) {
        c0().edit().putBoolean("key.has_play_feed_video_on_first_launch", z).apply();
    }

    public static Regex m() {
        try {
            return new Regex(l1("key.adult_website", ""));
        } catch (Exception unused) {
            return new Regex("https?://.*\\.(pornhub|xvideos|xnxx)\\..*");
        }
    }

    public static String m0() {
        return c0().getString(GlobalConfig.KEY_LANGUAGE_CODE, LanguageListFragment.c3().getLanguage());
    }

    public static SharedPreferences m1() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0);
    }

    public static int m2() {
        return i1().getInt("key.video_buffering_time_out", 7000);
    }

    public static boolean m3() {
        return m1().getBoolean("key.enable_back_action_for_upgrade", false);
    }

    public static boolean m4() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.is_server_region_enabled", true);
    }

    public static void m5(int i2) {
        c0().edit().putInt("data_download_thread", i2).apply();
    }

    public static void m6(String str) {
        c0().edit().putString("key.search_preset_word", str).apply();
    }

    public static String n(String str) {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString(str, "");
    }

    public static int n0() {
        return i1().getInt("key.is_large_file_size_limit", 10485760);
    }

    public static Map n1() {
        HashMap hashMap = new HashMap();
        String string = i1().getString("key.preload_ad_after_launch_millis", "");
        if (TextUtils.isEmpty(string)) {
            return hashMap;
        }
        try {
            hashMap.putAll((Map) d03.c(string, new TypeToken<Map<String, Integer>>() { // from class: com.snaptube.premium.configs.Config.1
            }.getType()));
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging("ParseJsonException", e2);
        }
        return hashMap;
    }

    public static String n2() {
        return l1("key.video_support_multi_download_regex", "");
    }

    public static boolean n3() {
        return m1().getBoolean("key.enable_correct_ytb_thumbnail_cover", true);
    }

    public static boolean n4() {
        return j1("key.share_use_config_image", false);
    }

    public static void n5(long j2) {
        c0().edit().putLong("last_check_apk_file_time", j2).apply();
    }

    public static void n6(String str) {
        c0().edit().putString("key.search_preset_word_action", str).apply();
    }

    public static String o() {
        return l1("key.audio_support_multi_download_regex", "https?://[^/]*(youtube.com|youtu.be).*");
    }

    public static String o0() {
        return c0().getString("key_copy_last_apk_from", null);
    }

    public static String o1() {
        return c0().getString("key.search_preset_word", null);
    }

    public static long o2() {
        return c0().getLong("key.vip_no_ad_success_time_millis", 0L);
    }

    public static boolean o3() {
        return m1().getBoolean("key.edit_music_meta_enable", false);
    }

    public static boolean o4() {
        return c0().getBoolean("KEY_SHOW_EXTRACT_AUDIO_DOT", true);
    }

    public static void o5(String str) {
        c0().edit().putString("key_check_config_trigger_tag", str).apply();
    }

    public static void o6(long j2) {
        c0().edit().putLong("key_previous_apk_install_time", j2).apply();
    }

    public static Set p() {
        return i1().getStringSet("key.batch_download_audio_formats", BatchDownloadUtil.a);
    }

    public static long p0() {
        return c0().getLong("key_last_apk_install_time", -1L);
    }

    public static String p1() {
        return c0().getString("key.search_preset_word_action", null);
    }

    public static int p2() {
        return k1("key.vip_switch_max_no_ad_buffer_seconds", (int) TimeUnit.DAYS.toSeconds(1L));
    }

    public static boolean p3() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return true;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.ffmpeg_cmd_log_enable", true);
    }

    public static boolean p4() {
        return m1().getBoolean("key.should_show_upgrade_second_dialog", false);
    }

    public static void p5(String str) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putString("KEY_LOCATION_CODE", str);
        Y6(edit);
    }

    public static void p6(int i2) {
        c0().edit().putInt("key_previous_apk_install_version", i2).apply();
    }

    public static int q() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("batch_download_size", 200);
    }

    public static int q0() {
        return c0().getInt("key_last_apk_install_version", -1);
    }

    public static boolean q1() {
        return j1("key.preview_whatsapp_share_enable", true);
    }

    public static int q2() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getInt("key_webm_crash_count", 0);
    }

    public static boolean q3() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return true;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.ffmpeg_combin_enable", true);
    }

    public static boolean q4() {
        return nb6.b();
    }

    public static void q5(int i2) {
        c0().edit().putInt("CRASH_COUNT", i2).apply();
    }

    public static void q6(String str) {
        c0().edit().putString("key_previous_apk_task_identity", str).apply();
    }

    public static String r() {
        return c0().getString("key_bookmark_version ", "");
    }

    public static long r0() {
        return c0().getLong("last_app_start_time", 0L);
    }

    public static long r1() {
        return c0().getLong("key_previous_apk_install_time", 0L);
    }

    public static int r2() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.webm_crash_max_log_count", 8);
    }

    public static boolean r3() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return true;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.ffmpeg_m4a_mp3_enable", true);
    }

    public static boolean r4() {
        return m1().getBoolean("key.is_social_guide_home_page_enabled", false);
    }

    public static void r5(String str) {
        c0().edit().putString("key.copy_link_str", str).apply();
    }

    public static void r6(int i2) {
        nb6.d(i2);
    }

    public static int s() {
        int i2 = x;
        if (i2 >= 0) {
            return i2;
        }
        synchronized (Config.class) {
            try {
                int i3 = x;
                if (i3 >= 0) {
                    return i3;
                }
                SharedPreferences c0 = c0();
                int i4 = c0.getInt("key_bucket_id", -1);
                if (i4 == -1) {
                    i4 = new Random(SystemClock.uptimeMillis()).nextInt(32);
                    c0.edit().putInt("key_bucket_id", i4).apply();
                }
                x = i4;
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static long s0() {
        return c0().getLong("key.last_app_uninstallsurvey_show_time", 0L);
    }

    public static int s1() {
        return c0().getInt("key_previous_apk_install_version", 0);
    }

    public static int s2() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.webm_crash_max_close_count", 20);
    }

    public static boolean s3() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return true;
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.ffmpeg_mp3_shine_enable", true);
    }

    public static boolean s4() {
        return m1().getBoolean("key.enable_spf", false);
    }

    public static void s5(boolean z) {
        c0().edit().putBoolean("KEY_DETAIL_AUTO_PLAY", z).apply();
    }

    public static void s6(int i2) {
        GlobalConfig.getGenericSharedPrefs().edit().putInt("key.record_version_code", i2).apply();
    }

    public static String t() {
        return l1("key.not_support_finish_activity_regex", E());
    }

    public static long t0() {
        return c0().getLong("key.last_ask_open_push", 0L);
    }

    public static String t1() {
        return c0().getString("key_previous_apk_task_identity", "");
    }

    public static WebOuterJumpData t2() {
        try {
            return (WebOuterJumpData) d03.b(l1("key.web_outer_jump_data", null), WebOuterJumpData.class);
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging(e2);
            return null;
        }
    }

    public static boolean t3() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.ffmpeg_task_block", false);
    }

    public static boolean t4() {
        return m1().getBoolean("key.switch_download_dir_when_retry_manual_enabled", false);
    }

    public static void t5(boolean z) {
        c0().edit().putBoolean("user_changed_download_dir", z).apply();
    }

    public static void t6(String str, long j2) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putLong("KEY_HOST_BACK_OFF_PREFIX_" + str, j2).apply();
    }

    public static int u() {
        return c0().getInt("data_download_thread", 2);
    }

    public static synchronized String u0() {
        String str;
        String S4;
        synchronized (Config.class) {
            try {
                if (TextUtils.isEmpty(e)) {
                    if (fm.N(PhoenixApplication.y())) {
                        S4 = "tube_apk_share";
                    } else {
                        S4 = S4(PhoenixApplication.y());
                    }
                    e = S4;
                }
                str = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static String u1() {
        return Uri.parse(hq6.e()).buildUpon().appendQueryParameter(GuardianManager.LANG, rz3.b(rz3.a()).getLanguage()).toString();
    }

    public static String u2() {
        return l1("key.web_search_result_url", "https://m.youtube.com/results?");
    }

    public static boolean u3() {
        return m1().getBoolean("key.is_facebook_native_search_enabled", true);
    }

    public static boolean u4() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getBoolean("key.is_sys_window_permission_log_enable", true);
    }

    public static void u5(String str) {
        DownloadRootDirStore.a.r(str);
    }

    public static void u6(String str, long j2) {
        c0().edit().putLong(g2(str), j2).apply();
    }

    public static String v() {
        return c0().getString("key_check_config_trigger_tag", "");
    }

    public static long v0() {
        return c0().getLong("last_check_apk_file_time", 0L);
    }

    public static int v1() {
        return i1().getInt("key.push_show_limit", 5);
    }

    public static String v2() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return "com.whatsapp.w4b";
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.whatsapp_business_package_name", "com.whatsapp.w4b");
    }

    public static boolean v3() {
        return m1().getBoolean("key.is_fb_extract_by_local", true);
    }

    public static boolean v4() {
        return m1().getBoolean("key.is_tiktok_native_search_enabled", true);
    }

    public static void v5(long j2) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putLong("key_download_speed_limit", j2);
        Y6(edit);
    }

    public static void v6(String str, boolean z) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putBoolean("key_semi_mandatory_enable_" + str, z).apply();
    }

    public static long w(StorageStatus$CleanEntranceType storageStatus$CleanEntranceType) {
        SharedPreferences c0 = c0();
        return c0.getLong("clean_entrance_last_shown_time_" + storageStatus$CleanEntranceType.name().toLowerCase(), -1L);
    }

    public static long w0() {
        return c0().getLong("key_last_check_plugin_info_time", -1L);
    }

    public static int w1() {
        return i1().getInt("key.push_show_limit_internal", 60);
    }

    public static String w2() {
        Context appContext = PluginContextUtil.getAppContext();
        if (appContext == null) {
            return "com.whatsapp";
        }
        return appContext.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.whatsapp_package_name", "com.whatsapp");
    }

    public static boolean w3() {
        return c0().getBoolean("key.first_add_audio_to_minibar", true);
    }

    public static boolean w4() {
        return m1().getBoolean("key.enable_transfer_plugin", false);
    }

    public static void w5(boolean z) {
        c0().edit().putBoolean("key.has_shown_feed_video_guide", z).apply();
    }

    public static void w6(String str) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putString("KEY_SERVER_LOCATION_CODE", str);
        Y6(edit);
    }

    public static long x(StorageStatus$CleanEntranceType storageStatus$CleanEntranceType) {
        SharedPreferences i1 = i1();
        return TimeUnit.MINUTES.toMillis(i1.getInt("key.clean_entrance_interval_" + storageStatus$CleanEntranceType.name().toLowerCase(), r));
    }

    public static String x0() {
        return c0().getString("key_copy_last_apk_position_source", null);
    }

    public static int x1() {
        return nb6.a();
    }

    public static int x2() {
        return c0().getInt("wifi_download_thread", d.n);
    }

    public static boolean x3() {
        Boolean bool = s;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean valueOf = Boolean.valueOf(c0().getBoolean("KEY_FIRST_LAUNCH", true));
        s = valueOf;
        if (valueOf.booleanValue()) {
            z5(false);
        }
        return s.booleanValue();
    }

    public static boolean x4() {
        return m1().getBoolean("key.is_twitter_extract_by_native", true);
    }

    public static void x5(String str) {
        c0().edit().putString("key.feedback_extract_failed_url", str).apply();
    }

    public static void x6(boolean z) {
        c5("key.has_show_download_all_guide", z);
    }

    public static int y() {
        return i1().getInt("key.new_clean_insufficient_dialog_total_count", 1);
    }

    public static long y0() {
        return c0().getLong("key_copy_size ", -1L);
    }

    public static String y1() {
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    public static String y2() {
        return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.ytb_webview_search_enable", "https://www.youtube.com/results?search_query=");
    }

    public static boolean y3() {
        return m1().getBoolean("key.focus_ad_in_choose_format", true);
    }

    public static boolean y4() {
        return j1("key.enable_uninstall_clean_dialog", true);
    }

    public static void y5(boolean z) {
        c0().edit().putBoolean("key.first_add_audio_to_minibar", z).apply();
    }

    public static void y6(boolean z) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putBoolean("KEY_SHOW_EXTRACT_AUDIO_DOT", z);
        Y6(edit);
    }

    public static int z() {
        return i1().getInt("key.new_clean_interval_time", 300000);
    }

    public static long z0() {
        return c0().getLong("key_copy_time ", -1L);
    }

    public static String z1() {
        if (ai.c()) {
            return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
        }
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    public static String z2() {
        return c0().getString(GlobalConfig.KEY_YOUTUBE_EX_LANGUAGE, "");
    }

    public static boolean z3() {
        return m1().getBoolean("key.download_force_guide_login", false);
    }

    public static boolean z4() {
        return m1().getBoolean("key.is_upgrade_enabled", true);
    }

    public static void z5(boolean z) {
        SharedPreferences.Editor edit = c0().edit();
        edit.putBoolean("KEY_FIRST_LAUNCH", z);
        Y6(edit);
    }

    public static void z6(boolean z) {
        m1().edit().putBoolean("key.show_me_red_point_on_tool", z).apply();
    }
}
