package com.snaptube.ad.mediation.request;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import o.cc6;
import o.cr3;
import o.io2;
import o.mo2;
import o.nf1;
/* loaded from: classes3.dex */
public final class RequestSequence {
    public static final a f = new a(null);
    public static final String g = "RequestSequence";
    public final cc6 a;
    public final List b;
    public final String c;
    public final String d;
    public final AtomicBoolean e;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public RequestSequence(cc6 cc6Var, List list, String str, String str2) {
        cr3.f(cc6Var, "requestModel");
        cr3.f(list, "layers");
        cr3.f(str, "version");
        cr3.f(str2, "requestId");
        this.a = cc6Var;
        this.b = list;
        this.c = str;
        this.d = str2;
        this.e = new AtomicBoolean(false);
    }

    public final List d() {
        return this.b;
    }

    public final String e() {
        return this.c;
    }

    public final io2 f() {
        io2 b;
        b = FlowKt__MergeKt.b(mo2.E(new RequestSequence$request$1(this, null)), 0, new RequestSequence$request$2(null), 1, null);
        return b;
    }
}
