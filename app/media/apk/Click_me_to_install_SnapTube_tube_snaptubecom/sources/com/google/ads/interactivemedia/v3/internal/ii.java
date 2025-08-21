package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class ii implements ic {
    private final ir a;
    private String b;
    private gc c;
    private ij d;
    private boolean e;
    private long l;
    private long m;
    private final boolean[] f = new boolean[3];
    private final in g = new in(32, 128);
    private final in h = new in(33, 128);
    private final in i = new in(34, 128);
    private final in j = new in(39, 128);
    private final in k = new in(40, 128);
    private final ut n = new ut();

    public ii(ir irVar) {
        this.a = irVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a() {
        up.a(this.f);
        this.g.a();
        this.h.a();
        this.i.a();
        this.j.a();
        this.k.a();
        this.d.a();
        this.l = 0L;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void b() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(fs fsVar, jd jdVar) {
        jdVar.a();
        this.b = jdVar.c();
        gc a = fsVar.a(jdVar.b(), 2);
        this.c = a;
        this.d = new ij(a);
        this.a.a(fsVar, jdVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(long j, int i) {
        this.m = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0322  */
    @Override // com.google.ads.interactivemedia.v3.internal.ic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.ads.interactivemedia.v3.internal.ut r33) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ii.a(com.google.ads.interactivemedia.v3.internal.ut):void");
    }

    private final void a(byte[] bArr, int i, int i2) {
        if (this.e) {
            this.d.a(bArr, i, i2);
        } else {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }
}
