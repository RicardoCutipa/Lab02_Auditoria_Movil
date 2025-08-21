package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.notification.CleanNotification;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class xp0 {
    public static SharedPreferences c;
    public static List f;
    public static List g;
    public static boolean h;
    public static final long a = TimeUnit.MINUTES.toMillis(5);
    public static boolean b = true;
    public static final Set d = new HashSet(2);
    public static final Set e = new HashSet(2);

    /* loaded from: classes2.dex */
    public static class a {
        public static final long a = TimeUnit.DAYS.toMillis(1);

        public static long a() {
            return 209715200L;
        }

        public static int b() {
            return 20;
        }

        public static int c() {
            return 9;
        }

        public static int d() {
            return 5;
        }

        public static long e() {
            return 524288000L;
        }

        public static long f() {
            return 1073741824L;
        }

        public static long g() {
            return xp0.v().getLong("key.last_home_settings_page_show_time", 0L);
        }

        public static int h() {
            return 50;
        }

        public static int i() {
            return 30;
        }

        public static long j() {
            return 60L;
        }

        public static long k() {
            return 1073741824L;
        }

        public static boolean l() {
            if (System.currentTimeMillis() - g() >= 300000) {
                return true;
            }
            return false;
        }

        public static void m() {
            xp0.v().edit().putLong("key.status_page_last_report_time", System.currentTimeMillis()).apply();
        }

        public static void n(long j) {
            xp0.v().edit().putLong("key.last_home_settings_page_show_time", j).apply();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public static long a() {
            return xp0.v().getLong("key_last_photo_clean_time", 0L);
        }

        public static int b() {
            return 30;
        }

        public static boolean c() {
            if (Math.abs(System.currentTimeMillis() - CleanModule.SCAN_PHOTO.getLastBackgroundScanTime()) > TimeUnit.HOURS.toMillis(24L)) {
                return true;
            }
            return false;
        }

        public static boolean d() {
            if (a() > 0 && System.currentTimeMillis() - a() <= TimeUnit.MINUTES.toMillis(5L)) {
                return false;
            }
            return true;
        }

        public static void e(long j) {
            xp0.v().edit().putLong("key_last_photo_clean_time", j).apply();
        }
    }

    /* loaded from: classes2.dex */
    public static class c {
        public static boolean a(String str) {
            if (Math.abs(System.currentTimeMillis() - g(str)) >= 28800000) {
                return true;
            }
            return false;
        }

        public static void b() {
            l("clean_battery_saver", "");
        }

        public static void c() {
            l("clean_boost", "");
        }

        public static long d() {
            return 1800000L;
        }

        public static long e(String str) {
            SharedPreferences v = xp0.v();
            return v.getLong("key.toolbar_last_data_fill_time_" + str, 0L);
        }

        public static String f(String str) {
            SharedPreferences v = xp0.v();
            return v.getString("key.toolbar_last_display_str_" + str, "");
        }

        public static long g(String str) {
            SharedPreferences v = xp0.v();
            return v.getLong("key.toolbar_last_highlight_display_time_" + str, 0L);
        }

        public static String h() {
            return xp0.v().getString("key.toolbar_last_high_light_function", "");
        }

        public static long i() {
            return 104857600L;
        }

        public static boolean j(String str) {
            if (Math.abs(System.currentTimeMillis() - e(str)) >= 1800000) {
                return true;
            }
            return false;
        }

        public static void k(String str) {
            SharedPreferences.Editor edit = xp0.v().edit();
            edit.putLong("key.toolbar_last_data_fill_time_" + str, System.currentTimeMillis()).apply();
        }

        public static void l(String str, String str2) {
            SharedPreferences.Editor edit = xp0.v().edit();
            edit.putString("key.toolbar_last_display_str_" + str, str2).apply();
        }

        public static void m(String str) {
            SharedPreferences.Editor edit = xp0.v().edit();
            edit.putLong("key.toolbar_last_highlight_display_time_" + str, System.currentTimeMillis()).apply();
        }

        public static void n(String str) {
            xp0.v().edit().putString("key.toolbar_last_high_light_function", str).apply();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f = arrayList;
        arrayList.add("com.snaptube.premium");
        f.add("com.dywx.larkplayer");
        f.add("com.vstatus.premium");
        g = new ArrayList();
        h = false;
    }

    public static boolean A(CleanNotification cleanNotification) {
        return v().getBoolean(zq0.a("clean_notify_clicked_", cleanNotification), false);
    }

    public static void A0(long j) {
        v().edit().putLong("battery_end_exposure_last_time", j).apply();
    }

    public static boolean B() {
        return v().getBoolean("key.has_enter_app_manager", false);
    }

    public static void B0(long j) {
        v().edit().putLong("boost_end_exposure_last_time", j).apply();
    }

    public static boolean C() {
        return v().getBoolean("has_enter_clean_home", false);
    }

    public static void C0(long j) {
        v().edit().putLong("file_exposure_last_time", j).apply();
    }

    public static boolean D() {
        return h;
    }

    public static void D0(String str, long j) {
        SharedPreferences.Editor edit = v().edit();
        edit.putLong("last_pre_scan_time_for_scan" + str, j).apply();
    }

    public static void E(CleanNotification cleanNotification) {
        int d2 = d(cleanNotification);
        if (d2 < Integer.MAX_VALUE) {
            d2++;
        }
        SharedPreferences.Editor edit = v().edit();
        edit.putInt("clean_notify_total_count_" + cleanNotification.name().toLowerCase(), d2).apply();
    }

    public static void E0(long j) {
        v().edit().putLong("last_scan_app_list_time", j).apply();
    }

    public static boolean F() {
        return v().getBoolean("is_explore_or_clean_page_when_click", true);
    }

    public static void F0() {
        v().edit().putLong("key.last_show_large_file_notification_timestamp", System.currentTimeMillis()).apply();
    }

    public static boolean G() {
        if (v().getInt("show_seldom_notify_count", 0) != 0) {
            return false;
        }
        return true;
    }

    public static void G0(long j) {
        v().edit().putLong("no_permission_card_show_last_time", j).apply();
        J0(v().getInt("no_permission_card_show_count", 0) + 1);
    }

    public static boolean H() {
        return v().getBoolean("enable_uninstall_clean_dialog", true);
    }

    public static void H0(long j) {
        v().edit().putLong("whats_app_exposure_last_time", j).apply();
    }

    public static boolean I(long j) {
        if (e() + j < System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    public static void I0() {
        v().edit().putLong("key.show_large_file_clean_timestamp", System.currentTimeMillis()).apply();
    }

    public static boolean J() {
        if (System.currentTimeMillis() - l() > 300000) {
            return true;
        }
        return false;
    }

    public static void J0(int i) {
        v().edit().putInt("no_permission_card_show_count", i).apply();
    }

    public static boolean K() {
        if (System.currentTimeMillis() - CleanModule.SCAN_JUNK.getLastBackgroundScanTime() > q()) {
            return true;
        }
        return false;
    }

    public static void K0(String str) {
        v().edit().putString("key_toolbar_notification_open_from", str).apply();
    }

    public static boolean L() {
        if (System.currentTimeMillis() - n() > t()) {
            return true;
        }
        return false;
    }

    public static boolean M(String str) {
        if (System.currentTimeMillis() - o(str) > TimeUnit.MINUTES.toMillis(5L)) {
            return true;
        }
        return false;
    }

    public static boolean N() {
        if (System.currentTimeMillis() - v().getLong("app_manager_exposure_last_time", 0L) >= a) {
            return true;
        }
        return false;
    }

    public static boolean O() {
        if (System.currentTimeMillis() - v().getLong("battery_end_exposure_last_time", 0L) >= a) {
            return true;
        }
        return false;
    }

    public static boolean P() {
        if (System.currentTimeMillis() - v().getLong("boost_end_exposure_last_time", 0L) >= a) {
            return true;
        }
        return false;
    }

    public static boolean Q() {
        if (System.currentTimeMillis() - v().getLong("file_exposure_last_time", 0L) >= a) {
            return true;
        }
        return false;
    }

    public static boolean R(String str) {
        if (f(str) < w()) {
            return true;
        }
        return false;
    }

    public static boolean S() {
        if (System.currentTimeMillis() - v().getLong("key.show_large_file_clean_timestamp", 0L) >= a) {
            return true;
        }
        return false;
    }

    public static boolean T() {
        if (System.currentTimeMillis() - v().getLong("no_permission_card_show_last_time", 0L) < TimeUnit.DAYS.toMillis(1L) || v().getInt("no_permission_card_show_count", 0) >= 3) {
            return false;
        }
        return true;
    }

    public static boolean U() {
        return GlobalConfig.isForcePermissionDialog();
    }

    public static boolean V() {
        return v().getBoolean("need_show_retry_download_desc", false);
    }

    public static boolean W() {
        if (System.currentTimeMillis() - v().getLong("whats_app_exposure_last_time", 0L) >= a) {
            return true;
        }
        return false;
    }

    public static void X() {
        v().edit().putLong("myfiles_whatsapp_expose_time", 0L).apply();
    }

    public static void Y(long j, long j2) {
        SharedPreferences.Editor edit = v().edit();
        edit.putString("app_manage_scan_cache_info", j + File.separator + j2).apply();
    }

    public static void Z() {
        v().edit().putLong("clean_time", System.currentTimeMillis()).apply();
    }

    public static void a() {
        v().edit().putInt("show_seldom_notify_count", v().getInt("show_seldom_notify_count", 0) + 1).apply();
    }

    public static void a0() {
        v().edit().putLong("enter_app_manager_page_time", System.currentTimeMillis()).apply();
    }

    public static List b() {
        return g;
    }

    public static void b0(long j, long j2) {
        SharedPreferences.Editor edit = v().edit();
        edit.putString("file_scan_cache_info", j + File.separator + j2).apply();
    }

    public static long[] c() {
        long[] jArr = null;
        String string = v().getString("app_manage_scan_cache_info", null);
        if (!TextUtils.isEmpty(string)) {
            String str = File.separator;
            if (string.contains(str)) {
                String[] split = string.split(str);
                jArr = new long[split.length];
                for (int i = 0; i < split.length; i++) {
                    jArr[i] = lc5.e(split[i]);
                }
            }
        }
        return jArr;
    }

    public static void c0(Set set) {
        Set j = j();
        HashSet hashSet = new HashSet();
        hashSet.addAll(j);
        hashSet.addAll(set);
        v().edit().putStringSet("has_show_seldom_app_names", hashSet).apply();
    }

    public static int d(CleanNotification cleanNotification) {
        SharedPreferences v = v();
        return v.getInt("clean_notify_total_count_" + cleanNotification.name().toLowerCase(), 0);
    }

    public static synchronized void d0(Boolean bool) {
        synchronized (xp0.class) {
            v().edit().putBoolean("last_is_foreground_scan", bool.booleanValue()).apply();
        }
    }

    public static long e() {
        return v().getLong("clean_time", 0L);
    }

    public static void e0(long j) {
        v().edit().putLong("large_file_scan_cache_info", j).apply();
    }

    public static long f(String str) {
        SharedPreferences v = v();
        return v.getLong("show_insufficient_storage_clean_dialog_current_count_" + str, 0L);
    }

    public static void f0(int i) {
        v().edit().putInt("key_is_large_file_size", i).apply();
    }

    public static int g() {
        return v().getInt("enter_clean_count", 0);
    }

    public static void g0(long j) {
        v().edit().putLong("app_boost_value_for_scan", j).apply();
    }

    public static long[] h() {
        long[] jArr = null;
        String string = v().getString("file_scan_cache_info", null);
        if (!TextUtils.isEmpty(string)) {
            String str = File.separator;
            if (string.contains(str)) {
                String[] split = string.split(str);
                jArr = new long[split.length];
                for (int i = 0; i < split.length; i++) {
                    jArr[i] = lc5.e(split[i]);
                }
            }
        }
        return jArr;
    }

    public static void h0(long j) {
        v().edit().putLong("key_last_clean_battery_time", j).apply();
    }

    public static List i() {
        return f;
    }

    public static void i0(long j) {
        v().edit().putLong("last_phone_boost_time", j).apply();
    }

    public static Set j() {
        return v().getStringSet("has_show_seldom_app_names", Collections.emptySet());
    }

    public static void j0(int i) {
        v().edit().putInt("max_scan_active_time", i).apply();
    }

    public static long k() {
        return v().getLong("app_boost_value_for_scan", 0L);
    }

    public static void k0(int i) {
        v().edit().putInt("max_scan_foreground_active_time", i).apply();
    }

    public static long l() {
        return v().getLong("key_last_clean_battery_time", 0L);
    }

    public static void l0(boolean z) {
        v().edit().putBoolean("need_show_retry_download_desc", z).apply();
    }

    public static long m() {
        return v().getLong("enter_app_manager_page_time", 0L);
    }

    public static void m0(int i) {
        v().edit().putInt("phone_boost_interval_time", i).apply();
    }

    public static long n() {
        return v().getLong("last_phone_boost_time", 0L);
    }

    public static void n0(int i) {
        v().edit().putInt("key_safe_box_red_dot_count", i).apply();
    }

    public static long o(String str) {
        SharedPreferences v = v();
        return v.getLong("last_pre_scan_time_for_scan" + str, 0L);
    }

    public static void o0(int i) {
        v().edit().putInt("scan_service_interval_time", i).apply();
    }

    public static long p() {
        return v().getLong("key.last_show_large_file_notification_timestamp", 0L);
    }

    public static void p0(int i) {
        v().edit().putInt("new_show_insufficient_storage_clean_dialog_count", i).apply();
    }

    public static int q() {
        return v().getInt("max_scan_foreground_active_time", 300000);
    }

    public static void q0(boolean z) {
        v().edit().putBoolean("enable_uninstall_clean_dialog", z).apply();
    }

    public static int r() {
        return v().getInt("key_min_battery_level", 50);
    }

    public static void r0() {
        v().edit().putLong("wa_cleaner_expose_time", System.currentTimeMillis()).apply();
    }

    public static int s() {
        return v().getInt("key_min_boost_value", 60);
    }

    public static void s0(CleanNotification cleanNotification, boolean z) {
        v().edit().putBoolean(zq0.a("clean_notify_clicked_", cleanNotification), z);
    }

    public static int t() {
        return v().getInt("phone_boost_interval_time", 300000);
    }

    public static void t0(int i) {
        v().edit().putInt("enter_clean_count", i).apply();
    }

    public static int u() {
        return v().getInt("key_safe_box_red_dot_count", 0);
    }

    public static void u0(boolean z) {
        v().edit().putBoolean("is_explore_or_clean_page_when_click", z).apply();
    }

    public static SharedPreferences v() {
        if (c == null) {
            c = GlobalConfig.getAppContext().getSharedPreferences("clean_content_sp", 0);
        }
        return c;
    }

    public static void v0(boolean z) {
        v().edit().putBoolean("key.has_enter_app_manager", z).apply();
    }

    public static long w() {
        return v().getInt("new_show_insufficient_storage_clean_dialog_count", 1);
    }

    public static void w0(boolean z) {
        v().edit().putBoolean("has_enter_clean_home", z).apply();
    }

    public static long x() {
        return v().getLong("key.show_large_file_clean_timestamp", 0L);
    }

    public static void x0(boolean z) {
        v().edit().putBoolean("key_has_show_unforce_permission_dialog", z).apply();
    }

    public static String y() {
        return v().getString("key_toolbar_notification_open_from", "");
    }

    public static void y0(boolean z) {
        h = z;
    }

    public static long z() {
        return v().getLong("wa_cleaner_expose_time", 0L);
    }

    public static void z0(long j) {
        v().edit().putLong("app_manager_exposure_last_time", j).apply();
    }
}
