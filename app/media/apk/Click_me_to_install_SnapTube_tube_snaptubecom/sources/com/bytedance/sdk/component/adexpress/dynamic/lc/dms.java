package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class dms implements oIF {
    private com.bytedance.sdk.component.adexpress.bTk.Jjt EW;

    public dms(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        this.EW = new com.bytedance.sdk.component.adexpress.bTk.Jjt(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(oAVar.getDynamicHeight(), oAVar.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.EW.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void EW() {
        this.EW.EW();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void NP() {
        this.EW.NP();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    /* renamed from: Zd */
    public com.bytedance.sdk.component.adexpress.bTk.Jjt lc() {
        return this.EW;
    }
}
