package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class aai extends xj<Number> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Number read(abu abuVar) throws IOException {
        abw f = abuVar.f();
        int ordinal = f.ordinal();
        if (ordinal != 5 && ordinal != 6) {
            if (ordinal == 8) {
                abuVar.j();
                return null;
            }
            throw new xh("Expecting number, got: " + f);
        }
        return new yn(abuVar.h());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Number number) throws IOException {
        abxVar.a(number);
    }
}
