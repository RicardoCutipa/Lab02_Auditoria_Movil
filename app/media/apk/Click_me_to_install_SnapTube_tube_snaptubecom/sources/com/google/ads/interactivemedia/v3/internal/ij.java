package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class ij {
    private final gc a;
    private long b;
    private boolean c;
    private int d;
    private long e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private long k;
    private long l;
    private boolean m;

    public ij(gc gcVar) {
        this.a = gcVar;
    }

    public final void a() {
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
    }

    public final void a(long j, int i, int i2, long j2) {
        boolean z = false;
        this.g = false;
        this.h = false;
        this.e = j2;
        this.d = 0;
        this.b = j;
        if (i2 >= 32) {
            if (!this.j && this.i) {
                a(i);
                this.i = false;
            }
            if (i2 <= 34) {
                this.h = !this.j;
                this.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        this.c = z2;
        this.f = (z2 || i2 <= 9) ? true : true;
    }

    public final void a(byte[] bArr, int i, int i2) {
        if (this.f) {
            int i3 = this.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                this.g = (bArr[i4] & 128) != 0;
                this.f = false;
                return;
            }
            this.d = i3 + (i2 - i);
        }
    }

    public final void a(long j, int i) {
        if (this.j && this.g) {
            this.m = this.c;
            this.j = false;
        } else if (this.h || this.g) {
            if (this.i) {
                a(i + ((int) (j - this.b)));
            }
            this.k = this.b;
            this.l = this.e;
            this.i = true;
            this.m = this.c;
        }
    }

    private final void a(int i) {
        boolean z = this.m;
        this.a.a(this.l, z ? 1 : 0, (int) (this.b - this.k), i, null);
    }
}
