package o;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
/* loaded from: classes3.dex */
public class n53 {
    public static boolean a() {
        if (ax5.b() > 74200000) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        return n("is_fb_more_format_support");
    }

    public static boolean c() {
        return n("is_hls_query_bug_fixed");
    }

    public static boolean d() {
        return n("is_ins_mock_mp3_support");
    }

    public static boolean e() {
        return n("is_ins_multi_format_support");
    }

    public static boolean f() {
        if (ax5.b() > 7070000) {
            return true;
        }
        return false;
    }

    public static boolean g() {
        return n("is_photo_music_support");
    }

    public static boolean h() {
        return n("is_photo_video_support");
    }

    public static boolean i() {
        return n("is_tt_prefer_no_wm");
    }

    public static boolean j() {
        return n("is_tiktok_url_spacial_char_fixed");
    }

    public static boolean k() {
        return n("is_ytb_live_support");
    }

    public static boolean l() {
        return n("is_ytb_post_support");
    }

    public static boolean m() {
        return n("is_ytb_sabr_support");
    }

    public static boolean n(String str) {
        ApplicationInfo applicationInfo;
        PackageManager.ApplicationInfoFlags of;
        Context a = ax5.a();
        if (a == null) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                PackageManager packageManager = a.getPackageManager();
                String packageName = a.getPackageName();
                of = PackageManager.ApplicationInfoFlags.of(128L);
                applicationInfo = packageManager.getApplicationInfo(packageName, of);
            } else {
                applicationInfo = a.getPackageManager().getApplicationInfo(a.getPackageName(), 128);
            }
            return applicationInfo.metaData.getBoolean(str);
        } catch (Throwable unused) {
            return false;
        }
    }
}
