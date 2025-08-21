package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class aak extends xj<String> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ String read(abu abuVar) throws IOException {
        abw f = abuVar.f();
        if (f == abw.NULL) {
            abuVar.j();
            return null;
        } else if (f == abw.BOOLEAN) {
            return Boolean.toString(abuVar.i());
        } else {
            return abuVar.h();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, String str) throws IOException {
        abxVar.b(str);
    }
}
