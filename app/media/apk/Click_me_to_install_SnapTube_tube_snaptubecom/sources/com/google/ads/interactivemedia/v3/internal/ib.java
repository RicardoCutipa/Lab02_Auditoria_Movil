package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class ib implements ic {
    private final List<ja> a;
    private final gc[] b;
    private boolean c;
    private int d;
    private int e;
    private long f;

    public ib(List<ja> list) {
        this.a = list;
        this.b = new gc[list.size()];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a() {
        this.c = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void b() {
        if (this.c) {
            for (gc gcVar : this.b) {
                gcVar.a(this.f, 1, this.e, 0, null);
            }
            this.c = false;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(fs fsVar, jd jdVar) {
        for (int i = 0; i < this.b.length; i++) {
            ja jaVar = this.a.get(i);
            jdVar.a();
            gc a = fsVar.a(jdVar.b(), 3);
            a.a(bs.a(jdVar.c(), MimeTypes.APPLICATION_DVBSUBS, (String) null, -1, 0, Collections.singletonList(jaVar.b), jaVar.a, (fa) null));
            this.b[i] = a;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.c = true;
        this.f = j;
        this.e = 0;
        this.d = 2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(ut utVar) {
        gc[] gcVarArr;
        if (this.c) {
            if (this.d != 2 || a(utVar, 32)) {
                if (this.d != 1 || a(utVar, 0)) {
                    int d = utVar.d();
                    int b = utVar.b();
                    for (gc gcVar : this.b) {
                        utVar.c(d);
                        gcVar.a(utVar, b);
                    }
                    this.e += b;
                }
            }
        }
    }

    private final boolean a(ut utVar, int i) {
        if (utVar.b() == 0) {
            return false;
        }
        if (utVar.e() != i) {
            this.c = false;
        }
        this.d--;
        return this.c;
    }
}
