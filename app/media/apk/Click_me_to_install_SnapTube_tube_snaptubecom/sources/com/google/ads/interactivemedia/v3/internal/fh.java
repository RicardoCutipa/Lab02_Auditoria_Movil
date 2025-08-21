package com.google.ads.interactivemedia.v3.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
/* loaded from: classes2.dex */
public class fh {
    private final fi a;
    private final fm b;
    private fj c;
    private final int d = 940;

    public fh(fk fkVar, fm fmVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.b = fmVar;
        this.a = new fi(fkVar, j, 0L, j3, 0L, j5, 188L);
    }

    public final fy a() {
        return this.a;
    }

    public final boolean b() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long d;
        fj fjVar = this.c;
        if (fjVar != null) {
            d = fjVar.d();
            if (d == j) {
                return;
            }
        }
        long b = this.a.b(j);
        j2 = this.a.c;
        j3 = this.a.d;
        j4 = this.a.e;
        j5 = this.a.f;
        j6 = this.a.g;
        this.c = new fj(j, b, j2, j3, j4, j5, j6);
    }

    public final int a(fr frVar, fx fxVar, ho hoVar) throws InterruptedException, IOException {
        long a;
        long b;
        long e;
        long c;
        int i;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        fm fmVar = (fm) qi.a(this.b);
        while (true) {
            fj fjVar = (fj) qi.a(this.c);
            a = fjVar.a();
            b = fjVar.b();
            e = fjVar.e();
            if (b - a <= this.d) {
                a(false, a);
                return a(frVar, a, fxVar);
            } else if (!a(frVar, e)) {
                return a(frVar, e, fxVar);
            } else {
                frVar.a();
                c = fjVar.c();
                fl a2 = fmVar.a(frVar, c);
                i = a2.b;
                if (i == -3) {
                    a(false, e);
                    return a(frVar, e, fxVar);
                } else if (i == -2) {
                    j6 = a2.c;
                    j7 = a2.d;
                    fjVar.a(j6, j7);
                } else if (i != -1) {
                    if (i == 0) {
                        j = a2.d;
                        a(true, j);
                        j2 = a2.d;
                        a(frVar, j2);
                        j3 = a2.d;
                        return a(frVar, j3, fxVar);
                    }
                    throw new IllegalStateException("Invalid case");
                } else {
                    j4 = a2.c;
                    j5 = a2.d;
                    fjVar.b(j4, j5);
                }
            }
        }
    }

    private final void a(boolean z, long j) {
        this.c = null;
        this.b.a();
    }

    private static boolean a(fr frVar, long j) throws IOException, InterruptedException {
        long c = j - frVar.c();
        if (c < 0 || c > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        frVar.b((int) c);
        return true;
    }

    private static int a(fr frVar, long j, fx fxVar) {
        if (j == frVar.c()) {
            return 0;
        }
        fxVar.a = j;
        return 1;
    }
}
