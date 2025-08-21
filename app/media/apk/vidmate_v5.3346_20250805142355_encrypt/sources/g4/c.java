package g4;

import a4.e;
import java.util.concurrent.atomic.AtomicReference;
import v3.i;
import v3.j;
/* compiled from: SingleSubscribeOn.java */
/* loaded from: classes.dex */
public final class c<T> extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final a2.a f1527a;

    /* renamed from: b  reason: collision with root package name */
    public final i f1528b;

    /* compiled from: SingleSubscribeOn.java */
    /* loaded from: classes.dex */
    public static final class a<T> extends AtomicReference<x3.b> implements j<T>, x3.b, Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final j<? super T> f1529a;

        /* renamed from: b  reason: collision with root package name */
        public final e f1530b = new e();

        /* renamed from: c  reason: collision with root package name */
        public final a2.a f1531c;

        public a(a2.a aVar, j jVar) {
            this.f1529a = jVar;
            this.f1531c = aVar;
        }

        @Override // v3.j
        public final void a(Throwable th) {
            this.f1529a.a(th);
        }

        @Override // v3.j
        public final void c(x3.b bVar) {
            a4.b.h(this, bVar);
        }

        @Override // v3.j
        public final void d(T t6) {
            this.f1529a.d(t6);
        }

        @Override // x3.b
        public final void g() {
            a4.b.f(this);
            e eVar = this.f1530b;
            eVar.getClass();
            a4.b.f(eVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f1531c.p(this);
        }
    }

    public c(g4.a aVar, i iVar) {
        this.f1527a = aVar;
        this.f1528b = iVar;
    }

    @Override // a2.a
    public final void q(j<? super T> jVar) {
        a aVar = new a(this.f1527a, jVar);
        jVar.c(aVar);
        aVar.f1530b.a(this.f1528b.b(aVar));
    }
}
