package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class wq extends xj<Number> {
    public wq(wo woVar) {
    }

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
        Number number2 = number;
        if (number2 == null) {
            abxVar.f();
            return;
        }
        wo.a(number2.floatValue());
        abxVar.a(number2);
    }
}
