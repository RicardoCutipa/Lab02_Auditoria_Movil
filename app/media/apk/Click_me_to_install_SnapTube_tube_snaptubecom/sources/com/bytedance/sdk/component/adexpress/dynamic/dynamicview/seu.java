package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class seu extends bTk {
    public seu(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            this.Jjt = new ImageView(context);
        } else {
            this.Jjt = new com.bytedance.sdk.component.adexpress.bTk.seu(context);
        }
        this.Jjt.setTag(3);
        addView(this.Jjt, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.Jjt);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            Drawable EW = com.bytedance.sdk.component.adexpress.Zd.lc.EW(getContext(), this.ypP);
            if (EW != null) {
                this.Jjt.setBackground(EW);
            }
            int Zd = com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_close_btn");
            if (Zd > 0) {
                ((ImageView) this.Jjt).setImageResource(Zd);
            }
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int EW2 = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.PS());
        View view = this.Jjt;
        if (view instanceof com.bytedance.sdk.component.adexpress.bTk.seu) {
            ((com.bytedance.sdk.component.adexpress.bTk.seu) view).setRadius((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.Jjt()));
            ((com.bytedance.sdk.component.adexpress.bTk.seu) this.Jjt).setStrokeWidth(EW2);
            ((com.bytedance.sdk.component.adexpress.bTk.seu) this.Jjt).setStrokeColor(this.ypP.Mw());
            ((com.bytedance.sdk.component.adexpress.bTk.seu) this.Jjt).setBgColor(this.ypP.MsH());
            ((com.bytedance.sdk.component.adexpress.bTk.seu) this.Jjt).setDislikeColor(this.ypP.oIF());
            ((com.bytedance.sdk.component.adexpress.bTk.seu) this.Jjt).setDislikeWidth((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, 1.0f));
        }
        return true;
    }
}
