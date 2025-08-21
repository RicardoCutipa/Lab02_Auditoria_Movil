package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.math.BigDecimal;
/* loaded from: classes2.dex */
final class aal extends xj<BigDecimal> {
    private static BigDecimal a(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        try {
            return new BigDecimal(abuVar.h());
        } catch (NumberFormatException e) {
            throw new xh(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ BigDecimal read(abu abuVar) throws IOException {
        return a(abuVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, BigDecimal bigDecimal) throws IOException {
        abxVar.a(bigDecimal);
    }
}
