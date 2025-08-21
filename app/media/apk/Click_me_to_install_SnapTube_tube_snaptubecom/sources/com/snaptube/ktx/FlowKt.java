package com.snaptube.ktx;

import kotlinx.coroutines.channels.BufferOverflow;
import o.cr3;
import o.gz4;
import o.h87;
import o.io2;
import o.j24;
import o.k24;
import o.mo2;
import o.vu2;
/* loaded from: classes3.dex */
public abstract class FlowKt {
    public static final gz4 a() {
        return h87.a(0, 1, BufferOverflow.DROP_OLDEST);
    }

    public static final void b(io2 io2Var, j24 j24Var, vu2 vu2Var, vu2 vu2Var2) {
        cr3.f(io2Var, "<this>");
        cr3.f(j24Var, "lifecycleOwner");
        cr3.f(vu2Var2, "success");
        mo2.J(mo2.g(mo2.M(io2Var, new FlowKt$safeCollect$1(vu2Var2, null)), new FlowKt$safeCollect$2(vu2Var, null)), k24.a(j24Var));
    }

    public static /* synthetic */ void c(io2 io2Var, j24 j24Var, vu2 vu2Var, vu2 vu2Var2, int i, Object obj) {
        if ((i & 2) != 0) {
            vu2Var = null;
        }
        b(io2Var, j24Var, vu2Var, vu2Var2);
    }
}
