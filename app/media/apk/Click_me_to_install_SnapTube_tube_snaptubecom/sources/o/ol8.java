package o;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
/* loaded from: classes4.dex */
public final class ol8 {
    public static final ol8 a = new ol8();
    public static int b;

    public static final int a() {
        Context a2 = a51.a();
        cr3.e(a2, "getContext()");
        return b(a2);
    }

    public static final int b(Context context) {
        int i = b;
        if (i != 0) {
            return i;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            cr3.e(packageInfo, "context.packageManager.g…xt.packageName, 0\n      )");
            int i2 = packageInfo.versionCode;
            b = i2;
            return i2;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        } catch (RuntimeException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public final boolean c(long j) {
        Context a2 = a51.a();
        cr3.e(a2, "getContext()");
        if (b(a2) > j) {
            return true;
        }
        return false;
    }
}
