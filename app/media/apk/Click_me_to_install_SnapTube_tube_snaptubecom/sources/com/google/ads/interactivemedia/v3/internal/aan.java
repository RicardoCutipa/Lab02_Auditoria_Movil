package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class aan extends xj<StringBuilder> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ StringBuilder read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return new StringBuilder(abuVar.h());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, StringBuilder sb) throws IOException {
        String sb2;
        StringBuilder sb3 = sb;
        if (sb3 == null) {
            sb2 = null;
        } else {
            sb2 = sb3.toString();
        }
        abxVar.b(sb2);
    }
}
