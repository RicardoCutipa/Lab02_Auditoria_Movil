package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class oh {
    public final boolean a;
    public final long b;
    public final long c;

    private oh(boolean z, long j, long j2) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public static oh a(ov ovVar, long j) {
        boolean z;
        boolean z2;
        long j2;
        int size = ovVar.c.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = ovVar.c.get(i2).b;
            if (i3 == 1 || i3 == 2) {
                z = true;
                break;
            }
        }
        z = false;
        long j3 = Long.MAX_VALUE;
        int i4 = 0;
        boolean z3 = false;
        long j4 = 0;
        boolean z4 = false;
        while (i4 < size) {
            rr rrVar = ovVar.c.get(i4);
            if (!z || rrVar.b != 3) {
                ok e = rrVar.c.get(i).e();
                if (e == null) {
                    return new oh(true, 0L, j);
                }
                z3 |= e.b();
                int c = e.c(j);
                if (c == 0) {
                    z2 = z;
                    j2 = 0;
                    j4 = 0;
                    z4 = true;
                } else if (!z4) {
                    z2 = z;
                    long b_ = e.b_();
                    long j5 = j3;
                    j4 = Math.max(j4, e.a(b_));
                    if (c != -1) {
                        long j6 = (b_ + c) - 1;
                        j2 = Math.min(j5, e.a(j6) + e.b(j6, j));
                    } else {
                        j2 = j5;
                    }
                }
                i4++;
                j3 = j2;
                z = z2;
                i = 0;
            }
            z2 = z;
            j2 = j3;
            i4++;
            j3 = j2;
            z = z2;
            i = 0;
        }
        return new oh(z3, j4, j3);
    }
}
