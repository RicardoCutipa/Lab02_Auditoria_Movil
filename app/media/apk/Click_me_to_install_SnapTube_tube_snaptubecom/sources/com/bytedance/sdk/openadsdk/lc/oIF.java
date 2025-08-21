package com.bytedance.sdk.openadsdk.lc;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class oIF extends LinearLayout {
    private final FilterWord EW;
    private dZO NP;
    private final AJB lc;

    public oIF(Context context, FilterWord filterWord, AJB ajb) {
        super(context);
        setOrientation(1);
        this.EW = filterWord;
        this.lc = ajb;
        EW();
    }

    private void EW() {
        lc();
        NP();
    }

    private void NP() {
        this.NP = new dZO(getContext(), this.lc);
        new LinearLayout.LayoutParams(-1, -2);
        this.NP.EW(this.EW.getOptions());
        addView(this.NP);
    }

    private void lc() {
        int i;
        String name = this.EW.getName();
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = jio.lc(getContext(), 12.0f);
        layoutParams.gravity = 17;
        dzo.setGravity(17);
        dzo.setText(name);
        dzo.setTextColor(Color.argb(85, 22, 24, 35));
        if (this.lc.seu()) {
            i = 14;
        } else {
            i = 10;
        }
        dzo.setTextSize(i);
        addView(dzo, layoutParams);
    }
}
