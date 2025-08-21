package o;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.dayuwuxian.clean.R$color;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$integer;
import com.dayuwuxian.clean.ui.widget.RemoveFontPaddingTextView;
/* loaded from: classes2.dex */
public final class rs0 {
    public static final a c = new a(null);
    public final Context a;
    public AnimatorSet b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements Animator.AnimatorListener {
        public final /* synthetic */ View a;

        public b(View view) {
            this.a = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            View view = this.a;
            if (view instanceof RemoveFontPaddingTextView) {
                ((RemoveFontPaddingTextView) view).d();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements Animator.AnimatorListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ int c;

        public c(View view, ViewGroup viewGroup, int i) {
            this.a = view;
            this.b = viewGroup;
            this.c = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            View view = this.a;
            if (view instanceof RemoveFontPaddingTextView) {
                ((RemoveFontPaddingTextView) view).f();
            }
            ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
            cr3.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.b) layoutParams)).topMargin = this.c;
            this.b.requestLayout();
            this.b.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
        }
    }

    public rs0(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    public static /* synthetic */ void d(rs0 rs0Var, View view, View view2, TextView textView, TextView textView2, ViewGroup viewGroup, long j, int i, Object obj) {
        long j2;
        if ((i & 32) != 0) {
            j2 = 800;
        } else {
            j2 = j;
        }
        rs0Var.c(view, view2, textView, textView2, viewGroup, j2);
    }

    public static /* synthetic */ void g(rs0 rs0Var, View view, View view2, TextView textView, TextView textView2, ViewGroup viewGroup, long j, int i, Object obj) {
        long j2;
        if ((i & 32) != 0) {
            j2 = 800;
        } else {
            j2 = j;
        }
        rs0Var.f(view, view2, textView, textView2, viewGroup, j2);
    }

    public final void a() {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void b(View view, View view2, TextView textView, TextView textView2, ViewGroup viewGroup) {
        cr3.f(textView2, "descView");
        d(this, view, view2, textView, textView2, viewGroup, 0L, 32, null);
    }

    public final void c(View view, View view2, TextView textView, TextView textView2, ViewGroup viewGroup, long j) {
        View view3;
        int color;
        ObjectAnimator ofFloat;
        cr3.f(textView2, "descView");
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        if (view3 == null) {
            return;
        }
        if (viewGroup.findViewById(R$id.ll_view_scan_junk_tips).getVisibility() == 0) {
            color = ContextCompat.getColor(textView2.getContext(), R$color.white_80);
        } else {
            color = ContextCompat.getColor(textView2.getContext(), com.wandoujia.base.R$color.white);
        }
        textView2.setTextColor(color);
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        if (j > 0) {
            animatorSet.setStartDelay(j);
        }
        animatorSet.setDuration(viewGroup.getContext().getResources().getInteger(R$integer.cleaner_upgrade_anim_duration));
        if (view instanceof LottieAnimationView) {
            ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f);
        }
        animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(textView2, "textSize", 14.0f, 14.0f), ObjectAnimator.ofFloat(textView2, "translationY", 0.0f));
        if (view instanceof TextView) {
            animatorSet.playTogether(ObjectAnimator.ofFloat((TextView) view, "textSize", 36.0f, 90.0f));
        } else {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 0.48f, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", 0.48f, 1.0f));
        }
        if (textView != null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(textView, "translationY", 0.0f));
        }
        if (view2 != null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view2, "translationY", 0.0f), ObjectAnimator.ofFloat(view2, "scaleX", 0.48f, 1.0f), ObjectAnimator.ofFloat(view2, "scaleY", 0.48f, 1.0f), ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f));
        }
        animatorSet.addListener(new b(view));
        animatorSet.start();
    }

    public final void e(View view, View view2, TextView textView, TextView textView2, ViewGroup viewGroup) {
        cr3.f(textView2, "descView");
        g(this, view, view2, textView, textView2, viewGroup, 0L, 32, null);
    }

    public final void f(View view, View view2, TextView textView, TextView textView2, ViewGroup viewGroup, long j) {
        View view3;
        int top;
        int color;
        ObjectAnimator ofFloat;
        char c2;
        int i = 2;
        cr3.f(textView2, "descView");
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(4);
        viewGroup.getTranslationY();
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        if (view3 == null) {
            return;
        }
        if (view3 instanceof TextView) {
            top = ((TextView) view3).getTop() - jk1.a(viewGroup.getContext(), 8.0f);
        } else {
            top = (int) ((view3.getTop() - jk1.a(viewGroup.getContext(), 8.0f)) + ((view3.getHeight() - (view3.getHeight() * 0.48f)) / 2));
        }
        int top2 = textView2.getTop() - jk1.a(viewGroup.getContext(), 58.0f);
        int height = textView2.getHeight() + jk1.a(viewGroup.getContext(), 58.0f) + jk1.a(viewGroup.getContext(), 16.0f);
        if (viewGroup.findViewById(R$id.ll_view_scan_junk_tips).getVisibility() == 0) {
            color = ContextCompat.getColor(textView2.getContext(), R$color.white_80);
        } else {
            color = ContextCompat.getColor(textView2.getContext(), com.wandoujia.base.R$color.white);
        }
        textView2.setTextColor(color);
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        if (j > 0) {
            animatorSet.setStartDelay(j);
        }
        animatorSet.setDuration(viewGroup.getContext().getResources().getInteger(R$integer.cleaner_upgrade_anim_duration));
        if (view instanceof LottieAnimationView) {
            ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view, "translationY", -top);
            i = 2;
        }
        float[] fArr = new float[i];
        // fill-array-data instruction
        fArr[0] = 14.0f;
        fArr[1] = 14.0f;
        animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(textView2, "textSize", fArr), ObjectAnimator.ofFloat(textView2, "translationY", -top2));
        if (view instanceof TextView) {
            animatorSet.playTogether(ObjectAnimator.ofFloat((TextView) view, "textSize", 90.0f, 36.0f));
        } else {
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.48f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.48f));
        }
        if (textView != null) {
            c2 = 0;
            animatorSet.playTogether(ObjectAnimator.ofFloat(textView, "translationY", -(textView.getTop() - jk1.a(viewGroup.getContext(), 19.0f))));
        } else {
            c2 = 0;
        }
        if (view2 != null) {
            float[] fArr2 = new float[1];
            fArr2[c2] = -top;
            animatorSet.playTogether(ObjectAnimator.ofFloat(view2, "translationY", fArr2), ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 0.48f), ObjectAnimator.ofFloat(view2, "scaleY", 1.0f, 0.48f), ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f));
        }
        animatorSet.addListener(new c(view, viewGroup, height));
        animatorSet.start();
    }

    public final void h(int i, ViewGroup viewGroup, long j) {
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
        int a2 = i + jk1.a(viewGroup.getContext(), 16.0f);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.b) layoutParams)).topMargin = a2;
        viewGroup.requestLayout();
    }
}
