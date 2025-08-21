package com.google.ads.interactivemedia.v3.internal;
/* renamed from: com.google.ads.interactivemedia.v3.internal.if  reason: invalid class name */
/* loaded from: classes2.dex */
public final class Cif implements ic {
    private final ir a;
    private final boolean b;
    private final boolean c;
    private long g;
    private String i;
    private gc j;
    private ig k;
    private boolean l;
    private long m;
    private boolean n;
    private final boolean[] h = new boolean[3];
    private final in d = new in(7, 128);
    private final in e = new in(8, 128);
    private final in f = new in(6, 128);

    /* renamed from: o  reason: collision with root package name */
    private final ut f151o = new ut();

    public Cif(ir irVar, boolean z, boolean z2) {
        this.a = irVar;
        this.b = z;
        this.c = z2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a() {
        up.a(this.h);
        this.d.a();
        this.e.a();
        this.f.a();
        this.k.b();
        this.g = 0L;
        this.n = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void b() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(fs fsVar, jd jdVar) {
        jdVar.a();
        this.i = jdVar.c();
        gc a = fsVar.a(jdVar.b(), 2);
        this.j = a;
        this.k = new ig(a, this.b, this.c);
        this.a.a(fsVar, jdVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(long j, int i) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x017a  */
    @Override // com.google.ads.interactivemedia.v3.internal.ic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.ads.interactivemedia.v3.internal.ut r31) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.Cif.a(com.google.ads.interactivemedia.v3.internal.ut):void");
    }

    private final void a(byte[] bArr, int i, int i2) {
        if (!this.l || this.k.a()) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }
}
