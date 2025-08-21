package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class aba extends xj<Boolean> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Boolean read(abu abuVar) throws IOException {
        abw f = abuVar.f();
        if (f == abw.NULL) {
            abuVar.j();
            return null;
        } else if (f == abw.STRING) {
            return Boolean.valueOf(Boolean.parseBoolean(abuVar.h()));
        } else {
            return Boolean.valueOf(abuVar.i());
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Boolean bool) throws IOException {
        abxVar.a(bool);
    }
}
