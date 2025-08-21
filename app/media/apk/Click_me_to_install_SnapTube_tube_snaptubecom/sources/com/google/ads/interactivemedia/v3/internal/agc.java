package com.google.ads.interactivemedia.v3.internal;

import java.io.Serializable;
/* loaded from: classes2.dex */
final class agc implements Serializable {
    private static final long serialVersionUID = 0;
    private final Object[] a;

    public agc(Object[] objArr) {
        this.a = objArr;
    }

    public final Object readResolve() {
        return agb.a(this.a);
    }
}
