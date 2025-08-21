package me.weishu.reflection;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;
/* loaded from: classes5.dex */
public class Reflection {
    public static Object a;
    public static Method b;
    public static int c;
    public static int d;

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
                Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
                b = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
                a = ((Method) declaredMethod2.invoke(cls, "getRuntime", null)).invoke(null, null);
            } catch (Throwable th) {
                Log.e("Reflection", "reflect bootstrap failed:", th);
            }
        }
        c = -9999;
        d = -9999;
    }

    public static boolean a(String... strArr) {
        Method method;
        Object obj = a;
        if (obj != null && (method = b) != null) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean b() {
        return a("L");
    }

    public static int c(Context context) {
        if (Build.VERSION.SDK_INT < 28 || b()) {
            return 0;
        }
        return -21;
    }
}
