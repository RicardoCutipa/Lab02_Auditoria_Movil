package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
/* loaded from: classes.dex */
public class dms extends bTk {
    public dms(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        TextView textView = new TextView(context);
        this.Jjt = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.Jjt, getWidgetLayoutParams());
    }

    private boolean EW() {
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            return false;
        }
        if ((TextUtils.isEmpty(this.ypP.NP) || !this.ypP.NP.contains("adx:")) && !com.bytedance.sdk.component.adexpress.dynamic.oA.YB.NP()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        this.Jjt.setTextAlignment(this.ypP.dZO());
        ((TextView) this.Jjt).setTextColor(this.ypP.oIF());
        ((TextView) this.Jjt).setTextSize(this.ypP.oA());
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            ((TextView) this.Jjt).setIncludeFontPadding(false);
            ((TextView) this.Jjt).setTextSize(Math.min(((com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), this.dZO) - this.ypP.NP()) - this.ypP.EW()) - 0.5f, this.ypP.oA()));
            ((TextView) this.Jjt).setText(com.bytedance.sdk.component.utils.du.EW(getContext(), "tt_logo_en"));
            return true;
        } else if (EW()) {
            if (com.bytedance.sdk.component.adexpress.dynamic.oA.YB.NP()) {
                ((TextView) this.Jjt).setText(com.bytedance.sdk.component.adexpress.dynamic.oA.YB.EW());
                return true;
            }
            ((TextView) this.Jjt).setText(com.bytedance.sdk.component.adexpress.dynamic.oA.YB.EW(this.ypP.NP));
            return true;
        } else {
            ((TextView) this.Jjt).setText(com.bytedance.sdk.component.utils.du.NP(getContext(), "tt_logo_cn"));
            return true;
        }
    }
}
