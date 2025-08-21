package o;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes3.dex */
public class po6 {
    public static Object a;
    public static Class b;
    public static Method c;

    public static void a(String str, String str2, Throwable th) {
        c();
        try {
            c.invoke(a, str, str2, th);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void b(String str, String str2, Throwable th) {
        a(str, str2, th);
    }

    public static void c() {
        Context a2;
        if ((a != null && b != null && c != null) || (a2 = nx5.a()) == null) {
            return;
        }
        try {
            Class<?> loadClass = a2.getClassLoader().loadClass("com.phoenix.slog.SnapTubeLogger");
            b = loadClass;
            Method declaredMethod = loadClass.getDeclaredMethod("sLogTracker", null);
            declaredMethod.setAccessible(true);
            a = declaredMethod.invoke(null, null);
            c = b.getDeclaredMethod("logYoutubeDataAdapterFail", String.class, String.class, Throwable.class);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }
}
