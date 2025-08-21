package g4;

import java.util.concurrent.atomic.AtomicReference;
import v3.j;
/* compiled from: SingleCreate.java */
/* loaded from: classes.dex */
public final class a<T> extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final k3.d f1521a;

    /* compiled from: SingleCreate.java */
    /* renamed from: g4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0023a<T> extends AtomicReference<x3.b> implements x3.b {

        /* renamed from: a  reason: collision with root package name */
        public final j<? super T> f1522a;

        public C0023a(j<? super T> jVar) {
            this.f1522a = jVar;
        }

        public final void a(Throwable th) {
            boolean z5;
            x3.b andSet;
            x3.b bVar = get();
            a4.b bVar2 = a4.b.f138a;
            if (bVar != bVar2 && (andSet = getAndSet(bVar2)) != bVar2) {
                try {
                    this.f1522a.a(th);
                    z5 = true;
                } finally {
                    if (andSet != null) {
                        andSet.g();
                    }
                }
            } else {
                z5 = false;
            }
            if (!z5) {
                m4.a.b(th);
            }
        }

        @Override // x3.b
        public final void g() {
            a4.b.f(this);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return String.format("%s{%s}", C0023a.class.getSimpleName(), super.toString());
        }
    }

    public a(k3.d dVar) {
        this.f1521a = dVar;
    }

    @Override // a2.a
    public final void q(j<? super T> jVar) {
        C0023a c0023a = new C0023a(jVar);
        jVar.c(c0023a);
        try {
            this.f1521a.a(c0023a);
        } catch (Throwable th) {
            c1.a.o(th);
            c0023a.a(th);
        }
    }
}
