package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class ck {
    public static final ck a = new ck(0);
    public final int b;

    public ck(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ck.class == obj.getClass() && this.b == ((ck) obj).b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }
}
