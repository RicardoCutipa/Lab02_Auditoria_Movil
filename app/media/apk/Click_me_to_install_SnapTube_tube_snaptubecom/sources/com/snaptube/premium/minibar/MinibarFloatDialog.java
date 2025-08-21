package com.snaptube.premium.minibar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.minibar.MiniBarControlView;
import com.snaptube.premium.minibar.MinibarFloatDialog;
import com.snaptube.premium.minibar.OnlinePlaylistFragment;
import o.cr3;
import o.dd8;
import o.in;
import o.tu2;
/* loaded from: classes4.dex */
public final class MinibarFloatDialog extends in {
    public final FloatBarInfo a;
    public View b;
    public MiniBarControlView c;
    public MinibarViewController d;
    public final long e;

    /* loaded from: classes4.dex */
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MinibarViewController minibarViewController = MinibarFloatDialog.this.d;
            if (minibarViewController != null) {
                minibarViewController.h();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            MiniBarControlView miniBarControlView = MinibarFloatDialog.this.c;
            if (miniBarControlView != null) {
                miniBarControlView.postDelayed(new a(), MinibarFloatDialog.this.e);
            }
            MinibarFloatDialog.this.f0();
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

    /* loaded from: classes4.dex */
    public static final class c implements Animator.AnimatorListener {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ MinibarFloatDialog b;

        public c(boolean z, MinibarFloatDialog minibarFloatDialog) {
            this.a = z;
            this.b = minibarFloatDialog;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            if (this.a) {
                com.snaptube.premium.minibar.c.a.w(this.b.getOwnerActivity());
            }
            this.b.dismiss();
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinibarFloatDialog(FloatBarInfo floatBarInfo, Context context) {
        super(context, R.style.Theme_NoTitleDialog);
        cr3.f(context, "context");
        this.a = floatBarInfo;
        this.e = 300L;
    }

    public static final void N(MiniBarControlView miniBarControlView, ValueAnimator valueAnimator) {
        cr3.f(miniBarControlView, "$it");
        cr3.f(valueAnimator, "valueAnimator");
        ViewGroup.LayoutParams layoutParams = miniBarControlView.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        miniBarControlView.setLayoutParams(layoutParams);
        miniBarControlView.setAlpha(valueAnimator.getAnimatedFraction());
    }

    public static /* synthetic */ void V(MinibarFloatDialog minibarFloatDialog, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        minibarFloatDialog.S(z);
    }

    public static final void W(MiniBarControlView miniBarControlView, ValueAnimator valueAnimator) {
        cr3.f(miniBarControlView, "$it");
        cr3.f(valueAnimator, "valueAnimator");
        ViewGroup.LayoutParams layoutParams = miniBarControlView.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        miniBarControlView.setLayoutParams(layoutParams);
        miniBarControlView.setAlpha(1 - valueAnimator.getAnimatedFraction());
    }

    public static final void X(MinibarFloatDialog minibarFloatDialog, ValueAnimator valueAnimator) {
        cr3.f(minibarFloatDialog, "this$0");
        cr3.f(valueAnimator, "valueAnimator");
        Window window = minibarFloatDialog.getWindow();
        if (window != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            window.setDimAmount(((Float) animatedValue).floatValue());
        }
    }

    private final void Z() {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        int i;
        int i2;
        MiniBarControlView miniBarControlView;
        View view = this.b;
        if (view == null) {
            cr3.w("root");
            view = null;
        }
        this.c = (MiniBarControlView) view.findViewById(R.id.minibar_controlView);
        View view2 = this.b;
        if (view2 == null) {
            cr3.w("root");
            view2 = null;
        }
        View findViewById = view2.findViewById(R.id.container);
        MiniBarControlView miniBarControlView2 = this.c;
        if (miniBarControlView2 != null) {
            FloatBarInfo floatBarInfo = this.a;
            if (floatBarInfo != null) {
                i2 = floatBarInfo.getPositionY();
            } else {
                i2 = 0;
            }
            cr3.c(this.c);
            miniBarControlView2.setTranslationY(i2 - (miniBarControlView.getMeasuredHeight() / 2));
        }
        MiniBarControlView miniBarControlView3 = this.c;
        if (miniBarControlView3 != null) {
            layoutParams = miniBarControlView3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            FloatBarInfo floatBarInfo2 = this.a;
            if (floatBarInfo2 != null && floatBarInfo2.isRightFloat()) {
                i = 5;
            } else {
                i = 3;
            }
            layoutParams2.gravity = i;
            MiniBarControlView miniBarControlView4 = this.c;
            if (miniBarControlView4 != null) {
                miniBarControlView4.setLayoutParams(layoutParams2);
            }
            MiniBarControlView miniBarControlView5 = this.c;
            if (miniBarControlView5 != null) {
                miniBarControlView5.setVisibility(0);
            }
        }
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.mt4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                MinibarFloatDialog.b0(MinibarFloatDialog.this, view3);
            }
        });
        this.d = new MinibarViewController(null, this.c, true);
        C();
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.nt4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                MinibarFloatDialog.d0(MinibarFloatDialog.this, dialogInterface);
            }
        });
        MiniBarControlView miniBarControlView6 = this.c;
        if (miniBarControlView6 != null) {
            miniBarControlView6.setOnPlaylistClickBlock(new tu2() { // from class: com.snaptube.premium.minibar.MinibarFloatDialog$initView$4
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m147invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m147invoke() {
                    MinibarFloatDialog.this.S(false);
                }
            });
        }
        MiniBarControlView miniBarControlView7 = this.c;
        if (miniBarControlView7 != null) {
            miniBarControlView7.setOnCloseClickBlock(new tu2() { // from class: com.snaptube.premium.minibar.MinibarFloatDialog$initView$5
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m148invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m148invoke() {
                    a.b.G();
                    OnlinePlaylistFragment.a aVar = OnlinePlaylistFragment.B;
                    Context context = MinibarFloatDialog.this.getContext();
                    cr3.e(context, "context");
                    aVar.a(context);
                    MinibarFloatDialog.this.dismiss();
                }
            });
        }
    }

    public static final void b0(MinibarFloatDialog minibarFloatDialog, View view) {
        cr3.f(minibarFloatDialog, "this$0");
        V(minibarFloatDialog, false, 1, null);
    }

    public static final void d0(MinibarFloatDialog minibarFloatDialog, DialogInterface dialogInterface) {
        cr3.f(minibarFloatDialog, "this$0");
        MinibarViewController minibarViewController = minibarFloatDialog.d;
        if (minibarViewController != null) {
            minibarViewController.k();
        }
        minibarFloatDialog.d = null;
    }

    public static final void e0(MinibarFloatDialog minibarFloatDialog) {
        cr3.f(minibarFloatDialog, "this$0");
        minibarFloatDialog.Z();
    }

    public final void C() {
        final MiniBarControlView miniBarControlView = this.c;
        if (miniBarControlView != null) {
            ValueAnimator ofInt = ValueAnimator.ofInt(0, miniBarControlView.getWidth());
            cr3.e(ofInt, "valueAnimator");
            ofInt.addListener(new b());
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.ot4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    MinibarFloatDialog.N(MiniBarControlView.this, valueAnimator);
                }
            });
            ofInt.setDuration(this.e);
            ofInt.start();
        }
    }

    public final void S(boolean z) {
        final MiniBarControlView miniBarControlView = this.c;
        if (miniBarControlView != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofInt = ValueAnimator.ofInt(miniBarControlView.getWidth(), 0);
            cr3.e(ofInt, "foldAnimator");
            ofInt.addListener(new c(z, this));
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.jt4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    MinibarFloatDialog.W(MiniBarControlView.this, valueAnimator);
                }
            });
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.2f, 0.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.kt4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    MinibarFloatDialog.X(MinibarFloatDialog.this, valueAnimator);
                }
            });
            animatorSet.playTogether(ofInt, ofFloat);
            animatorSet.setDuration(this.e);
            animatorSet.start();
        }
    }

    public final void f0() {
        MinibarViewController minibarViewController;
        if (com.snaptube.premium.minibar.c.a.n(getOwnerActivity()) && (minibarViewController = this.d) != null) {
            minibarViewController.a();
        }
    }

    @Override // o.py0, android.app.Dialog
    public void onBackPressed() {
        V(this, false, 1, null);
    }

    @Override // o.in, o.py0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        View view;
        WindowManager.LayoutParams layoutParams;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(67108864);
        }
        Window window2 = getWindow();
        View view2 = null;
        if (window2 != null) {
            view = window2.getDecorView();
        } else {
            view = null;
        }
        if (view != null) {
            view.setSystemUiVisibility(1280);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.addFlags(Integer.MIN_VALUE);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setStatusBarColor(0);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setNavigationBarColor(0);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Window window6 = getWindow();
            if (window6 != null) {
                layoutParams = window6.getAttributes();
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.layoutInDisplayCutoutMode = 1;
                Window window7 = getWindow();
                if (window7 != null) {
                    window7.setAttributes(layoutParams);
                }
            } else {
                return;
            }
        }
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.minibar_float_dialog_layout, (ViewGroup) null, false);
        cr3.e(inflate, "from(context).inflate(R.…alog_layout, null, false)");
        this.b = inflate;
        if (inflate == null) {
            cr3.w("root");
            inflate = null;
        }
        setContentView(inflate);
        Window window8 = getWindow();
        if (window8 != null) {
            window8.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window9 = getWindow();
        if (window9 != null) {
            window9.setLayout(-1, -1);
        }
        Window window10 = getWindow();
        if (window10 != null) {
            window10.setDimAmount(0.2f);
        }
        View view3 = this.b;
        if (view3 == null) {
            cr3.w("root");
        } else {
            view2 = view3;
        }
        view2.post(new Runnable() { // from class: o.lt4
            @Override // java.lang.Runnable
            public final void run() {
                MinibarFloatDialog.e0(MinibarFloatDialog.this);
            }
        });
    }

    @Override // o.py0, android.app.Dialog
    public void onStart() {
        super.onStart();
        com.snaptube.premium.minibar.c.a.i(getOwnerActivity());
    }
}
