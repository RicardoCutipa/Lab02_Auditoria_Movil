package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
final class iu implements fm {
    private final ve a;
    private final ut b = new ut();
    private final int c;

    public iu(int i, ve veVar) {
        this.c = i;
        this.a = veVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fm
    public final fl a(fr frVar, long j) throws IOException, InterruptedException {
        int a;
        int a2;
        long c = frVar.c();
        int min = (int) Math.min(112800L, frVar.d() - c);
        this.b.a(min);
        frVar.c(this.b.a, 0, min);
        ut utVar = this.b;
        int c2 = utVar.c();
        long j2 = -1;
        long j3 = -1;
        long j4 = -9223372036854775807L;
        while (utVar.b() >= 188 && (a2 = (a = ho.a(utVar.a, utVar.d(), c2)) + 188) <= c2) {
            long a3 = ho.a(utVar, a, this.c);
            if (a3 != C.TIME_UNSET) {
                long b = this.a.b(a3);
                if (b > j) {
                    if (j4 == C.TIME_UNSET) {
                        return fl.a(b, c);
                    }
                    return fl.a(c + j3);
                } else if (100000 + b > j) {
                    return fl.a(c + a);
                } else {
                    j3 = a;
                    j4 = b;
                }
            }
            utVar.c(a2);
            j2 = a2;
        }
        if (j4 != C.TIME_UNSET) {
            return fl.b(j4, c + j2);
        }
        return fl.a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fm
    public final void a() {
        ut utVar = this.b;
        byte[] bArr = vf.f;
        utVar.a(bArr, bArr.length);
    }
}
