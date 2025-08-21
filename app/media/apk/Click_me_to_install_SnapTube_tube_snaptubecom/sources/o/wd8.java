package o;

import java.lang.reflect.Field;
import sun.misc.Unsafe;
/* loaded from: classes5.dex */
public abstract class wd8 {
    public static final Unsafe a;
    public static final boolean b;

    static {
        boolean z;
        if (System.getProperty("rx.unsafe-disable") != null) {
            z = true;
        } else {
            z = false;
        }
        b = z;
        Unsafe unsafe = null;
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            unsafe = (Unsafe) declaredField.get(null);
        } catch (Throwable unused) {
        }
        a = unsafe;
    }

    public static long a(Class cls, String str) {
        try {
            return a.objectFieldOffset(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e) {
            InternalError internalError = new InternalError();
            internalError.initCause(e);
            throw internalError;
        }
    }

    public static boolean b() {
        if (a != null && !b) {
            return true;
        }
        return false;
    }
}
