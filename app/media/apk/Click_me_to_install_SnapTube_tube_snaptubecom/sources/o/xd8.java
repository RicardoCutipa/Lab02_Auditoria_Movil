package o;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: classes2.dex */
public abstract class xd8 {
    public static final xd8 a = c();

    /* loaded from: classes2.dex */
    public class a extends xd8 {
        public final /* synthetic */ Method b;
        public final /* synthetic */ Object c;

        public a(Method method, Object obj) {
            this.b = method;
            this.c = obj;
        }

        @Override // o.xd8
        public Object d(Class cls) {
            xd8.b(cls);
            return this.b.invoke(this.c, cls);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends xd8 {
        public final /* synthetic */ Method b;
        public final /* synthetic */ int c;

        public b(Method method, int i) {
            this.b = method;
            this.c = i;
        }

        @Override // o.xd8
        public Object d(Class cls) {
            xd8.b(cls);
            return this.b.invoke(null, cls, Integer.valueOf(this.c));
        }
    }

    /* loaded from: classes2.dex */
    public class c extends xd8 {
        public final /* synthetic */ Method b;

        public c(Method method) {
            this.b = method;
        }

        @Override // o.xd8
        public Object d(Class cls) {
            xd8.b(cls);
            return this.b.invoke(null, cls, Object.class);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends xd8 {
        @Override // o.xd8
        public Object d(Class cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    public static void b(Class cls) {
        String a2 = j31.a(cls);
        if (a2 == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + a2);
    }

    public static xd8 c() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod.setAccessible(true);
                    return new c(declaredMethod);
                }
            } catch (Exception unused2) {
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod2.setAccessible(true);
                int intValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
                Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod3.setAccessible(true);
                return new b(declaredMethod3, intValue);
            }
        } catch (Exception unused3) {
            return new d();
        }
    }

    public abstract Object d(Class cls);
}
