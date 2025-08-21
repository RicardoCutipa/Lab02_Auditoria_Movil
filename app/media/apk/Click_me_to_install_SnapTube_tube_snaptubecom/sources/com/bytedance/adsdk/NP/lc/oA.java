package com.bytedance.adsdk.NP.lc;

import com.bytedance.adsdk.NP.Wd;
import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class oA {
    private static final oA EW = new oA();
    private final Wd<String, com.bytedance.adsdk.NP.oIF> NP = new Wd<>(20);

    public static oA EW() {
        return EW;
    }

    public com.bytedance.adsdk.NP.oIF EW(String str) {
        if (str == null) {
            return null;
        }
        return this.NP.EW((Wd<String, com.bytedance.adsdk.NP.oIF>) str);
    }

    public void EW(String str, com.bytedance.adsdk.NP.oIF oif) {
        if (str == null) {
            return;
        }
        this.NP.EW(str, oif);
    }
}
