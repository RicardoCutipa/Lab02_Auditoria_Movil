package o;

import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public class pe6 {
    public Class a;
    public String b;
    public boolean c;
    public Method d;
    public Class[] e;

    public pe6(Class cls, String str, Class... clsArr) {
        if (cls != null && str != null && str.length() != 0) {
            this.a = cls;
            this.b = str;
            this.e = clsArr;
            return;
        }
        throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
    }

    public synchronized Object a(Object obj, boolean z, Object... objArr) {
        c();
        Method method = this.d;
        if (method == null) {
            if (z) {
                hj4.e("ReflectFiled", "Field %s is no exists", this.b);
                return null;
            }
            throw new NoSuchFieldException("Method " + this.b + " is not exists.");
        }
        return method.invoke(obj, objArr);
    }

    public synchronized Object b(Object obj, Object... objArr) {
        return a(obj, false, objArr);
    }

    public final synchronized void c() {
        if (this.c) {
            return;
        }
        for (Class cls = this.a; cls != null; cls = cls.getSuperclass()) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(this.b, this.e);
                declaredMethod.setAccessible(true);
                this.d = declaredMethod;
                break;
            } catch (Exception unused) {
            }
        }
        this.c = true;
    }
}
