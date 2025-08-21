package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.XiW;
/* loaded from: classes.dex */
public class YB implements oIF<ViewGroup> {
    private final com.bytedance.sdk.component.adexpress.bTk.AJB EW;
    private final FrameLayout NP;

    public YB(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif, String str, String str2) {
        int i;
        com.bytedance.sdk.component.adexpress.bTk.AJB ajb = new com.bytedance.sdk.component.adexpress.bTk.AJB(context);
        this.EW = ajb;
        ajb.setImageLottieTosPath(str);
        FrameLayout frameLayout = new FrameLayout(context);
        this.NP = frameLayout;
        frameLayout.addView(ajb, new FrameLayout.LayoutParams(-2, -2));
        double sq = oif.sq();
        sq = sq == 0.0d ? 1.0d : sq;
        double QK = oif.QK();
        double d = QK != 0.0d ? QK : 1.0d;
        if ("22".equals(str2)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
        } else if ("20".equals(str2)) {
            EW(context, frameLayout, oif);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 81;
            if (oif.oKp() > 0) {
                i = oif.oKp();
            } else if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                i = 0;
            } else {
                i = 120;
            }
            layoutParams2.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, i);
            frameLayout.setLayoutParams(layoutParams2);
            frameLayout.setClipChildren(false);
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (oAVar.getDynamicWidth() * 0.32d * sq), (int) (oAVar.getDynamicWidth() * 0.32d * d));
            layoutParams3.gravity = 17;
            frameLayout.setLayoutParams(layoutParams3);
        }
    }

    private void EW(Context context, FrameLayout frameLayout, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -XiW.EW(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(context.getString(com.bytedance.sdk.component.utils.du.NP(context, "tt_splash_brush_mask_title")));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, XiW.EW(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText(context.getString(com.bytedance.sdk.component.utils.du.NP(context, "tt_splash_brush_mask_hint")));
        if (oif != null && !TextUtils.isEmpty(oif.eZ())) {
            textView2.setText(oif.eZ());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void NP() {
        this.EW.bTk();
        ViewParent parent = this.NP.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.NP);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public ViewGroup lc() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void EW() {
        this.EW.dZO();
    }
}
