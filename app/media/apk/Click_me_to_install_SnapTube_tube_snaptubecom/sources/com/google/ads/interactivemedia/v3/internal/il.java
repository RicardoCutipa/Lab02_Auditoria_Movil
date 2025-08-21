package com.google.ads.interactivemedia.v3.internal;

import android.util.Pair;
/* loaded from: classes2.dex */
public final class il implements ic {
    private final String a;
    private final ut b;
    private final us c;
    private gc d;
    private bs e;
    private String f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long k;
    private boolean l;
    private int m;
    private int n;

    /* renamed from: o  reason: collision with root package name */
    private int f154o;
    private boolean p;
    private long q;
    private int r;
    private long s;
    private int t;

    public il(String str) {
        this.a = str;
        ut utVar = new ut(1024);
        this.b = utVar;
        this.c = new us(utVar.a);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a() {
        this.g = 0;
        this.l = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void b() {
    }

    private static long b(us usVar) {
        return usVar.c((usVar.c(2) + 1) << 3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(fs fsVar, jd jdVar) {
        jdVar.a();
        this.d = fsVar.a(jdVar.b(), 1);
        this.f = jdVar.c();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(long j, int i) {
        this.k = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x014b, code lost:
        if (r23.l != false) goto L86;
     */
    @Override // com.google.ads.interactivemedia.v3.internal.ic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.ads.interactivemedia.v3.internal.ut r24) throws com.google.ads.interactivemedia.v3.internal.ca {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.il.a(com.google.ads.interactivemedia.v3.internal.ut):void");
    }

    private final int a(us usVar) throws ca {
        int a = usVar.a();
        Pair<Integer, Integer> a2 = ub.a(usVar, true);
        this.r = ((Integer) a2.first).intValue();
        this.t = ((Integer) a2.second).intValue();
        return a - usVar.a();
    }
}
