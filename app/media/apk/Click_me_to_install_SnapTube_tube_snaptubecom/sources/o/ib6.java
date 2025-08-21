package o;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
/* loaded from: classes2.dex */
public abstract class ib6 {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public Object a(String str, Object... objArr) {
        return b(null, str, objArr);
    }

    public Object b(hb6 hb6Var, String str, Object... objArr) {
        kb6 a2;
        Class[] b2;
        Object[] objArr2 = null;
        if (objArr == null) {
            a2 = null;
        } else {
            a2 = kb6.a(objArr);
        }
        if (a2 == null) {
            b2 = null;
        } else {
            b2 = a2.b();
        }
        if (a2 != null) {
            objArr2 = a2.c();
        }
        return e(hb6Var, str, b2).invoke(d(), objArr2);
    }

    public Field c(hb6 hb6Var, String str) {
        if (hb6Var == null) {
            hb6Var = f();
        }
        String str2 = hb6Var.j() + "." + str;
        HashMap hashMap = b;
        Field field = (Field) hashMap.get(str2);
        if (field == null) {
            if (!hashMap.containsKey(str2)) {
                try {
                    field = hb6Var.i().getDeclaredField(str);
                    field.setAccessible(true);
                    hashMap.put(str2, field);
                } catch (Throwable th) {
                    b.put(str2, field);
                    throw th;
                }
            } else {
                throw new NoSuchFieldException(str2);
            }
        }
        return field;
    }

    public abstract Object d();

    public Method e(hb6 hb6Var, String str, Class... clsArr) {
        if (hb6Var == null) {
            hb6Var = f();
        }
        String str2 = hb6Var.j() + "." + str + "(" + kb6.d(clsArr) + ")";
        HashMap hashMap = a;
        Method method = (Method) hashMap.get(str2);
        if (method == null) {
            if (!hashMap.containsKey(str2)) {
                try {
                    method = hb6Var.i().getDeclaredMethod(str, clsArr);
                    method.setAccessible(true);
                    hashMap.put(str2, method);
                } catch (Throwable th) {
                    a.put(str2, method);
                    throw th;
                }
            } else {
                throw new NoSuchMethodException(str2);
            }
        }
        return method;
    }

    public abstract hb6 f();

    public Object g(String str) {
        return h(null, str);
    }

    public Object h(hb6 hb6Var, String str) {
        return c(hb6Var, str).get(d());
    }
}
