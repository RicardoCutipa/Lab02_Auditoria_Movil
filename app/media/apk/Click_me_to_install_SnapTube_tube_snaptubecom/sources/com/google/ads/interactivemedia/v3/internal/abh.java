package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class abh extends xj {
    private final /* synthetic */ Class a;
    private final /* synthetic */ abg b;

    public abh(abg abgVar, Class cls) {
        this.b = abgVar;
        this.a = cls;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final Object read(abu abuVar) throws IOException {
        Object read = this.b.a.read(abuVar);
        if (read != null && !this.a.isInstance(read)) {
            throw new xh("Expected a " + this.a.getName() + " but was " + read.getClass().getName());
        }
        return read;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final void write(abx abxVar, Object obj) throws IOException {
        this.b.a.write(abxVar, obj);
    }
}
