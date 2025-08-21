package com.bytedance.adsdk.NP;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class ypP<V> {
    private final V EW;
    private final Throwable NP;

    public ypP(V v) {
        this.EW = v;
        this.NP = null;
    }

    public V EW() {
        return this.EW;
    }

    public Throwable NP() {
        return this.NP;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ypP)) {
            return false;
        }
        ypP ypp = (ypP) obj;
        if (EW() != null && EW().equals(ypp.EW())) {
            return true;
        }
        if (NP() == null || ypp.NP() == null) {
            return false;
        }
        return NP().toString().equals(NP().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{EW(), NP()});
    }

    public ypP(Throwable th) {
        this.NP = th;
        this.EW = null;
    }
}
