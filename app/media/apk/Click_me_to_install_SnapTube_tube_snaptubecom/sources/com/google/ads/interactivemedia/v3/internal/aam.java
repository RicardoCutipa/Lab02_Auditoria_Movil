package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.math.BigInteger;
/* loaded from: classes2.dex */
final class aam extends xj<BigInteger> {
    private static BigInteger a(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        try {
            return new BigInteger(abuVar.h());
        } catch (NumberFormatException e) {
            throw new xh(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ BigInteger read(abu abuVar) throws IOException {
        return a(abuVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, BigInteger bigInteger) throws IOException {
        abxVar.a(bigInteger);
    }
}
