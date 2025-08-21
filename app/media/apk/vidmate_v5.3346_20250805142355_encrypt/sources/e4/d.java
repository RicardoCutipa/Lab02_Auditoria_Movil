package e4;

import java.util.NoSuchElementException;
import v3.j;
/* compiled from: FlowableSingleSingle.java */
/* loaded from: classes.dex */
public final class d<T> extends a2.a implements c4.a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final v3.a<T> f1222a;

    /* renamed from: b  reason: collision with root package name */
    public final T f1223b = null;

    /* compiled from: FlowableSingleSingle.java */
    /* loaded from: classes.dex */
    public static final class a<T> implements v3.b<T>, x3.b {

        /* renamed from: a  reason: collision with root package name */
        public final j<? super T> f1224a;

        /* renamed from: b  reason: collision with root package name */
        public final T f1225b;

        /* renamed from: c  reason: collision with root package name */
        public t5.c f1226c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1227d;
        public T e;

        public a(j<? super T> jVar, T t6) {
            this.f1224a = jVar;
            this.f1225b = t6;
        }

        @Override // t5.b
        public final void a(Throwable th) {
            if (this.f1227d) {
                m4.a.b(th);
                return;
            }
            this.f1227d = true;
            this.f1226c = j4.c.f2097a;
            this.f1224a.a(th);
        }

        @Override // t5.b
        public final void b() {
            if (this.f1227d) {
                return;
            }
            this.f1227d = true;
            this.f1226c = j4.c.f2097a;
            T t6 = this.e;
            this.e = null;
            if (t6 == null) {
                t6 = this.f1225b;
            }
            if (t6 != null) {
                this.f1224a.d(t6);
            } else {
                this.f1224a.a(new NoSuchElementException());
            }
        }

        @Override // t5.b
        public final void e(T t6) {
            if (this.f1227d) {
                return;
            }
            if (this.e != null) {
                this.f1227d = true;
                this.f1226c.cancel();
                this.f1226c = j4.c.f2097a;
                this.f1224a.a(new IllegalArgumentException("Sequence contains more than one element!"));
                return;
            }
            this.e = t6;
        }

        @Override // t5.b
        public final void f(t5.c cVar) {
            t5.c cVar2 = this.f1226c;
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
                this.f1226c = cVar;
                this.f1224a.c(this);
                cVar.g(Long.MAX_VALUE);
            }
        }

        @Override // x3.b
        public final void g() {
            this.f1226c.cancel();
            this.f1226c = j4.c.f2097a;
        }
    }

    public d(b bVar) {
        this.f1222a = bVar;
    }

    @Override // c4.a
    public final c f() {
        return new c(this.f1222a, this.f1223b);
    }

    @Override // a2.a
    public final void q(j<? super T> jVar) {
        this.f1222a.a(new a(jVar, this.f1223b));
    }
}
