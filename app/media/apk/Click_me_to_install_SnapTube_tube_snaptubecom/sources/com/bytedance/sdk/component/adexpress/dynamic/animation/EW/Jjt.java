package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Jjt extends Zd {
    public Jjt(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    public List<ObjectAnimator> EW() {
        float f;
        float EW = com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.NP.bTk());
        float EW2 = com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.NP.oIF());
        float f2 = 0.0f;
        if ("reverse".equals(this.NP.Mw())) {
            f2 = EW;
            f = EW2;
            EW = 0.0f;
            EW2 = 0.0f;
        } else {
            f = 0.0f;
        }
        if (com.bytedance.sdk.component.adexpress.Zd.NP.EW(this.lc.getContext())) {
            EW = -EW;
            f2 = -f2;
        }
        this.lc.setTranslationX(EW);
        this.lc.setTranslationY(EW2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "translationX", EW, f2).setDuration((int) (this.NP.AJB() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.lc, "translationY", EW2, f).setDuration((int) (this.NP.AJB() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        arrayList.add(EW(duration2));
        return arrayList;
    }
}
