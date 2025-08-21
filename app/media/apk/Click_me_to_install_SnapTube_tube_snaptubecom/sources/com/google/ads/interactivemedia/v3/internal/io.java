package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class io implements iz {
    private final ic a;
    private final us b = new us(new byte[10]);
    private int c = 0;
    private int d;
    private ve e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private boolean k;
    private long l;

    public io(ic icVar) {
        this.a = icVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.iz
    public final void a(ve veVar, fs fsVar, jd jdVar) {
        this.e = veVar;
        this.a.a(fsVar, jdVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.iz
    public final void a() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0083 -> B:37:0x0088). Please submit an issue!!! */
    @Override // com.google.ads.interactivemedia.v3.internal.iz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.ads.interactivemedia.v3.internal.ut r16, int r17) throws com.google.ads.interactivemedia.v3.internal.ca {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.io.a(com.google.ads.interactivemedia.v3.internal.ut, int):void");
    }

    private final void a(int i) {
        this.c = i;
        this.d = 0;
    }

    private final boolean a(ut utVar, byte[] bArr, int i) {
        int min = Math.min(utVar.b(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            utVar.d(min);
        } else {
            utVar.a(bArr, this.d, min);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }
}
