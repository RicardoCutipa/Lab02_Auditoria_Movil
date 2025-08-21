package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class abi extends xj<Boolean> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Boolean read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return Boolean.valueOf(abuVar.h());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Boolean bool) throws IOException {
        String bool2;
        Boolean bool3 = bool;
        if (bool3 == null) {
            bool2 = "null";
        } else {
            bool2 = bool3.toString();
        }
        abxVar.b(bool2);
    }
}
