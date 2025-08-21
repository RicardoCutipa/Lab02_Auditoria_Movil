package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
/* loaded from: classes4.dex */
public class v27 {
    public static String a = "com.snaptube.premium.sensor";
    public static SharedPreferences b = null;
    public static String c = "key_migrate";
    public static String d;
    public static String e;

    public static boolean a(String str, boolean z) {
        if (!Config.x3() && !f()) {
            return Config.c0().getBoolean(str, z);
        }
        return d().getBoolean(str, z);
    }

    public static String b() {
        String S4;
        if (TextUtils.isEmpty(d)) {
            String e2 = e("first_channel", "");
            d = e2;
            if (TextUtils.isEmpty(e2)) {
                if (fm.N(PhoenixApplication.y())) {
                    S4 = "tube_apk_share";
                } else {
                    S4 = Config.S4(PhoenixApplication.y());
                }
                d = S4;
                e = S4;
                i("first_channel", S4);
            }
        }
        return d;
    }

    public static long c(String str, long j) {
        if (!Config.x3() && !f()) {
            return Config.c0().getLong(str, j);
        }
        return d().getLong(str, j);
    }

    public static synchronized SharedPreferences d() {
        SharedPreferences sharedPreferences;
        synchronized (v27.class) {
            try {
                if (b == null) {
                    b = PhoenixApplication.y().getSharedPreferences(a, 0);
                }
                sharedPreferences = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }

    public static String e(String str, String str2) {
        if (!Config.x3() && !f()) {
            return Config.c0().getString(str, str2);
        }
        return d().getString(str, str2);
    }

    public static boolean f() {
        return d().getBoolean(c, false);
    }

    public static void g(String str, boolean z) {
        if (!Config.x3() && !f()) {
            Config.c0().edit().putBoolean(str, z).apply();
        } else {
            d().edit().putBoolean(str, z).apply();
        }
    }

    public static void h(String str, long j) {
        if (!Config.x3() && !f()) {
            Config.c0().edit().putLong(str, j).apply();
        } else {
            d().edit().putLong(str, j).apply();
        }
    }

    public static void i(String str, String str2) {
        if (!Config.x3() && !f()) {
            Config.c0().edit().putString(str, str2).apply();
        } else {
            d().edit().putString(str, str2).apply();
        }
    }

    public static void j() {
        d().edit().putBoolean(c, true).apply();
    }
}
