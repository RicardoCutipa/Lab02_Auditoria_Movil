package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class seu extends Zd {
    public seu(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    public List<ObjectAnimator> EW() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "rotation", 0.0f, 360.0f).setDuration((int) (this.NP.AJB() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        return arrayList;
    }
}
