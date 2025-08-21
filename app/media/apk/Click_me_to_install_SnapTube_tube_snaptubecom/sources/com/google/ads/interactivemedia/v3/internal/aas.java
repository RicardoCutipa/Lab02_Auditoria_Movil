package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.net.InetAddress;
/* loaded from: classes2.dex */
final class aas extends xj<InetAddress> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ InetAddress read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return InetAddress.getByName(abuVar.h());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, InetAddress inetAddress) throws IOException {
        String hostAddress;
        InetAddress inetAddress2 = inetAddress;
        if (inetAddress2 == null) {
            hostAddress = null;
        } else {
            hostAddress = inetAddress2.getHostAddress();
        }
        abxVar.b(hostAddress);
    }
}
