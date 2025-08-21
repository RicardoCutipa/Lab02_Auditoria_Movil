package f4;

import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: ObservableScalarXMap.java */
/* loaded from: classes.dex */
public final class p<T> extends AtomicInteger implements c4.b<T>, Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final v3.h<? super T> f1414a;

    /* renamed from: b  reason: collision with root package name */
    public final T f1415b;

    public p(v3.h<? super T> hVar, T t6) {
        this.f1414a = hVar;
        this.f1415b = t6;
    }

    @Override // c4.f
    public final void clear() {
        lazySet(3);
    }

    @Override // x3.b
    public final void g() {
        set(3);
    }

    @Override // c4.c
    public final int h() {
        lazySet(1);
        return 1;
    }

    @Override // c4.f
    public final boolean isEmpty() {
        if (get() != 1) {
            return true;
        }
        return false;
    }

    @Override // c4.f
    public final boolean offer(T t6) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // c4.f
    public final T poll() {
        if (get() == 1) {
            lazySet(3);
            return this.f1415b;
        }
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            this.f1414a.e((T) this.f1415b);
            if (get() == 2) {
                lazySet(3);
                this.f1414a.b();
            }
        }
    }
}
