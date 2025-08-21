package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class PS extends bTk {
    private TextView EW;
    private TextView NP;
    private TextView Ps;
    private TextView fg;
    private TextView phC;
    private LinearLayout rHn;

    public PS(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        this.EW = new TextView(this.YB);
        this.NP = new TextView(this.YB);
        this.fg = new TextView(this.YB);
        this.rHn = new LinearLayout(this.YB);
        this.phC = new TextView(this.YB);
        this.Ps = new TextView(this.YB);
        this.EW.setTag(9);
        this.NP.setTag(10);
        this.fg.setTag(12);
        this.rHn.addView(this.fg);
        this.rHn.addView(this.Ps);
        this.rHn.addView(this.NP);
        this.rHn.addView(this.phC);
        this.rHn.addView(this.EW);
        addView(this.rHn, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public boolean Zd() {
        this.EW.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.EW.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.NP.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.NP.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.fg.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.fg.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.oIF, this.dZO);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        this.fg.setText("Function");
        this.NP.setText("Permission list");
        this.phC.setText(" | ");
        this.Ps.setText(" | ");
        this.EW.setText("Privacy policy");
        com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif = this.ypP;
        if (oif != null) {
            this.fg.setTextColor(oif.oIF());
            this.fg.setTextSize(this.ypP.oA());
            this.NP.setTextColor(this.ypP.oIF());
            this.NP.setTextSize(this.ypP.oA());
            this.phC.setTextColor(this.ypP.oIF());
            this.Ps.setTextColor(this.ypP.oIF());
            this.EW.setTextColor(this.ypP.oIF());
            this.EW.setTextSize(this.ypP.oA());
            return false;
        }
        this.fg.setTextColor(-1);
        this.fg.setTextSize(12.0f);
        this.NP.setTextColor(-1);
        this.NP.setTextSize(12.0f);
        this.phC.setTextColor(-1);
        this.Ps.setTextColor(-1);
        this.EW.setTextColor(-1);
        this.EW.setTextSize(12.0f);
        return false;
    }
}
