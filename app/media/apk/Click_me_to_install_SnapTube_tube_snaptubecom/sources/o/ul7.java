package o;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* loaded from: classes5.dex */
public final class ul7 implements jb7 {
    public static final int i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object j = new Object();
    public int b;
    public long c;
    public final int d;
    public AtomicReferenceArray e;
    public final int f;
    public AtomicReferenceArray g;
    public final AtomicLong a = new AtomicLong();
    public final AtomicLong h = new AtomicLong();

    public ul7(int i2) {
        int a = g16.a(Math.max(8, i2));
        int i3 = a - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(a + 1);
        this.e = atomicReferenceArray;
        this.d = i3;
        a(a);
        this.g = atomicReferenceArray;
        this.f = i3;
        this.c = a - 2;
        o(0L);
    }

    public static int c(long j2, int i2) {
        return b(((int) j2) & i2);
    }

    public static Object g(AtomicReferenceArray atomicReferenceArray, int i2) {
        return atomicReferenceArray.get(i2);
    }

    private void l(long j2) {
        this.h.lazySet(j2);
    }

    public static void m(AtomicReferenceArray atomicReferenceArray, int i2, Object obj) {
        atomicReferenceArray.lazySet(i2, obj);
    }

    private void o(long j2) {
        this.a.lazySet(j2);
    }

    public final void a(int i2) {
        this.b = Math.min(i2 / 4, i);
    }

    @Override // o.ob7
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public final long d() {
        return this.h.get();
    }

    public final long e() {
        return this.a.get();
    }

    public final long f() {
        return this.h.get();
    }

    public final AtomicReferenceArray h(AtomicReferenceArray atomicReferenceArray, int i2) {
        int b = b(i2);
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) g(atomicReferenceArray, b);
        m(atomicReferenceArray, b, null);
        return atomicReferenceArray2;
    }

    public final long i() {
        return this.a.get();
    }

    @Override // o.ob7
    public boolean isEmpty() {
        if (i() == f()) {
            return true;
        }
        return false;
    }

    public final Object j(AtomicReferenceArray atomicReferenceArray, long j2, int i2) {
        this.g = atomicReferenceArray;
        int c = c(j2, i2);
        Object g = g(atomicReferenceArray, c);
        if (g != null) {
            m(atomicReferenceArray, c, null);
            l(j2 + 1);
        }
        return g;
    }

    public final void k(AtomicReferenceArray atomicReferenceArray, long j2, int i2, Object obj, long j3) {
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.e = atomicReferenceArray2;
        this.c = (j3 + j2) - 1;
        m(atomicReferenceArray2, i2, obj);
        n(atomicReferenceArray, atomicReferenceArray2);
        m(atomicReferenceArray, i2, j);
        o(j2 + 1);
    }

    public final void n(AtomicReferenceArray atomicReferenceArray, AtomicReferenceArray atomicReferenceArray2) {
        m(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    @Override // o.ob7
    public boolean offer(Object obj) {
        if (obj != null) {
            AtomicReferenceArray atomicReferenceArray = this.e;
            long e = e();
            int i2 = this.d;
            int c = c(e, i2);
            if (e < this.c) {
                return p(atomicReferenceArray, obj, e, c);
            }
            long j2 = this.b + e;
            if (g(atomicReferenceArray, c(j2, i2)) == null) {
                this.c = j2 - 1;
                return p(atomicReferenceArray, obj, e, c);
            } else if (g(atomicReferenceArray, c(1 + e, i2)) == null) {
                return p(atomicReferenceArray, obj, e, c);
            } else {
                k(atomicReferenceArray, e, c, obj, i2);
                return true;
            }
        }
        throw new NullPointerException("Null is not a valid element");
    }

    public final boolean p(AtomicReferenceArray atomicReferenceArray, Object obj, long j2, int i2) {
        m(atomicReferenceArray, i2, obj);
        o(j2 + 1);
        return true;
    }

    @Override // o.jb7, o.ob7
    public Object poll() {
        boolean z;
        AtomicReferenceArray atomicReferenceArray = this.g;
        long d = d();
        int i2 = this.f;
        int c = c(d, i2);
        Object g = g(atomicReferenceArray, c);
        if (g == j) {
            z = true;
        } else {
            z = false;
        }
        if (g != null && !z) {
            m(atomicReferenceArray, c, null);
            l(d + 1);
            return g;
        } else if (!z) {
            return null;
        } else {
            return j(h(atomicReferenceArray, i2 + 1), d, i2);
        }
    }

    public static int b(int i2) {
        return i2;
    }
}
