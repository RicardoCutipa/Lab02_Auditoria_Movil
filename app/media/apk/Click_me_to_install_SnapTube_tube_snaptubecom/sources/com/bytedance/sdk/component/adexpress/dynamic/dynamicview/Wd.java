package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class Wd extends bTk {
    public Wd(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        ImageView imageView = new ImageView(context);
        this.Jjt = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            this.dZO = Math.max(dynamicRootView.getLogoUnionHeight(), this.dZO);
        }
        addView(this.Jjt, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        ((ImageView) this.Jjt).setImageResource(com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_ad_logo"));
        ((ImageView) this.Jjt).setColorFilter(this.ypP.oIF(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
