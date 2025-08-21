package com.snaptube.premium.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import me.imid.swipebacklayout.lib.SwipeBackLayout;
import o.jk1;
import o.n90;
import o.nh3;
import o.vv7;
import o.wv6;
import o.zd3;
/* loaded from: classes4.dex */
public class FloatingVideoBehavior extends CoordinatorLayout.c implements AppBarLayout.d {
    public static final String I = "FloatingVideoBehavior";
    public static final Interpolator J = new DecelerateInterpolator();
    public View A;
    public c B;
    public ViewPropertyAnimator C;
    public nh3 D;
    public Context E;
    public boolean F;
    public final AnimatorListenerAdapter G;
    public final AnimatorListenerAdapter H;
    public AppBarLayout a;
    public ViewGroup b;
    public RecyclerView c;
    public ViewGroup d;
    public SwipeBackLayout e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f424o;
    public float p;
    public float q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public View y;
    public View z;

    /* loaded from: classes4.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            FloatingVideoBehavior.this.s0(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FloatingVideoBehavior.this.s0(true);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FloatingVideoBehavior.this.s0(false);
        }
    }

    /* loaded from: classes4.dex */
    public class c extends SwipeBackLayout.b {
        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.b, me.imid.swipebacklayout.lib.SwipeBackLayout.c
        public void a(int i, int i2, int i3) {
            boolean z;
            float f;
            int i4;
            if (!WindowPlayUtils.h() && FloatingVideoBehavior.this.D != null && FloatingVideoBehavior.this.i0() && FloatingVideoBehavior.this.s) {
                FloatingVideoBehavior floatingVideoBehavior = FloatingVideoBehavior.this;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                floatingVideoBehavior.x = z;
                float f2 = i;
                float f3 = 0.0f;
                FloatingVideoBehavior.this.w0(i, 1.0f - Math.max(0.0f, Math.min(1.0f, f2 / FloatingVideoBehavior.this.m)));
                if (FloatingVideoBehavior.this.l <= 0) {
                    f = 2.14748365E9f;
                } else {
                    f = f2 / FloatingVideoBehavior.this.l;
                }
                float max = Math.max(0.0f, Math.min(1.0f, f));
                if (i != 0) {
                    f3 = max;
                }
                FloatingVideoBehavior.this.u0(1.0f - f3);
                if (FloatingVideoBehavior.this.x) {
                    FloatingVideoBehavior.this.b.setVisibility(4);
                } else {
                    FloatingVideoBehavior.this.b.setVisibility(0);
                }
                if (Config.F3()) {
                    FloatingVideoBehavior floatingVideoBehavior2 = FloatingVideoBehavior.this;
                    View view = floatingVideoBehavior2.A;
                    if (floatingVideoBehavior2.x) {
                        i4 = R.color.transparent;
                    } else {
                        i4 = R.color.background_content_color;
                    }
                    view.setBackgroundResource(i4);
                }
            }
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.b, me.imid.swipebacklayout.lib.SwipeBackLayout.c
        public void c(int i, float f) {
            if (FloatingVideoBehavior.this.D != null && FloatingVideoBehavior.this.s) {
                if (i == 0) {
                    FloatingVideoBehavior.this.F = false;
                } else if ((i == 1 || i == 2) && !FloatingVideoBehavior.this.F) {
                    FloatingVideoBehavior.this.g0();
                    FloatingVideoBehavior.this.F = true;
                }
            }
        }

        public c() {
        }
    }

    public FloatingVideoBehavior() {
        this.s = true;
        this.v = true;
        this.w = true;
        this.B = new c();
        this.F = false;
        this.G = new a();
        this.H = new b();
    }

    private void f0() {
        Context context = this.E;
        this.g = jk1.b(context, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE);
        this.h = jk1.b(context, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE);
        this.f = jk1.b(context, 0);
        this.j = jk1.b(context, 8);
        this.k = wv6.d(context);
        this.i = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(boolean z) {
        this.t = z;
        nh3 nh3Var = this.D;
        if (nh3Var != null) {
            nh3Var.n(z);
        }
    }

    public final void R() {
        ViewPropertyAnimator viewPropertyAnimator = this.C;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        T();
        ViewPropertyAnimator listener = this.d.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(J).setListener(this.H);
        this.C = listener;
        listener.start();
    }

    public final void S() {
        ViewPropertyAnimator viewPropertyAnimator = this.C;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        V();
        ViewPropertyAnimator listener = this.d.animate().translationY(0.0f).scaleX(this.r).scaleY(this.r).setDuration(300L).setInterpolator(J).setListener(this.G);
        this.C = listener;
        listener.start();
    }

    public final void T() {
        ViewGroup viewGroup = this.d;
        viewGroup.setPivotX(viewGroup.getMeasuredWidth());
        ViewGroup viewGroup2 = this.d;
        viewGroup2.setPivotY(viewGroup2.getMeasuredHeight());
    }

    public final void U() {
        this.n = this.d.getMeasuredHeight();
    }

    public final void V() {
        this.d.setPivotX(this.d.getMeasuredWidth());
        this.d.setPivotY(0.0f);
    }

    public final void W(int i, int i2) {
        int i3 = this.h;
        int i4 = i * i3;
        int i5 = this.g;
        if (i4 > i2 * i5) {
            this.r = i5 / i;
        } else {
            this.r = i3 / i2;
        }
    }

    public final void X() {
        int[] iArr = new int[2];
        this.d.getLocationInWindow(iArr);
        int height = (this.k - this.d.getHeight()) - iArr[1];
        if (height < 0) {
            height = 0;
        }
        this.l = height;
    }

    public final void Y() {
        int measuredWidth = this.d.getMeasuredWidth();
        int measuredHeight = this.d.getMeasuredHeight();
        int i = this.j;
        float f = this.r;
        float f2 = measuredHeight - (i / (1.0f - f));
        this.d.setPivotX(measuredWidth - (i / (1.0f - f)));
        this.d.setPivotY(f2);
    }

    public final void Z() {
        int[] iArr = new int[2];
        this.d.getLocationInWindow(iArr);
        this.m = this.k - (((this.d.getWidth() * 1080) / 1920) + iArr[1]);
    }

    public final void a0() {
        int childCount = this.a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt.getId() == R.id.fakeContainer) {
                this.b = (ViewGroup) childAt;
                return;
            }
        }
    }

    public final RecyclerView b0(ViewGroup viewGroup) {
        View findViewById = viewGroup.findViewById(16908298);
        if (findViewById == null) {
            return null;
        }
        return (RecyclerView) findViewById;
    }

    public final void c0() {
        for (ViewParent parent = this.a.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof SwipeBackLayout) {
                SwipeBackLayout swipeBackLayout = (SwipeBackLayout) parent;
                this.e = swipeBackLayout;
                swipeBackLayout.x(this.B);
                this.e.s(this.B);
                return;
            }
        }
    }

    public final void d0(View view) {
        if (this.y == null) {
            this.y = view.findViewById(R.id.animate_wrapper);
        }
        if (this.z == null) {
            this.z = view.findViewById(R.id.inner_button_bar);
        }
        if (this.A == null) {
            this.A = view.findViewById(R.id.layout);
        }
    }

    public final void e0() {
        Context context = this.d.getContext();
        this.k = wv6.d(context);
        if (context instanceof zd3) {
            this.D = ((zd3) context).k();
        }
    }

    public final void g0() {
        if (this.e != null && this.D != null) {
            if ((WindowPlayUtils.h() && !WindowPlayUtils.g()) || !i0()) {
                this.e.setSwipeToFinish(true);
                this.e.setBottomPadding(0.0f);
                return;
            }
            AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) n90.a(this.a);
            if (behavior != null) {
                behavior.G(0);
            }
            this.d.setTranslationY(0.0f);
            this.d.setScaleX(1.0f);
            this.d.setScaleY(1.0f);
            Y();
            X();
            Z();
            this.m = Math.max(this.l, this.m);
            this.b.setBackgroundColor(0);
            this.e.setSwipeToFinish(false);
            if (WindowPlayUtils.h()) {
                this.e.setBottomPadding(0.0f);
            } else {
                this.e.setBottomPadding(this.k - this.m);
            }
        }
    }

    public final void h0(FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, View view) {
        this.d = fixedAspectRatioFrameLayout;
        AppBarLayout appBarLayout = (AppBarLayout) view;
        this.a = appBarLayout;
        appBarLayout.b(this);
        a0();
        c0();
    }

    public boolean i0() {
        nh3 nh3Var = this.D;
        if (nh3Var != null) {
            if (this.v && nh3Var.T()) {
                return true;
            }
            return false;
        }
        return this.v;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: j0 */
    public boolean e(CoordinatorLayout coordinatorLayout, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, View view) {
        if (view instanceof AppBarLayout) {
            d0(coordinatorLayout);
            h0(fixedAspectRatioFrameLayout, view);
            e0();
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: k0 */
    public void i(CoordinatorLayout coordinatorLayout, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, View view) {
        this.a.p(this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: l0 */
    public boolean k(CoordinatorLayout coordinatorLayout, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 || !this.t) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            RectF rectF = new RectF();
            float f = this.p;
            int i = this.i;
            float f2 = this.q;
            rectF.set(f - i, f2 - i, f + i, f2 + i);
            if (!rectF.contains(x, y)) {
                return false;
            }
            Rect rect = new Rect();
            this.d.getHitRect(rect);
            if (!rect.contains((int) x, (int) y)) {
                return false;
            }
            this.a.setExpanded(true);
            if (this.c == null) {
                this.c = b0(coordinatorLayout);
            }
            RecyclerView recyclerView = this.c;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
            return true;
        }
        this.p = motionEvent.getX();
        this.q = motionEvent.getY();
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: m0 */
    public boolean l(CoordinatorLayout coordinatorLayout, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, int i) {
        fixedAspectRatioFrameLayout.layout(this.b.getLeft(), this.b.getTop(), this.b.getRight(), this.b.getBottom());
        U();
        r0();
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: n0 */
    public boolean m(CoordinatorLayout coordinatorLayout, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, int i, int i2, int i3, int i4) {
        int measuredWidth = this.b.getMeasuredWidth();
        int measuredHeight = this.b.getMeasuredHeight();
        fixedAspectRatioFrameLayout.c(measuredWidth, measuredHeight);
        coordinatorLayout.N(fixedAspectRatioFrameLayout, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), i2, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824), i4);
        W(measuredWidth, measuredHeight);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: o0 */
    public boolean A(CoordinatorLayout coordinatorLayout, FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout, View view, View view2, int i, int i2) {
        if (view2 instanceof RecyclerView) {
            this.c = (RecyclerView) view2;
            return false;
        }
        return false;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.d, com.google.android.material.appbar.AppBarLayout.c
    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        if (this.n != 0 && this.D != null) {
            String str = I;
            ProductionEnv.debugLog(str, "max translate y: " + this.n + "， offset: " + i);
            int abs = Math.abs(i);
            if (!this.u && abs >= this.n) {
                this.u = true;
                q0();
            }
            int i2 = 0;
            if (this.u && abs < this.n) {
                this.u = false;
                p0();
            }
            if (this.u) {
                i = -this.n;
            }
            this.f424o = i;
            if (!this.t) {
                i2 = i;
            }
            this.d.setTranslationY(i2);
        }
    }

    public final void p0() {
        if (this.s && this.w && this.D != null) {
            R();
        }
    }

    public final void q0() {
        nh3 nh3Var;
        if (this.s && this.w && (nh3Var = this.D) != null && nh3Var.N()) {
            S();
        }
    }

    public final void r0() {
        if (!this.t) {
            return;
        }
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) n90.a(this.a);
        if (behavior != null) {
            behavior.G(-this.a.getMeasuredHeight());
        }
        V();
        this.d.setTranslationY(0.0f);
        this.d.setScaleX(this.r);
        this.d.setScaleY(this.r);
        this.z.setVisibility(8);
    }

    public void t0(boolean z) {
        this.v = z;
    }

    public final void u0(float f) {
        float f2 = f * 1.0f;
        this.y.setAlpha(f2);
        this.z.setAlpha(f2);
        this.a.setAlpha(f2);
        v0(f2);
    }

    public final void v0(float f) {
        Window window = vv7.i(this.d.getContext()).getWindow();
        if (window == null) {
            return;
        }
        window.setStatusBarColor(((int) (f * 255.0f)) << 24);
    }

    public final void w0(int i, float f) {
        float f2;
        int measuredWidth = this.d.getMeasuredWidth();
        int measuredHeight = this.d.getMeasuredHeight();
        int i2 = this.h;
        int i3 = measuredWidth * i2;
        int i4 = this.g;
        if (i3 > measuredHeight * i4) {
            f2 = (i4 + (f * (measuredWidth - i4))) / measuredWidth;
        } else {
            f2 = (i2 + (f * (measuredHeight - i2))) / measuredHeight;
        }
        this.D.Z();
        this.d.setScaleX(f2);
        this.d.setScaleY(f2);
        View childAt = this.e.getChildAt(0);
        int i5 = this.l;
        if (i > i5) {
            childAt.setTranslationY(i5 - i);
        }
        if (childAt.getTranslationY() != 0.0f && i <= this.l) {
            childAt.setTranslationY(0.0f);
        }
    }

    public FloatingVideoBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = true;
        this.v = true;
        this.w = true;
        this.B = new c();
        this.F = false;
        this.G = new a();
        this.H = new b();
        this.E = context;
        f0();
    }
}
