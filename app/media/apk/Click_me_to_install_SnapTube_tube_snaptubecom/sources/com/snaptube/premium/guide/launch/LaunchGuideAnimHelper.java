package com.snaptube.premium.guide.launch;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.guide.launch.LaunchGuideAnimHelper;
import kotlin.Pair;
import o.cr3;
import o.dd8;
import o.ib8;
import o.ig1;
import o.j24;
import o.jg1;
import o.pn2;
import o.wv6;
import o.y24;
/* loaded from: classes4.dex */
public final class LaunchGuideAnimHelper {
    public static final LaunchGuideAnimHelper a = new LaunchGuideAnimHelper();

    /* loaded from: classes4.dex */
    public static final class a extends AnimatorListenerAdapter {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            this.a.setVisibility(0);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends AnimatorListenerAdapter {
        public final /* synthetic */ View a;
        public final /* synthetic */ int b;
        public final /* synthetic */ ObjectAnimator c;
        public final /* synthetic */ j24 d;

        public b(View view, int i, ObjectAnimator objectAnimator, j24 j24Var) {
            this.a = view;
            this.b = i;
            this.c = objectAnimator;
            this.d = j24Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            this.a.setBackgroundResource(this.b);
            LaunchGuideAnimHelper launchGuideAnimHelper = LaunchGuideAnimHelper.a;
            ObjectAnimator objectAnimator = this.c;
            cr3.e(objectAnimator, "fadeInAnim");
            launchGuideAnimHelper.g(objectAnimator, this.d);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends AnimatorListenerAdapter {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ int b;

        public c(ImageView imageView, int i) {
            this.a = imageView;
            this.b = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            this.a.setImageResource(this.b);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends AnimatorListenerAdapter {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ int b;

        public d(ImageView imageView, int i) {
            this.a = imageView;
            this.b = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            this.a.setImageResource(this.b);
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends AnimatorListenerAdapter {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ String c;

        public e(TextView textView, TextView textView2, String str) {
            this.a = textView;
            this.b = textView2;
            this.c = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            TextView textView = this.a;
            textView.setText(textView.getContext().getString(R.string.download));
            this.b.setText(this.c);
        }
    }

    public static final void f(ImageView imageView, ValueAnimator valueAnimator) {
        cr3.f(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
        Point point = (Point) animatedValue;
        imageView.setTranslationX(point.x);
        imageView.setTranslationY(point.y);
    }

    public final void c(j24 j24Var, View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        view.setVisibility(4);
        float h = wv6.h(view.getContext());
        if (ib8.g()) {
            h = -h;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", h, 0.0f);
        ofFloat.setStartDelay(200L);
        ofFloat.setDuration(800L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new a(view));
        LaunchGuideAnimHelper launchGuideAnimHelper = a;
        cr3.e(ofFloat, "animEnterViewPager$lambda$0");
        launchGuideAnimHelper.g(ofFloat, j24Var);
    }

    public final void d(j24 j24Var, View... viewArr) {
        cr3.f(viewArr, "views");
        for (View view : viewArr) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            ofFloat.setDuration(300L);
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            LaunchGuideAnimHelper launchGuideAnimHelper = a;
            cr3.e(ofFloat, "animShowOtherView$lambda$2$lambda$1");
            launchGuideAnimHelper.g(ofFloat, j24Var);
        }
    }

    public final void e(j24 j24Var, RecyclerView recyclerView, Pair pair) {
        cr3.f(recyclerView, "recyclerView");
        cr3.f(pair, "endPosition");
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            int bindingAdapterPosition = recyclerView.getChildViewHolder(childAt).getBindingAdapterPosition();
            TextView textView = (TextView) childAt.findViewById(R.id.tv_title);
            if (textView != null) {
                textView.setText("");
            }
            final ImageView imageView = (ImageView) childAt.findViewById(R.id.iv_cover);
            imageView.clearAnimation();
            int[] iArr = new int[2];
            imageView.getLocationOnScreen(iArr);
            float width = iArr[0] + (imageView.getWidth() / 2.0f);
            float height = iArr[1] + (imageView.getHeight() / 2.0f);
            float floatValue = ((Number) pair.getFirst()).floatValue() - width;
            float floatValue2 = ((Number) pair.getSecond()).floatValue() - height;
            ValueAnimator ofObject = ValueAnimator.ofObject(new y24(), new Point(0, 0), new Point((int) floatValue, (int) floatValue2));
            ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.f04
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    LaunchGuideAnimHelper.f(imageView, valueAnimator);
                }
            });
            ofObject.setDuration(300L);
            ofObject.setStartDelay(bindingAdapterPosition * 100);
            LaunchGuideAnimHelper launchGuideAnimHelper = a;
            cr3.e(ofObject, "startExitAnimations$lambda$16");
            launchGuideAnimHelper.g(ofObject, j24Var);
        }
    }

    public final void g(final Animator animator, j24 j24Var) {
        Lifecycle lifecycle;
        animator.start();
        if (j24Var != null && (lifecycle = j24Var.getLifecycle()) != null) {
            lifecycle.a(new jg1() { // from class: com.snaptube.premium.guide.launch.LaunchGuideAnimHelper$startLifecycleSafeAnimator$1
                @Override // o.jg1
                public /* synthetic */ void F(j24 j24Var2) {
                    ig1.c(this, j24Var2);
                }

                @Override // o.jg1
                public /* synthetic */ void M(j24 j24Var2) {
                    ig1.d(this, j24Var2);
                }

                @Override // o.jg1
                public void onDestroy(j24 j24Var2) {
                    cr3.f(j24Var2, "owner");
                    animator.cancel();
                }

                @Override // o.jg1
                public /* synthetic */ void onStart(j24 j24Var2) {
                    ig1.e(this, j24Var2);
                }

                @Override // o.jg1
                public /* synthetic */ void onStop(j24 j24Var2) {
                    ig1.f(this, j24Var2);
                }

                @Override // o.jg1
                public /* synthetic */ void u(j24 j24Var2) {
                    ig1.a(this, j24Var2);
                }
            });
        }
    }

    public final void h(j24 j24Var, View view, int i) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.6f, 1.0f);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setDuration(60L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.6f);
        ofFloat2.setDuration(60L);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        LaunchGuideAnimHelper launchGuideAnimHelper = a;
        cr3.e(ofFloat2, "switchToNextBg$lambda$4");
        launchGuideAnimHelper.g(ofFloat2, j24Var);
        ofFloat2.addListener(new b(view, i, ofFloat, j24Var));
    }

    public final void i(j24 j24Var, ImageView imageView, ImageView imageView2, int i, int i2) {
        cr3.f(imageView, "cover");
        cr3.f(imageView2, "blur");
        imageView.clearAnimation();
        imageView2.clearAnimation();
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.8f);
        ofFloat.setDuration(50L);
        dd8 dd8Var = dd8.a;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "alpha", 0.8f, 1.0f);
        ofFloat2.setDuration(50L);
        ofFloat2.addListener(new d(imageView, i));
        animatorSet.playSequentially(ofFloat, ofFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView2, "alpha", 1.0f, 0.0f);
        ofFloat3.setDuration(100L);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView2, "alpha", 0.0f, 1.0f);
        ofFloat4.setDuration(800L);
        ofFloat4.setStartDelay(400L);
        ofFloat4.addListener(new c(imageView2, i2));
        animatorSet2.playSequentially(ofFloat3, ofFloat4);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(animatorSet, animatorSet2);
        a.g(animatorSet3, j24Var);
    }

    public final void j(j24 j24Var, TextView textView, TextView textView2, String str) {
        cr3.f(textView, "title");
        cr3.f(textView2, "subTitle");
        cr3.f(str, "nextText");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(100L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.playTogether(ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(400L);
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        float a2 = pn2.a(20.0f);
        animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(textView, "translationY", a2, 0.0f), ObjectAnimator.ofFloat(textView2, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(textView2, "translationY", a2, 0.0f));
        animatorSet2.addListener(new e(textView, textView2, str));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet, animatorSet2);
        a.g(animatorSet3, j24Var);
    }
}
