package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class YB extends Zd {
    public YB(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null && (viewGroup2 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA)) {
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
                ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
                if (viewGroup3 != null && (viewGroup3 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA)) {
                    viewGroup3.setClipChildren(false);
                    viewGroup3.setClipToPadding(false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    public List<ObjectAnimator> EW() {
        float f;
        float YB = (float) this.NP.YB();
        float ypP = (float) this.NP.ypP();
        String Mw = this.NP.Mw();
        float f2 = 1.0f;
        if (!"reverse".equals(Mw) && !"alternate-reverse".equals(Mw)) {
            f2 = YB;
            f = ypP;
            YB = 1.0f;
            ypP = 1.0f;
        } else {
            f = 1.0f;
        }
        this.lc.setTag(2097610710, this.NP.NP());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "scaleX", YB, f2).setDuration((int) (this.NP.AJB() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.lc, "scaleY", ypP, f).setDuration((int) (this.NP.AJB() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        arrayList.add(EW(duration2));
        return arrayList;
    }
}
