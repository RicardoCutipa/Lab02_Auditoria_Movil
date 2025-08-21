package com.snaptube.premium.views.viewanimator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.views.playback.CircleImageView;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.snaptube.ui.anim.DownloadFlyAnimation;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.List;
import kotlin.Pair;
import o.ca8;
import o.cr3;
import o.d61;
import o.g6;
import o.i14;
import o.jk1;
import o.nn1;
import o.p90;
import o.pn2;
import o.s93;
import o.ta0;
import o.tu2;
import o.uo2;
import o.vv7;
import o.y24;
import o.zd0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ViewAnimatorHelper {
    public static final ViewAnimatorHelper a = new ViewAnimatorHelper();
    public static long b = 500;
    public static long c = 300;
    public static long d = 400;
    public static float e = 0.4f;
    public static final i14 f = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.views.viewanimator.ViewAnimatorHelper$downloadFlyAnimation$2
        @Override // o.tu2
        @NotNull
        public final DownloadFlyAnimation invoke() {
            return new DownloadFlyAnimation();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a extends AnimatorListenerAdapter {
        public final /* synthetic */ ImageView a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ tu2 c;
        public final /* synthetic */ Bitmap d;

        public a(ImageView imageView, ViewGroup viewGroup, tu2 tu2Var, Bitmap bitmap) {
            this.a = imageView;
            this.b = viewGroup;
            this.c = tu2Var;
            this.d = bitmap;
        }

        public static final void b(Bitmap bitmap) {
            ta0.d(bitmap);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            this.b.removeView(this.a);
            ViewGroup viewGroup = this.b;
            final Bitmap bitmap = this.d;
            viewGroup.post(new Runnable() { // from class: o.as8
                @Override // java.lang.Runnable
                public final void run() {
                    ViewAnimatorHelper.a.b(bitmap);
                }
            });
            tu2 tu2Var = this.c;
            if (tu2Var != null) {
                tu2Var.invoke();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            this.a.setPivotX(0.5f);
            this.a.setPivotY(0.5f);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends AnimatorListenerAdapter {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ ImageView b;
        public final /* synthetic */ View c;
        public final /* synthetic */ ViewGroup d;
        public final /* synthetic */ int e;
        public final /* synthetic */ Bitmap f;

        /* loaded from: classes4.dex */
        public static final class a extends AnimatorListenerAdapter {
            public final /* synthetic */ Activity a;
            public final /* synthetic */ ViewGroup b;
            public final /* synthetic */ Bitmap c;

            public a(Activity activity, ViewGroup viewGroup, Bitmap bitmap) {
                this.a = activity;
                this.b = viewGroup;
                this.c = bitmap;
            }

            public static final void b(Bitmap bitmap) {
                ta0.d(bitmap);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                cr3.f(animator, "animation");
                RxBus.d().f(1242);
                ViewAnimatorHelper.a.E(this.a, this.b);
                ViewGroup viewGroup = this.b;
                final Bitmap bitmap = this.c;
                viewGroup.post(new Runnable() { // from class: o.bs8
                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewAnimatorHelper.b.a.b(bitmap);
                    }
                });
            }
        }

        public b(Activity activity, ImageView imageView, View view, ViewGroup viewGroup, int i, Bitmap bitmap) {
            this.a = activity;
            this.b = imageView;
            this.c = view;
            this.d = viewGroup;
            this.e = i;
            this.f = bitmap;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            ViewAnimatorHelper viewAnimatorHelper = ViewAnimatorHelper.a;
            Activity activity = this.a;
            ImageView imageView = this.b;
            View view = this.c;
            ViewGroup viewGroup = this.d;
            viewAnimatorHelper.y(activity, imageView, view, viewGroup, this.e, new a(activity, viewGroup, this.f));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            RxBus.d().f(1241);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends AnimatorListenerAdapter {
        public final /* synthetic */ Animator.AnimatorListener a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ ImageView c;

        public c(Animator.AnimatorListener animatorListener, ViewGroup viewGroup, ImageView imageView) {
            this.a = animatorListener;
            this.b = viewGroup;
            this.c = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            this.b.removeView(this.c);
            this.a.onAnimationEnd(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            this.a.onAnimationStart(animator);
        }
    }

    public static final void A(ImageView imageView, ValueAnimator valueAnimator) {
        cr3.f(imageView, "$imageView");
        cr3.f(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        imageView.setScaleX(floatValue);
        imageView.setScaleY(floatValue);
    }

    public static final void F(Activity activity) {
        cr3.f(activity, "$activity");
        com.snaptube.premium.minibar.c.a.e(activity);
    }

    public static final void G(Activity activity, View view, View view2, String str) {
        cr3.f(view, "startView");
        cr3.f(view2, "endView");
        cr3.f(str, "coverUrl");
        zd0.d(d61.a(nn1.b()), null, null, new ViewAnimatorHelper$tryDoMiniBarAnimation$1(activity, view, view2, str, null), 3, null);
    }

    public static final void H(Activity activity, View view, View view2, String str, Bitmap bitmap) {
        cr3.f(view, "startView");
        cr3.f(view2, "endView");
        zd0.d(d61.a(nn1.b()), null, null, new ViewAnimatorHelper$tryDoMiniBarAnimation$2(activity, view, view2, str, bitmap, null), 3, null);
    }

    public static final Pair I(Activity activity) {
        List b2 = g6.b();
        if (activity instanceof uo2) {
            return ca8.a(activity, ((uo2) activity).e1(DestinationType.DOWNLOAD));
        }
        if (b2.size() > 1 && (b2.get(b2.size() - 2) instanceof uo2)) {
            Activity activity2 = (Activity) b2.get(b2.size() - 2);
            cr3.d(activity2, "null cannot be cast to non-null type com.snaptube.premium.views.viewanimator.FlyAnimViewProvider");
            return ca8.a(activity2, ((uo2) activity2).e1(DestinationType.DOWNLOAD));
        }
        return ca8.a(null, null);
    }

    public static final void n(View view, View view2, String str, Bitmap bitmap, tu2 tu2Var) {
        cr3.f(view, "startView");
        cr3.f(view2, "endView");
        cr3.f(str, "coverUrl");
        Activity j = vv7.j(view);
        if (j != null && j.isFinishing()) {
            return;
        }
        ViewAnimatorHelper viewAnimatorHelper = a;
        cr3.e(j, "activity");
        ViewGroup C = viewAnimatorHelper.C(j);
        if (C == null) {
            return;
        }
        final ImageView m = viewAnimatorHelper.m(j, view, str, bitmap);
        viewAnimatorHelper.k(C, view, m);
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i = iArr2[0];
        int i2 = iArr2[1];
        int width = iArr[0] + (view2.getWidth() / 2);
        int height = iArr[1] + (view2.getHeight() / 2);
        Point point = new Point(i, i2);
        Point point2 = new Point(width, height);
        if (i2 > height) {
            i2 = height - jk1.b(j, 100);
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new p90(new Point(width, i2)), point, point2);
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.yr8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewAnimatorHelper.o(m, valueAnimator);
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.1f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.zr8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewAnimatorHelper.p(m, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofObject, ofFloat);
        animatorSet.addListener(new a(m, C, tu2Var, bitmap));
        animatorSet.setDuration(500L);
        animatorSet.setStartDelay(400L);
        animatorSet.start();
    }

    public static final void o(ImageView imageView, ValueAnimator valueAnimator) {
        cr3.f(imageView, "$imageView");
        cr3.f(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
        Point point = (Point) animatedValue;
        imageView.setX(point.x);
        imageView.setY(point.y);
    }

    public static final void p(ImageView imageView, ValueAnimator valueAnimator) {
        cr3.f(imageView, "$imageView");
        cr3.f(valueAnimator, "animation");
        float animatedFraction = 1 - valueAnimator.getAnimatedFraction();
        imageView.setScaleX(animatedFraction);
        imageView.setScaleY(animatedFraction);
    }

    public static final void r(View view, ValueAnimator valueAnimator) {
        cr3.f(view, "$animationView");
        cr3.f(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        view.setScaleX(floatValue);
        view.setScaleY(floatValue);
    }

    public static final void s(Activity activity, View view, View view2, String str, Bitmap bitmap, tu2 tu2Var) {
        cr3.f(view, "startView");
        cr3.f(view2, "endView");
        a.B().n(activity, view, view2, str, bitmap, e, tu2Var);
    }

    public static /* synthetic */ void t(Activity activity, View view, View view2, String str, Bitmap bitmap, tu2 tu2Var, int i, Object obj) {
        if ((i & 32) != 0) {
            tu2Var = null;
        }
        s(activity, view, view2, str, bitmap, tu2Var);
    }

    public static final void u(Activity activity, View view, View view2, String str, Bitmap bitmap, float f2, tu2 tu2Var) {
        cr3.f(view, "startView");
        cr3.f(view2, "endView");
        cr3.f(str, "coverUrl");
        a.B().n(activity, view, view2, str, bitmap, f2, tu2Var);
    }

    public static final void v(Activity activity, View view, View view2, String str, Bitmap bitmap, tu2 tu2Var) {
        cr3.f(view, "startView");
        cr3.f(view2, "endView");
        a.B().o(activity, view, view2, str, bitmap, tu2Var);
    }

    public static final void z(ImageView imageView, ValueAnimator valueAnimator) {
        cr3.f(imageView, "$imageView");
        cr3.f(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
        Point point = (Point) animatedValue;
        imageView.setTranslationX(point.x);
        imageView.setTranslationY(point.y);
    }

    public final DownloadFlyAnimation B() {
        return (DownloadFlyAnimation) f.getValue();
    }

    public final ViewGroup C(Activity activity) {
        s93 s93Var;
        int i;
        try {
            if (activity instanceof s93) {
                s93Var = (s93) activity;
            } else {
                s93Var = null;
            }
            if (s93Var != null) {
                i = s93Var.J1();
            } else {
                i = R.id.content;
            }
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(i);
            if (viewGroup == null) {
                return null;
            }
            if (viewGroup.getVisibility() != 0) {
                viewGroup.setVisibility(0);
            }
            return viewGroup;
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging(e2);
            return null;
        }
    }

    public final boolean D() {
        return !OnlineMediaQueueManager.a.L();
    }

    public final void E(final Activity activity, ViewGroup viewGroup) {
        if (Config.w3()) {
            com.snaptube.premium.minibar.c.a.w(activity);
            viewGroup.postDelayed(new Runnable() { // from class: o.xr8
                @Override // java.lang.Runnable
                public final void run() {
                    ViewAnimatorHelper.F(activity);
                }
            }, 200L);
            Config.y5(false);
        }
    }

    public final int[] k(ViewGroup viewGroup, View view, View view2) {
        viewGroup.addView(view2);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        Point point = new Point(iArr2[0], iArr2[1] - iArr[1]);
        view2.setX(point.x);
        view2.setY(point.y);
        return iArr;
    }

    public final ImageView l(Activity activity, View view, String str, Bitmap bitmap) {
        CircleImageView circleImageView = new CircleImageView(activity);
        w(circleImageView, view, str, bitmap);
        return circleImageView;
    }

    public final ImageView m(Activity activity, View view, String str, Bitmap bitmap) {
        ImageView imageView = new ImageView(activity);
        w(imageView, view, str, bitmap);
        return imageView;
    }

    public final void q(final View view, Animator.AnimatorListener animatorListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, e);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.ur8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewAnimatorHelper.r(view, valueAnimator);
            }
        });
        ofFloat.setDuration(c);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.start();
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), view.getTranslationY() - pn2.a(21.0f));
        ofFloat2.addListener(animatorListener);
        ofFloat2.setDuration(d);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.start();
    }

    public final void w(ImageView imageView, View view, String str, Bitmap bitmap) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.width = view.getWidth();
        layoutParams.height = view.getHeight();
        layoutParams.gravity = 3;
        imageView.setLayoutParams(layoutParams);
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        } else {
            ImageLoaderWrapper.c().b(imageView.getContext()).o(str).a(true).g(imageView);
        }
    }

    public final void x(Activity activity, View view, View view2, String str, Bitmap bitmap) {
        if (activity != null && !activity.isFinishing()) {
            com.snaptube.premium.minibar.c cVar = com.snaptube.premium.minibar.c.a;
            if (cVar.g(view2) != null) {
                if (TextUtils.isEmpty(str) && bitmap == null) {
                    return;
                }
                View g = cVar.g(view2);
                cr3.c(g);
                ViewGroup C = C(activity);
                if (C == null) {
                    return;
                }
                ImageView l = l(activity, view, str, bitmap);
                q(l, new b(activity, l, g, C, k(C, view, l)[1], bitmap));
            }
        }
    }

    public final void y(Activity activity, final ImageView imageView, View view, ViewGroup viewGroup, int i, Animator.AnimatorListener animatorListener) {
        int[] iArr;
        int width;
        if (imageView.getWidth() != 0 && imageView.getHeight() != 0) {
            float f2 = e;
            Point point = new Point((int) imageView.getTranslationX(), (int) imageView.getTranslationY());
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            imageView.getLocationOnScreen(new int[2]);
            float f3 = 2;
            ValueAnimator ofObject = ValueAnimator.ofObject(new y24(), point, new Point((int) (((imageView.getTranslationX() + i2) + (view.getWidth() / 2)) - (iArr[0] + ((imageView.getLayoutParams().width * f2) / f3))), (int) (((imageView.getTranslationY() + i3) + (view.getHeight() / 2)) - (iArr[1] + ((imageView.getLayoutParams().height * f2) / f3)))));
            ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.vr8
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ViewAnimatorHelper.z(imageView, valueAnimator);
                }
            });
            float width2 = view.getWidth() * 1.0f;
            if (imageView.getWidth() > imageView.getHeight()) {
                width = imageView.getHeight();
            } else {
                width = imageView.getWidth();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, width2 / width);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.wr8
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ViewAnimatorHelper.A(imageView, valueAnimator);
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject, ofFloat);
            animatorSet.addListener(new c(animatorListener, viewGroup, imageView));
            animatorSet.setDuration(b);
            animatorSet.start();
            return;
        }
        ProductionEnv.w("ViewAnimatorHelper", "doMinibarMoveAnimation anim fail: size is zero!!!");
    }
}
