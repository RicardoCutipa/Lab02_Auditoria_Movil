package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;
/* loaded from: classes2.dex */
public class ei {
    private final dj[] a;
    private final ep b;
    private final er c;

    public ei(dj... djVarArr) {
        dj[] djVarArr2 = (dj[]) Arrays.copyOf(djVarArr, djVarArr.length + 2);
        this.a = djVarArr2;
        ep epVar = new ep();
        this.b = epVar;
        er erVar = new er();
        this.c = erVar;
        djVarArr2[djVarArr.length] = epVar;
        djVarArr2[djVarArr.length + 1] = erVar;
    }

    public dj[] a() {
        return this.a;
    }

    public long b() {
        return this.b.n();
    }

    public cc a(cc ccVar) {
        this.b.a(ccVar.d);
        return new cc(this.c.a(ccVar.b), this.c.b(ccVar.c), ccVar.d);
    }

    public long a(long j) {
        return this.c.a(j);
    }
}
