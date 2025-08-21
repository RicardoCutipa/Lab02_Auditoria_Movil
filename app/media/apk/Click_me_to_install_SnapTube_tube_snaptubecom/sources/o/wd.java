package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.base.BaseApplication;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class wd {
    public static final int a;
    public static final int b;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a = (int) timeUnit.toMillis(5L);
        b = (int) timeUnit.toMillis(2L);
    }

    public static String a(String str, String... strArr) {
        return p(strArr) + str;
    }

    public static boolean b(String str) {
        SharedPreferences q = q();
        return q.getBoolean("/pre_init_sdk/" + str, true);
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        SharedPreferences q = q();
        return q.getBoolean("/preload_switch/" + str, false);
    }

    public static long d(String str) {
        return q().getInt(String.format("/selfbuild/%s/ad_video_log_position", str), 2000);
    }

    public static long e() {
        return q().getInt("/bannerad/close_timeout", 5000);
    }

    public static long f() {
        return q().getInt("/nativead/close_timeout", 5000);
    }

    public static int g(String str) {
        return Math.max(Math.max(q().getInt(a("ad_pos_full_screen_impression_interval", str), Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE), m()), 300);
    }

    public static long h() {
        return q().getInt("/selfbuild/adx_banner/impression_timeout", a);
    }

    public static long i() {
        return q().getInt("/selfbuild/adx_banner/impression_valid_time", b);
    }

    public static String j() {
        return q().getString("/selfbuild/adx_banner/mraid_regex", "[^a-zA-Z0-9]mraid\\.js[^a-zA-Z0-9]");
    }

    public static String k() {
        return q().getString("/selfbuild/applist_whitelist", "com.google.android.youtube,com.google.android.apps.youtube.music,com.google.android.vending,com.google.android.music,planet.music.reader.pro.player,com.huawei.himovie,com.huawei.hwvplayer,com.musicplayer.galaxymusicplayer,com.sec.android.app.music,com.google.android.apps.youtube.mango");
    }

    public static Set l() {
        String string = q().getString("/ad_policy/browsers", "");
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(string)) {
            String[] split = string.split(RequestTimeModel.DELIMITER);
            if (split != null) {
                for (String str : split) {
                    hashSet.add(str);
                }
                return hashSet;
            }
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(string);
            return hashSet2;
        }
        return hashSet;
    }

    public static int m() {
        return Math.max(q().getInt("/global/full_screen_impression_interval", Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE), 300);
    }

    public static int n(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        SharedPreferences q = q();
        return q.getInt("/" + str + "/min_valid_impression_duration", -1);
    }

    public static int o(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        SharedPreferences q = q();
        return q.getInt("/" + str + "/min_valid_impression_area_percentage", -1);
    }

    public static String p(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            StringBuilder sb = new StringBuilder("/");
            for (String str : strArr) {
                sb.append(str);
                sb.append("/");
            }
            return sb.toString();
        }
        return "";
    }

    public static SharedPreferences q() {
        return BaseApplication.d().getSharedPreferences(PubnativeAdModel.PREF_NAME, 0);
    }

    public static int r() {
        return q().getInt("/selfbuild/skip_debug_index", -1);
    }

    public static int s(String str) {
        return q().getInt(String.format("/%s/auto_close_duration", str), 0);
    }

    public static boolean t(String str) {
        return q().getBoolean(String.format("/%s/full_screen_clickable", str), false);
    }

    public static boolean u(String str) {
        return q().getBoolean(String.format("/selfbuild/%s/ad_video_loop_play", str), true);
    }

    public static boolean v(String str) {
        return q().getBoolean(String.format("/selfbuild/%s/ad_video_volume_mute", str), true);
    }

    public static boolean w(String str) {
        return q().getBoolean(a("enabled", str), true);
    }

    public static boolean x(String str) {
        String string = q().getString("/selfbuild/adx_banner/impression_url_regex", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                return Pattern.matches(string, str);
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }
}
