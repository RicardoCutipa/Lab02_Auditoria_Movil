package o;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* loaded from: classes.dex */
public abstract class vs {
    public static final ConcurrentMap a = new ConcurrentHashMap();

    public static PackageInfo a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    public static String b(PackageInfo packageInfo) {
        if (packageInfo != null) {
            return String.valueOf(packageInfo.versionCode);
        }
        return UUID.randomUUID().toString();
    }

    public static yx3 c(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap concurrentMap = a;
        yx3 yx3Var = (yx3) concurrentMap.get(packageName);
        if (yx3Var == null) {
            yx3 d = d(context);
            yx3 yx3Var2 = (yx3) concurrentMap.putIfAbsent(packageName, d);
            if (yx3Var2 != null) {
                return yx3Var2;
            }
            return d;
        }
        return yx3Var;
    }

    public static yx3 d(Context context) {
        return new tc5(b(a(context)));
    }
}
