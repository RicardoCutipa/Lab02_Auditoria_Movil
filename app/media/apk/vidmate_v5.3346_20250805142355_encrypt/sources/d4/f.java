package d4;

import b4.a;
import java.util.concurrent.atomic.AtomicReference;
import v3.h;
/* compiled from: LambdaObserver.java */
/* loaded from: classes.dex */
public final class f<T> extends AtomicReference<x3.b> implements h<T>, x3.b {

    /* renamed from: a  reason: collision with root package name */
    public final z3.c<? super T> f1158a;

    /* renamed from: b  reason: collision with root package name */
    public final z3.c<? super Throwable> f1159b;

    /* renamed from: c  reason: collision with root package name */
    public final z3.a f1160c;

    /* renamed from: d  reason: collision with root package name */
    public final z3.c<? super x3.b> f1161d;

    public f(z3.c cVar, z3.c cVar2) {
        a.C0008a c0008a = b4.a.f329b;
        a.b bVar = b4.a.f330c;
        this.f1158a = cVar;
        this.f1159b = cVar2;
        this.f1160c = c0008a;
        this.f1161d = bVar;
    }

    @Override // v3.h
    public final void a(Throwable th) {
        boolean z5;
        x3.b bVar = get();
        a4.b bVar2 = a4.b.f138a;
        if (bVar == bVar2) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            lazySet(bVar2);
            try {
                this.f1159b.accept(th);
                return;
            } catch (Throwable th2) {
                c1.a.o(th2);
                m4.a.b(new y3.a(th, th2));
                return;
            }
        }
        m4.a.b(th);
    }

    @Override // v3.h
    public final void b() {
        boolean z5;
        x3.b bVar = get();
        a4.b bVar2 = a4.b.f138a;
        if (bVar == bVar2) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            lazySet(bVar2);
            try {
                this.f1160c.run();
            } catch (Throwable th) {
                c1.a.o(th);
                m4.a.b(th);
            }
        }
    }

    @Override // v3.h
    public final void c(x3.b bVar) {
        if (a4.b.h(this, bVar)) {
            try {
                this.f1161d.accept(this);
            } catch (Throwable th) {
                c1.a.o(th);
                bVar.g();
                a(th);
            }
        }
    }

    @Override // v3.h
    public final void e(T t6) {
        boolean z5;
        if (get() == a4.b.f138a) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            try {
                this.f1158a.accept(t6);
            } catch (Throwable th) {
                c1.a.o(th);
                get().g();
                a(th);
            }
        }
    }

    @Override // x3.b
    public final void g() {
        a4.b.f(this);
    }
}
