package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.UUID;
/* loaded from: classes2.dex */
final class aat extends xj<UUID> {
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ UUID read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return UUID.fromString(abuVar.h());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, UUID uuid) throws IOException {
        String uuid2;
        UUID uuid3 = uuid;
        if (uuid3 == null) {
            uuid2 = null;
        } else {
            uuid2 = uuid3.toString();
        }
        abxVar.b(uuid2);
    }
}
