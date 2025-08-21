package d4;

import java.util.concurrent.atomic.AtomicReference;
import v3.j;
/* compiled from: ConsumerSingleObserver.java */
/* loaded from: classes.dex */
public final class e<T> extends AtomicReference<x3.b> implements j<T>, x3.b {

    /* renamed from: a  reason: collision with root package name */
    public final z3.c<? super T> f1156a;

    /* renamed from: b  reason: collision with root package name */
    public final z3.c<? super Throwable> f1157b;

    public e(k3.c cVar, k3.b bVar) {
        this.f1156a = cVar;
        this.f1157b = bVar;
    }

    @Override // v3.j
    public final void a(Throwable th) {
        lazySet(a4.b.f138a);
        try {
            this.f1157b.accept(th);
        } catch (Throwable th2) {
            c1.a.o(th2);
            m4.a.b(new y3.a(th, th2));
        }
    }

    @Override // v3.j
    public final void c(x3.b bVar) {
        a4.b.h(this, bVar);
    }

    @Override // v3.j
    public final void d(T t6) {
        lazySet(a4.b.f138a);
        try {
            this.f1156a.accept(t6);
        } catch (Throwable th) {
            c1.a.o(th);
            m4.a.b(th);
        }
    }

    @Override // x3.b
    public final void g() {
        a4.b.f(this);
    }
}
