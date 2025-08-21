package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.agb;
/* loaded from: classes2.dex */
final class n extends ab {
    private final agb<ad> obstructions;

    private n(agb<ad> agbVar) {
        this.obstructions = agbVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ab) {
            return this.obstructions.equals(((ab) obj).obstructions());
        }
        return false;
    }

    public final int hashCode() {
        return this.obstructions.hashCode() ^ 1000003;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ab
    public final agb<ad> obstructions() {
        return this.obstructions;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.obstructions);
        StringBuilder sb = new StringBuilder(valueOf.length() + 34);
        sb.append("ObstructionListData{obstructions=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    public /* synthetic */ n(agb agbVar, f fVar) {
        this(agbVar);
    }
}
