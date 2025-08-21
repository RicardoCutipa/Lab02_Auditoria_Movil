package com.google.ads.interactivemedia.v3.impl.data;
/* loaded from: classes2.dex */
final class p extends ad {
    private final boolean attached;
    private final v bounds;
    private final boolean hidden;
    private final String type;

    private p(boolean z, v vVar, boolean z2, String str) {
        this.attached = z;
        this.bounds = vVar;
        this.hidden = z2;
        this.type = str;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ad
    public final boolean attached() {
        return this.attached;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ad
    public final v bounds() {
        return this.bounds;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ad) {
            ad adVar = (ad) obj;
            if (this.attached == adVar.attached() && this.bounds.equals(adVar.bounds()) && this.hidden == adVar.hidden() && this.type.equals(adVar.type())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 1237;
        if (this.attached) {
            i = 1231;
        } else {
            i = 1237;
        }
        int hashCode = (((i ^ 1000003) * 1000003) ^ this.bounds.hashCode()) * 1000003;
        if (this.hidden) {
            i2 = 1231;
        }
        return ((hashCode ^ i2) * 1000003) ^ this.type.hashCode();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ad
    public final boolean hidden() {
        return this.hidden;
    }

    public final String toString() {
        boolean z = this.attached;
        String valueOf = String.valueOf(this.bounds);
        boolean z2 = this.hidden;
        String str = this.type;
        StringBuilder sb = new StringBuilder(valueOf.length() + 61 + String.valueOf(str).length());
        sb.append("ObstructionData{attached=");
        sb.append(z);
        sb.append(", bounds=");
        sb.append(valueOf);
        sb.append(", hidden=");
        sb.append(z2);
        sb.append(", type=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ad
    public final String type() {
        return this.type;
    }

    public /* synthetic */ p(boolean z, v vVar, boolean z2, String str, f fVar) {
        this(z, vVar, z2, str);
    }
}
