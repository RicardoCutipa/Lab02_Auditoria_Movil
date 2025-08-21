package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
final class iv {
    private boolean c;
    private boolean d;
    private boolean e;
    private final ve a = new ve(0);
    private long f = C.TIME_UNSET;
    private long g = C.TIME_UNSET;
    private long h = C.TIME_UNSET;
    private final ut b = new ut();

    public final boolean a() {
        return this.c;
    }

    public final long b() {
        return this.h;
    }

    public final ve c() {
        return this.a;
    }

    public final int a(fr frVar, fx fxVar, int i) throws IOException, InterruptedException {
        if (i <= 0) {
            return a(frVar);
        }
        boolean z = this.e;
        long j = C.TIME_UNSET;
        if (!z) {
            long d = frVar.d();
            int min = (int) Math.min(112800L, d);
            long j2 = d - min;
            if (frVar.c() != j2) {
                fxVar.a = j2;
                return 1;
            }
            this.b.a(min);
            frVar.a();
            frVar.c(this.b.a, 0, min);
            ut utVar = this.b;
            int d2 = utVar.d();
            int c = utVar.c() - 1;
            while (true) {
                if (c < d2) {
                    break;
                }
                if (utVar.a[c] == 71) {
                    long a = ho.a(utVar, c, i);
                    if (a != C.TIME_UNSET) {
                        j = a;
                        break;
                    }
                }
                c--;
            }
            this.g = j;
            this.e = true;
            return 0;
        } else if (this.g == C.TIME_UNSET) {
            return a(frVar);
        } else {
            if (!this.d) {
                int min2 = (int) Math.min(112800L, frVar.d());
                if (frVar.c() != 0) {
                    fxVar.a = 0L;
                    return 1;
                }
                this.b.a(min2);
                frVar.a();
                frVar.c(this.b.a, 0, min2);
                ut utVar2 = this.b;
                int d3 = utVar2.d();
                int c2 = utVar2.c();
                while (true) {
                    if (d3 >= c2) {
                        break;
                    }
                    if (utVar2.a[d3] == 71) {
                        long a2 = ho.a(utVar2, d3, i);
                        if (a2 != C.TIME_UNSET) {
                            j = a2;
                            break;
                        }
                    }
                    d3++;
                }
                this.f = j;
                this.d = true;
                return 0;
            }
            long j3 = this.f;
            if (j3 == C.TIME_UNSET) {
                return a(frVar);
            }
            this.h = this.a.b(this.g) - this.a.b(j3);
            return a(frVar);
        }
    }

    private final int a(fr frVar) {
        ut utVar = this.b;
        byte[] bArr = vf.f;
        utVar.a(bArr, bArr.length);
        this.c = true;
        frVar.a();
        return 0;
    }
}
