package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
/* loaded from: classes.dex */
public class Jjt extends bTk {
    String EW;
    com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO NP;

    public Jjt(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo, String str) {
        super(context, dynamicRootView, dzo);
        this.EW = str;
        this.NP = dzo;
        com.bytedance.sdk.component.adexpress.bTk.AJB lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private com.bytedance.sdk.component.adexpress.bTk.AJB getLottieView() {
        String str;
        com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo = this.dms;
        if (dzo == null || dzo.AJB() == null || this.YB == null || TextUtils.isEmpty(this.EW)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk oA = this.dms.AJB().oA();
        if (oA != null) {
            str = oA.gJT();
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.bTk.AJB ajb = new com.bytedance.sdk.component.adexpress.bTk.AJB(this.YB);
        ajb.setImageLottieTosPath(this.EW + "static/lotties/" + str + ".json");
        ajb.dZO();
        return ajb;
    }
}
