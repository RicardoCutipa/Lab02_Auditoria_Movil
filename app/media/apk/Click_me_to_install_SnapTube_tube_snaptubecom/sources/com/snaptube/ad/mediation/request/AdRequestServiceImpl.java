package com.snaptube.ad.mediation.request;

import kotlinx.coroutines.flow.FlowKt__MergeKt;
import o.cc6;
import o.cr3;
import o.ii6;
import o.io2;
import o.mo2;
import o.nf1;
import o.wb;
/* loaded from: classes3.dex */
public final class AdRequestServiceImpl implements wb {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.wb
    public io2 a(cc6 cc6Var, ii6 ii6Var) {
        io2 b;
        cr3.f(cc6Var, "requestModel");
        cr3.f(ii6Var, "validCondition");
        b = FlowKt__MergeKt.b(mo2.E(new AdRequestServiceImpl$request$1(cc6Var, ii6Var, this, null)), 0, new AdRequestServiceImpl$request$2(null), 1, null);
        return mo2.g(b, new AdRequestServiceImpl$request$3(null));
    }

    public final boolean c(float f) {
        return f == 0.0f;
    }
}
