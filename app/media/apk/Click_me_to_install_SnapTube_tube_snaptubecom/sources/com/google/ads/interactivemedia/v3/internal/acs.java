package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class acs extends aeo {
    private final String TXXX;

    public acs(String str) {
        if (str != null) {
            this.TXXX = str;
            return;
        }
        throw new NullPointerException("Null TXXX");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aeo
    public final String TXXX() {
        return this.TXXX;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aeo) {
            return this.TXXX.equals(((aeo) obj).TXXX());
        }
        return false;
    }

    public final int hashCode() {
        return this.TXXX.hashCode() ^ 1000003;
    }

    public final String toString() {
        String str = this.TXXX;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 28);
        sb.append("TimedMetadataWithKeys{TXXX=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
