package com.bytedance.sdk.component.oA.Zd;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class lc extends EW {
    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        if (TextUtils.isEmpty(lcVar.oA())) {
            com.bytedance.sdk.component.oA.ypP oA = lcVar.du().oA();
            lcVar.NP(oA.EW(lcVar));
            lcVar.EW(oA.NP(lcVar));
        }
        lcVar.EW(new oIF());
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "generate_key";
    }
}
