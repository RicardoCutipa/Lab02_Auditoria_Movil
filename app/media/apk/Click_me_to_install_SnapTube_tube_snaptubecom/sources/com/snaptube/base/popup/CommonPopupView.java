package com.snaptube.base.popup;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import com.snaptube.base.popup.CommonPopupView;
import com.snaptube.premium.base.ui.R$color;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$id;
import com.wandoujia.base.R$layout;
import com.wandoujia.base.utils.RxBus;
/* loaded from: classes3.dex */
public class CommonPopupView extends FrameLayout {
    public static final String K = "CommonPopupView";
    public static final Interpolator L = new a();
    public static int M;
    public boolean A;
    public boolean B;
    public View.OnKeyListener C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;
    public final int J;
    public int a;
    public Activity b;
    public View c;
    public FrameLayout d;
    public View e;
    public i f;
    public f g;
    public g h;
    public e i;
    public j j;
    public int k;
    public int l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f371o;
    public Scroller p;
    public VelocityTracker q;
    public float r;
    public float s;
    public float t;
    public float u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* loaded from: classes3.dex */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommonPopupView.this.i != null) {
                CommonPopupView.this.i.q(CommonPopupView.this.D);
            }
            if (CommonPopupView.this.D) {
                if (CommonPopupView.this.j == null || !CommonPopupView.this.j.a()) {
                    CommonPopupView.this.s();
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnKeyListener {
        public c() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            boolean z = false;
            if (i != 4 || keyEvent.getAction() != 0) {
                return false;
            }
            try {
                if (CommonPopupView.this.C != null) {
                    z = CommonPopupView.this.C.onKey(view, i, keyEvent);
                }
                if (!z) {
                    CommonPopupView.this.s();
                    return true;
                }
                return true;
            } catch (NullPointerException e) {
                e.printStackTrace();
                return true;
            } catch (RuntimeException e2) {
                e2.printStackTrace();
                return true;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CommonPopupView.this.getParent() != null) {
                ((ViewGroup) CommonPopupView.this.getParent()).removeView(CommonPopupView.this);
                if (CommonPopupView.this.g != null) {
                    CommonPopupView.this.g.onDismiss();
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        void q(boolean z);
    }

    /* loaded from: classes3.dex */
    public interface f {
        void onDismiss();
    }

    /* loaded from: classes3.dex */
    public interface g {
        void Z();
    }

    /* loaded from: classes3.dex */
    public interface h {
    }

    /* loaded from: classes3.dex */
    public interface i {
        void g();
    }

    /* loaded from: classes3.dex */
    public interface j {
        boolean a();
    }

    public CommonPopupView(Context context) {
        super(context);
        this.a = -1;
        this.v = true;
        this.y = false;
        this.z = true;
        this.A = false;
        this.B = true;
        this.D = true;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = true;
        this.p = new Scroller(getContext(), L);
        this.k = 0;
        this.n = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        this.J = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public static /* synthetic */ void n() {
        RxBus.d().f(1115);
    }

    public static CommonPopupView o(Activity activity) {
        CommonPopupView commonPopupView = (CommonPopupView) LayoutInflater.from(activity).inflate(R$layout.p4_common_popup_view_new, (ViewGroup) null);
        commonPopupView.b = activity;
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        M = rect.top;
        return commonPopupView;
    }

    @Override // android.view.View
    public void computeScroll() {
        boolean z;
        if (!this.p.isFinished() && this.p.computeScrollOffset()) {
            int currY = this.p.getCurrY();
            if (currY == (-getMeasuredHeight())) {
                z = true;
            } else {
                z = false;
            }
            if (this.F && z && this.H == 0) {
                return;
            }
            i(currY);
            ViewCompat.postInvalidateOnAnimation(this);
            this.H = currY;
        } else if (this.d.getScrollY() == (-getMeasuredHeight()) || this.E) {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.E) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean h(View view, boolean z, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && h(childAt, true, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z && ViewCompat.canScrollVertically(view, -i2)) {
            return true;
        }
        return false;
    }

    public final void i(int i2) {
        this.d.scrollTo(0, i2);
        ViewCompat.setAlpha(this.c, 1.0f - (((-i2) - this.l) / (getMeasuredHeight() - this.l)));
    }

    public final void j() {
        this.E = true;
        postDelayed(new d(), 50L);
    }

    public final void k(int i2) {
        if (i2 <= -500) {
            v(Math.max(this.m - getMeasuredHeight(), -this.l), i2);
        } else if (i2 >= 500) {
            q();
            v(-getMeasuredHeight(), i2);
        } else if (this.d.getScrollY() < (-this.l)) {
            int measuredHeight = getMeasuredHeight();
            int i3 = this.l;
            if (this.d.getScrollY() >= (-(((measuredHeight - i3) * 0.2f) + i3))) {
                v(-i3, i2);
                return;
            }
            q();
            v(-getMeasuredHeight(), i2);
        }
    }

    public int l(int i2) {
        if (this.F) {
            return 0;
        }
        return i2;
    }

    public final /* synthetic */ void m() {
        g gVar = this.h;
        if (gVar != null) {
            gVar.Z();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.d = (FrameLayout) findViewById(R$id.container);
        this.c = findViewById(R$id.background);
        this.d.setOnClickListener(new b());
        setFocusableInTouchMode(true);
        requestFocus();
        if (this.B) {
            setOnKeyListener(new c());
        } else {
            setOnKeyListener(this.C);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
        if (r0 != 3) goto L22;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.base.popup.CommonPopupView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        p();
        super.onMeasure(i2, i3);
        int measuredHeight = this.e.getMeasuredHeight();
        this.m = measuredHeight;
        if (measuredHeight == 0) {
            return;
        }
        if (getMeasuredHeight() != this.m) {
            int measuredHeight2 = getMeasuredHeight() - this.m;
            this.l = measuredHeight2;
            this.l = l(measuredHeight2);
        }
        if (!this.y && this.a != this.l) {
            if (this.I && this.d.getScrollY() == 0) {
                i(-getMeasuredHeight());
            }
            if (!this.E && getMeasuredHeight() != this.m) {
                t();
            }
        }
        this.a = this.l;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.x || this.E) {
            return false;
        }
        if (this.q == null) {
            this.q = VelocityTracker.obtain();
        }
        this.q.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    w(true);
                    int y = (int) (motionEvent.getY() - this.s);
                    if (y <= 0 && this.d.getScrollY() >= this.m - getMeasuredHeight()) {
                        return true;
                    }
                    int scrollY = this.d.getScrollY() - y;
                    if (scrollY >= this.m - getMeasuredHeight()) {
                        i(this.m - getMeasuredHeight());
                    } else if (scrollY <= (-getMeasuredHeight())) {
                        j();
                    } else {
                        i(scrollY);
                    }
                    this.r = motionEvent.getX();
                    this.s = motionEvent.getY();
                    return true;
                }
            }
            this.s = 0.0f;
            if (this.f371o) {
                this.q.computeCurrentVelocity(1000, this.n);
                k((int) this.q.getYVelocity());
                w(false);
                z = true;
            }
            VelocityTracker velocityTracker = this.q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.q = null;
            }
            return z;
        }
        this.r = motionEvent.getX();
        this.s = motionEvent.getY();
        this.p.forceFinished(true);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            requestFocus();
        }
    }

    public void p() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        if (this.F) {
            layoutParams.bottomMargin = 0;
        } else if (this.y) {
            layoutParams.gravity = 17;
            this.e.setLayoutParams(layoutParams);
        } else if (!this.v) {
            layoutParams.bottomMargin = this.k;
        } else if (layoutParams.height == -1) {
            layoutParams.bottomMargin = this.k;
        }
    }

    public final void q() {
        if (this.h != null) {
            this.d.postDelayed(new Runnable() { // from class: o.tw0
                @Override // java.lang.Runnable
                public final void run() {
                    CommonPopupView.this.m();
                }
            }, 100L);
        }
    }

    public final void r(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void s() {
        if (!this.E) {
            v(-getMeasuredHeight(), 0);
            this.E = true;
            this.d.post(new Runnable() { // from class: o.vw0
                @Override // java.lang.Runnable
                public final void run() {
                    CommonPopupView.n();
                }
            });
            q();
        }
    }

    public void setBackpressListener(View.OnKeyListener onKeyListener) {
        this.C = onKeyListener;
    }

    public void setCancelable(boolean z) {
        this.D = z;
    }

    public void setCenterInParent(boolean z) {
        this.y = z;
    }

    public void setContentView(View view) {
        setContentView(view, view.getLayoutParams() instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) view.getLayoutParams() : null);
    }

    public void setDragEnable(boolean z) {
        this.v = z;
    }

    public void setFullScreenEnable(boolean z) {
        this.F = z;
    }

    public void setIfBackDismiss(boolean z) {
        this.B = z;
    }

    public void setIgnoreMeasureTopOffset(boolean z) {
        this.G = z;
    }

    public void setIsContentViewNeedBackground(boolean z) {
        this.z = z;
    }

    public void setMaskBackground(Drawable drawable) {
        this.c.setBackground(drawable);
        this.A = true;
    }

    public void setNeedFirstAttachAnimation(boolean z) {
        this.I = z;
    }

    public void setOnBackgroundClickListener(e eVar) {
        this.i = eVar;
    }

    public void setOnDismissListener(f fVar) {
        this.g = fVar;
    }

    public void setOnDismissStartListener(g gVar) {
        this.h = gVar;
    }

    public void setOnDragListener(h hVar) {
    }

    public void setOnShowListener(i iVar) {
        this.f = iVar;
    }

    public void setOnTouchBlankAreaListener(j jVar) {
        this.j = jVar;
    }

    public final void t() {
        v(-this.l, 0);
    }

    public void u() {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        ((ViewGroup) this.b.findViewById(16908290)).addView(this);
        if (!this.A) {
            ViewCompat.setAlpha(this.c, 1.0f);
        }
        i iVar = this.f;
        if (iVar != null) {
            iVar.g();
        }
        this.E = false;
    }

    public final void v(int i2, int i3) {
        int i4;
        int scrollY = i2 - this.d.getScrollY();
        if (i3 != 0) {
            i4 = Math.round(Math.abs(scrollY / i3) * 1000.0f) * 4;
        } else {
            i4 = 400;
        }
        int min = Math.min(i4, 400);
        String str = K;
        ProductionEnv.v(str, "smoothScrollY, toScrollY=" + i2 + ", velocity=" + i3 + ", duration=" + min);
        this.p.startScroll(0, this.d.getScrollY(), 0, scrollY, min);
        ViewCompat.postInvalidateOnAnimation(this);
    }

    public final void w(boolean z) {
        if (this.f371o == z) {
            return;
        }
        this.f371o = z;
    }

    public void setContentView(View view, FrameLayout.LayoutParams layoutParams) {
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        }
        View view2 = this.e;
        if (view2 != null) {
            this.d.removeView(view2);
        }
        this.e = view;
        if (this.z) {
            view.setBackgroundColor(getResources().getColor(R$color.background_block_normal_color));
        }
        view.setClickable(true);
        this.d.addView(view, layoutParams);
    }

    public CommonPopupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.v = true;
        this.y = false;
        this.z = true;
        this.A = false;
        this.B = true;
        this.D = true;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = true;
        this.p = new Scroller(getContext(), L);
        this.k = 0;
        this.n = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        this.J = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public CommonPopupView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = -1;
        this.v = true;
        this.y = false;
        this.z = true;
        this.A = false;
        this.B = true;
        this.D = true;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = true;
        this.p = new Scroller(getContext(), L);
        this.k = 0;
        this.n = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        this.J = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
