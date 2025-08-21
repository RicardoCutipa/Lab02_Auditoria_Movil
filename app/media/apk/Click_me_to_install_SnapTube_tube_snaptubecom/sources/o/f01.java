package o;

import java.util.Iterator;
import sun.misc.Unsafe;
/* loaded from: classes5.dex */
public abstract class f01 extends g01 {
    public static final int c;
    public static final long d;
    public static final int e;
    public final long a;
    public final Object[] b;

    static {
        int intValue = Integer.getInteger("sparse.shift", 0).intValue();
        c = intValue;
        Unsafe unsafe = wd8.a;
        int arrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == arrayIndexScale) {
            e = intValue + 2;
        } else if (8 == arrayIndexScale) {
            e = intValue + 3;
        } else {
            throw new IllegalStateException("Unknown pointer size");
        }
        d = unsafe.arrayBaseOffset(Object[].class) + (32 << (e - intValue));
    }

    public f01(int i) {
        int b = f16.b(i);
        this.a = b - 1;
        this.b = new Object[(b << c) + 64];
    }

    public final long a(long j) {
        return b(j, this.a);
    }

    public final long b(long j, long j2) {
        return d + ((j & j2) << e);
    }

    public final Object c(Object[] objArr, long j) {
        return wd8.a.getObject(objArr, j);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public final Object d(long j) {
        return e(this.b, j);
    }

    public final Object e(Object[] objArr, long j) {
        return wd8.a.getObjectVolatile(objArr, j);
    }

    public final void f(Object[] objArr, long j, Object obj) {
        wd8.a.putOrderedObject(objArr, j, obj);
    }

    public final void g(Object[] objArr, long j, Object obj) {
        wd8.a.putObject(objArr, j, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        throw new UnsupportedOperationException();
    }
}
