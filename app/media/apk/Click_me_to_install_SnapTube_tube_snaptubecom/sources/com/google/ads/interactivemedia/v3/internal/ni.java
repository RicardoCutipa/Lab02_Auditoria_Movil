package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ni implements gc {
    public bs a;
    private final int b;
    private final int c;
    private final bs d;
    private final fp e = new fp();
    private gc f;
    private long g;

    public ni(int i, int i2, bs bsVar) {
        this.b = i;
        this.c = i2;
        this.d = bsVar;
    }

    public final void a(nj njVar, long j) {
        if (njVar == null) {
            this.f = this.e;
            return;
        }
        this.g = j;
        gc a = njVar.a(this.c);
        this.f = a;
        bs bsVar = this.a;
        if (bsVar != null) {
            a.a(bsVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(bs bsVar) {
        bs bsVar2 = this.d;
        if (bsVar2 != null) {
            bsVar = bsVar.a(bsVar2);
        }
        this.a = bsVar;
        this.f.a(bsVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final int a(fr frVar, int i, boolean z) throws IOException, InterruptedException {
        return this.f.a(frVar, i, z);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(ut utVar, int i) {
        this.f.a(utVar, i);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(long j, int i, int i2, int i3, gd gdVar) {
        long j2 = this.g;
        if (j2 != C.TIME_UNSET && j >= j2) {
            this.f = this.e;
        }
        this.f.a(j, i, i2, i3, gdVar);
    }
}
