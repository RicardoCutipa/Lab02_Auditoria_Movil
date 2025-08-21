package com.snaptube.base.ktx;

import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.util.ProductionEnv;
import o.co1;
import o.cr3;
import o.dd8;
import o.l31;
import o.qr7;
import o.vc5;
import o.vu2;
import o.w3;
import rx.c;
/* loaded from: classes3.dex */
public abstract class ObservableKt {
    public static final co1 g(vc5 vc5Var, final vu2 vu2Var) {
        cr3.f(vc5Var, "<this>");
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.base.ktx.ObservableKt$safeSubscribe$5
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m60invoke(obj);
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m60invoke(Object obj) {
                vu2 vu2Var3 = vu2.this;
                if (vu2Var3 != null) {
                    vu2Var3.invoke(obj);
                }
            }
        };
        l31 l31Var = new l31() { // from class: o.gd5
            @Override // o.l31
            public final void accept(Object obj) {
                ObservableKt.o(vu2.this, obj);
            }
        };
        final ObservableKt$safeSubscribe$6 observableKt$safeSubscribe$6 = new vu2() { // from class: com.snaptube.base.ktx.ObservableKt$safeSubscribe$6
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                ProductionEnv.printStacktrace(th);
            }
        };
        co1 x = vc5Var.x(l31Var, new l31() { // from class: o.hd5
            @Override // o.l31
            public final void accept(Object obj) {
                ObservableKt.p(vu2.this, obj);
            }
        });
        cr3.e(x, "onNext: ((T) -> Unit)? =…rintStacktrace(it)\n    })");
        return x;
    }

    public static final qr7 h(c cVar) {
        cr3.f(cVar, "<this>");
        final ObservableKt$safeSubscribe$1 observableKt$safeSubscribe$1 = new vu2() { // from class: com.snaptube.base.ktx.ObservableKt$safeSubscribe$1
            /* renamed from: invoke  reason: collision with other method in class */
            public final void m58invoke(Object obj) {
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m58invoke(obj);
                return dd8.a;
            }
        };
        qr7 s0 = cVar.s0(new w3() { // from class: o.ed5
            @Override // o.w3
            public final void call(Object obj) {
                ObservableKt.k(vu2.this, obj);
            }
        }, new w3() { // from class: o.fd5
            @Override // o.w3
            public final void call(Object obj) {
                ObservableKt.l((Throwable) obj);
            }
        });
        cr3.e(s0, "this.subscribe(\n    {\n  …rintStacktrace(it)\n    })");
        return s0;
    }

    public static final qr7 i(c cVar, final vu2 vu2Var) {
        cr3.f(cVar, "<this>");
        cr3.f(vu2Var, "onNext");
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.base.ktx.ObservableKt$safeSubscribe$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m59invoke(obj);
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m59invoke(Object obj) {
                vu2.this.invoke(obj);
            }
        };
        qr7 s0 = cVar.s0(new w3() { // from class: o.cd5
            @Override // o.w3
            public final void call(Object obj) {
                ObservableKt.m(vu2.this, obj);
            }
        }, new w3() { // from class: o.dd5
            @Override // o.w3
            public final void call(Object obj) {
                ObservableKt.n((Throwable) obj);
            }
        });
        cr3.e(s0, "onNext: (T) -> Unit): Su….printStacktrace(it)\n  })");
        return s0;
    }

    public static /* synthetic */ co1 j(vc5 vc5Var, vu2 vu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            vu2Var = null;
        }
        return g(vc5Var, vu2Var);
    }

    public static final void k(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void l(Throwable th) {
        ProductionEnv.printStacktrace(th);
    }

    public static final void m(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void n(Throwable th) {
        ProductionEnv.printStacktrace(th);
    }

    public static final void o(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void p(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }
}
