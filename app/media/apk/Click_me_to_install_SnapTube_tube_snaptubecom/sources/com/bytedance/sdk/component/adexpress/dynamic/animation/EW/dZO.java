package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class dZO extends Zd {
    public dZO(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> EW() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.NP.AJB() * 1000.0d));
        ((ViewGroup) this.lc.getParent()).setClipChildren(false);
        ((ViewGroup) this.lc.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.lc.getParent().getParent().getParent()).setClipChildren(false);
        this.lc.setTag(2097610712, this.NP.dZO());
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        return arrayList;
    }
}
