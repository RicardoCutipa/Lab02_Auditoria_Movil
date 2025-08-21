package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class oc extends cq {
    private final long b;
    private final long c;
    private final int d;
    private final long e;
    private final long f;
    private final long g;
    private final tc h;
    private final Object i;

    public oc(long j, long j2, int i, long j3, long j4, long j5, tc tcVar, Object obj) {
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = tcVar;
        this.i = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final cs a(int i, cs csVar, boolean z) {
        qi.a(i, 0, this.h.a());
        return csVar.a(z ? this.h.a(i).a : null, z ? Integer.valueOf(this.d + i) : null, 0, this.h.c(i), at.b(this.h.a(i).b - this.h.a(0).b) - this.e);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final int b() {
        return 1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final int d() {
        return this.h.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    @Override // com.google.ads.interactivemedia.v3.internal.cq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.ads.interactivemedia.v3.internal.ct a(int r33, com.google.ads.interactivemedia.v3.internal.ct r34, boolean r35, long r36) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.oc.a(int, com.google.ads.interactivemedia.v3.internal.ct, boolean, long):com.google.ads.interactivemedia.v3.internal.ct");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final int a(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.d) >= 0 && intValue < this.h.a()) {
            return intValue;
        }
        return -1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final Object a(int i) {
        qi.a(i, 0, this.h.a());
        return Integer.valueOf(this.d + i);
    }
}
