package o;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* loaded from: classes5.dex */
public abstract class fv extends AbstractQueue {
    public final AtomicReferenceArray a;
    public final int b;

    public fv(int i) {
        int b = f16.b(i);
        this.b = b - 1;
        this.a = new AtomicReferenceArray(b);
    }

    public final int a(long j) {
        return this.b & ((int) j);
    }

    public final int b(long j, int i) {
        return ((int) j) & i;
    }

    public final Object c(int i) {
        return d(this.a, i);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == 0 && isEmpty()) {
                return;
            }
        }
    }

    public final Object d(AtomicReferenceArray atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    public final void e(AtomicReferenceArray atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        throw new UnsupportedOperationException();
    }
}
