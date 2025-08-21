package o;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.YB;
import java.io.File;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class bj9 {
    public static Context a = null;
    public static String b = null;
    public static boolean c = false;
    public static YB d = null;
    public static int e = 1;
    public static boolean f = false;

    public static Context a() {
        return a;
    }

    public static void b(int i) {
        e = i;
    }

    public static void c(Context context, String str) {
        a = context;
        b = str;
    }

    public static void d(YB yb) {
        d = yb;
    }

    public static void e(boolean z) {
        c = z;
    }

    public static String f() {
        if (TextUtils.isEmpty(b)) {
            try {
                File file = new File(a().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                b = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return b;
    }

    public static YB g() {
        if (d == null) {
            YB.EW ew = new YB.EW("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            d = ew.EW(10000L, timeUnit).NP(10000L, timeUnit).lc(10000L, timeUnit).EW();
        }
        return d;
    }

    public static int h() {
        return e;
    }

    public static boolean i() {
        return c;
    }

    public static boolean j() {
        return f;
    }
}
