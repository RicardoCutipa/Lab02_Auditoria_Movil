package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import o.em5;
import o.ju;
import o.pj0;
import o.tb2;
import o.x68;
/* loaded from: classes2.dex */
public final class u {
    public final List a;
    public final x68[] b;

    public u(List list) {
        this.a = list;
        this.b = new x68[list.size()];
    }

    public void a(long j, em5 em5Var) {
        if (em5Var.a() < 9) {
            return;
        }
        int k = em5Var.k();
        int k2 = em5Var.k();
        int z = em5Var.z();
        if (k == 434 && k2 == 1195456820 && z == 3) {
            pj0.b(j, em5Var, this.b);
        }
    }

    public void b(tb2 tb2Var, TsPayloadReader.d dVar) {
        boolean z;
        for (int i = 0; i < this.b.length; i++) {
            dVar.a();
            x68 track = tb2Var.track(dVar.c(), 3);
            Format format = (Format) this.a.get(i);
            String str = format.i;
            if (!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str)) {
                z = false;
            } else {
                z = true;
            }
            ju.b(z, "Invalid closed caption mime type provided: " + str);
            track.c(Format.K(dVar.b(), str, null, -1, format.c, format.A, format.B, null, Long.MAX_VALUE, format.k));
            this.b[i] = track;
        }
    }
}
