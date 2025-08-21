package e1;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static Boolean f1181a;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f1182b;

    /* renamed from: c  reason: collision with root package name */
    public static Boolean f1183c;

    @TargetApi(26)
    public static boolean a(Context context) {
        boolean z5;
        PackageManager packageManager = context.getPackageManager();
        if (f1181a == null) {
            f1181a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (f1181a.booleanValue()) {
            if (Build.VERSION.SDK_INT >= 24) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                if (f1182b == null) {
                    f1182b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
                }
                if (!f1182b.booleanValue() || e.a()) {
                }
            }
            return true;
        }
        return false;
    }
}
