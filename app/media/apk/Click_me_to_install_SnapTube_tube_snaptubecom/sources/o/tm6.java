package o;

import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public abstract class tm6 {
    public static final qr7 c(rx.d dVar, final tu2 tu2Var) {
        cr3.f(dVar, "scheduler");
        cr3.f(tu2Var, "block");
        qr7 v0 = rx.c.K(new Callable() { // from class: o.rm6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                dd8 e;
                e = tm6.e(tu2.this);
                return e;
            }
        }).x0(dVar).v0(new y22());
        cr3.e(v0, "fromCallable(block)\n    …scribe(EmptySubscriber())");
        return v0;
    }

    public static /* synthetic */ qr7 d(rx.d dVar, tu2 tu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dVar = q18.b;
            cr3.e(dVar, "dbScheduler");
        }
        return c(dVar, tu2Var);
    }

    public static final dd8 e(tu2 tu2Var) {
        cr3.f(tu2Var, "$tmp0");
        return (dd8) tu2Var.invoke();
    }

    public static final rx.c f(rx.d dVar, final tu2 tu2Var) {
        cr3.f(dVar, "scheduler");
        cr3.f(tu2Var, "block");
        rx.c x0 = rx.c.K(new Callable() { // from class: o.sm6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object h;
                h = tm6.h(tu2.this);
                return h;
            }
        }).x0(dVar);
        cr3.e(x0, "fromCallable(block)\n    .subscribeOn(scheduler)");
        return x0;
    }

    public static /* synthetic */ rx.c g(rx.d dVar, tu2 tu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dVar = q18.b;
            cr3.e(dVar, "dbScheduler");
        }
        return f(dVar, tu2Var);
    }

    public static final Object h(tu2 tu2Var) {
        cr3.f(tu2Var, "$tmp0");
        return tu2Var.invoke();
    }
}
