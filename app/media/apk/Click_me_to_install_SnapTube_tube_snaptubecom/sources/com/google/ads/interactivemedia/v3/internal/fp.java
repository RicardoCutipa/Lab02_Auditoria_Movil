package com.google.ads.interactivemedia.v3.internal;

import java.io.EOFException;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class fp implements gc {
    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(long j, int i, int i2, int i3, gd gdVar) {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(bs bsVar) {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final int a(fr frVar, int i, boolean z) throws IOException, InterruptedException {
        int a = frVar.a(i);
        if (a == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gc
    public final void a(ut utVar, int i) {
        utVar.d(i);
    }
}
