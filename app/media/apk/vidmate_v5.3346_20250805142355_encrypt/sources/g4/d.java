package g4;

import v3.j;
/* compiled from: SingleToFlowable.java */
/* loaded from: classes.dex */
public final class d<T> extends v3.a<T> {

    /* renamed from: b  reason: collision with root package name */
    public final a2.a f1532b;

    /* compiled from: SingleToFlowable.java */
    /* loaded from: classes.dex */
    public static final class a<T> extends j4.a<T> implements j<T> {

        /* renamed from: c  reason: collision with root package name */
        public x3.b f1533c;

        public a(t5.b<? super T> bVar) {
            super(bVar);
        }

        @Override // v3.j
        public final void a(Throwable th) {
            this.f2088a.a(th);
        }

        @Override // v3.j
        public final void c(x3.b bVar) {
            if (a4.b.i(this.f1533c, bVar)) {
                this.f1533c = bVar;
                this.f2088a.f(this);
            }
        }

        @Override // t5.c
        public final void cancel() {
            set(4);
            this.f2089b = null;
            this.f1533c.g();
        }

        @Override // v3.j
        public final void d(T t6) {
            i(t6);
        }
    }

    public d(c cVar) {
        this.f1532b = cVar;
    }

    @Override // v3.a
    public final void b(t5.b<? super T> bVar) {
        this.f1532b.p(new a(bVar));
    }
}
