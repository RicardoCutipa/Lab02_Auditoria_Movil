package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class mk implements mt {
    private final int a;
    private final /* synthetic */ me b;

    public mk(me meVar, int i) {
        this.b = meVar;
        this.a = i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a(bu buVar, ex exVar, boolean z) {
        return this.b.a(this.a, buVar, exVar, z);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final int a_(long j) {
        return this.b.a(this.a, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final boolean b() {
        return this.b.a(this.a);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mt
    public final void c() throws IOException {
        this.b.h();
    }
}
