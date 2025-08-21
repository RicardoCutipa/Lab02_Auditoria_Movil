package com.bytedance.adsdk.NP.Zd;

import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public enum lc {
    JSON(".json"),
    ZIP(".zip");
    
    public final String lc;

    lc(String str) {
        this.lc = str;
    }

    public String EW() {
        return ".temp" + this.lc;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.lc;
    }
}
