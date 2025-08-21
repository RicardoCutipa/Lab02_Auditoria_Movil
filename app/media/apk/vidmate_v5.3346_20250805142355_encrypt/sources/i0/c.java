package i0;

import i0.a;
/* compiled from: SettableFuture.java */
/* loaded from: classes.dex */
public final class c<V> extends a<V> {
    public final boolean i(V v5) {
        if (v5 == null) {
            v5 = (V) a.f1867g;
        }
        if (a.f1866f.b(this, null, v5)) {
            a.c(this);
            return true;
        }
        return false;
    }

    public final boolean j(Throwable th) {
        th.getClass();
        if (a.f1866f.b(this, null, new a.c(th))) {
            a.c(this);
            return true;
        }
        return false;
    }

    public final boolean k(t1.a<? extends V> aVar) {
        a.c cVar;
        aVar.getClass();
        Object obj = this.f1868a;
        if (obj == null) {
            if (((a) aVar).isDone()) {
                if (!a.f1866f.b(this, null, a.f(aVar))) {
                    return false;
                }
                a.c(this);
            } else {
                a.f fVar = new a.f(this, aVar);
                if (a.f1866f.b(this, null, fVar)) {
                    try {
                        ((a) aVar).b(fVar, b.f1890a);
                    } catch (Throwable th) {
                        try {
                            cVar = new a.c(th);
                        } catch (Throwable unused) {
                            cVar = a.c.f1875b;
                        }
                        a.f1866f.b(this, fVar, cVar);
                    }
                } else {
                    obj = this.f1868a;
                }
            }
            return true;
        }
        if (!(obj instanceof a.b)) {
            return false;
        }
        ((a) aVar).cancel(((a.b) obj).f1873a);
        return false;
    }
}
