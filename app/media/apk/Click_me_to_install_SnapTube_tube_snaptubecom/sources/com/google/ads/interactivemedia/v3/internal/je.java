package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
/* loaded from: classes2.dex */
final class je {
    private final List<bs> a;
    private final gc[] b;

    public je(List<bs> list) {
        this.a = list;
        this.b = new gc[list.size()];
    }

    public final void a(fs fsVar, jd jdVar) {
        for (int i = 0; i < this.b.length; i++) {
            jdVar.a();
            gc a = fsVar.a(jdVar.b(), 3);
            bs bsVar = this.a.get(i);
            String str = bsVar.h;
            boolean z = MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str);
            String valueOf = String.valueOf(str);
            qi.a(z, valueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(valueOf) : new String("Invalid closed caption mime type provided: "));
            a.a(bs.a(jdVar.c(), str, (String) null, -1, bsVar.c, bsVar.x, bsVar.y, (fa) null, Long.MAX_VALUE, bsVar.j));
            this.b[i] = a;
        }
    }

    public final void a(long j, ut utVar) {
        if (utVar.b() < 9) {
            return;
        }
        int l = utVar.l();
        int l2 = utVar.l();
        int e = utVar.e();
        if (l == 434 && l2 == rb.a && e == 3) {
            rb.b(j, utVar, this.b);
        }
    }
}
