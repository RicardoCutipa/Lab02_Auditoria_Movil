package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bTk.rHn;
/* loaded from: classes.dex */
public class Zd extends PS<com.bytedance.sdk.component.adexpress.bTk.oIF> {
    public Zd(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        super(context, oAVar, oif);
        EW(oif);
    }

    private void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        this.EW = new com.bytedance.sdk.component.adexpress.bTk.oIF(this.NP);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.NP, oif.oKp());
        this.EW.setLayoutParams(layoutParams);
        this.EW.setSlideText(this.Zd.eZ());
        rHn rhn = this.EW;
        if (rhn instanceof com.bytedance.sdk.component.adexpress.bTk.oIF) {
            ((com.bytedance.sdk.component.adexpress.bTk.oIF) rhn).setButtonText(this.Zd.AJB());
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
