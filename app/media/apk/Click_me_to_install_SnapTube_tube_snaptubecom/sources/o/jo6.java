package o;

import android.content.SharedPreferences;
import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes3.dex */
public class jo6 {
    public static of2 a = new of2();

    public static int a() {
        return a.g();
    }

    public static int b() {
        return 5;
    }

    public static boolean c() {
        if (m() && p().getBoolean("key.enable_slog_check", true)) {
            return true;
        }
        return false;
    }

    public static boolean d() {
        if (a.l() && a.b()) {
            return true;
        }
        return false;
    }

    public static boolean e() {
        if (m() && a.m()) {
            return true;
        }
        return false;
    }

    public static boolean f() {
        if (e() && a.c()) {
            return true;
        }
        return false;
    }

    public static boolean g() {
        if (m() && a.n()) {
            return true;
        }
        return false;
    }

    public static boolean h() {
        if (g() && a.d()) {
            return true;
        }
        return false;
    }

    public static boolean i() {
        if (m() && a.o()) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        if (i() && a.e()) {
            return true;
        }
        return false;
    }

    public static boolean k() {
        if (m() && p().getBoolean("key.enable_slog_record", true)) {
            return true;
        }
        return false;
    }

    public static boolean l() {
        if (m() && p().getBoolean("key.enable_slog_report", true)) {
            return true;
        }
        return false;
    }

    public static boolean m() {
        return p().getBoolean("key.enable_slog", true);
    }

    public static int n() {
        return a.h();
    }

    public static int o() {
        return a.i();
    }

    public static SharedPreferences p() {
        return PhoenixApplication.y().getSharedPreferences("pref.switches", 0);
    }

    public static int q() {
        return a.j();
    }
}
