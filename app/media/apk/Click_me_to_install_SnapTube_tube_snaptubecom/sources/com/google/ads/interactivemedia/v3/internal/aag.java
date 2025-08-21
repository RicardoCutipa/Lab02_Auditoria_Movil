package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class aag extends xj<Number> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Number read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return Float.valueOf((float) abuVar.k());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Number number) throws IOException {
        abxVar.a(number);
    }
}
