package o;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
/* loaded from: classes.dex */
public abstract class yk5 {
    public static final String a = gb4.f("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z) {
        int i;
        Object obj;
        String str = "disabled";
        try {
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, cls.getName());
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i, 1);
            gb4 c = gb4.c();
            String str2 = a;
            String name = cls.getName();
            if (!z) {
                obj = "disabled";
            } else {
                obj = "enabled";
            }
            c.a(str2, String.format("%s %s", name, obj), new Throwable[0]);
        } catch (Exception e) {
            gb4 c2 = gb4.c();
            String str3 = a;
            String name2 = cls.getName();
            if (z) {
                str = "enabled";
            }
            c2.a(str3, String.format("%s could not be %s", name2, str), e);
        }
    }
}
