package com.google.ads.interactivemedia.v3.internal;

import java.util.List;
/* loaded from: classes2.dex */
public class qm implements ok, qu {
    private final qu a;
    private final List<lc> b;
    private final fn c;
    private final long d;

    public qm(fn fnVar, long j) {
        this.c = fnVar;
        this.d = j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qu
    public final tv<qr> a() {
        return new lb(this.a.a(), this.b);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public boolean b() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public long b_() {
        return 0L;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public int c(long j) {
        return this.c.a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public long b(long j, long j2) {
        return this.c.d[(int) j];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qu
    public final tv<qr> a(qn qnVar) {
        return new lb(this.a.a(qnVar), this.b);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public ox b(long j) {
        fn fnVar = this.c;
        int i = (int) j;
        return new ox(null, fnVar.c[i], fnVar.b[i]);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public long a(long j) {
        return this.c.e[(int) j] - this.d;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ok
    public long a(long j, long j2) {
        return this.c.b(j + this.d);
    }
}
