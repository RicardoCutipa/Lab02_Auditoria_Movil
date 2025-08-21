package f4;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: ObservableSubscribeOn.java */
/* loaded from: classes.dex */
public final class r<T> extends f4.a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    public final v3.i f1418b;

    /* compiled from: ObservableSubscribeOn.java */
    /* loaded from: classes.dex */
    public static final class a<T> extends AtomicReference<x3.b> implements v3.h<T>, x3.b {

        /* renamed from: a  reason: collision with root package name */
        public final v3.h<? super T> f1419a;

        /* renamed from: b  reason: collision with root package name */
        public final AtomicReference<x3.b> f1420b = new AtomicReference<>();

        public a(v3.h<? super T> hVar) {
            this.f1419a = hVar;
        }

        @Override // v3.h
        public final void a(Throwable th) {
            this.f1419a.a(th);
        }

        @Override // v3.h
        public final void b() {
            this.f1419a.b();
        }

        @Override // v3.h
        public final void c(x3.b bVar) {
            a4.b.h(this.f1420b, bVar);
        }

        @Override // v3.h
        public final void e(T t6) {
            this.f1419a.e(t6);
        }

        @Override // x3.b
        public final void g() {
            a4.b.f(this.f1420b);
            a4.b.f(this);
        }
    }

    /* compiled from: ObservableSubscribeOn.java */
    /* loaded from: classes.dex */
    public final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final a<T> f1421a;

        public b(a<T> aVar) {
            this.f1421a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r.this.f1333a.d(this.f1421a);
        }
    }

    public r(v3.g<T> gVar, v3.i iVar) {
        super(gVar);
        this.f1418b = iVar;
    }

    @Override // v3.d
    public final void h(v3.h<? super T> hVar) {
        a aVar = new a(hVar);
        hVar.c(aVar);
        a4.b.h(aVar, this.f1418b.b(new b(aVar)));
    }
}
