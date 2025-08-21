package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o.cr3;
import o.i24;
import o.jg1;
import o.uu0;
import o.wq7;
/* loaded from: classes.dex */
public final class i {
    public static final i a = new i();
    public static final Map b = new HashMap();
    public static final Map c = new HashMap();

    public static final String c(String str) {
        cr3.f(str, "className");
        return wq7.G(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    public static final g f(Object obj) {
        cr3.f(obj, "object");
        boolean z = obj instanceof g;
        boolean z2 = obj instanceof jg1;
        if (z && z2) {
            return new DefaultLifecycleObserverAdapter((jg1) obj, (g) obj);
        }
        if (z2) {
            return new DefaultLifecycleObserverAdapter((jg1) obj, null);
        }
        if (z) {
            return (g) obj;
        }
        Class<?> cls = obj.getClass();
        i iVar = a;
        if (iVar.d(cls) == 2) {
            Object obj2 = c.get(cls);
            cr3.c(obj2);
            List list = (List) obj2;
            if (list.size() == 1) {
                return new SingleGeneratedAdapterObserver(iVar.a((Constructor) list.get(0), obj));
            }
            int size = list.size();
            c[] cVarArr = new c[size];
            for (int i = 0; i < size; i++) {
                cVarArr[i] = a.a((Constructor) list.get(i), obj);
            }
            return new CompositeGeneratedAdaptersObserver(cVarArr);
        }
        return new ReflectiveGenericLifecycleObserver(obj);
    }

    public final c a(Constructor constructor, Object obj) {
        try {
            Object newInstance = constructor.newInstance(obj);
            cr3.e(newInstance, "{\n            constructo…tance(`object`)\n        }");
            return (c) newInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Constructor b(Class cls) {
        String str;
        try {
            Package r1 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            if (r1 != null) {
                str = r1.getName();
            } else {
                str = "";
            }
            cr3.e(str, "fullPackage");
            if (str.length() != 0) {
                cr3.e(canonicalName, "name");
                canonicalName = canonicalName.substring(str.length() + 1);
                cr3.e(canonicalName, "this as java.lang.String).substring(startIndex)");
            }
            cr3.e(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String c2 = c(canonicalName);
            if (str.length() != 0) {
                c2 = str + '.' + c2;
            }
            Class<?> cls2 = Class.forName(c2);
            cr3.d(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
                return declaredConstructor;
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public final int d(Class cls) {
        Map map = b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g = g(cls);
        map.put(cls, Integer.valueOf(g));
        return g;
    }

    public final boolean e(Class cls) {
        if (cls != null && i24.class.isAssignableFrom(cls)) {
            return true;
        }
        return false;
    }

    public final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor b2 = b(cls);
        if (b2 != null) {
            c.put(cls, uu0.d(b2));
            return 2;
        } else if (b.c.d(cls)) {
            return 1;
        } else {
            Class superclass = cls.getSuperclass();
            if (e(superclass)) {
                cr3.e(superclass, "superclass");
                if (d(superclass) == 1) {
                    return 1;
                }
                Object obj = c.get(superclass);
                cr3.c(obj);
                arrayList = new ArrayList((Collection) obj);
            } else {
                arrayList = null;
            }
            Class<?>[] interfaces = cls.getInterfaces();
            cr3.e(interfaces, "klass.interfaces");
            for (Class<?> cls2 : interfaces) {
                if (e(cls2)) {
                    cr3.e(cls2, "intrface");
                    if (d(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    Object obj2 = c.get(cls2);
                    cr3.c(obj2);
                    arrayList.addAll((Collection) obj2);
                }
            }
            if (arrayList == null) {
                return 1;
            }
            c.put(cls, arrayList);
            return 2;
        }
    }
}
