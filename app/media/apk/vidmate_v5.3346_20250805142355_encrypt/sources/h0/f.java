package h0;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
/* compiled from: PackageManagerHelper.java */
/* loaded from: classes.dex */
public final class f {
    static {
        x.h.b("PackageManagerHelper");
    }

    public static void a(Context context, Class<?> cls, boolean z5) {
        int i6;
        Object obj;
        String str = "enabled";
        try {
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, cls.getName());
            if (z5) {
                i6 = 1;
            } else {
                i6 = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i6, 1);
            x.h a6 = x.h.a();
            Object[] objArr = new Object[2];
            objArr[0] = cls.getName();
            if (z5) {
                obj = "enabled";
            } else {
                obj = "disabled";
            }
            objArr[1] = obj;
            String.format("%s %s", objArr);
            a6.getClass();
        } catch (Exception unused) {
            x.h a7 = x.h.a();
            Object[] objArr2 = new Object[2];
            objArr2[0] = cls.getName();
            if (!z5) {
                str = "disabled";
            }
            objArr2[1] = str;
            String.format("%s could not be %s", objArr2);
            a7.getClass();
        }
    }
}
