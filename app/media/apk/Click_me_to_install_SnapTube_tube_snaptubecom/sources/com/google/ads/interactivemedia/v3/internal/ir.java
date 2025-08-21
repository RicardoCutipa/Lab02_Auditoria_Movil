package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
/* loaded from: classes2.dex */
final class ir {
    private final List<bs> a;
    private final gc[] b;

    public ir(List<bs> list) {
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
            String str2 = bsVar.a;
            if (str2 == null) {
                str2 = jdVar.c();
            }
            a.a(bs.a(str2, str, (String) null, -1, bsVar.c, bsVar.x, bsVar.y, (fa) null, Long.MAX_VALUE, bsVar.j));
            this.b[i] = a;
        }
    }

    public final void a(long j, ut utVar) {
        rb.a(j, utVar, this.b);
    }
}
