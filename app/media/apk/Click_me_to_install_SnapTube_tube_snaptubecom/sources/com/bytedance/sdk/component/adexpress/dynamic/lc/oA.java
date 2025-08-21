package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bTk.rHn;
/* loaded from: classes.dex */
public class oA extends PS<com.bytedance.sdk.component.adexpress.bTk.oIF> {
    public oA(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        super(context, oAVar, oif);
        EW(oif);
    }

    private void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        this.EW = new com.bytedance.sdk.component.adexpress.bTk.dZO(this.NP);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.EW.setLayoutParams(layoutParams);
        rHn rhn = this.EW;
        if (rhn instanceof com.bytedance.sdk.component.adexpress.bTk.dZO) {
            ((com.bytedance.sdk.component.adexpress.bTk.dZO) rhn).setButtonText(this.Zd.eZ());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.PS, com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void NP() {
        this.EW.NP();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.PS
    public void Zd() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.PS, com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void EW() {
        this.EW.EW();
    }
}
