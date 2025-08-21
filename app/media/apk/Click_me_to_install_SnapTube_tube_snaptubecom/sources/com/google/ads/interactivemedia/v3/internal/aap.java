package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class aap extends xj<StringBuffer> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ StringBuffer read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return new StringBuffer(abuVar.h());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, StringBuffer stringBuffer) throws IOException {
        String stringBuffer2;
        StringBuffer stringBuffer3 = stringBuffer;
        if (stringBuffer3 == null) {
            stringBuffer2 = null;
        } else {
            stringBuffer2 = stringBuffer3.toString();
        }
        abxVar.b(stringBuffer2);
    }
}
