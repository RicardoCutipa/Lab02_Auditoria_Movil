package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class bTk extends Zd {
    public bTk(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    public List<ObjectAnimator> EW() {
        float f = this.lc.getLayoutParams().width;
        this.lc.setTranslationX(f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "translationX", f, 0.0f).setDuration((int) (this.NP.AJB() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.lc, "alpha", 0.0f, 1.0f).setDuration((int) (this.NP.AJB() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        arrayList.add(EW(duration2));
        return arrayList;
    }
}
