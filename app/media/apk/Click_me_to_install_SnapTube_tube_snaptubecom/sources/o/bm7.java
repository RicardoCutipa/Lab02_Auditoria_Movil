package o;

import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* loaded from: classes5.dex */
public final class bm7 implements Queue {
    public static final int i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object j = new Object();
    public final AtomicLong a;
    public int b;
    public long c;
    public int d;
    public AtomicReferenceArray e;
    public int f;
    public AtomicReferenceArray g;
    public final AtomicLong h;

    public bm7(int i2) {
        int b = f16.b(Math.max(8, i2));
        int i3 = b - 1;
        this.a = new AtomicLong();
        this.h = new AtomicLong();
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(b + 1);
        this.e = atomicReferenceArray;
        this.d = i3;
        a(b);
        this.g = atomicReferenceArray;
        this.f = i3;
        this.c = b - 2;
        p(0L);
    }

    public static int c(long j2, int i2) {
        return b(((int) j2) & i2);
    }

    public static Object g(AtomicReferenceArray atomicReferenceArray, int i2) {
        return atomicReferenceArray.get(i2);
    }

    public static void n(AtomicReferenceArray atomicReferenceArray, int i2, Object obj) {
        atomicReferenceArray.lazySet(i2, obj);
    }

    public final void a(int i2) {
        this.b = Math.min(i2 / 4, i);
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final long d() {
        return this.h.get();
    }

    public final long e() {
        return this.a.get();
    }

    @Override // java.util.Queue
    public Object element() {
        throw new UnsupportedOperationException();
    }

    public final long f() {
        return this.h.get();
    }

    public final AtomicReferenceArray h(AtomicReferenceArray atomicReferenceArray) {
        return (AtomicReferenceArray) g(atomicReferenceArray, b(atomicReferenceArray.length() - 1));
    }

    public final long i() {
        return this.a.get();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        if (i() == f()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        throw new UnsupportedOperationException();
    }

    public final Object j(AtomicReferenceArray atomicReferenceArray, long j2, int i2) {
        this.g = atomicReferenceArray;
        return g(atomicReferenceArray, c(j2, i2));
    }

    public final Object k(AtomicReferenceArray atomicReferenceArray, long j2, int i2) {
        this.g = atomicReferenceArray;
        int c = c(j2, i2);
        Object g = g(atomicReferenceArray, c);
        if (g == null) {
            return null;
        }
        m(j2 + 1);
        n(atomicReferenceArray, c, null);
        return g;
    }

    public final void l(AtomicReferenceArray atomicReferenceArray, long j2, int i2, Object obj, long j3) {
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.e = atomicReferenceArray2;
        this.c = (j3 + j2) - 1;
        p(j2 + 1);
        n(atomicReferenceArray2, i2, obj);
        o(atomicReferenceArray, atomicReferenceArray2);
        n(atomicReferenceArray, i2, j);
    }

    public final void m(long j2) {
        this.h.lazySet(j2);
    }

    public final void o(AtomicReferenceArray atomicReferenceArray, AtomicReferenceArray atomicReferenceArray2) {
        n(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        obj.getClass();
        AtomicReferenceArray atomicReferenceArray = this.e;
        long e = e();
        int i2 = this.d;
        int c = c(e, i2);
        if (e < this.c) {
            return q(atomicReferenceArray, obj, e, c);
        }
        long j2 = this.b + e;
        if (g(atomicReferenceArray, c(j2, i2)) == null) {
            this.c = j2 - 1;
            return q(atomicReferenceArray, obj, e, c);
        } else if (g(atomicReferenceArray, c(1 + e, i2)) != null) {
            return q(atomicReferenceArray, obj, e, c);
        } else {
            l(atomicReferenceArray, e, c, obj, i2);
            return true;
        }
    }

    public final void p(long j2) {
        this.a.lazySet(j2);
    }

    @Override // java.util.Queue
    public Object peek() {
        AtomicReferenceArray atomicReferenceArray = this.g;
        long d = d();
        int i2 = this.f;
        Object g = g(atomicReferenceArray, c(d, i2));
        if (g == j) {
            return j(h(atomicReferenceArray), d, i2);
        }
        return g;
    }

    @Override // java.util.Queue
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
            m(d + 1);
            n(atomicReferenceArray, c, null);
            return g;
        } else if (!z) {
            return null;
        } else {
            return k(h(atomicReferenceArray), d, i2);
        }
    }

    public final boolean q(AtomicReferenceArray atomicReferenceArray, Object obj, long j2, int i2) {
        p(j2 + 1);
        n(atomicReferenceArray, i2, obj);
        return true;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public int size() {
        long f = f();
        while (true) {
            long i2 = i();
            long f2 = f();
            if (f == f2) {
                return (int) (i2 - f2);
            }
            f = f2;
        }
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public Object remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        throw new UnsupportedOperationException();
    }

    public static int b(int i2) {
        return i2;
    }
}
