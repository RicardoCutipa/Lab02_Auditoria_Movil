package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class abv extends ym {
    @Override // com.google.ads.interactivemedia.v3.internal.ym
    public final void a(abu abuVar) throws IOException {
        if (abuVar instanceof zj) {
            ((zj) abuVar).o();
            return;
        }
        int i = abuVar.a;
        if (i == 0) {
            i = abuVar.r();
        }
        if (i == 13) {
            abuVar.a = 9;
        } else if (i == 12) {
            abuVar.a = 8;
        } else if (i == 14) {
            abuVar.a = 10;
        } else {
            throw new IllegalStateException("Expected a name but was " + abuVar.f() + abuVar.s());
        }
    }
}
