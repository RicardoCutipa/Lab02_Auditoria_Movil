package e1;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class h {
    public static boolean a(Context context, int i6) {
        boolean z5;
        g1.b a6 = g1.c.a(context);
        a6.getClass();
        try {
            ((AppOpsManager) a6.f1484a.getSystemService("appops")).checkPackage(i6, "com.google.android.gms");
            z5 = true;
        } catch (SecurityException unused) {
            z5 = false;
        }
        if (!z5) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
            x0.j a7 = x0.j.a(context);
            a7.getClass();
            if (packageInfo == null) {
                return false;
            }
            if (!x0.j.d(packageInfo, false)) {
                if (!x0.j.d(packageInfo, true)) {
                    return false;
                }
                if (!x0.i.a(a7.f4655a)) {
                    Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused2) {
            Log.isLoggable("UidVerifier", 3);
            return false;
        }
    }
}
