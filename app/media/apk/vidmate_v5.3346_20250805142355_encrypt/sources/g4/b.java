package g4;

import v3.j;
/* compiled from: SingleMap.java */
/* loaded from: classes.dex */
public final class b<T, R> extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final a2.a f1523a;

    /* renamed from: b  reason: collision with root package name */
    public final z3.d<? super T, ? extends R> f1524b;

    /* compiled from: SingleMap.java */
    /* loaded from: classes.dex */
    public static final class a<T, R> implements j<T> {

        /* renamed from: a  reason: collision with root package name */
        public final j<? super R> f1525a;

        /* renamed from: b  reason: collision with root package name */
        public final z3.d<? super T, ? extends R> f1526b;

        public a(j<? super R> jVar, z3.d<? super T, ? extends R> dVar) {
            this.f1525a = jVar;
            this.f1526b = dVar;
        }

        @Override // v3.j
        public final void a(Throwable th) {
            this.f1525a.a(th);
        }

        @Override // v3.j
        public final void c(x3.b bVar) {
            this.f1525a.c(bVar);
        }

        @Override // v3.j
        public final void d(T t6) {
            try {
                R apply = this.f1526b.apply(t6);
                b4.b.b(apply, "The mapper function returned a null value.");
                this.f1525a.d(apply);
            } catch (Throwable th) {
                c1.a.o(th);
                a(th);
            }
        }
    }

    public b(f4.d dVar, l.d dVar2) {
        this.f1523a = dVar;
        this.f1524b = dVar2;
    }

    @Override // a2.a
    public final void q(j<? super R> jVar) {
        this.f1523a.p(new a(jVar, this.f1524b));
    }
}
