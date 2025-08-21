package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
public final class nm implements mt {
    public final nl a;
    private final mq b;
    private final int c;
    private boolean d;
    private final /* synthetic */ nl e;

    public nm(nl nlVar, nl nlVar2, mq mqVar, int i) {
        this.e = nlVar;
        this.a = nlVar2;
        this.b = mqVar;
        this.c = i;
    }

    private final void d() {
        lr lrVar;
        int[] iArr;
        bs[] bsVarArr;
        long j;
        if (!this.d) {
            lrVar = this.e.i;
            iArr = this.e.d;
            int i = iArr[this.c];
            bsVarArr = this.e.e;
            bs bsVar = bsVarArr[this.c];
            j = this.e.u;
            lrVar.a(i, bsVar, 0, null, j);
            this.d = true;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a(bu buVar, ex exVar, boolean z) {
        if (this.e.f()) {
            return -3;
        }
        d();
        mq mqVar = this.b;
        nl nlVar = this.e;
        return mqVar.a(buVar, exVar, z, nlVar.c, nlVar.b);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a_(long j) {
        if (this.e.f()) {
            return 0;
        }
        d();
        if (this.e.c && j > this.b.i()) {
            return this.b.o();
        }
        int b = this.b.b(j, true, true);
        if (b == -1) {
            return 0;
        }
        return b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final boolean b() {
        nl nlVar = this.e;
        if (!nlVar.c) {
            if (nlVar.f() || !this.b.d()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final void c() throws IOException {
    }

    public final void a() {
        boolean[] zArr;
        boolean[] zArr2;
        zArr = this.e.f;
        qi.c(zArr[this.c]);
        zArr2 = this.e.f;
        zArr2[this.c] = false;
    }
}
