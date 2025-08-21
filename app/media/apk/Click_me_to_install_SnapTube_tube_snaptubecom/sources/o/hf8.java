package o;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.snaptube.ui.anim.ViewAnimator;
import com.snaptube.util.ProductionEnv;
import kotlin.jvm.internal.Ref$FloatRef;
/* loaded from: classes4.dex */
public final class hf8 extends r22 {
    public final Context a;
    public gm1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf8(Context context) {
        super(context);
        cr3.f(context, "context");
        this.a = context;
    }

    public static final void C(Activity activity, hf8 hf8Var) {
        cr3.f(activity, "$activity");
        cr3.f(hf8Var, "this$0");
        if (!activity.isFinishing()) {
            hf8Var.dismiss();
        }
    }

    public static final void N(final ImageView imageView, Ref$FloatRef ref$FloatRef, float f, final ViewGroup viewGroup, final tu2 tu2Var, final Bitmap bitmap) {
        cr3.f(imageView, "$imageView");
        cr3.f(ref$FloatRef, "$finalX");
        cr3.f(tu2Var, "$onComplete");
        cr3.f(bitmap, "$lottieViewBitmap");
        ViewAnimator.i(imageView).v(ref$FloatRef.element).w(f).o(1.0f).m(new ij() { // from class: o.ef8
            @Override // o.ij
            public final void onStop() {
                hf8.S(imageView, viewGroup, tu2Var, bitmap);
            }
        }).f(600L).r();
    }

    public static final void S(final ImageView imageView, final ViewGroup viewGroup, final tu2 tu2Var, final Bitmap bitmap) {
        cr3.f(imageView, "$imageView");
        cr3.f(tu2Var, "$onComplete");
        cr3.f(bitmap, "$lottieViewBitmap");
        imageView.setPivotX(imageView.getWidth());
        ViewAnimator.i(imageView).o(0.5f).b(0.0f).m(new ij() { // from class: o.ff8
            @Override // o.ij
            public final void onStop() {
                hf8.T(viewGroup, imageView, tu2Var, bitmap);
            }
        }).f(300L).r();
    }

    public static final void T(ViewGroup viewGroup, ImageView imageView, tu2 tu2Var, final Bitmap bitmap) {
        cr3.f(imageView, "$imageView");
        cr3.f(tu2Var, "$onComplete");
        cr3.f(bitmap, "$lottieViewBitmap");
        viewGroup.removeView(imageView);
        viewGroup.post(new Runnable() { // from class: o.gf8
            @Override // java.lang.Runnable
            public final void run() {
                hf8.V(bitmap);
            }
        });
        tu2Var.invoke();
    }

    public static final void V(Bitmap bitmap) {
        cr3.f(bitmap, "$lottieViewBitmap");
        ta0.d(bitmap);
    }

    public static final void X(hf8 hf8Var, Activity activity, View view, tu2 tu2Var, ValueAnimator valueAnimator) {
        cr3.f(hf8Var, "this$0");
        cr3.f(activity, "$activity");
        cr3.f(view, "$targetView");
        cr3.f(tu2Var, "$onComplete");
        cr3.f(valueAnimator, "it");
        if (valueAnimator.getAnimatedFraction() >= 0.64f) {
            gm1 gm1Var = hf8Var.b;
            gm1 gm1Var2 = null;
            if (gm1Var == null) {
                cr3.w("binding");
                gm1Var = null;
            }
            gm1Var.b.y();
            gm1 gm1Var3 = hf8Var.b;
            if (gm1Var3 == null) {
                cr3.w("binding");
                gm1Var3 = null;
            }
            gm1Var3.b.w();
            gm1 gm1Var4 = hf8Var.b;
            if (gm1Var4 == null) {
                cr3.w("binding");
            } else {
                gm1Var2 = gm1Var4;
            }
            LottieAnimationView lottieAnimationView = gm1Var2.b;
            cr3.e(lottieAnimationView, "binding.lottieViewSending");
            hf8Var.y(activity, lottieAnimationView, view, tu2Var);
        }
    }

    public final void W(final Activity activity, final View view, final tu2 tu2Var) {
        cr3.f(activity, "activity");
        cr3.f(view, "targetView");
        cr3.f(tu2Var, "onComplete");
        gm1 gm1Var = this.b;
        gm1 gm1Var2 = null;
        if (gm1Var == null) {
            cr3.w("binding");
            gm1Var = null;
        }
        gm1Var.b.y();
        gm1 gm1Var3 = this.b;
        if (gm1Var3 == null) {
            cr3.w("binding");
        } else {
            gm1Var2 = gm1Var3;
        }
        gm1Var2.b.j(new ValueAnimator.AnimatorUpdateListener() { // from class: o.bf8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                hf8.X(hf8.this, activity, view, tu2Var, valueAnimator);
            }
        });
    }

    @Override // o.r22, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        gm1 gm1Var = this.b;
        if (gm1Var == null) {
            cr3.w("binding");
            gm1Var = null;
        }
        gm1Var.b.l();
    }

    public final int[] o(ViewGroup viewGroup, View view, View view2) {
        viewGroup.addView(view2);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        Point point = new Point(iArr2[0], iArr2[1] - iArr[1]);
        if (ib8.h(viewGroup)) {
            view2.setX(-point.x);
        } else {
            view2.setX(point.x);
        }
        view2.setY(point.y);
        return iArr;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            hm1.a.a(window);
        }
        gm1 c = gm1.c(LayoutInflater.from(this.a));
        cr3.e(c, "inflate(LayoutInflater.from(context))");
        this.b = c;
        if (c == null) {
            cr3.w("binding");
            c = null;
        }
        setContentView(c.b());
        setCancelable(false);
    }

    public final ImageView r(Activity activity, View view) {
        ImageView imageView = new ImageView(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.width = view.getWidth();
        layoutParams.height = view.getHeight();
        layoutParams.gravity = 8388611;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public final Bitmap s() {
        gm1 gm1Var = this.b;
        gm1 gm1Var2 = null;
        if (gm1Var == null) {
            cr3.w("binding");
            gm1Var = null;
        }
        Drawable drawable = gm1Var.b.getDrawable();
        cr3.d(drawable, "null cannot be cast to non-null type com.airbnb.lottie.LottieDrawable");
        LottieDrawable lottieDrawable = (LottieDrawable) drawable;
        gm1 gm1Var3 = this.b;
        if (gm1Var3 == null) {
            cr3.w("binding");
            gm1Var3 = null;
        }
        int width = gm1Var3.b.getWidth();
        gm1 gm1Var4 = this.b;
        if (gm1Var4 == null) {
            cr3.w("binding");
        } else {
            gm1Var2 = gm1Var4;
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, gm1Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
        cr3.e(createBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        lottieDrawable.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override // o.r22, android.app.Dialog
    public void show() {
        super.show();
        gm1 gm1Var = this.b;
        gm1 gm1Var2 = null;
        if (gm1Var == null) {
            cr3.w("binding");
            gm1Var = null;
        }
        gm1Var.b.setRepeatMode(1);
        gm1 gm1Var3 = this.b;
        if (gm1Var3 == null) {
            cr3.w("binding");
            gm1Var3 = null;
        }
        gm1Var3.b.setRepeatCount(-1);
        gm1 gm1Var4 = this.b;
        if (gm1Var4 == null) {
            cr3.w("binding");
        } else {
            gm1Var2 = gm1Var4;
        }
        gm1Var2.b.x();
    }

    public final ViewGroup t(Activity activity) {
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
                i = 16908290;
            }
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(i);
            if (viewGroup == null) {
                return null;
            }
            if (viewGroup.getVisibility() != 0) {
                viewGroup.setVisibility(0);
            }
            return viewGroup;
        } catch (Exception e) {
            ProductionEnv.errorLog("UploadingDialog", e);
            return null;
        }
    }

    public final void y(final Activity activity, View view, View view2, final tu2 tu2Var) {
        final ViewGroup t = t(activity);
        if (t == null) {
            tu2Var.invoke();
            return;
        }
        final ImageView r = r(activity, view);
        final Bitmap s = s();
        r.setImageBitmap(s);
        int[] o2 = o(t, view, r);
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = (r.getTranslationX() + ((((iArr[0] + view2.getWidth()) - iArr2[0]) - view.getWidth()) - o2[0])) - mp3.a(15);
        final float height = ((iArr[1] - o2[1]) - (view2.getHeight() / 2)) + mp3.a(10);
        if (ib8.h(t)) {
            ref$FloatRef.element = -((ib8.d(this.a) - view2.getWidth()) - iArr[0]);
        }
        ViewAnimator.i(r).o(1.5f).l(new hj() { // from class: o.cf8
            @Override // o.hj
            public final void onStart() {
                hf8.C(activity, this);
            }
        }).m(new ij() { // from class: o.df8
            @Override // o.ij
            public final void onStop() {
                hf8.N(r, ref$FloatRef, height, t, tu2Var, s);
            }
        }).f(300L).r();
    }
}
