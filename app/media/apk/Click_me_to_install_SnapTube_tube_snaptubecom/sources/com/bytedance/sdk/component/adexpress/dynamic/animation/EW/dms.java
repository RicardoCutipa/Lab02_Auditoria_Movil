package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class dms extends Zd {
    public dms(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    public List<ObjectAnimator> EW() {
        View view = this.lc;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YB)) {
            View view2 = (View) this.lc.getParent();
            this.lc = view2;
            ((ViewGroup) view2).setClipChildren(true);
            ((ViewGroup) this.lc.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "stretchValue", 0.0f, 1.0f).setDuration((int) (this.NP.AJB() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        return arrayList;
    }
}
