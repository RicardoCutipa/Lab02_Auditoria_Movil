package o;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
/* loaded from: classes2.dex */
public class hb6 extends ib6 {
    public static final HashMap f = new HashMap();
    public static final HashMap g = new HashMap();
    public String c;
    public Class d;
    public String e;

    public hb6(String str, ClassLoader classLoader) {
        Class<?> cls;
        if (str != null) {
            this.c = str;
            this.e = classLoader == null ? "NULL" : classLoader.toString();
            HashMap hashMap = f;
            Class<?> cls2 = (Class) hashMap.get(j());
            if (cls2 == null) {
                if (!hashMap.containsKey(j())) {
                    try {
                        if (classLoader == null) {
                            cls = Class.forName(str);
                        } else {
                            cls = Class.forName(str, true, classLoader);
                        }
                        cls2 = cls;
                        hashMap.put(j(), cls2);
                    } finally {
                        f.put(j(), cls2);
                    }
                } else {
                    throw new ClassNotFoundException(str);
                }
            }
            this.d = cls2;
            return;
        }
        throw new IllegalArgumentException("className can't be empty");
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Object b(hb6 hb6Var, String str, Object[] objArr) {
        return super.b(hb6Var, str, objArr);
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Field c(hb6 hb6Var, String str) {
        return super.c(hb6Var, str);
    }

    @Override // o.ib6
    public Object d() {
        return null;
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Method e(hb6 hb6Var, String str, Class[] clsArr) {
        return super.e(hb6Var, str, clsArr);
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Object h(hb6 hb6Var, String str) {
        return super.h(hb6Var, str);
    }

    public Class i() {
        return this.d;
    }

    public String j() {
        return this.e + "." + this.c;
    }

    public hb6(Class cls) {
        if (cls != null) {
            this.d = cls;
            this.c = cls.getName();
            this.e = cls.getClassLoader().toString();
            f.put(j(), cls);
            return;
        }
        throw new IllegalArgumentException("classObj can't be null");
    }

    @Override // o.ib6
    public hb6 f() {
        return this;
    }
}
