package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import o.c61;
import o.dd8;
import o.dr3;
import o.io2;
import o.it3;
import o.jo2;
import o.jv2;
import o.mo2;
import o.no2;
import o.o55;
import o.zd0;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class FlowKt__CollectKt {
    public static final Object a(io2 io2Var, Continuation continuation) {
        Object collect = io2Var.collect(o55.a, continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }

    public static final Object b(io2 io2Var, jv2 jv2Var, Continuation continuation) {
        io2 b;
        b = no2.b(mo2.K(io2Var, jv2Var), 0, null, 2, null);
        Object j = mo2.j(b, continuation);
        if (j == dr3.f()) {
            return j;
        }
        return dd8.a;
    }

    public static final Object c(jo2 jo2Var, io2 io2Var, Continuation continuation) {
        mo2.t(jo2Var);
        Object collect = io2Var.collect(jo2Var, continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }

    public static final it3 d(io2 io2Var, c61 c61Var) {
        it3 d;
        d = zd0.d(c61Var, null, null, new FlowKt__CollectKt$launchIn$1(io2Var, null), 3, null);
        return d;
    }
}
