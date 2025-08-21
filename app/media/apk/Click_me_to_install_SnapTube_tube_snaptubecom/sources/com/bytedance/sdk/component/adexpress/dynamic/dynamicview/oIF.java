package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class oIF extends bTk {
    public oIF(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.EW ew = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.EW(context);
        this.Jjt = ew;
        ew.setTag(Integer.valueOf(getClickArea()));
        addView(this.Jjt, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (com.bytedance.sdk.component.adexpress.Zd.NP() && "fillButton".equals(this.dms.AJB().NP())) {
            ((TextView) this.Jjt).setEllipsize(TextUtils.TruncateAt.END);
            ((TextView) this.Jjt).setMaxLines(1);
            FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
            widgetLayoutParams.width -= this.ypP.UtC() * 2;
            widgetLayoutParams.height -= this.ypP.UtC() * 2;
            widgetLayoutParams.topMargin += this.ypP.UtC();
            int UtC = widgetLayoutParams.leftMargin + this.ypP.UtC();
            widgetLayoutParams.leftMargin = UtC;
            widgetLayoutParams.setMarginStart(UtC);
            widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
            return widgetLayoutParams;
        }
        return super.getWidgetLayoutParams();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        if (TextUtils.equals("download-progress-button", this.dms.AJB().NP()) && TextUtils.isEmpty(this.ypP.AJB())) {
            this.Jjt.setVisibility(4);
            return true;
        }
        this.Jjt.setTextAlignment(this.ypP.dZO());
        ((TextView) this.Jjt).setText(this.ypP.AJB());
        ((TextView) this.Jjt).setTextColor(this.ypP.oIF());
        ((TextView) this.Jjt).setTextSize(this.ypP.oA());
        ((TextView) this.Jjt).setGravity(17);
        ((TextView) this.Jjt).setIncludeFontPadding(false);
        if ("fillButton".equals(this.dms.AJB().NP())) {
            this.Jjt.setPadding(0, 0, 0, 0);
        } else {
            this.Jjt.setPadding(this.ypP.lc(), this.ypP.NP(), this.ypP.Zd(), this.ypP.EW());
        }
        return true;
    }
}
