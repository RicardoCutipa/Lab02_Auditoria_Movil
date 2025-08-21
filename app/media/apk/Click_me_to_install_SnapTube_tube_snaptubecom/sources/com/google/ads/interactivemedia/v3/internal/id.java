package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class id implements ic {
    private static final double[] c = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String a;
    private gc b;
    private boolean d;
    private long e;
    private final je f;
    private final ut g;
    private final boolean[] h;
    private final ie i;
    private final in j;
    private long k;
    private boolean l;
    private long m;
    private long n;

    /* renamed from: o  reason: collision with root package name */
    private long f150o;
    private boolean p;
    private boolean q;

    public id() {
        this(null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a() {
        up.a(this.h);
        this.i.a();
        if (this.f != null) {
            this.j.a();
        }
        this.k = 0L;
        this.l = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void b() {
    }

    public id(je jeVar) {
        this.f = jeVar;
        this.h = new boolean[4];
        this.i = new ie(128);
        if (jeVar != null) {
            this.j = new in(178, 128);
            this.g = new ut();
            return;
        }
        this.j = null;
        this.g = null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(fs fsVar, jd jdVar) {
        jdVar.a();
        this.a = jdVar.c();
        this.b = fsVar.a(jdVar.b(), 2);
        je jeVar = this.f;
        if (jeVar != null) {
            jeVar.a(fsVar, jdVar);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ic
    public final void a(long j, int i) {
        this.m = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c8  */
    @Override // com.google.ads.interactivemedia.v3.internal.ic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.ads.interactivemedia.v3.internal.ut r29) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.id.a(com.google.ads.interactivemedia.v3.internal.ut):void");
    }
}
