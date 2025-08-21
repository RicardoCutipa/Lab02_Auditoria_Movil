package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class AJB extends Zd {
    private EW Zd;
    private float bTk;
    private float oA;

    /* loaded from: classes.dex */
    public class EW {
        private View NP;

        public EW(View view) {
            this.NP = view;
        }

        public void EW(int i) {
            if (VerticalAlignment.TOP.equals(AJB.this.NP.EW())) {
                if (AJB.this.lc instanceof ViewGroup) {
                    for (int i2 = 0; i2 < ((ViewGroup) AJB.this.lc).getChildCount(); i2++) {
                        ((ViewGroup) AJB.this.lc).getChildAt(i2).setTranslationY(i - AJB.this.oA);
                    }
                }
                AJB ajb = AJB.this;
                ajb.lc.setTranslationY(ajb.oA - i);
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.NP.getLayoutParams();
            layoutParams.height = i;
            this.NP.setLayoutParams(layoutParams);
            this.NP.requestLayout();
        }
    }

    public AJB(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        super(view, ew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd
    public List<ObjectAnimator> EW() {
        int i;
        String str;
        View view = this.lc;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA)) {
            this.lc = (View) this.lc.getParent();
        }
        this.lc.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lc, "alpha", 0.0f, 1.0f).setDuration((int) (this.NP.AJB() * 1000.0d));
        this.Zd = new EW(this.lc);
        final int i2 = this.lc.getLayoutParams().height;
        this.oA = i2;
        this.bTk = this.lc.getLayoutParams().width;
        if ("left".equals(this.NP.EW()) || "right".equals(this.NP.EW())) {
            i = (int) this.bTk;
            str = "width";
        } else {
            str = "height";
            i = i2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.Zd, str, 0, i).setDuration((int) (this.NP.AJB() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(EW(duration));
        arrayList.add(EW(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.EW.AJB.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AJB.this.Zd.EW(i2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
            }
        });
        return arrayList;
    }
}
