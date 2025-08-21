package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.net.URL;
/* loaded from: classes2.dex */
final class aaq extends xj<URL> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ URL read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        String h = abuVar.h();
        if ("null".equals(h)) {
            return null;
        }
        return new URL(h);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, URL url) throws IOException {
        String externalForm;
        URL url2 = url;
        if (url2 == null) {
            externalForm = null;
        } else {
            externalForm = url2.toExternalForm();
        }
        abxVar.b(externalForm);
    }
}
