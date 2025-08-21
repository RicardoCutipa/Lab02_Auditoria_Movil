package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class hr {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final bs f;
    public final int g;
    public final long[] h;
    public final long[] i;
    public final int j;
    private final hs[] k;

    public hr(int i, int i2, long j, long j2, long j3, bs bsVar, int i3, hs[] hsVarArr, int i4, long[] jArr, long[] jArr2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = bsVar;
        this.g = i3;
        this.k = hsVarArr;
        this.j = i4;
        this.h = jArr;
        this.i = jArr2;
    }

    public final hs a(int i) {
        hs[] hsVarArr = this.k;
        if (hsVarArr == null) {
            return null;
        }
        return hsVarArr[i];
    }
}
