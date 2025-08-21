package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class wr extends xj<Number> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Number read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return Long.valueOf(abuVar.l());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Number number) throws IOException {
        Number number2 = number;
        if (number2 == null) {
            abxVar.f();
        } else {
            abxVar.b(number2.toString());
        }
    }
}
