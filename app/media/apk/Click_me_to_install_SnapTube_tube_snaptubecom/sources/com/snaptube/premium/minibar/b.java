package com.snaptube.premium.minibar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.premium.ConfigurationObservable;
import com.snaptube.premium.R;
import com.snaptube.premium.minibar.MinibarFloatDialogFragment;
import com.wandoujia.base.config.GlobalConfig;
import o.bw1;
import o.cr3;
import o.g6;
import o.ib8;
import o.jk1;
import o.nf1;
import o.no5;
import o.pn2;
import o.qt4;
import o.rd5;
import o.tb6;
import o.tc3;
import o.th7;
import o.wv6;
/* loaded from: classes4.dex */
public final class b extends tc3 {
    public static final a j = new a(null);
    public static int k;
    public float b;
    public FloatBarView c;
    public Activity d;
    public final Handler e;
    public int f;
    public int g;
    public boolean h;
    public final int i;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final b a(Activity activity) {
            FloatBarView floatBarView;
            if (activity != null && (floatBarView = (FloatBarView) activity.findViewById(R.id.float_play_view)) != null) {
                cr3.e(floatBarView, "findViewById<FloatBarView>(FLOAT_VIEW_ID)");
                Object tag = floatBarView.getTag(R.id.mini_bar_tag);
                if (tag != null && (tag instanceof b)) {
                    return (b) tag;
                }
            }
            return new b(null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* renamed from: com.snaptube.premium.minibar.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class HandlerC0418b extends Handler {
        public HandlerC0418b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            cr3.f(message, "msg");
            if (message.what == 0) {
                if (no5.f()) {
                    AppUtil.p(b.this.d, "phoenix.intent.action.CLEAR_TOP");
                    b.this.d = null;
                    com.snaptube.premium.minibar.c cVar = com.snaptube.premium.minibar.c.a;
                    cVar.u(false);
                    Activity a = g6.a();
                    Context appContext = GlobalConfig.getAppContext();
                    cr3.e(appContext, "getAppContext()");
                    com.snaptube.premium.minibar.c.A(cVar, a, qt4.d(appContext), false, 4, null);
                    return;
                }
                sendEmptyMessageDelayed(0, 500L);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements bw1 {
        public c() {
        }

        @Override // o.bw1
        public void a(int i, int i2, int i3, int i4) {
            b.this.L(i, i2);
            b.this.F(i3, i4);
        }

        @Override // o.bw1
        public void b(int i, int i2, int i3, int i4) {
            MiniBarReportUtilsKt.j("drag_music_background_playlist_bubble");
        }

        @Override // o.bw1
        public void c(int i, int i2) {
            b.this.J(i, i2);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements Animator.AnimatorListener {
        public d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            b bVar = b.this;
            bVar.y(bVar.h);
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

    public /* synthetic */ b(nf1 nf1Var) {
        this();
    }

    private final void A() {
        FloatBarView e = e();
        if (e != null) {
            e.setOnDragListener(new c());
            e.getIvCover().setOnClickListener(new View.OnClickListener() { // from class: o.on3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.snaptube.premium.minibar.b.B(com.snaptube.premium.minibar.b.this, view);
                }
            });
        }
    }

    public static final void B(b bVar, View view) {
        cr3.f(bVar, "this$0");
        H(bVar, false, 1, null);
    }

    private final boolean E(int i, int i2) {
        if (e() == null) {
            return false;
        }
        int[] iArr = new int[2];
        FloatBarView e = e();
        if (e != null) {
            e.getLocationOnScreen(iArr);
        }
        if (iArr[0] + (i / 2) <= i2 / 2) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(int i, int i2) {
        FrameLayout.LayoutParams layoutParams;
        FloatBarView e = e();
        if (e != null) {
            e.e(-1);
            ViewGroup.LayoutParams layoutParams2 = e.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                if (E(i, i2)) {
                    e.getContainer().setPadding(pn2.a(4.0f), e.getContainer().getPaddingTop(), pn2.a(8.0f), e.getPaddingBottom());
                } else {
                    e.getContainer().setPadding(pn2.a(8.0f), e.getContainer().getPaddingTop(), pn2.a(4.0f), e.getPaddingBottom());
                }
            }
        }
    }

    private final void G(boolean z) {
        FloatBarView e = e();
        if (e != null) {
            int[] iArr = new int[2];
            FloatBarView e2 = e();
            if (e2 != null) {
                e2.getLocationOnScreen(iArr);
            }
            FloatBarInfo floatBarInfo = new FloatBarInfo(iArr[1] + (e.getMeasuredHeight() / 2), this.h);
            MinibarFloatDialogFragment.a aVar = MinibarFloatDialogFragment.d;
            Context context = e.getContext();
            cr3.e(context, "it.context");
            aVar.a(context, floatBarInfo);
            MiniBarReportUtilsKt.l(z);
        }
    }

    public static /* synthetic */ void H(b bVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        bVar.G(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(int i, final int i2) {
        ValueAnimator ofInt;
        if (e() == null) {
            return;
        }
        FloatBarView e = e();
        cr3.c(e);
        ViewGroup.LayoutParams layoutParams = e.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        boolean E = E(i, i2);
        this.h = E;
        if (E) {
            ofInt = ValueAnimator.ofInt(layoutParams2.leftMargin, i2 - i);
            cr3.e(ofInt, "{\n        ValueAnimator.…eenWidth - width)\n      }");
        } else {
            ofInt = ValueAnimator.ofInt(layoutParams2.leftMargin, 0);
            cr3.e(ofInt, "{\n        ValueAnimator.…it.leftMargin, 0)\n      }");
        }
        ofInt.setDuration(200L);
        ofInt.addListener(new d());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.pn3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.snaptube.premium.minibar.b.K(com.snaptube.premium.minibar.b.this, i2, valueAnimator);
            }
        });
        ofInt.start();
    }

    public static final void K(b bVar, int i, ValueAnimator valueAnimator) {
        FloatBarView e;
        cr3.f(bVar, "this$0");
        cr3.f(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        FloatBarView e2 = bVar.e();
        if (e2 != null && (e = bVar.e()) != null) {
            ViewGroup.LayoutParams layoutParams = e.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.leftMargin = tb6.j(intValue, 0, i - e2.getWidth());
                e.setLayoutParams(layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(int i, int i2) {
        FloatBarView e;
        FloatBarView e2 = e();
        if (e2 != null && (e = e()) != null) {
            ViewGroup.LayoutParams layoutParams = e.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.leftMargin = tb6.j(layoutParams2.leftMargin + i, 0, this.f - e2.getWidth());
                layoutParams2.bottomMargin = tb6.j(layoutParams2.bottomMargin - i2, this.i, this.g - e2.getHeight());
                e.setLayoutParams(layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
    }

    private final void M(Context context) {
        Context appContext;
        Context appContext2;
        FloatBarView e = e();
        if (e == null || (appContext = e.getContext()) == null) {
            appContext = GlobalConfig.getAppContext();
        }
        this.f = wv6.g(appContext);
        FloatBarView e2 = e();
        if (e2 == null || (appContext2 = e2.getContext()) == null) {
            appContext2 = GlobalConfig.getAppContext();
        }
        this.g = wv6.f(appContext2);
    }

    public static final void o(b bVar, Configuration configuration) {
        Context appContext;
        cr3.f(bVar, "this$0");
        cr3.f(configuration, "it");
        if (configuration.orientation >= 0) {
            FloatBarView e = bVar.e();
            if (e == null || (appContext = e.getContext()) == null) {
                appContext = GlobalConfig.getAppContext();
            }
            cr3.e(appContext, "floatBarView?.context ?:…balConfig.getAppContext()");
            bVar.M(appContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        FloatBarView e = e();
        if (e != null && (layoutParams = e.getLayoutParams()) != null) {
            cr3.e(layoutParams, "layoutParams");
            if (z) {
                e.e(R.drawable.shape_float_bar_right);
                e.getContainer().setPadding(pn2.a(4.0f), e.getContainer().getPaddingTop(), pn2.a(8.0f), e.getContainer().getPaddingBottom());
            } else {
                e.e(R.drawable.shape_float_bar_left);
                e.getContainer().setPadding(pn2.a(8.0f), e.getContainer().getPaddingTop(), pn2.a(4.0f), e.getContainer().getPaddingBottom());
            }
            e.setLayoutParams(layoutParams);
        }
    }

    public final void C() {
        FrameLayout.LayoutParams layoutParams;
        FloatBarView e = e();
        if (e != null) {
            ViewGroup.LayoutParams layoutParams2 = e.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                int i = k;
                if (i > 0) {
                    layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, i);
                } else {
                    layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, (int) z());
                }
                layoutParams.gravity = 8388691;
                e.setLayoutParams(layoutParams);
            }
        }
    }

    public boolean D() {
        if (e() != null) {
            return true;
        }
        return false;
    }

    public void I(FloatBarView floatBarView) {
        this.c = floatBarView;
    }

    @Override // o.tc3
    public void a(Context context) {
        cr3.f(context, "context");
        if (context instanceof Activity) {
            if (D()) {
                k();
            } else {
                w((Activity) context);
            }
        }
    }

    @Override // o.tc3
    public void c() {
        G(false);
    }

    @Override // o.tc3
    public View d() {
        return e();
    }

    @Override // o.tc3
    public FloatBarView e() {
        return this.c;
    }

    @Override // o.tc3
    public boolean h() {
        FloatBarView e = e();
        if (e == null || e.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // o.tc3
    public void i() {
        ViewParent parent;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.i();
        FloatBarView e = e();
        if (e != null && (parent = e.getParent()) != null) {
            FloatBarView e2 = e();
            int i = 0;
            if (e2 != null) {
                ViewGroup.LayoutParams layoutParams = e2.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    i = marginLayoutParams.bottomMargin;
                }
            }
            k = i;
            ((ViewGroup) parent).removeView(e());
        }
    }

    @Override // o.tc3
    public void j(float f) {
        this.b = f;
    }

    @Override // o.tc3
    public void k() {
        FloatBarView e = e();
        if (e != null) {
            e.setVisibility(0);
        }
    }

    public final void w(Activity activity) {
        x((ViewGroup) activity.findViewById(16908290));
    }

    public final void x(ViewGroup viewGroup) {
        if (viewGroup != null) {
            Context context = viewGroup.getContext();
            cr3.e(context, "context");
            FloatBarView floatBarView = new FloatBarView(context, null, 2, null);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            floatBarView.setId(R.id.float_play_view);
            floatBarView.setTag(R.id.mini_bar_tag, this);
            viewGroup.addView(floatBarView, layoutParams);
            I(floatBarView);
            C();
            A();
            b(false);
        }
    }

    public float z() {
        return this.b;
    }

    public b() {
        Context appContext;
        Context appContext2;
        this.e = new HandlerC0418b(Looper.getMainLooper());
        FloatBarView e = e();
        this.f = wv6.g((e == null || (appContext = e.getContext()) == null) ? GlobalConfig.getAppContext() : appContext);
        FloatBarView e2 = e();
        this.g = wv6.f((e2 == null || (appContext2 = e2.getContext()) == null) ? GlobalConfig.getAppContext() : appContext2);
        this.h = ib8.g();
        this.i = th7.d(GlobalConfig.getAppContext()) + jk1.b(GlobalConfig.getAppContext(), 56);
        ConfigurationObservable.a.b(new rd5() { // from class: o.nn3
            @Override // o.rd5
            public final void onChanged(Object obj) {
                com.snaptube.premium.minibar.b.o(com.snaptube.premium.minibar.b.this, (Configuration) obj);
            }
        });
    }
}
