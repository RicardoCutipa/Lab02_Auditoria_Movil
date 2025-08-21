package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.abu;
import com.google.ads.interactivemedia.v3.internal.abw;
import com.google.ads.interactivemedia.v3.internal.abx;
import com.google.ads.interactivemedia.v3.internal.xj;
import java.io.IOException;
/* loaded from: classes2.dex */
final class ag extends xj<af> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final af read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return new af(abuVar.h());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final void write(abx abxVar, af afVar) throws IOException {
        if (afVar == null) {
            abxVar.f();
        } else {
            abxVar.b(afVar.getName());
        }
    }
}
