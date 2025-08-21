package f4;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: ObservableCreate.java */
/* loaded from: classes.dex */
public final class e<T> extends v3.d<T> {

    /* renamed from: a  reason: collision with root package name */
    public final v3.f<T> f1350a;

    /* compiled from: ObservableCreate.java */
    /* loaded from: classes.dex */
    public static final class a<T> extends AtomicReference<x3.b> implements v3.e<T>, x3.b {

        /* renamed from: a  reason: collision with root package name */
        public final v3.h<? super T> f1351a;

        public a(v3.h<? super T> hVar) {
            this.f1351a = hVar;
        }

        public final void a(Throwable th) {
            Throwable th2;
            boolean z5;
            if (th == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            } else {
                th2 = th;
            }
            boolean z6 = true;
            if (get() == a4.b.f138a) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                try {
                    this.f1351a.a(th2);
                } finally {
                    a4.b.f(this);
                }
            } else {
                z6 = false;
            }
            if (!z6) {
                m4.a.b(th);
            }
        }

        @Override // x3.b
        public final void g() {
            a4.b.f(this);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    public e(f3.a aVar) {
        this.f1350a = aVar;
    }

    @Override // v3.d
    public final void h(v3.h<? super T> hVar) {
        a aVar = new a(hVar);
        hVar.c(aVar);
        try {
            ((f3.a) this.f1350a).a(aVar);
        } catch (Throwable th) {
            c1.a.o(th);
            aVar.a(th);
        }
    }
}
