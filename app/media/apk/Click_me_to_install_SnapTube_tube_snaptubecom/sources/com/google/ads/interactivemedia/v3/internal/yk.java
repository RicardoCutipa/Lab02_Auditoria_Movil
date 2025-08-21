package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class yk extends xj {
    private xj a;
    private final /* synthetic */ boolean b;
    private final /* synthetic */ boolean c;
    private final /* synthetic */ wo d;
    private final /* synthetic */ abt e;
    private final /* synthetic */ yj f;

    public yk(yj yjVar, boolean z, boolean z2, wo woVar, abt abtVar) {
        this.f = yjVar;
        this.b = z;
        this.c = z2;
        this.d = woVar;
        this.e = abtVar;
    }

    private final xj a() {
        xj xjVar = this.a;
        if (xjVar != null) {
            return xjVar;
        }
        xj a = this.d.a(this.f, this.e);
        this.a = a;
        return a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final Object read(abu abuVar) throws IOException {
        if (this.b) {
            abuVar.n();
            return null;
        }
        return a().read(abuVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final void write(abx abxVar, Object obj) throws IOException {
        if (this.c) {
            abxVar.f();
        } else {
            a().write(abxVar, obj);
        }
    }
}
