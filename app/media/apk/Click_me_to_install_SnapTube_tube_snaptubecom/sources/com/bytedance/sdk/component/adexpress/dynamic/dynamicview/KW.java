package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class KW extends bTk implements com.bytedance.sdk.component.adexpress.dynamic.lc {
    private boolean EW;

    public KW(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        if (dynamicRootView.getRenderRequest() != null) {
            this.EW = dynamicRootView.getRenderRequest().dms();
        }
        this.oIF = this.dZO;
        ImageView imageView = new ImageView(context);
        this.Jjt = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.Jjt, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().rkJ()) {
            this.Jjt.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc
    public void EW(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        setVisibility(i2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        Drawable lc;
        super.seu();
        ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable EW = com.bytedance.sdk.component.adexpress.Zd.lc.EW(getContext(), this.ypP);
        if (EW != null) {
            ((ImageView) this.Jjt).setBackground(EW);
        }
        if (this.EW) {
            lc = com.bytedance.sdk.component.utils.du.lc(getContext(), "tt_close_btn");
        } else {
            lc = com.bytedance.sdk.component.utils.du.lc(getContext(), "tt_skip_btn");
            if (lc != null) {
                lc.setAutoMirrored(true);
            }
        }
        if (lc != null) {
            ((ImageView) this.Jjt).setImageDrawable(lc);
        }
        setVisibility(8);
        return true;
    }
}
