package f4;

import java.util.Iterator;
/* compiled from: ObservableFlattenIterable.java */
/* loaded from: classes.dex */
public final class i<T, R> extends f4.a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    public final z3.d<? super T, ? extends Iterable<? extends R>> f1382b;

    /* compiled from: ObservableFlattenIterable.java */
    /* loaded from: classes.dex */
    public static final class a<T, R> implements v3.h<T>, x3.b {

        /* renamed from: a  reason: collision with root package name */
        public final v3.h<? super R> f1383a;

        /* renamed from: b  reason: collision with root package name */
        public final z3.d<? super T, ? extends Iterable<? extends R>> f1384b;

        /* renamed from: c  reason: collision with root package name */
        public x3.b f1385c;

        public a(v3.h<? super R> hVar, z3.d<? super T, ? extends Iterable<? extends R>> dVar) {
            this.f1383a = hVar;
            this.f1384b = dVar;
        }

        @Override // v3.h
        public final void a(Throwable th) {
            x3.b bVar = this.f1385c;
            a4.b bVar2 = a4.b.f138a;
            if (bVar == bVar2) {
                m4.a.b(th);
                return;
            }
            this.f1385c = bVar2;
            this.f1383a.a(th);
        }

        @Override // v3.h
        public final void b() {
            x3.b bVar = this.f1385c;
            a4.b bVar2 = a4.b.f138a;
            if (bVar == bVar2) {
                return;
            }
            this.f1385c = bVar2;
            this.f1383a.b();
        }

        @Override // v3.h
        public final void c(x3.b bVar) {
            if (a4.b.i(this.f1385c, bVar)) {
                this.f1385c = bVar;
                this.f1383a.c(this);
            }
        }

        @Override // v3.h
        public final void e(T t6) {
            if (this.f1385c == a4.b.f138a) {
                return;
            }
            try {
                Iterator<? extends R> it = this.f1384b.apply(t6).iterator();
                v3.h<? super R> hVar = this.f1383a;
                while (it.hasNext()) {
                    try {
                        try {
                            Object obj = (R) it.next();
                            b4.b.b(obj, "The iterator returned a null value");
                            hVar.e(obj);
                        } catch (Throwable th) {
                            c1.a.o(th);
                            this.f1385c.g();
                            a(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        c1.a.o(th2);
                        this.f1385c.g();
                        a(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                c1.a.o(th3);
                this.f1385c.g();
                a(th3);
            }
        }

        @Override // x3.b
        public final void g() {
            this.f1385c.g();
            this.f1385c = a4.b.f138a;
        }
    }

    public i(k kVar, l.d dVar) {
        super(kVar);
        this.f1382b = dVar;
    }

    @Override // v3.d
    public final void h(v3.h<? super R> hVar) {
        this.f1333a.d(new a(hVar, this.f1382b));
    }
}
