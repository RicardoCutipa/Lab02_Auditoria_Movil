package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class ih {
    private boolean a;
    private boolean b;
    private ur c;
    private int d;
    private int e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private int n;

    /* renamed from: o  reason: collision with root package name */
    private int f153o;
    private int p;

    private ih() {
    }

    public final void a() {
        this.b = false;
        this.a = false;
    }

    public final boolean b() {
        if (this.b) {
            int i = this.e;
            if (i == 7 || i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public /* synthetic */ ih(byte b) {
        this();
    }

    public final void a(int i) {
        this.e = i;
        this.b = true;
    }

    public final void a(ur urVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
        this.c = urVar;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = i5;
        this.m = i6;
        this.n = i7;
        this.f153o = i8;
        this.p = i9;
        this.a = true;
        this.b = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(ih ihVar) {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        if (this.a) {
            return (ihVar.a && this.f == ihVar.f && this.g == ihVar.g && this.h == ihVar.h && (!this.i || !ihVar.i || this.j == ihVar.j) && (((i = this.d) == (i2 = ihVar.d) || (i != 0 && i2 != 0)) && (((i3 = this.c.k) != 0 || ihVar.c.k != 0 || (this.m == ihVar.m && this.n == ihVar.n)) && ((i3 != 1 || ihVar.c.k != 1 || (this.f153o == ihVar.f153o && this.p == ihVar.p)) && (z = this.k) == (z2 = ihVar.k) && (!z || !z2 || this.l == ihVar.l))))) ? false : true;
        }
        return false;
    }
}
