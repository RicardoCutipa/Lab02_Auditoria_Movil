package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bTk.phC;
/* loaded from: classes.dex */
public class Mw implements oIF {
    private phC EW;
    private Context NP;
    private com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF Zd;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA lc;

    public Mw(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        this.NP = context;
        this.lc = oAVar;
        this.Zd = oif;
        Zd();
    }

    private void Zd() {
        this.EW = new phC(this.NP);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.NP, 120.0f));
        layoutParams.gravity = 17;
        this.EW.setLayoutParams(layoutParams);
        this.EW.setClipChildren(false);
        this.EW.setGuideText(this.Zd.eZ());
        com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar = this.lc;
        if (oAVar != null) {
            this.EW.setOnClickListener((View.OnClickListener) oAVar.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void EW() {
        phC phc = this.EW;
        if (phc != null) {
            phc.EW();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void NP() {
        phC phc = this.EW;
        if (phc != null) {
            phc.NP();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public ViewGroup lc() {
        return this.EW;
    }
}
