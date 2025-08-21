package j4;

import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: DeferredScalarSubscription.java */
/* loaded from: classes.dex */
public class a<T> extends AtomicInteger implements c4.c, t5.c {

    /* renamed from: a  reason: collision with root package name */
    public final t5.b<? super T> f2088a;

    /* renamed from: b  reason: collision with root package name */
    public T f2089b;

    public a(t5.b<? super T> bVar) {
        this.f2088a = bVar;
    }

    @Override // c4.f
    public final void clear() {
        lazySet(32);
        this.f2089b = null;
    }

    @Override // t5.c
    public final void g(long j6) {
        T t6;
        if (c.f(j6)) {
            do {
                int i6 = get();
                if ((i6 & (-2)) != 0) {
                    return;
                }
                if (i6 == 1) {
                    if (compareAndSet(1, 3) && (t6 = this.f2089b) != null) {
                        this.f2089b = null;
                        t5.b<? super T> bVar = this.f2088a;
                        bVar.e(t6);
                        if (get() != 4) {
                            bVar.b();
                            return;
                        }
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    public final void i(T t6) {
        int i6 = get();
        while (i6 != 8) {
            if ((i6 & (-3)) != 0) {
                return;
            }
            if (i6 == 2) {
                lazySet(3);
                t5.b<? super T> bVar = this.f2088a;
                bVar.e(t6);
                if (get() != 4) {
                    bVar.b();
                    return;
                }
                return;
            }
            this.f2089b = t6;
            if (compareAndSet(0, 1)) {
                return;
            }
            i6 = get();
            if (i6 == 4) {
                this.f2089b = null;
                return;
            }
        }
        this.f2089b = t6;
        lazySet(16);
        t5.b<? super T> bVar2 = this.f2088a;
        bVar2.e(t6);
        if (get() != 4) {
            bVar2.b();
        }
    }

    @Override // c4.f
    public final boolean isEmpty() {
        if (get() != 16) {
            return true;
        }
        return false;
    }

    @Override // c4.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // c4.f
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t6 = this.f2089b;
        this.f2089b = null;
        return t6;
    }
}
