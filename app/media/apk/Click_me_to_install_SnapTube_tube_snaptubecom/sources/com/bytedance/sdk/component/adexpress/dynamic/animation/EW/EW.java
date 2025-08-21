package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class EW extends Zd {
    public EW(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    public List<ObjectAnimator> EW() {
        float UtC = this.NP.UtC() / 100.0f;
        float du = this.NP.du() / 100.0f;
        if ("reverse".equals(this.NP.Mw()) && this.NP.Wd() <= 0.0d) {
            du = UtC;
            UtC = du;
        }
        this.lc.setAlpha(UtC);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "alpha", UtC, du).setDuration((int) (this.NP.AJB() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        return arrayList;
    }
}
