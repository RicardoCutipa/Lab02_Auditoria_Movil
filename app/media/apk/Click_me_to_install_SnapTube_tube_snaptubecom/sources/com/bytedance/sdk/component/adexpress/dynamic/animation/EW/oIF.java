package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class oIF extends Zd {
    public oIF(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> EW() {
        this.lc.setTag(2097610709, Integer.valueOf(this.NP.lc()));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "marqueeValue", 0.0f, 1.0f).setDuration((int) (this.NP.AJB() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        return arrayList;
    }
}
