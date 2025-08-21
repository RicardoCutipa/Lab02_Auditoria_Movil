package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class dZO extends LinearLayout {
    public dZO(Context context) {
        super(context);
        EW();
    }

    private static ImageView EW(Context context, float f, float f2, float f3, float f4) {
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        zd.setClickable(true);
        zd.setFocusable(true);
        zd.setPadding(jio.lc(context, f3), jio.lc(context, f4), jio.lc(context, f3), jio.lc(context, f4));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(jio.lc(context, 40.0f), jio.lc(context, 44.0f));
        if (f > 0.0f) {
            layoutParams.leftMargin = jio.lc(context, f);
        }
        if (f2 > 0.0f) {
            layoutParams.rightMargin = jio.lc(context, f2);
        }
        zd.setLayoutParams(layoutParams);
        return zd;
    }

    private void EW() {
        Context context = getContext();
        setId(com.bytedance.sdk.openadsdk.utils.dms.Gx);
        setLayoutParams(new ViewGroup.LayoutParams(-1, jio.lc(context, 44.5f)));
        setBackgroundColor(-1);
        setClickable(true);
        setFocusable(true);
        setOrientation(1);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        addView(view, new LinearLayout.LayoutParams(-1, jio.lc(context, 0.5f)));
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setOrientation(0);
        addView(oAVar, new LinearLayout.LayoutParams(-1, jio.lc(context, 44.0f)));
        ImageView EW = EW(context, 16.0f, 0.0f, 14.75f, 12.5f);
        EW.setId(com.bytedance.sdk.openadsdk.utils.dms.chG);
        EW.setImageResource(du.Zd(context, "tt_ad_arrow_backward"));
        oAVar.addView(EW);
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        oAVar.addView(view2, layoutParams);
        ImageView EW2 = EW(context, 8.0f, 0.0f, 14.75f, 12.5f);
        EW2.setId(com.bytedance.sdk.openadsdk.utils.dms.Dz);
        EW2.setImageResource(du.Zd(context, "tt_ad_arrow_forward"));
        oAVar.addView(EW2);
        View view3 = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 0);
        layoutParams2.weight = 1.0f;
        oAVar.addView(view3, layoutParams2);
        ImageView EW3 = EW(context, 8.0f, 0.0f, 10.0f, 12.0f);
        EW3.setId(com.bytedance.sdk.openadsdk.utils.dms.oKG);
        EW3.setImageResource(du.Zd(context, "tt_ad_refresh"));
        oAVar.addView(EW3);
        View view4 = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        oAVar.addView(view4, layoutParams3);
        ImageView EW4 = EW(context, 0.0f, 16.0f, 9.0f, 11.0f);
        EW4.setId(com.bytedance.sdk.openadsdk.utils.dms.ds);
        EW4.setImageResource(du.Zd(context, "tt_ad_link"));
        oAVar.addView(EW4);
    }
}
