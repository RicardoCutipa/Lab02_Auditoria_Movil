package com.bytedance.sdk.openadsdk.dms;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class lc extends AJB {
    public lc(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public void EW(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        oAVar.setOrientation(1);
        addView(oAVar);
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 337.0f;
        lcVar.setLayoutParams(layoutParams);
        oAVar.addView(lcVar);
        com.bytedance.sdk.openadsdk.core.oA.lc oA = oA(context);
        this.EW = oA;
        oA.setId(com.bytedance.sdk.openadsdk.utils.dms.Pfm);
        this.EW.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        lcVar.addView(this.EW);
        com.bytedance.sdk.openadsdk.core.oA.Zd bTk = bTk(context);
        this.NP = bTk;
        bTk.setId(com.bytedance.sdk.openadsdk.utils.dms.ZdT);
        this.NP.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        lcVar.addView(this.NP);
        PAGLogoView dZO = dZO(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        int lc = jio.lc(context, 10.0f);
        layoutParams2.leftMargin = lc;
        layoutParams2.topMargin = lc;
        layoutParams2.bottomMargin = lc;
        dZO.setLayoutParams(layoutParams2);
        lcVar.addView(dZO);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 263.0f;
        oAVar2.setLayoutParams(layoutParams3);
        oAVar2.setOrientation(1);
        oAVar2.setGravity(81);
        int lc2 = jio.lc(context, 16.0f);
        oAVar2.setPadding(lc2, lc2, lc2, lc2);
        oAVar.addView(oAVar2);
        PS oIF = oIF(context);
        this.lc = oIF;
        oIF.setId(com.bytedance.sdk.openadsdk.utils.dms.Xlf);
        int lc3 = jio.lc(context, 45.0f);
        this.lc.setLayoutParams(new LinearLayout.LayoutParams(lc3, lc3));
        oAVar2.addView(this.lc);
        com.bytedance.sdk.openadsdk.core.oA.dZO NP = NP(context);
        this.Zd = NP;
        NP.setId(com.bytedance.sdk.openadsdk.utils.dms.xPu);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = jio.lc(context, 4.0f);
        this.Zd.setLayoutParams(layoutParams4);
        oAVar2.addView(this.Zd);
        com.bytedance.sdk.openadsdk.core.oA.dZO lc4 = lc(context);
        this.oA = lc4;
        lc4.setId(com.bytedance.sdk.openadsdk.utils.dms.Ws);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = lc;
        layoutParams5.bottomMargin = jio.lc(context, 25.0f);
        this.oA.setLayoutParams(layoutParams5);
        oAVar2.addView(this.oA);
        com.bytedance.sdk.openadsdk.core.oA.dZO Zd = Zd(context);
        this.bTk = Zd;
        Zd.setId(com.bytedance.sdk.openadsdk.utils.dms.Do);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, jio.lc(context, 32.0f));
        layoutParams6.topMargin = lc2;
        this.bTk.setLayoutParams(layoutParams6);
        oAVar2.addView(this.bTk);
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public com.bytedance.sdk.openadsdk.core.oA.dZO NP(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.dZO NP = super.NP(context);
        NP.setTextColor(-1);
        return NP;
    }

    public lc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public lc(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
