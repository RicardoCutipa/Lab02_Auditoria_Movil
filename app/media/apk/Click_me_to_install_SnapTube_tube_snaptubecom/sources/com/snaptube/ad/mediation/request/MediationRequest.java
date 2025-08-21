package com.snaptube.ad.mediation.request;

import java.util.UUID;
import kotlin.b;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import o.cc6;
import o.cr3;
import o.i14;
import o.io2;
import o.mo2;
import o.nf1;
import o.tp4;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class MediationRequest {
    public static final a d = new a(null);
    public final cc6 a;
    public final tp4 b;
    public final i14 c;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public MediationRequest(cc6 cc6Var, tp4 tp4Var) {
        cr3.f(cc6Var, "requestModel");
        cr3.f(tp4Var, "config");
        this.a = cc6Var;
        this.b = tp4Var;
        this.c = b.b(new tu2() { // from class: com.snaptube.ad.mediation.request.MediationRequest$requestId$2
            @Override // o.tu2
            @NotNull
            public final String invoke() {
                return UUID.randomUUID().toString();
            }
        });
    }

    public final String d() {
        return (String) this.c.getValue();
    }

    public final io2 e() {
        io2 b;
        b = FlowKt__MergeKt.b(mo2.E(new MediationRequest$startRequest$1(this, null)), 0, new MediationRequest$startRequest$2(null), 1, null);
        return b;
    }
}
