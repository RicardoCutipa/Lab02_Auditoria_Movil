package o;

import android.content.Context;
import android.os.Build;
import com.snaptube.ad.guardian.GuardianManager;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class l02 {
    public static c05 a = null;
    public static int b = 10;
    public static int c = 10;
    public static int d = 10;
    public static int e = 10;

    public static void a() {
        c05 c05Var = a;
        if (c05Var != null) {
            c05Var.Zd();
        }
    }

    public static void b(Context context) {
        k02.a(context);
        if (Build.VERSION.SDK_INT < 23) {
            zz1.a();
        }
    }

    public static void c(c05 c05Var) {
        a = c05Var;
    }

    public static void d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            b = jSONObject.optInt("splash", 10);
            c = jSONObject.optInt("reward", 10);
            d = jSONObject.optInt(GuardianManager.BRAND, 10);
            int optInt = jSONObject.optInt("other", 10);
            e = optInt;
            if (b < 0) {
                b = 10;
            }
            if (c < 0) {
                c = 10;
            }
            if (d < 0) {
                d = 10;
            }
            if (optInt < 0) {
                e = 10;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static int e() {
        return b;
    }

    public static int f() {
        return d;
    }

    public static int g() {
        return c;
    }

    public static int h() {
        return e;
    }
}
