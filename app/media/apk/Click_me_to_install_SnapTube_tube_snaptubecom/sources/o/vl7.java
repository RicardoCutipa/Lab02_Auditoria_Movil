package o;

import java.util.Iterator;
import sun.misc.Unsafe;
/* loaded from: classes5.dex */
public class vl7 extends xl7 {
    public static final long h;
    public static final long i;
    public static final long j;
    public static final int k;
    public static final int g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object l = new Object();

    static {
        Unsafe unsafe = wd8.a;
        int arrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == arrayIndexScale) {
            k = 2;
        } else if (8 == arrayIndexScale) {
            k = 3;
        } else {
            throw new IllegalStateException("Unknown pointer size");
        }
        j = unsafe.arrayBaseOffset(Object[].class);
        try {
            h = unsafe.objectFieldOffset(am7.class.getDeclaredField("producerIndex"));
            try {
                i = unsafe.objectFieldOffset(xl7.class.getDeclaredField("consumerIndex"));
            } catch (NoSuchFieldException e) {
                InternalError internalError = new InternalError();
                internalError.initCause(e);
                throw internalError;
            }
        } catch (NoSuchFieldException e2) {
            InternalError internalError2 = new InternalError();
            internalError2.initCause(e2);
            throw internalError2;
        }
    }

    public vl7(int i2) {
        int b = f16.b(i2);
        long j2 = b - 1;
        Object[] objArr = new Object[b + 1];
        this.d = objArr;
        this.c = j2;
        a(b);
        this.f = objArr;
        this.e = j2;
        this.b = j2 - 1;
        n(0L);
    }

    public static long b(long j2) {
        return j + (j2 << k);
    }

    public static long c(long j2, long j3) {
        return b(j2 & j3);
    }

    public static Object e(Object[] objArr, long j2) {
        return wd8.a.getObjectVolatile(objArr, j2);
    }

    public static void l(Object[] objArr, long j2, Object obj) {
        wd8.a.putOrderedObject(objArr, j2, obj);
    }

    public final void a(int i2) {
        this.a = Math.min(i2 / 4, g);
    }

    public final long d() {
        return wd8.a.getLongVolatile(this, i);
    }

    public final Object[] f(Object[] objArr) {
        return (Object[]) e(objArr, b(objArr.length - 1));
    }

    public final long g() {
        return wd8.a.getLongVolatile(this, h);
    }

    public final Object h(Object[] objArr, long j2, long j3) {
        this.f = objArr;
        return e(objArr, c(j2, j3));
    }

    public final Object i(Object[] objArr, long j2, long j3) {
        this.f = objArr;
        long c = c(j2, j3);
        Object e = e(objArr, c);
        if (e == null) {
            return null;
        }
        l(objArr, c, null);
        k(j2 + 1);
        return e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        throw new UnsupportedOperationException();
    }

    public final void j(Object[] objArr, long j2, long j3, Object obj, long j4) {
        Object[] objArr2 = new Object[objArr.length];
        this.d = objArr2;
        this.b = (j4 + j2) - 1;
        l(objArr2, j3, obj);
        m(objArr, objArr2);
        l(objArr, j3, l);
        n(j2 + 1);
    }

    public final void k(long j2) {
        wd8.a.putOrderedLong(this, i, j2);
    }

    public final void m(Object[] objArr, Object[] objArr2) {
        l(objArr, b(objArr.length - 1), objArr2);
    }

    public final void n(long j2) {
        wd8.a.putOrderedLong(this, h, j2);
    }

    public final boolean o(Object[] objArr, Object obj, long j2, long j3) {
        l(objArr, j3, obj);
        n(j2 + 1);
        return true;
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        if (obj != null) {
            Object[] objArr = this.d;
            long j2 = this.producerIndex;
            long j3 = this.c;
            long c = c(j2, j3);
            if (j2 < this.b) {
                return o(objArr, obj, j2, c);
            }
            long j4 = this.a + j2;
            if (e(objArr, c(j4, j3)) == null) {
                this.b = j4 - 1;
                return o(objArr, obj, j2, c);
            } else if (e(objArr, c(1 + j2, j3)) != null) {
                return o(objArr, obj, j2, c);
            } else {
                j(objArr, j2, c, obj, j3);
                return true;
            }
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // java.util.Queue
    public final Object peek() {
        Object[] objArr = this.f;
        long j2 = this.consumerIndex;
        long j3 = this.e;
        Object e = e(objArr, c(j2, j3));
        if (e == l) {
            return h(f(objArr), j2, j3);
        }
        return e;
    }

    @Override // java.util.Queue
    public final Object poll() {
        boolean z;
        Object[] objArr = this.f;
        long j2 = this.consumerIndex;
        long j3 = this.e;
        long c = c(j2, j3);
        Object e = e(objArr, c);
        if (e == l) {
            z = true;
        } else {
            z = false;
        }
        if (e != null && !z) {
            l(objArr, c, null);
            k(j2 + 1);
            return e;
        } else if (!z) {
            return null;
        } else {
            return i(f(objArr), j2, j3);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        long d = d();
        while (true) {
            long g2 = g();
            long d2 = d();
            if (d == d2) {
                return (int) (g2 - d2);
            }
            d = d2;
        }
    }
}
