package e4;

import java.util.NoSuchElementException;
/* compiled from: FlowableSingle.java */
/* loaded from: classes.dex */
public final class c<T> extends e4.a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final T f1217c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1218d;

    /* compiled from: FlowableSingle.java */
    /* loaded from: classes.dex */
    public static final class a<T> extends j4.a<T> implements v3.b<T> {

        /* renamed from: c  reason: collision with root package name */
        public final T f1219c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f1220d;
        public t5.c e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f1221f;

        public a(t5.b<? super T> bVar, T t6, boolean z5) {
            super(bVar);
            this.f1219c = t6;
            this.f1220d = z5;
        }

        @Override // t5.b
        public final void a(Throwable th) {
            if (this.f1221f) {
                m4.a.b(th);
                return;
            }
            this.f1221f = true;
            this.f2088a.a(th);
        }

        @Override // t5.b
        public final void b() {
            if (this.f1221f) {
                return;
            }
            this.f1221f = true;
            T t6 = this.f2089b;
            this.f2089b = null;
            if (t6 == null) {
                t6 = this.f1219c;
            }
            if (t6 == null) {
                if (this.f1220d) {
                    this.f2088a.a(new NoSuchElementException());
                    return;
                } else {
                    this.f2088a.b();
                    return;
                }
            }
            i(t6);
        }

        @Override // t5.c
        public final void cancel() {
            set(4);
            this.f2089b = null;
            this.e.cancel();
        }

        @Override // t5.b
        public final void e(T t6) {
            if (this.f1221f) {
                return;
            }
            if (this.f2089b != null) {
                this.f1221f = true;
                this.e.cancel();
                this.f2088a.a(new IllegalArgumentException("Sequence contains more than one element!"));
                return;
            }
            this.f2089b = t6;
        }

        @Override // t5.b
        public final void f(t5.c cVar) {
            t5.c cVar2 = this.e;
            boolean z5 = false;
            if (cVar == null) {
                m4.a.b(new NullPointerException("next is null"));
            } else if (cVar2 != null) {
                cVar.cancel();
                m4.a.b(new y3.c("Subscription already set!"));
            } else {
                z5 = true;
            }
            if (z5) {
                this.e = cVar;
                this.f2088a.f(this);
                cVar.g(Long.MAX_VALUE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(v3.a aVar, Object obj) {
        super(aVar);
        this.f1217c = obj;
        this.f1218d = true;
    }

    @Override // v3.a
    public final void b(t5.b<? super T> bVar) {
        this.f1209b.a(new a(bVar, this.f1217c, this.f1218d));
    }
}
