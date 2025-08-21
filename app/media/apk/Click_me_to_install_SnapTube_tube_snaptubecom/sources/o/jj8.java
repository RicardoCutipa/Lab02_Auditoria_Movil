package o;

import android.content.Context;
import android.content.pm.PackageManager;
/* loaded from: classes3.dex */
public class jj8 {
    public static int a;

    public static int a(Context context) {
        int i = a;
        if (i != 0) {
            return i;
        }
        try {
            int i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            a = i2;
            return i2;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }
}
