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
public class Zd extends AJB {
    public Zd(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public void EW(Context context) {
        int lc = jio.lc(context, 10.0f);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        oAVar.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        oAVar.setOrientation(1);
        oAVar.setPadding(lc, lc, lc, lc);
        addView(oAVar);
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 3.0f;
        lcVar.setLayoutParams(layoutParams2);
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
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        layoutParams3.leftMargin = lc;
        layoutParams3.topMargin = lc;
        layoutParams3.bottomMargin = lc;
        dZO.setLayoutParams(layoutParams3);
        lcVar.addView(dZO);
        com.bytedance.sdk.openadsdk.core.oA.oIF oif = new com.bytedance.sdk.openadsdk.core.oA.oIF(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 1.0f;
        oif.setLayoutParams(layoutParams4);
        oAVar.addView(oif);
        PS oIF = oIF(context);
        this.lc = oIF;
        int i = com.bytedance.sdk.openadsdk.utils.dms.Xlf;
        oIF.setId(i);
        int lc2 = jio.lc(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(lc2, lc2);
        layoutParams5.addRule(15);
        this.lc.setLayoutParams(layoutParams5);
        oif.addView(this.lc);
        com.bytedance.sdk.openadsdk.core.oA.dZO NP = NP(context);
        this.Zd = NP;
        NP.setId(com.bytedance.sdk.openadsdk.utils.dms.xPu);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(15);
        layoutParams6.leftMargin = lc;
        layoutParams6.setMarginStart(lc);
        layoutParams6.addRule(1, i);
        layoutParams6.addRule(17, i);
        this.Zd.setLayoutParams(layoutParams6);
        oif.addView(this.Zd);
        com.bytedance.sdk.openadsdk.core.oA.dZO Zd = Zd(context);
        this.bTk = Zd;
        Zd.setId(com.bytedance.sdk.openadsdk.utils.dms.Do);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(jio.lc(context, 100.0f), jio.lc(context, 32.0f));
        layoutParams7.addRule(11);
        layoutParams7.addRule(21);
        layoutParams7.addRule(15);
        this.bTk.setLayoutParams(layoutParams7);
        oif.addView(this.bTk);
    }

    public Zd(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Zd(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
