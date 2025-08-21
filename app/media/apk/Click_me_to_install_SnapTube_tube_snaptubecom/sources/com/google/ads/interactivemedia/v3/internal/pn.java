package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;
/* loaded from: classes2.dex */
final class pn extends nq {
    private byte[] a;

    public pn(sn snVar, sr srVar, bs bsVar, int i, Object obj, byte[] bArr) {
        super(snVar, srVar, 3, bsVar, i, obj, bArr);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.nq
    public final void a(byte[] bArr, int i) {
        this.a = Arrays.copyOf(bArr, i);
    }

    public final byte[] g() {
        return this.a;
    }
}
