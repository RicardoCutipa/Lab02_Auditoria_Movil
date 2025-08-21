package o;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import org.joor.ReflectException;
/* loaded from: classes5.dex */
public class ne6 {
    public final Class a;
    public final Object b;

    /* loaded from: classes5.dex */
    public static class a {
    }

    public ne6(Class cls) {
        this(cls, cls);
    }

    public static AccessibleObject a(AccessibleObject accessibleObject) {
        if (accessibleObject == null) {
            return null;
        }
        if (accessibleObject instanceof Member) {
            Member member = (Member) accessibleObject;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return accessibleObject;
            }
        }
        if (!accessibleObject.isAccessible()) {
            accessibleObject.setAccessible(true);
        }
        return accessibleObject;
    }

    public static Class h(String str) {
        try {
            return Class.forName(str);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public static ne6 l(Class cls) {
        return q(cls);
    }

    public static ne6 m(Class cls, Object obj) {
        return new ne6(cls, obj);
    }

    public static ne6 n(Object obj) {
        Class<?> cls;
        if (obj == null) {
            cls = Object.class;
        } else {
            cls = obj.getClass();
        }
        return new ne6(cls, obj);
    }

    public static ne6 o(Constructor constructor, Object... objArr) {
        try {
            return m(constructor.getDeclaringClass(), ((Constructor) a(constructor)).newInstance(objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public static ne6 p(Method method, Object obj, Object... objArr) {
        try {
            a(method);
            if (method.getReturnType() == Void.TYPE) {
                method.invoke(obj, objArr);
                return n(obj);
            }
            return n(method.invoke(obj, objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public static ne6 q(Class cls) {
        return new ne6(cls);
    }

    public static ne6 r(String str) {
        return q(h(str));
    }

    public static Class[] v(Object... objArr) {
        Class<?> cls;
        if (objArr == null) {
            return new Class[0];
        }
        Class[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                cls = a.class;
            } else {
                cls = obj.getClass();
            }
            clsArr[i] = cls;
        }
        return clsArr;
    }

    public static Object w(Object obj) {
        if (obj instanceof ne6) {
            return ((ne6) obj).i();
        }
        return obj;
    }

    public static Class x(Class cls) {
        if (cls == null) {
            return null;
        }
        if (cls.isPrimitive()) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            if (Short.TYPE == cls) {
                return Short.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Void.TYPE == cls) {
                return Void.class;
            }
            return cls;
        }
        return cls;
    }

    public ne6 b(String str) {
        return c(str, new Object[0]);
    }

    public ne6 c(String str, Object... objArr) {
        Class[] v = v(objArr);
        try {
            try {
                return p(e(str, v), this.b, objArr);
            } catch (NoSuchMethodException e) {
                throw new ReflectException(e);
            }
        } catch (NoSuchMethodException unused) {
            return p(t(str, v), this.b, objArr);
        }
    }

    public ne6 d(Object... objArr) {
        Constructor<?>[] declaredConstructors;
        Class[] v = v(objArr);
        try {
            return o(u().getDeclaredConstructor(v), objArr);
        } catch (NoSuchMethodException e) {
            for (Constructor<?> constructor : u().getDeclaredConstructors()) {
                if (k(constructor.getParameterTypes(), v)) {
                    return o(constructor, objArr);
                }
            }
            throw new ReflectException(e);
        }
    }

    public final Method e(String str, Class[] clsArr) {
        Class u = u();
        try {
            return u.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return u.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    u = u.getSuperclass();
                    if (u == null) {
                        throw new NoSuchMethodException();
                    }
                }
            } while (u == null);
            throw new NoSuchMethodException();
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof ne6) {
            return this.b.equals(((ne6) obj).i());
        }
        return false;
    }

    public ne6 f(String str) {
        try {
            Field g = g(str);
            return m(g.getType(), g.get(this.b));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public final Field g(String str) {
        Class u = u();
        try {
            return (Field) a(u.getField(str));
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) a(u.getDeclaredField(str));
                } catch (NoSuchFieldException unused) {
                    u = u.getSuperclass();
                    if (u != null) {
                        throw new ReflectException(e);
                    }
                }
            } while (u != null);
            throw new ReflectException(e);
        }
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public Object i() {
        return this.b;
    }

    public final boolean j(Method method, String str, Class[] clsArr) {
        if (method.getName().equals(str) && k(method.getParameterTypes(), clsArr)) {
            return true;
        }
        return false;
    }

    public final boolean k(Class[] clsArr, Class[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (clsArr2[i] != a.class && !x(clsArr[i]).isAssignableFrom(x(clsArr2[i]))) {
                return false;
            }
        }
        return true;
    }

    public ne6 s(String str, Object obj) {
        try {
            Field g = g(str);
            if ((g.getModifiers() & 16) == 16) {
                try {
                    Field declaredField = Field.class.getDeclaredField("modifiers");
                    declaredField.setAccessible(true);
                    declaredField.setInt(g, g.getModifiers() & (-17));
                } catch (NoSuchFieldException unused) {
                }
            }
            g.set(this.b, w(obj));
            return this;
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public final Method t(String str, Class[] clsArr) {
        Method[] methods;
        Method[] declaredMethods;
        Class u = u();
        for (Method method : u.getMethods()) {
            if (j(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : u.getDeclaredMethods()) {
                if (j(method2, str, clsArr)) {
                    return method2;
                }
            }
            u = u.getSuperclass();
        } while (u != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + u() + ".");
    }

    public String toString() {
        return String.valueOf(this.b);
    }

    public Class u() {
        return this.a;
    }

    public ne6(Class cls, Object obj) {
        this.a = cls;
        this.b = obj;
    }
}
