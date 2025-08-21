package o;

import java.lang.reflect.Field;
/* loaded from: classes4.dex */
public class oe6 {
    public Class a;
    public String b;
    public boolean c;
    public Field d;

    public oe6(Class cls, String str) {
        if (cls != null && str != null && str.length() != 0) {
            this.a = cls;
            this.b = str;
            return;
        }
        throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
    }

    public synchronized Object a(Object obj) {
        return b(false, obj);
    }

    public synchronized Object b(boolean z, Object obj) {
        c();
        Field field = this.d;
        if (field == null) {
            if (z) {
                hj4.e("ReflectFiled", String.format("Field %s is no exists.", this.b), new Object[0]);
                return null;
            }
            throw new NoSuchFieldException();
        }
        try {
            return field.get(obj);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException("unable to cast object");
        }
    }

    public final synchronized void c() {
        if (this.c) {
            return;
        }
        for (Class cls = this.a; cls != null; cls = cls.getSuperclass()) {
            try {
                Field declaredField = cls.getDeclaredField(this.b);
                declaredField.setAccessible(true);
                this.d = declaredField;
                break;
            } catch (Exception unused) {
            }
        }
        this.c = true;
    }
}
