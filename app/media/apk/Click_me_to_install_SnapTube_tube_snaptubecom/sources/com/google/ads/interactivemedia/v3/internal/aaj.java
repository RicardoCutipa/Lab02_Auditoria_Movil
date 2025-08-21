package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class aaj extends xj<Character> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Character read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        String h = abuVar.h();
        if (h.length() == 1) {
            return Character.valueOf(h.charAt(0));
        }
        throw new xh("Expecting character, got: " + h);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Character ch) throws IOException {
        String valueOf;
        Character ch2 = ch;
        if (ch2 == null) {
            valueOf = null;
        } else {
            valueOf = String.valueOf(ch2);
        }
        abxVar.b(valueOf);
    }
}
