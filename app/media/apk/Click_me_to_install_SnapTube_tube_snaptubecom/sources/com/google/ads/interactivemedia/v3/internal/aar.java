package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
/* loaded from: classes2.dex */
final class aar extends xj<URI> {
    private static URI a(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        try {
            String h = abuVar.h();
            if ("null".equals(h)) {
                return null;
            }
            return new URI(h);
        } catch (URISyntaxException e) {
            throw new xa(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ URI read(abu abuVar) throws IOException {
        return a(abuVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, URI uri) throws IOException {
        String aSCIIString;
        URI uri2 = uri;
        if (uri2 == null) {
            aSCIIString = null;
        } else {
            aSCIIString = uri2.toASCIIString();
        }
        abxVar.b(aSCIIString);
    }
}
