package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class lf implements mt {
    public final mt a;
    private boolean b;
    private final /* synthetic */ le c;

    public lf(le leVar, mt mtVar) {
        this.c = leVar;
        this.a = mtVar;
    }

    public final void a() {
        this.b = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a_(long j) {
        if (this.c.f()) {
            return -3;
        }
        return this.a.a_(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final boolean b() {
        if (!this.c.f() && this.a.b()) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final void c() throws IOException {
        this.a.c();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a(bu buVar, ex exVar, boolean z) {
        if (this.c.f()) {
            return -3;
        }
        if (this.b) {
            exVar.a(4);
            return -4;
        }
        int a = this.a.a(buVar, exVar, z);
        if (a == -5) {
            bs bsVar = buVar.a;
            int i = bsVar.v;
            if (i != 0 || bsVar.w != 0) {
                le leVar = this.c;
                if (leVar.b != 0) {
                    i = 0;
                }
                buVar.a = bsVar.a(i, leVar.c == Long.MIN_VALUE ? bsVar.w : 0);
            }
            return -5;
        }
        le leVar2 = this.c;
        long j = leVar2.c;
        if (j == Long.MIN_VALUE || ((a != -4 || exVar.c < j) && !(a == -3 && leVar2.d() == Long.MIN_VALUE))) {
            return a;
        }
        exVar.a();
        exVar.a(4);
        this.b = true;
        return -4;
    }
}
