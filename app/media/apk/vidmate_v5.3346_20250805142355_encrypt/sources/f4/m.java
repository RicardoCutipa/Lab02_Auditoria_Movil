package f4;

import k4.d;
/* compiled from: ObservableMaterialize.java */
/* loaded from: classes.dex */
public final class m<T> extends f4.a<T, v3.c<T>> {

    /* compiled from: ObservableMaterialize.java */
    /* loaded from: classes.dex */
    public static final class a<T> implements v3.h<T>, x3.b {

        /* renamed from: a  reason: collision with root package name */
        public final v3.h<? super v3.c<T>> f1393a;

        /* renamed from: b  reason: collision with root package name */
        public x3.b f1394b;

        public a(v3.h<? super v3.c<T>> hVar) {
            this.f1393a = hVar;
        }

        @Override // v3.h
        public final void a(Throwable th) {
            if (th != null) {
                this.f1393a.e(new v3.c(new d.a(th)));
                this.f1393a.b();
                return;
            }
            throw new NullPointerException("error is null");
        }

        @Override // v3.h
        public final void b() {
            this.f1393a.e(v3.c.f4549b);
            this.f1393a.b();
        }

        @Override // v3.h
        public final void c(x3.b bVar) {
            if (a4.b.i(this.f1394b, bVar)) {
                this.f1394b = bVar;
                this.f1393a.c(this);
            }
        }

        @Override // v3.h
        public final void e(T t6) {
            v3.h<? super v3.c<T>> hVar = this.f1393a;
            if (t6 != null) {
                hVar.e(new v3.c(t6));
                return;
            }
            throw new NullPointerException("value is null");
        }

        @Override // x3.b
        public final void g() {
            this.f1394b.g();
        }
    }

    public m(v3.d dVar) {
        super(dVar);
    }

    @Override // v3.d
    public final void h(v3.h<? super v3.c<T>> hVar) {
        this.f1333a.d(new a(hVar));
    }
}
