package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class nr extends ng {
    private static final fx a = new fx();
    private final nh b;
    private long k;
    private volatile boolean l;

    public nr(sn snVar, sr srVar, bs bsVar, int i, Object obj, nh nhVar) {
        super(snVar, srVar, 2, bsVar, i, obj, C.TIME_UNSET, C.TIME_UNSET);
        this.b = nhVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void a() {
        this.l = true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void b() throws IOException, InterruptedException {
        sr a2 = this.c.a(this.k);
        try {
            ty tyVar = this.j;
            fr frVar = new fr(tyVar, a2.d, tyVar.a(a2));
            if (this.k == 0) {
                this.b.a(null, C.TIME_UNSET, C.TIME_UNSET);
            }
            fq fqVar = this.b.a;
            boolean z = false;
            int i = 0;
            while (i == 0 && !this.l) {
                i = fqVar.a(frVar, a);
            }
            if (i != 1) {
                z = true;
            }
            qi.c(z);
            this.k = frVar.c() - this.c.d;
        } finally {
            vf.a((sn) this.j);
        }
    }
}
