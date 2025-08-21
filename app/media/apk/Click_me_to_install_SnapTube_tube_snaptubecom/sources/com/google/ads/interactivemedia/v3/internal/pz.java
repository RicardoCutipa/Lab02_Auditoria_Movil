package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class pz implements mt {
    private final int a;
    private final qa b;
    private int c = -1;

    public pz(qa qaVar, int i) {
        this.b = qaVar;
        this.a = i;
    }

    private final boolean e() {
        int i = this.c;
        if (i != -1 && i != -3 && i != -2) {
            return true;
        }
        return false;
    }

    public final void a() {
        qi.b(this.c == -1);
        this.c = this.b.a(this.a);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a_(long j) {
        if (e()) {
            return this.b.a(this.c, j);
        }
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final boolean b() {
        if (this.c != -3) {
            if (!e() || !this.b.c(this.c)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final void c() throws IOException {
        if (this.c != -2) {
            this.b.i();
            return;
        }
        throw new ahd(this.b.f().a(this.a).a(0).h);
    }

    public final void d() {
        if (this.c != -1) {
            this.b.b(this.a);
            this.c = -1;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a(bu buVar, ex exVar, boolean z) {
        if (this.c == -3) {
            exVar.b(4);
            return -4;
        } else if (e()) {
            return this.b.a(this.c, buVar, exVar, z);
        } else {
            return -3;
        }
    }
}
