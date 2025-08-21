package com.google.ads.interactivemedia.v3.internal;

import android.util.SparseArray;
/* loaded from: classes2.dex */
final class ig {
    private final gc a;
    private final boolean b;
    private final boolean c;
    private final uu f;
    private byte[] g;
    private int h;
    private int i;
    private long j;
    private boolean k;
    private long l;

    /* renamed from: o  reason: collision with root package name */
    private boolean f152o;
    private long p;
    private long q;
    private boolean r;
    private final SparseArray<ur> d = new SparseArray<>();
    private final SparseArray<uq> e = new SparseArray<>();
    private ih m = new ih((byte) 0);
    private ih n = new ih((byte) 0);

    public ig(gc gcVar, boolean z, boolean z2) {
        this.a = gcVar;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new uu(bArr, 0, 0);
        b();
    }

    public final boolean a() {
        return this.c;
    }

    public final void b() {
        this.k = false;
        this.f152o = false;
        this.n.a();
    }

    public final void a(ur urVar) {
        this.d.append(urVar.d, urVar);
    }

    public final void a(uq uqVar) {
        this.e.append(uqVar.a, uqVar);
    }

    public final void a(long j, int i, long j2) {
        this.i = i;
        this.l = j2;
        this.j = j;
        if (!this.b || i != 1) {
            if (!this.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        ih ihVar = this.m;
        this.m = this.n;
        this.n = ihVar;
        ihVar.a();
        this.h = 0;
        this.k = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(byte[] r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ig.a(byte[], int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r1 != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(long r15, int r17, boolean r18, boolean r19) {
        /*
            r14 = this;
            r0 = r14
            int r1 = r0.i
            r2 = 9
            r3 = 0
            r4 = 1
            if (r1 == r2) goto L17
            boolean r1 = r0.c
            if (r1 == 0) goto L3e
            com.google.ads.interactivemedia.v3.internal.ih r1 = r0.n
            com.google.ads.interactivemedia.v3.internal.ih r2 = r0.m
            boolean r1 = com.google.ads.interactivemedia.v3.internal.ih.a(r1, r2)
            if (r1 == 0) goto L3e
        L17:
            if (r18 == 0) goto L32
            boolean r1 = r0.f152o
            if (r1 == 0) goto L32
            long r1 = r0.j
            long r5 = r15 - r1
            int r6 = (int) r5
            int r12 = r17 + r6
            boolean r10 = r0.r
            long r5 = r0.p
            long r1 = r1 - r5
            int r11 = (int) r1
            com.google.ads.interactivemedia.v3.internal.gc r7 = r0.a
            long r8 = r0.q
            r13 = 0
            r7.a(r8, r10, r11, r12, r13)
        L32:
            long r1 = r0.j
            r0.p = r1
            long r1 = r0.l
            r0.q = r1
            r0.r = r3
            r0.f152o = r4
        L3e:
            boolean r1 = r0.b
            if (r1 == 0) goto L49
            com.google.ads.interactivemedia.v3.internal.ih r1 = r0.n
            boolean r1 = r1.b()
            goto L4b
        L49:
            r1 = r19
        L4b:
            boolean r2 = r0.r
            int r5 = r0.i
            r6 = 5
            if (r5 == r6) goto L56
            if (r1 == 0) goto L57
            if (r5 != r4) goto L57
        L56:
            r3 = 1
        L57:
            r1 = r2 | r3
            r0.r = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ig.a(long, int, boolean, boolean):boolean");
    }
}
