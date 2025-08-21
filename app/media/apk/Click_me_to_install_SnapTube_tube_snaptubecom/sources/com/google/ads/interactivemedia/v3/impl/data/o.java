package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.agb;
import java.util.Collection;
import java.util.List;
/* loaded from: classes2.dex */
final class o extends ac {
    private agb<ad> obstructions;

    @Override // com.google.ads.interactivemedia.v3.impl.data.ac
    public final ab build() {
        String str;
        String str2 = "";
        if (this.obstructions == null) {
            str2 = "".concat(" obstructions");
        }
        if (!str2.isEmpty()) {
            if (str2.length() != 0) {
                str = "Missing required properties:".concat(str2);
            } else {
                str = new String("Missing required properties:");
            }
            throw new IllegalStateException(str);
        }
        return new n(this.obstructions, null);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.ac
    public final ac obstructions(List<ad> list) {
        this.obstructions = agb.a((Collection) list);
        return this;
    }
}
