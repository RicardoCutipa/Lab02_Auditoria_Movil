package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bTk.du;
import com.bytedance.sdk.component.adexpress.bTk.fg;
import com.bytedance.sdk.component.adexpress.bTk.rHn;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk extends PS<com.bytedance.sdk.component.adexpress.bTk.bTk> {
    public bTk(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif, int i, int i2, int i3, JSONObject jSONObject) {
        super(context, oAVar, oif);
        this.NP = context;
        this.Zd = oif;
        this.lc = oAVar;
        EW(i, i2, i3, jSONObject, oif);
    }

    private void EW(int i, int i2, int i3, JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        int i4;
        this.EW = new com.bytedance.sdk.component.adexpress.bTk.bTk(this.NP, i, i2, i3, jSONObject);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.NP, 300.0f));
        layoutParams.gravity = 81;
        Context context = this.NP;
        if (oif.oKp() > 0) {
            i4 = oif.oKp();
        } else if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            i4 = 0;
        } else {
            i4 = 120;
        }
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, i4);
        this.EW.setLayoutParams(layoutParams);
        this.EW.setClipChildren(false);
        this.EW.setSlideText(this.Zd.eZ());
        rHn rhn = this.EW;
        if (rhn instanceof com.bytedance.sdk.component.adexpress.bTk.bTk) {
            ((com.bytedance.sdk.component.adexpress.bTk.bTk) rhn).setShakeText(this.Zd.Jd());
            final fg shakeView = ((com.bytedance.sdk.component.adexpress.bTk.bTk) this.EW).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new du.EW() { // from class: com.bytedance.sdk.component.adexpress.dynamic.lc.bTk.1
                });
                shakeView.setOnClickListener((View.OnClickListener) this.lc.getDynamicClickListener());
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.PS
    public void Zd() {
    }
}
