package com.snaptube.premium.minibar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.snaptube.premium.ConfigurationObservable;
import com.snaptube.premium.R;
import com.snaptube.premium.minibar.MinibarFloatDialogFragment;
import com.wandoujia.base.config.GlobalConfig;
import o.bw1;
import o.cr3;
import o.do7;
import o.ib8;
import o.pn2;
import o.qt4;
import o.rd5;
import o.tc3;
import o.wv6;
/* loaded from: classes4.dex */
public final class a extends tc3 {
    public static WindowManager c;
    public static boolean d;
    public static float f;
    public static FloatBarView g;
    public static bw1 h;
    public static WindowManager.LayoutParams i;
    public static final a b = new a();
    public static boolean e = ib8.g();
    public static final int j = 68;
    public static final int k = 57;
    public static int l = -1;
    public static int m = -1;

    /* renamed from: com.snaptube.premium.minibar.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0417a implements bw1 {
        @Override // o.bw1
        public void a(int i, int i2, int i3, int i4) {
            a aVar = a.b;
            aVar.K(i, i2);
            aVar.D(i3, i4);
        }

        @Override // o.bw1
        public void b(int i, int i2, int i3, int i4) {
            MiniBarReportUtilsKt.j("drag_music_background_playlist_bubble");
        }

        @Override // o.bw1
        public void c(int i, int i2) {
            a.b.I(i, i2);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            a.b.w(a.e);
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

    static {
        ConfigurationObservable.a.b(new rd5() { // from class: o.xn2
            @Override // o.rd5
            public final void onChanged(Object obj) {
                com.snaptube.premium.minibar.a.o((Configuration) obj);
            }
        });
    }

    public static final void A(View view) {
        F(b, false, 1, null);
    }

    public static /* synthetic */ void F(a aVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        aVar.E(z);
    }

    public static final void J(ValueAnimator valueAnimator) {
        cr3.f(valueAnimator, "animation");
        WindowManager.LayoutParams layoutParams = i;
        if (layoutParams != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.x = ((Integer) animatedValue).intValue();
        }
        WindowManager windowManager = c;
        if (windowManager != null) {
            windowManager.updateViewLayout(b.e(), i);
        }
    }

    public static final void o(Configuration configuration) {
        cr3.f(configuration, "it");
        if (configuration.orientation >= 0) {
            a aVar = b;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            aVar.L(appContext);
        }
    }

    public boolean B() {
        return d;
    }

    public final boolean C(int i2, int i3) {
        WindowManager.LayoutParams layoutParams = i;
        cr3.c(layoutParams);
        if (layoutParams.x + (i2 / 2) > i3 / 2) {
            return true;
        }
        return false;
    }

    public final void D(int i2, int i3) {
        FrameLayout.LayoutParams layoutParams;
        FloatBarView e2 = e();
        if (e2 != null) {
            e2.e(-1);
            ViewGroup.LayoutParams layoutParams2 = e2.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                if (b.C(i2, i3)) {
                    e2.getContainer().setPadding(pn2.a(4.0f), e2.getContainer().getPaddingTop(), pn2.a(8.0f), e2.getPaddingBottom());
                } else {
                    e2.getContainer().setPadding(pn2.a(8.0f), e2.getContainer().getPaddingTop(), pn2.a(4.0f), e2.getPaddingBottom());
                }
            }
        }
    }

    public final void E(boolean z) {
        FloatBarView e2 = e();
        if (e2 != null) {
            int[] iArr = new int[2];
            FloatBarView e3 = b.e();
            if (e3 != null) {
                e3.getLocationOnScreen(iArr);
            }
            FloatBarInfo floatBarInfo = new FloatBarInfo(iArr[1] + (e2.getMeasuredHeight() / 2), e);
            MinibarFloatDialogFragment.a aVar = MinibarFloatDialogFragment.d;
            Context context = e2.getContext();
            cr3.e(context, "it.context");
            aVar.a(context, floatBarInfo);
            MiniBarReportUtilsKt.l(z);
        }
    }

    public final void G() {
        e = ib8.g();
    }

    public void H(FloatBarView floatBarView) {
        g = floatBarView;
    }

    public final void I(int i2, int i3) {
        WindowManager.LayoutParams layoutParams;
        ValueAnimator ofInt;
        if (e() != null && (layoutParams = i) != null) {
            boolean C = b.C(i2, i3);
            e = C;
            if (C) {
                ofInt = ValueAnimator.ofInt(layoutParams.x, i3 - i2);
                cr3.e(ofInt, "{\n        ValueAnimator.…eenWidth - width)\n      }");
            } else {
                ofInt = ValueAnimator.ofInt(layoutParams.x, 0);
                cr3.e(ofInt, "{\n        ValueAnimator.ofInt(it.x, 0)\n      }");
            }
            ofInt.setDuration(200L);
            ofInt.addListener(new b());
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.zn2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    com.snaptube.premium.minibar.a.J(valueAnimator);
                }
            });
            ofInt.start();
        }
    }

    public final void K(int i2, int i3) {
        WindowManager.LayoutParams layoutParams;
        if (B() && e() != null && (layoutParams = i) != null) {
            layoutParams.x += i2;
            layoutParams.y += i3;
            qt4 qt4Var = qt4.a;
            float c2 = m - qt4Var.c();
            if (layoutParams.y >= c2) {
                layoutParams.y = (int) c2;
            }
            float b2 = do7.b(GlobalConfig.getAppContext()) + qt4Var.c();
            if (layoutParams.y <= b2) {
                layoutParams.y = (int) b2;
            }
            WindowManager windowManager = c;
            if (windowManager != null) {
                windowManager.updateViewLayout(b.e(), layoutParams);
            }
        }
    }

    public final void L(Context context) {
        Pair e2 = wv6.e(context);
        Object obj = e2.first;
        cr3.e(obj, "it.first");
        l = ((Number) obj).intValue();
        Object obj2 = e2.second;
        cr3.e(obj2, "it.second");
        m = ((Number) obj2).intValue();
    }

    @Override // o.tc3
    public void a(Context context) {
        cr3.f(context, "context");
        L(context);
        if (c == null) {
            v(context);
        }
        if (d) {
            k();
        } else {
            u(context);
        }
    }

    @Override // o.tc3
    public void c() {
        E(false);
    }

    @Override // o.tc3
    public View d() {
        return e();
    }

    @Override // o.tc3
    public FloatBarView e() {
        return g;
    }

    @Override // o.tc3
    public boolean h() {
        FloatBarView e2;
        if (!B() || (e2 = e()) == null || e2.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // o.tc3
    public void i() {
        WindowManager windowManager;
        super.i();
        if (!d) {
            return;
        }
        FloatBarView e2 = e();
        if (e2 != null && (windowManager = c) != null) {
            windowManager.removeView(e2);
        }
        FloatBarView e3 = e();
        if (e3 != null) {
            e3.setOnDragListener((bw1) null);
        }
        H(null);
        d = false;
        G();
    }

    @Override // o.tc3
    public void j(float f2) {
        f = f2;
    }

    @Override // o.tc3
    public void k() {
        int i2;
        if (e() == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = i;
        if (layoutParams != null) {
            a aVar = b;
            FloatBarView e2 = aVar.e();
            cr3.c(e2);
            int width = e2.getWidth();
            int i3 = layoutParams.x;
            if (i3 != 0) {
                int i4 = l;
                if (i3 != i4 - width) {
                    if (aVar.C(width, i4)) {
                        i2 = l - width;
                    } else {
                        i2 = 0;
                    }
                    layoutParams.x = i2;
                    WindowManager windowManager = c;
                    if (windowManager != null) {
                        windowManager.updateViewLayout(aVar.e(), i);
                    }
                }
            }
        }
        FloatBarView e3 = e();
        if (e3 != null) {
            e3.setVisibility(0);
        }
        w(e);
    }

    public final void u(Context context) {
        H(new FloatBarView(context, null, 2, null));
        i = x(context);
        WindowManager windowManager = c;
        if (windowManager != null) {
            windowManager.addView(e(), i);
        }
        d = true;
        z();
    }

    public final void v(Context context) {
        Object systemService = context.getSystemService("window");
        cr3.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        c = (WindowManager) systemService;
    }

    public final void w(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        FloatBarView e2 = e();
        if (e2 != null && (layoutParams = e2.getLayoutParams()) != null) {
            cr3.e(layoutParams, "layoutParams");
            if (z) {
                e2.e(R.drawable.shape_float_bar_right);
                e2.getContainer().setPadding(pn2.a(4.0f), e2.getContainer().getPaddingTop(), pn2.a(8.0f), e2.getContainer().getPaddingBottom());
            } else {
                e2.e(R.drawable.shape_float_bar_left);
                e2.getContainer().setPadding(pn2.a(8.0f), e2.getContainer().getPaddingTop(), pn2.a(4.0f), e2.getContainer().getPaddingBottom());
            }
            e2.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.WindowManager.LayoutParams x(android.content.Context r5) {
        /*
            r4 = this;
            android.view.WindowManager$LayoutParams r0 = new android.view.WindowManager$LayoutParams
            r0.<init>()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L16
            boolean r2 = o.hs.a(r5)
            if (r2 == 0) goto L16
            r1 = 2038(0x7f6, float:2.856E-42)
            r0.type = r1
            goto L23
        L16:
            r2 = 23
            if (r1 >= r2) goto L1f
            r1 = 2005(0x7d5, float:2.81E-42)
            r0.type = r1
            goto L23
        L1f:
            r1 = 1003(0x3eb, float:1.406E-42)
            r0.type = r1
        L23:
            int r1 = r0.flags
            r2 = 65832(0x10128, float:9.225E-41)
            r1 = r1 | r2
            r0.flags = r1
            r1 = -2
            r0.width = r1
            r0.height = r1
            r0.format = r1
            r1 = 8388659(0x800033, float:1.1755015E-38)
            r0.gravity = r1
            boolean r1 = o.ib8.g()
            if (r1 == 0) goto L47
            int r1 = com.snaptube.premium.minibar.a.l
            int r2 = com.snaptube.premium.minibar.a.k
            int r2 = o.jk1.b(r5, r2)
            int r1 = r1 - r2
            goto L48
        L47:
            r1 = 0
        L48:
            r0.x = r1
            int r1 = o.do7.b(r5)
            int r2 = com.snaptube.premium.minibar.a.m
            float r2 = (float) r2
            int r3 = com.snaptube.premium.minibar.a.j
            int r5 = o.jk1.b(r5, r3)
            float r5 = (float) r5
            float r3 = r4.y()
            float r5 = r5 + r3
            float r2 = r2 - r5
            float r5 = (float) r1
            float r2 = r2 + r5
            int r5 = (int) r2
            r0.y = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.minibar.a.x(android.content.Context):android.view.WindowManager$LayoutParams");
    }

    public float y() {
        return f;
    }

    public final void z() {
        ShapeableImageView ivCover;
        h = new C0417a();
        FloatBarView e2 = e();
        if (e2 != null) {
            e2.setOnDragListener(h);
        }
        b(true);
        FloatBarView e3 = e();
        if (e3 != null && (ivCover = e3.getIvCover()) != null) {
            ivCover.setOnClickListener(new View.OnClickListener() { // from class: o.yn2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.snaptube.premium.minibar.a.A(view);
                }
            });
        }
    }
}
