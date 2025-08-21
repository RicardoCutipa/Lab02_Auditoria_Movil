package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class ml {
    public final boolean a;
    private final int b;

    public ml(int i, boolean z) {
        this.b = i;
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ml.class == obj.getClass()) {
            ml mlVar = (ml) obj;
            if (this.b == mlVar.b && this.a == mlVar.a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b * 31) + (this.a ? 1 : 0);
    }
}
