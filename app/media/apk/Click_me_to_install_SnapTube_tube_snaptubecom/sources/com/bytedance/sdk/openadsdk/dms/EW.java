package com.bytedance.sdk.openadsdk.dms;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class EW extends AJB {
    public EW(Context context) {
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
        int lc2 = jio.lc(context, 16.0f);
        oAVar2.setPadding(lc2, lc2, lc2, lc2);
        oAVar.addView(oAVar2);
        com.bytedance.sdk.openadsdk.core.oA.oIF oif = new com.bytedance.sdk.openadsdk.core.oA.oIF(context);
        oif.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        oAVar2.addView(oif);
        PS oIF = oIF(context);
        this.lc = oIF;
        oIF.setId(com.bytedance.sdk.openadsdk.utils.dms.Xlf);
        int lc3 = jio.lc(context, 45.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(lc3, lc3);
        layoutParams4.rightMargin = lc;
        layoutParams4.setMarginEnd(lc);
        this.lc.setLayoutParams(layoutParams4);
        oif.addView(this.lc);
        com.bytedance.sdk.openadsdk.core.oA.dZO NP = NP(context);
        this.Zd = NP;
        NP.setId(com.bytedance.sdk.openadsdk.utils.dms.xPu);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(1, this.lc.getId());
        layoutParams5.addRule(17, this.lc.getId());
        this.Zd.setLayoutParams(layoutParams5);
        oif.addView(this.Zd);
        com.bytedance.sdk.openadsdk.core.oA.dZO lc4 = lc(context);
        this.oA = lc4;
        lc4.setId(com.bytedance.sdk.openadsdk.utils.dms.Ws);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(3, this.Zd.getId());
        layoutParams6.addRule(1, this.lc.getId());
        layoutParams6.addRule(17, this.lc.getId());
        this.oA.setLayoutParams(layoutParams6);
        oif.addView(this.oA);
        com.bytedance.sdk.openadsdk.core.oA.dZO Zd = Zd(context);
        this.bTk = Zd;
        Zd.setId(com.bytedance.sdk.openadsdk.utils.dms.Do);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, jio.lc(context, 32.0f));
        layoutParams7.topMargin = lc2;
        this.bTk.setLayoutParams(layoutParams7);
        oAVar2.addView(this.bTk);
    }

    public EW(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EW(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
