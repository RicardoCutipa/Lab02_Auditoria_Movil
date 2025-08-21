package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes2.dex */
final class abm extends xj<AtomicInteger> {
    private static AtomicInteger a(abu abuVar) throws IOException {
        try {
            return new AtomicInteger(abuVar.m());
        } catch (NumberFormatException e) {
            throw new xh(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ AtomicInteger read(abu abuVar) throws IOException {
        return a(abuVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, AtomicInteger atomicInteger) throws IOException {
        abxVar.a(atomicInteger.get());
    }
}
