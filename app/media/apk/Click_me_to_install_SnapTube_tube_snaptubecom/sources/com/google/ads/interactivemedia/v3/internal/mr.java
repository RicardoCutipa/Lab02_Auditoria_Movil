package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class mr {
    public final long a;
    public final long b;
    public boolean c;
    public se d;
    public mr e;

    public mr(long j, int i) {
        this.a = j;
        this.b = j + i;
    }

    public final int a(long j) {
        return ((int) (j - this.a)) + this.d.b;
    }

    public final mr a() {
        this.d = null;
        mr mrVar = this.e;
        this.e = null;
        return mrVar;
    }
}
