package f4;
/* compiled from: ObservableAnySingle.java */
/* loaded from: classes.dex */
public final class c<T> extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final v3.g<T> f1337a;

    /* renamed from: b  reason: collision with root package name */
    public final z3.e<? super T> f1338b;

    /* compiled from: ObservableAnySingle.java */
    /* loaded from: classes.dex */
    public static final class a<T> implements v3.h<T>, x3.b {

        /* renamed from: a  reason: collision with root package name */
        public final v3.j<? super Boolean> f1339a;

        /* renamed from: b  reason: collision with root package name */
        public final z3.e<? super T> f1340b;

        /* renamed from: c  reason: collision with root package name */
        public x3.b f1341c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1342d;

        public a(v3.j<? super Boolean> jVar, z3.e<? super T> eVar) {
            this.f1339a = jVar;
            this.f1340b = eVar;
        }

        @Override // v3.h
        public final void a(Throwable th) {
            if (this.f1342d) {
                m4.a.b(th);
                return;
            }
            this.f1342d = true;
            this.f1339a.a(th);
        }

        @Override // v3.h
        public final void b() {
            if (!this.f1342d) {
                this.f1342d = true;
                this.f1339a.d(Boolean.FALSE);
            }
        }

        @Override // v3.h
        public final void c(x3.b bVar) {
            if (a4.b.i(this.f1341c, bVar)) {
                this.f1341c = bVar;
                this.f1339a.c(this);
            }
        }

        @Override // v3.h
        public final void e(T t6) {
            if (this.f1342d) {
                return;
            }
            try {
                if (this.f1340b.test(t6)) {
                    this.f1342d = true;
                    this.f1341c.g();
                    this.f1339a.d(Boolean.TRUE);
                }
            } catch (Throwable th) {
                c1.a.o(th);
                this.f1341c.g();
                a(th);
            }
        }

        @Override // x3.b
        public final void g() {
            this.f1341c.g();
        }
    }

    public c(j jVar, y2.d dVar) {
        this.f1337a = jVar;
        this.f1338b = dVar;
    }

    @Override // a2.a
    public final void q(v3.j<? super Boolean> jVar) {
        this.f1337a.d(new a(jVar, this.f1338b));
    }
}
