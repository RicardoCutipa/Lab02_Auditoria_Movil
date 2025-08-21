package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class YB {
    protected View EW = oA();
    protected Context NP;
    private com.bytedance.sdk.openadsdk.core.widget.PS Zd;
    private com.bytedance.sdk.openadsdk.core.widget.seu lc;
    private com.bytedance.sdk.openadsdk.core.oA.dZO oA;

    public YB(Context context) {
        this.NP = context;
    }

    private View oA() {
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(this.NP);
        oAVar.setGravity(1);
        oAVar.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.widget.PS ps = new com.bytedance.sdk.openadsdk.core.widget.PS(this.NP);
        this.Zd = ps;
        ps.setId(520093745);
        int lc = jio.lc(this.NP, 64.0f);
        oAVar.addView(this.Zd, new LinearLayout.LayoutParams(lc, lc));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(this.NP);
        this.oA = dzo;
        dzo.setId(520093746);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(jio.lc(this.NP, 219.0f), -2);
        layoutParams.topMargin = jio.lc(this.NP, 16.0f);
        this.oA.setLayoutParams(layoutParams);
        this.oA.setEllipsize(TextUtils.TruncateAt.END);
        this.oA.setGravity(17);
        this.oA.setMaxWidth(jio.lc(this.NP, 150.0f));
        this.oA.setMaxLines(2);
        this.oA.setTextColor(-1);
        this.oA.setTextSize(1, 16.0f);
        oAVar.addView(this.oA);
        this.lc = new com.bytedance.sdk.openadsdk.core.widget.seu(this.NP);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(jio.lc(this.NP, 219.0f), jio.lc(this.NP, 6.0f));
        layoutParams2.topMargin = jio.lc(this.NP, 32.0f);
        oAVar.addView(this.lc, layoutParams2);
        return oAVar;
    }

    public View EW() {
        return this.EW;
    }

    public com.bytedance.sdk.openadsdk.core.widget.PS NP() {
        return this.Zd;
    }

    public void Zd() {
        this.EW = null;
        this.NP = null;
    }

    public com.bytedance.sdk.openadsdk.core.oA.dZO lc() {
        return this.oA;
    }

    public void EW(int i) {
        this.lc.setProgress(i);
    }
}
