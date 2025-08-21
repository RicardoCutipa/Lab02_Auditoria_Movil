package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
/* loaded from: classes2.dex */
public final class is implements ip {
    private ve a;
    private gc b;
    private boolean c;

    @Override // com.google.ads.interactivemedia.v3.internal.ip
    public final void a(ve veVar, fs fsVar, jd jdVar) {
        this.a = veVar;
        jdVar.a();
        gc a = fsVar.a(jdVar.b(), 4);
        this.b = a;
        a.a(bs.a(jdVar.c(), MimeTypes.APPLICATION_SCTE35, (String) null, -1, (fa) null));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ip
    public final void a(ut utVar) {
        if (!this.c) {
            if (this.a.c() == C.TIME_UNSET) {
                return;
            }
            this.b.a(bs.a(null, MimeTypes.APPLICATION_SCTE35, this.a.c()));
            this.c = true;
        }
        int b = utVar.b();
        this.b.a(utVar, b);
        this.b.a(this.a.b(), 1, b, 0, null);
    }
}
