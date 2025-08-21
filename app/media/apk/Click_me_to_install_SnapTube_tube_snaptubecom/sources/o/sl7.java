package o;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* loaded from: classes5.dex */
public final class sl7 extends fv {
    public static final Integer g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    public final AtomicLong c;
    public long d;
    public final AtomicLong e;
    public final int f;

    public sl7(int i) {
        super(i);
        this.c = new AtomicLong();
        this.e = new AtomicLong();
        this.f = Math.min(i / 4, g.intValue());
    }

    @Override // o.fv, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    public final long f() {
        return this.e.get();
    }

    public final long g() {
        return this.c.get();
    }

    public final void h(long j) {
        this.e.lazySet(j);
    }

    public final void i(long j) {
        this.c.lazySet(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        if (g() == f()) {
            return true;
        }
        return false;
    }

    @Override // o.fv, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return super.iterator();
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        if (obj != null) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            int i = this.b;
            long j = this.c.get();
            int b = b(j, i);
            if (j >= this.d) {
                long j2 = this.f + j;
                if (d(atomicReferenceArray, b(j2, i)) == null) {
                    this.d = j2;
                } else if (d(atomicReferenceArray, b) != null) {
                    return false;
                }
            }
            e(atomicReferenceArray, b, obj);
            i(j + 1);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // java.util.Queue
    public Object peek() {
        return c(a(this.e.get()));
    }

    @Override // java.util.Queue
    public Object poll() {
        long j = this.e.get();
        int a = a(j);
        AtomicReferenceArray atomicReferenceArray = this.a;
        Object d = d(atomicReferenceArray, a);
        if (d == null) {
            return null;
        }
        e(atomicReferenceArray, a, null);
        h(j + 1);
        return d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long f = f();
        while (true) {
            long g2 = g();
            long f2 = f();
            if (f == f2) {
                return (int) (g2 - f2);
            }
            f = f2;
        }
    }
}
