package com.bytedance.sdk.openadsdk.dms;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class oA extends AJB {
    private com.bytedance.sdk.openadsdk.core.oA.dZO dZO;
    private com.bytedance.sdk.openadsdk.core.oA.Zd oIF;

    public oA(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public void EW(Context context) {
        int lc = jio.lc(context, 6.0f);
        setPadding(lc, lc, lc, lc);
        com.bytedance.sdk.openadsdk.core.oA.lc oA = oA(context);
        this.EW = oA;
        oA.setId(com.bytedance.sdk.openadsdk.utils.dms.Pfm);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int lc2 = jio.lc(context, 26.0f);
        layoutParams.topMargin = lc2;
        this.EW.setLayoutParams(layoutParams);
        addView(this.EW);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        this.oIF = zd;
        zd.setId(com.bytedance.sdk.openadsdk.utils.dms.TgP);
        this.oIF.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = lc2;
        this.oIF.setLayoutParams(layoutParams2);
        addView(this.oIF);
        PAGLogoView dZO = dZO(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        int lc3 = jio.lc(context, 10.0f);
        layoutParams3.leftMargin = lc3;
        layoutParams3.topMargin = lc3;
        layoutParams3.bottomMargin = lc3;
        dZO.setLayoutParams(layoutParams3);
        addView(dZO);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        oAVar.setOrientation(0);
        oAVar.setGravity(17);
        addView(oAVar);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.dZO = dzo;
        dzo.setId(com.bytedance.sdk.openadsdk.utils.dms.tKy);
        this.dZO.setEllipsize(TextUtils.TruncateAt.END);
        this.dZO.setMaxLines(1);
        this.dZO.setTextColor(-1);
        this.dZO.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        this.dZO.setLayoutParams(layoutParams4);
        oAVar.addView(this.dZO);
    }

    public com.bytedance.sdk.openadsdk.core.oA.dZO getTtBuDescTV() {
        return this.dZO;
    }

    public com.bytedance.sdk.openadsdk.core.oA.Zd getTtBuImg() {
        return this.oIF;
    }

    public oA(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public oA(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
