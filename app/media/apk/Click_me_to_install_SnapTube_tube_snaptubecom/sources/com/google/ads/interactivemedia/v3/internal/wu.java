package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
final class wu<T> extends xj<T> {
    private xj<T> a;

    public final void a(xj<T> xjVar) {
        if (this.a == null) {
            this.a = xjVar;
            return;
        }
        throw new AssertionError();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final T read(abu abuVar) throws IOException {
        xj<T> xjVar = this.a;
        if (xjVar != null) {
            return xjVar.read(abuVar);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final void write(abx abxVar, T t) throws IOException {
        xj<T> xjVar = this.a;
        if (xjVar != null) {
            xjVar.write(abxVar, t);
            return;
        }
        throw new IllegalStateException();
    }
}
