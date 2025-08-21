package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class ypP extends Zd {
    public ypP(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> EW() {
        int i;
        int i2;
        this.lc.setTag(2097610711, Integer.valueOf(this.NP.Zd()));
        View view = this.lc;
        if (view != null && com.bytedance.sdk.component.adexpress.Zd.NP.EW(view.getContext())) {
            i = 1;
            i2 = 0;
        } else {
            i = 0;
            i2 = 1;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "shineValue", i, i2).setDuration((int) (this.NP.AJB() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        return arrayList;
    }
}
