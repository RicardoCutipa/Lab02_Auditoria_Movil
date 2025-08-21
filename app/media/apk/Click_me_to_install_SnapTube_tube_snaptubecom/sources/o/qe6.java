package o;

import android.os.Build;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public class qe6 {
    public static Object a(Class cls, String str, Object obj) {
        return new oe6(cls, str).a(obj);
    }

    public static Object b(Class cls, String str, Object obj, Object... objArr) {
        return new pe6(cls, str, new Class[0]).b(obj, objArr);
    }

    public static Method c(Object obj, String str, Class... clsArr) {
        boolean z;
        if (Build.VERSION.SDK_INT <= 29) {
            z = true;
        } else {
            z = false;
        }
        return d(obj, z, str, clsArr);
    }

    public static Method d(Object obj, boolean z, String str, Class... clsArr) {
        if (z) {
            try {
                Method method = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class).invoke(obj.getClass(), str, clsArr);
                method.setAccessible(true);
                return method;
            } catch (Exception e) {
                hj4.b("Matrix.ReflectUtils", e.toString() + "isHard=%s\n%s", Boolean.TRUE, ij4.f(e));
                return null;
            }
        }
        try {
            Method declaredMethod = obj.getClass().getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception e2) {
            hj4.b("Matrix.ReflectUtils", e2.toString() + "isHard=%s\n%s", Boolean.FALSE, ij4.f(e2));
            return null;
        }
    }
}
