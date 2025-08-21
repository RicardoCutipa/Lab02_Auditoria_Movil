package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class ec {
    public final int a = 0;
    public final float b = 0.0f;

    public ec(int i, float f) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ec.class == obj.getClass()) {
            ec ecVar = (ec) obj;
            if (this.a == ecVar.a && Float.compare(ecVar.b, this.b) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a + 527) * 31) + Float.floatToIntBits(this.b);
    }
}
