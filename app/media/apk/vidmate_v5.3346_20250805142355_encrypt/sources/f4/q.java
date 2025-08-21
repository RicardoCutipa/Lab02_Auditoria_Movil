package f4;

import java.util.concurrent.Callable;
/* compiled from: ObservableScalarXMap.java */
/* loaded from: classes.dex */
public final class q<T, R> extends v3.d<R> {

    /* renamed from: a  reason: collision with root package name */
    public final T f1416a;

    /* renamed from: b  reason: collision with root package name */
    public final z3.d<? super T, ? extends v3.g<? extends R>> f1417b;

    /* JADX WARN: Multi-variable type inference failed */
    public q(k3.b bVar, Object obj) {
        this.f1416a = obj;
        this.f1417b = bVar;
    }

    @Override // v3.d
    public final void h(v3.h<? super R> hVar) {
        a4.c cVar = a4.c.INSTANCE;
        try {
            v3.g<? extends R> apply = this.f1417b.apply((T) this.f1416a);
            b4.b.b(apply, "The mapper returned a null ObservableSource");
            v3.g<? extends R> gVar = apply;
            if (gVar instanceof Callable) {
                try {
                    Object call = ((Callable) gVar).call();
                    if (call == null) {
                        hVar.c(cVar);
                        hVar.b();
                        return;
                    }
                    p pVar = new p(hVar, call);
                    hVar.c(pVar);
                    pVar.run();
                    return;
                } catch (Throwable th) {
                    c1.a.o(th);
                    hVar.c(cVar);
                    hVar.a(th);
                    return;
                }
            }
            gVar.d(hVar);
        } catch (Throwable th2) {
            hVar.c(cVar);
            hVar.a(th2);
        }
    }
}
