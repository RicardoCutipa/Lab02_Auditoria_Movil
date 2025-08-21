package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class ht {
    public hd a;
    public long b;
    public long c;
    public int d;
    public int e;
    public long[] f;
    public int[] g;
    public int[] h;
    public int[] i;
    public long[] j;
    public boolean[] k;
    public boolean l;
    public boolean[] m;
    public hs n;

    /* renamed from: o  reason: collision with root package name */
    public int f148o;
    public ut p;
    public boolean q;
    public long r;

    public final void a(int i) {
        ut utVar = this.p;
        if (utVar == null || utVar.c() < i) {
            this.p = new ut(i);
        }
        this.f148o = i;
        this.l = true;
        this.q = true;
    }

    public final long b(int i) {
        return this.j[i] + this.i[i];
    }

    public final boolean c(int i) {
        if (this.l && this.m[i]) {
            return true;
        }
        return false;
    }
}
