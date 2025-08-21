package n1;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Logger;
import sun.misc.Unsafe;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class v5 {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3105a = Logger.getLogger(v5.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final Unsafe f3106b;

    /* renamed from: c  reason: collision with root package name */
    public static final Class<?> f3107c;

    /* renamed from: d  reason: collision with root package name */
    public static final c f3108d;
    public static final boolean e;

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f3109f;

    /* renamed from: g  reason: collision with root package name */
    public static final long f3110g;

    /* renamed from: h  reason: collision with root package name */
    public static final boolean f3111h;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends c {
        public a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // n1.v5.c
        public final byte a(Object obj, long j6) {
            if (v5.f3111h) {
                return v5.v(obj, j6);
            }
            return v5.w(obj, j6);
        }

        @Override // n1.v5.c
        public final void b(Object obj, long j6, byte b6) {
            if (v5.f3111h) {
                v5.n(obj, j6, b6);
            } else {
                v5.q(obj, j6, b6);
            }
        }

        @Override // n1.v5.c
        public final void c(Object obj, long j6, double d2) {
            e(obj, j6, Double.doubleToLongBits(d2));
        }

        @Override // n1.v5.c
        public final void d(Object obj, long j6, float f6) {
            g(Float.floatToIntBits(f6), j6, obj);
        }

        @Override // n1.v5.c
        public final void f(Object obj, long j6, boolean z5) {
            if (v5.f3111h) {
                v5.n(obj, j6, z5 ? (byte) 1 : (byte) 0);
            } else {
                v5.q(obj, j6, z5 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // n1.v5.c
        public final boolean h(Object obj, long j6) {
            if (v5.f3111h) {
                if (v5.v(obj, j6) != 0) {
                    return true;
                }
                return false;
            } else if (v5.w(obj, j6) != 0) {
                return true;
            } else {
                return false;
            }
        }

        @Override // n1.v5.c
        public final float i(Object obj, long j6) {
            return Float.intBitsToFloat(k(obj, j6));
        }

        @Override // n1.v5.c
        public final double j(Object obj, long j6) {
            return Double.longBitsToDouble(l(obj, j6));
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class b extends c {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // n1.v5.c
        public final byte a(Object obj, long j6) {
            if (v5.f3111h) {
                return v5.v(obj, j6);
            }
            return v5.w(obj, j6);
        }

        @Override // n1.v5.c
        public final void b(Object obj, long j6, byte b6) {
            if (v5.f3111h) {
                v5.n(obj, j6, b6);
            } else {
                v5.q(obj, j6, b6);
            }
        }

        @Override // n1.v5.c
        public final void c(Object obj, long j6, double d2) {
            e(obj, j6, Double.doubleToLongBits(d2));
        }

        @Override // n1.v5.c
        public final void d(Object obj, long j6, float f6) {
            g(Float.floatToIntBits(f6), j6, obj);
        }

        @Override // n1.v5.c
        public final void f(Object obj, long j6, boolean z5) {
            if (v5.f3111h) {
                v5.n(obj, j6, z5 ? (byte) 1 : (byte) 0);
            } else {
                v5.q(obj, j6, z5 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // n1.v5.c
        public final boolean h(Object obj, long j6) {
            if (v5.f3111h) {
                if (v5.v(obj, j6) != 0) {
                    return true;
                }
                return false;
            } else if (v5.w(obj, j6) != 0) {
                return true;
            } else {
                return false;
            }
        }

        @Override // n1.v5.c
        public final float i(Object obj, long j6) {
            return Float.intBitsToFloat(k(obj, j6));
        }

        @Override // n1.v5.c
        public final double j(Object obj, long j6) {
            return Double.longBitsToDouble(l(obj, j6));
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public Unsafe f3112a;

        public c(Unsafe unsafe) {
            this.f3112a = unsafe;
        }

        public abstract byte a(Object obj, long j6);

        public abstract void b(Object obj, long j6, byte b6);

        public abstract void c(Object obj, long j6, double d2);

        public abstract void d(Object obj, long j6, float f6);

        public final void e(Object obj, long j6, long j7) {
            this.f3112a.putLong(obj, j6, j7);
        }

        public abstract void f(Object obj, long j6, boolean z5);

        public final void g(int i6, long j6, Object obj) {
            this.f3112a.putInt(obj, j6, i6);
        }

        public abstract boolean h(Object obj, long j6);

        public abstract float i(Object obj, long j6);

        public abstract double j(Object obj, long j6);

        public final int k(Object obj, long j6) {
            return this.f3112a.getInt(obj, j6);
        }

        public final long l(Object obj, long j6) {
            return this.f3112a.getLong(obj, j6);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class d extends c {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // n1.v5.c
        public final byte a(Object obj, long j6) {
            return this.f3112a.getByte(obj, j6);
        }

        @Override // n1.v5.c
        public final void b(Object obj, long j6, byte b6) {
            this.f3112a.putByte(obj, j6, b6);
        }

        @Override // n1.v5.c
        public final void c(Object obj, long j6, double d2) {
            this.f3112a.putDouble(obj, j6, d2);
        }

        @Override // n1.v5.c
        public final void d(Object obj, long j6, float f6) {
            this.f3112a.putFloat(obj, j6, f6);
        }

        @Override // n1.v5.c
        public final void f(Object obj, long j6, boolean z5) {
            this.f3112a.putBoolean(obj, j6, z5);
        }

        @Override // n1.v5.c
        public final boolean h(Object obj, long j6) {
            return this.f3112a.getBoolean(obj, j6);
        }

        @Override // n1.v5.c
        public final float i(Object obj, long j6) {
            return this.f3112a.getFloat(obj, j6);
        }

        @Override // n1.v5.c
        public final double j(Object obj, long j6) {
            return this.f3112a.getDouble(obj, j6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.v5.<clinit>():void");
    }

    public static byte a(byte[] bArr, long j6) {
        return f3108d.a(bArr, f3110g + j6);
    }

    public static int b(Object obj, long j6) {
        return f3108d.k(obj, j6);
    }

    public static <T> T c(Class<T> cls) {
        try {
            return (T) f3106b.allocateInstance(cls);
        } catch (InstantiationException e6) {
            throw new IllegalStateException(e6);
        }
    }

    public static void d(Object obj, long j6, double d2) {
        f3108d.c(obj, j6, d2);
    }

    public static void e(Object obj, long j6, float f6) {
        f3108d.d(obj, j6, f6);
    }

    public static void f(Object obj, long j6, boolean z5) {
        f3108d.f(obj, j6, z5);
    }

    public static void g(byte[] bArr, long j6, byte b6) {
        f3108d.b(bArr, f3110g + j6, b6);
    }

    public static void h(int i6, long j6, Object obj) {
        f3108d.g(i6, j6, obj);
    }

    public static void i(long j6, Object obj, Object obj2) {
        f3108d.f3112a.putObject(obj, j6, obj2);
    }

    public static int j(Class<?> cls) {
        if (f3109f) {
            return f3108d.f3112a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static long k(Object obj, long j6) {
        return f3108d.l(obj, j6);
    }

    public static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new u5());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void m(Class cls) {
        if (f3109f) {
            f3108d.f3112a.arrayIndexScale(cls);
        }
    }

    public static void n(Object obj, long j6, byte b6) {
        long j7 = (-4) & j6;
        int b7 = b(obj, j7);
        int i6 = ((~((int) j6)) & 3) << 3;
        h(((255 & b6) << i6) | (b7 & (~(255 << i6))), j7, obj);
    }

    public static boolean o(Object obj, long j6) {
        return f3108d.h(obj, j6);
    }

    public static float p(Object obj, long j6) {
        return f3108d.i(obj, j6);
    }

    public static void q(Object obj, long j6, byte b6) {
        long j7 = (-4) & j6;
        int i6 = (((int) j6) & 3) << 3;
        h(((255 & b6) << i6) | (b(obj, j7) & (~(255 << i6))), j7, obj);
    }

    public static boolean r(Class<?> cls) {
        if (!i2.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f3107c;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static double s(Object obj, long j6) {
        return f3108d.j(obj, j6);
    }

    public static Object t(Object obj, long j6) {
        return f3108d.f3112a.getObject(obj, j6);
    }

    public static Field u() {
        Field field;
        Field field2;
        if (i2.a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static byte v(Object obj, long j6) {
        return (byte) (b(obj, (-4) & j6) >>> ((int) (((~j6) & 3) << 3)));
    }

    public static byte w(Object obj, long j6) {
        return (byte) (b(obj, (-4) & j6) >>> ((int) ((j6 & 3) << 3)));
    }
}
