package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import o.em5;
import o.o38;
import o.tb2;
import o.x68;
/* loaded from: classes2.dex */
public final class t implements q {
    public o38 a;
    public x68 b;
    public boolean c;

    @Override // com.google.android.exoplayer2.extractor.ts.q
    public void a(o38 o38Var, tb2 tb2Var, TsPayloadReader.d dVar) {
        this.a = o38Var;
        dVar.a();
        x68 track = tb2Var.track(dVar.c(), 4);
        this.b = track;
        track.c(Format.F(dVar.b(), MimeTypes.APPLICATION_SCTE35, null, -1, null));
    }

    @Override // com.google.android.exoplayer2.extractor.ts.q
    public void b(em5 em5Var) {
        if (!this.c) {
            if (this.a.e() == C.TIME_UNSET) {
                return;
            }
            this.b.c(Format.E(null, MimeTypes.APPLICATION_SCTE35, this.a.e()));
            this.c = true;
        }
        int a = em5Var.a();
        this.b.d(em5Var, a);
        this.b.a(this.a.d(), 1, a, 0, null);
    }
}
