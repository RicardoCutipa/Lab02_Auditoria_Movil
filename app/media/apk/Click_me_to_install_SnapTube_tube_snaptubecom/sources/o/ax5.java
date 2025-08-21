package o;

import android.content.Context;
/* loaded from: classes3.dex */
public class ax5 {
    public static int a;
    public static Context b;

    public static Context a() {
        return b;
    }

    public static int b() {
        return c(b);
    }

    public static int c(Context context) {
        int i = a;
        if (i != 0) {
            return i;
        }
        try {
            int i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            a = i2;
            return i2;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public static void d(Context context) {
        if (context == null) {
            return;
        }
        b = context;
    }
}
