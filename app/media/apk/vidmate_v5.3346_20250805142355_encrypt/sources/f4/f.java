package f4;

import b4.b;
/* compiled from: ObservableDistinctUntilChanged.java */
/* loaded from: classes.dex */
public final class f<T, K> extends f4.a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    public final z3.d<? super T, K> f1352b;

    /* renamed from: c  reason: collision with root package name */
    public final z3.b<? super K, ? super K> f1353c;

    /* compiled from: ObservableDistinctUntilChanged.java */
    /* loaded from: classes.dex */
    public static final class a<T, K> extends d4.a<T, T> {
        public final z3.d<? super T, K> e;

        /* renamed from: f  reason: collision with root package name */
        public final z3.b<? super K, ? super K> f1354f;

        /* renamed from: g  reason: collision with root package name */
        public K f1355g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f1356h;

        public a(v3.h<? super T> hVar, z3.d<? super T, K> dVar, z3.b<? super K, ? super K> bVar) {
            super(hVar);
            this.e = dVar;
            this.f1354f = bVar;
        }

        @Override // v3.h
        public final void e(T t6) {
            if (this.f1151d) {
                return;
            }
            try {
                K apply = this.e.apply(t6);
                if (this.f1356h) {
                    z3.b<? super K, ? super K> bVar = this.f1354f;
                    K k6 = this.f1355g;
                    ((b.a) bVar).getClass();
                    boolean a6 = b4.b.a(k6, apply);
                    this.f1355g = apply;
                    if (a6) {
                        return;
                    }
                } else {
                    this.f1356h = true;
                    this.f1355g = apply;
                }
                this.f1148a.e(t6);
            } catch (Throwable th) {
                c1.a.o(th);
                this.f1149b.g();
                a(th);
            }
        }

        @Override // c4.c
        public final int h() {
            return 0;
        }

        @Override // c4.f
        public final T poll() {
            while (true) {
                T poll = this.f1150c.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.e.apply(poll);
                if (!this.f1356h) {
                    this.f1356h = true;
                    this.f1355g = apply;
                    return poll;
                }
                z3.b<? super K, ? super K> bVar = this.f1354f;
                K k6 = this.f1355g;
                ((b.a) bVar).getClass();
                if (!b4.b.a(k6, apply)) {
                    this.f1355g = apply;
                    return poll;
                }
                this.f1355g = apply;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o4.a aVar, l.d dVar) {
        super(aVar);
        b.a aVar2 = b4.b.f332a;
        this.f1352b = dVar;
        this.f1353c = aVar2;
    }

    @Override // v3.d
    public final void h(v3.h<? super T> hVar) {
        this.f1333a.d(new a(hVar, this.f1352b, this.f1353c));
    }
}
