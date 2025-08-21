package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class rk implements Comparable<rk> {
    public final boolean a;
    private final rl b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;

    public rk(bs bsVar, rl rlVar, int i) {
        int i2;
        this.b = rlVar;
        boolean z = false;
        this.c = ri.a(i, false) ? 1 : 0;
        this.d = ri.a(bsVar, rlVar.v);
        if ((bsVar.c & 1) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        this.e = i2;
        int i3 = bsVar.s;
        this.f = i3;
        this.g = bsVar.t;
        int i4 = bsVar.d;
        this.h = i4;
        if ((i4 == -1 || i4 <= rlVar.m) && (i3 == -1 || i3 <= rlVar.l)) {
            z = true;
        }
        this.a = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0028, code lost:
        r0 = com.google.ads.interactivemedia.v3.internal.ri.c(r4.h, r5.h);
     */
    @Override // java.lang.Comparable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(com.google.ads.interactivemedia.v3.internal.rk r5) {
        /*
            r4 = this;
            int r0 = r4.c
            int r1 = r5.c
            if (r0 == r1) goto Lb
            int r5 = com.google.ads.interactivemedia.v3.internal.ri.a(r0, r1)
            return r5
        Lb:
            int r0 = r4.d
            int r1 = r5.d
            if (r0 == r1) goto L16
            int r5 = com.google.ads.interactivemedia.v3.internal.ri.a(r0, r1)
            return r5
        L16:
            boolean r0 = r4.a
            boolean r1 = r5.a
            r2 = -1
            r3 = 1
            if (r0 == r1) goto L22
            if (r0 == 0) goto L21
            return r3
        L21:
            return r2
        L22:
            com.google.ads.interactivemedia.v3.internal.rl r0 = r4.b
            boolean r0 = r0.q
            if (r0 == 0) goto L36
            int r0 = r4.h
            int r1 = r5.h
            int r0 = com.google.ads.interactivemedia.v3.internal.ri.b(r0, r1)
            if (r0 == 0) goto L36
            if (r0 <= 0) goto L35
            return r2
        L35:
            return r3
        L36:
            int r0 = r4.e
            int r1 = r5.e
            if (r0 == r1) goto L41
            int r5 = com.google.ads.interactivemedia.v3.internal.ri.a(r0, r1)
            return r5
        L41:
            boolean r0 = r4.a
            if (r0 == 0) goto L4a
            int r0 = r4.c
            if (r0 != r3) goto L4a
            r2 = 1
        L4a:
            int r0 = r4.f
            int r1 = r5.f
            if (r0 == r1) goto L57
            int r5 = com.google.ads.interactivemedia.v3.internal.ri.a(r0, r1)
        L54:
            int r2 = r2 * r5
            return r2
        L57:
            int r0 = r4.g
            int r1 = r5.g
            if (r0 == r1) goto L62
            int r5 = com.google.ads.interactivemedia.v3.internal.ri.a(r0, r1)
            goto L54
        L62:
            int r0 = r4.h
            int r5 = r5.h
            int r5 = com.google.ads.interactivemedia.v3.internal.ri.a(r0, r5)
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.rk.compareTo(com.google.ads.interactivemedia.v3.internal.rk):int");
    }
}
