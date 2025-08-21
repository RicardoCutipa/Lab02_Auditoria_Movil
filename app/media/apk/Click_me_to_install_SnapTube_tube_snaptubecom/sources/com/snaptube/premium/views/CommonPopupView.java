package com.snaptube.premium.views;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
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
import androidx.lifecycle.LiveData;
import com.snaptube.premium.R;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.views.CommonPopupView;
import com.wandoujia.base.utils.RxBus;
import o.bv8;
import o.cf7;
import o.cz4;
/* loaded from: classes4.dex */
public class CommonPopupView extends FrameLayout {
    public static final String P = "CommonPopupView";
    public static final Interpolator Q = new a();
    public static int R;
    public boolean A;
    public View.OnKeyListener B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public h I;
    public final int J;
    public int K;
    public boolean L;
    public boolean M;
    public DismissReason N;
    public final cz4 O;
    public int a;
    public Activity b;
    public View c;
    public FrameLayout d;
    public View e;
    public i f;
    public f g;
    public g h;
    public e i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public Scroller f475o;
    public VelocityTracker p;
    public float q;
    public float r;
    public float s;
    public float t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* loaded from: classes4.dex */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommonPopupView.this.i != null) {
                CommonPopupView.this.i.q(CommonPopupView.this.C);
            }
            if (CommonPopupView.this.C) {
                CommonPopupView.this.setDismissReason(DismissReason.BLANK_BACKGROUND);
                CommonPopupView.this.t();
            }
        }
    }

    /* loaded from: classes4.dex */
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
                if (CommonPopupView.this.B != null) {
                    z = CommonPopupView.this.B.onKey(view, i, keyEvent);
                }
                if (!z) {
                    CommonPopupView.this.setDismissReason(DismissReason.BACK_PRESSED);
                    CommonPopupView.this.t();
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

    /* loaded from: classes4.dex */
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

    /* loaded from: classes4.dex */
    public interface e {
        void q(boolean z);
    }

    /* loaded from: classes4.dex */
    public interface f {
        void onDismiss();
    }

    /* loaded from: classes4.dex */
    public interface g {
        void H0(DismissReason dismissReason);
    }

    /* loaded from: classes4.dex */
    public interface h {
        void a();

        void b();
    }

    /* loaded from: classes4.dex */
    public interface i {
        void g();
    }

    public CommonPopupView(Context context) {
        super(context);
        this.a = -1;
        this.u = true;
        this.x = false;
        this.y = true;
        this.z = false;
        this.A = true;
        this.C = true;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = true;
        this.K = 0;
        this.L = true;
        this.M = true;
        this.O = new cz4();
        this.f475o = new Scroller(getContext(), Q);
        this.j = getContext().getResources().getDimensionPixelOffset(R.dimen.common_popup_view_min_top_offset);
        this.m = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        this.J = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public static /* synthetic */ void o() {
        RxBus.d().f(1115);
    }

    public static CommonPopupView p(Activity activity) {
        CommonPopupView commonPopupView = (CommonPopupView) bv8.b(activity, R.layout.p4_common_popup_view);
        commonPopupView.b = activity;
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        R = rect.top;
        return commonPopupView;
    }

    @Override // android.view.View
    public void computeScroll() {
        boolean z;
        if (!this.f475o.isFinished() && this.f475o.computeScrollOffset() && this.L) {
            int currY = this.f475o.getCurrY();
            if (currY == (-getMeasuredHeight())) {
                z = true;
            } else {
                z = false;
            }
            if (this.E && z && this.G == 0) {
                return;
            }
            h(currY);
            ViewCompat.postInvalidateOnAnimation(this);
            this.G = currY;
        } else if (this.d.getScrollY() == (-getMeasuredHeight()) || this.D) {
            i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.D) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean g(View view, boolean z, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && g(childAt, true, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z && ViewCompat.canScrollVertically(view, -i2)) {
            return true;
        }
        return false;
    }

    public LiveData getDismissReasonLivaData() {
        return this.O;
    }

    public void h(int i2) {
        this.d.scrollTo(0, i2);
        ViewCompat.setAlpha(this.c, 1.0f - (((-i2) - this.k) / (getMeasuredHeight() - this.k)));
    }

    public final void i() {
        this.D = true;
        postDelayed(new d(), 50L);
    }

    public final void j(int i2) {
        if (i2 <= -500) {
            x(Math.max(this.l - getMeasuredHeight(), -this.k), i2);
        } else if (i2 >= 500) {
            setDismissReason(DismissReason.SLIDE_DOWN);
            r();
            x(-getMeasuredHeight(), i2);
        } else if (this.d.getScrollY() < (-this.k)) {
            int measuredHeight = getMeasuredHeight();
            int i3 = this.k;
            if (this.d.getScrollY() >= (-(((measuredHeight - i3) * 0.2f) + i3))) {
                x(-i3, i2);
                return;
            }
            setDismissReason(DismissReason.SLIDE_DOWN);
            r();
            x(-getMeasuredHeight(), i2);
        }
    }

    public void k() {
        this.c.setVisibility(8);
    }

    public int l(int i2) {
        int i3;
        if (this.E) {
            return 0;
        }
        if (!this.F && i2 < (i3 = this.j)) {
            return i3;
        }
        return i2;
    }

    public boolean m() {
        return this.D;
    }

    public final /* synthetic */ void n() {
        g gVar = this.h;
        if (gVar != null) {
            gVar.H0(this.N);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.d = (FrameLayout) findViewById(R.id.container);
        this.c = findViewById(R.id.background);
        this.d.setOnClickListener(new b());
        setFocusableInTouchMode(true);
        requestFocus();
        if (this.A) {
            setOnKeyListener(new c());
        } else {
            setOnKeyListener(this.B);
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
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.views.CommonPopupView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        q();
        super.onMeasure(i2, i3);
        int measuredHeight = this.e.getMeasuredHeight();
        this.l = measuredHeight;
        if (measuredHeight == 0) {
            return;
        }
        int measuredHeight2 = getMeasuredHeight() - this.l;
        this.k = measuredHeight2;
        int l = l(measuredHeight2);
        this.k = l;
        if (!this.x && this.a != l) {
            if (this.H && this.d.getScrollY() == 0) {
                h(-getMeasuredHeight());
            }
            if (!this.D && this.M) {
                if (this.L) {
                    u();
                } else {
                    h(this.l - getMeasuredHeight());
                }
            }
        }
        this.a = this.k;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.w || this.D) {
            return false;
        }
        if (this.p == null) {
            this.p = VelocityTracker.obtain();
        }
        this.p.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    y(true);
                    int y = (int) (motionEvent.getY() - this.r);
                    if (y <= 0 && this.d.getScrollY() >= this.l - getMeasuredHeight()) {
                        return true;
                    }
                    int scrollY = this.d.getScrollY() - y;
                    if (scrollY >= this.l - getMeasuredHeight()) {
                        h(this.l - getMeasuredHeight());
                    } else if (scrollY <= (-getMeasuredHeight())) {
                        i();
                    } else {
                        h(scrollY);
                    }
                    this.q = motionEvent.getX();
                    this.r = motionEvent.getY();
                    return true;
                }
            }
            this.r = 0.0f;
            if (this.n) {
                this.p.computeCurrentVelocity(1000, this.m);
                j((int) this.p.getYVelocity());
                y(false);
                z = true;
            }
            VelocityTracker velocityTracker = this.p;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.p = null;
            }
            return z;
        }
        this.q = motionEvent.getX();
        this.r = motionEvent.getY();
        this.f475o.forceFinished(true);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            requestFocus();
        }
    }

    public void q() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        if (this.E) {
            layoutParams.bottomMargin = 0;
        } else if (this.x) {
            layoutParams.gravity = 17;
            this.e.setLayoutParams(layoutParams);
        } else if (!this.u) {
            layoutParams.bottomMargin = this.j;
        } else if (layoutParams.height == -1) {
            layoutParams.bottomMargin = this.j;
        }
    }

    public final void r() {
        if (this.h != null) {
            this.d.postDelayed(new Runnable() { // from class: o.sw0
                @Override // java.lang.Runnable
                public final void run() {
                    CommonPopupView.this.n();
                }
            }, 100L);
        }
    }

    public final void s(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setBackpressListener(View.OnKeyListener onKeyListener) {
        this.B = onKeyListener;
    }

    public void setCancelable(boolean z) {
        this.C = z;
    }

    public void setCenterInParent(boolean z) {
        this.x = z;
    }

    public void setContentView(View view) {
        setContentView(view, view.getLayoutParams() instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) view.getLayoutParams() : null);
    }

    public void setDismissReason(DismissReason dismissReason) {
        if (this.N == null) {
            this.N = dismissReason;
            this.O.m(dismissReason);
        }
    }

    public void setDragEnable(boolean z) {
        this.u = z;
    }

    public void setFullScreenEnable(boolean z) {
        this.E = z;
    }

    public void setIfBackDismiss(boolean z) {
        this.A = z;
    }

    public void setIgnoreMeasureTopOffset(boolean z) {
        this.F = z;
    }

    public void setIsContentViewNeedBackground(boolean z) {
        this.y = z;
    }

    public void setMaskBackground(Drawable drawable) {
        this.c.setBackground(drawable);
        this.z = true;
    }

    public void setMeasureAutoScroll(boolean z) {
        this.M = z;
    }

    public void setMeasureSmoothScroll(boolean z) {
        this.L = z;
    }

    public void setNeedFirstAttachAnimation(boolean z) {
        this.H = z;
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
        this.I = hVar;
    }

    public void setOnShowListener(i iVar) {
        this.f = iVar;
    }

    public void setSmoothScrollDuration(int i2) {
        this.K = i2;
    }

    public void t() {
        if (!this.D) {
            x(-getMeasuredHeight(), 0);
            this.D = true;
            this.d.post(new Runnable() { // from class: o.uw0
                @Override // java.lang.Runnable
                public final void run() {
                    CommonPopupView.o();
                }
            });
            r();
        }
    }

    public void u() {
        x(-this.k, 0);
    }

    public void v() {
        this.j = R;
    }

    public void w() {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        ((ViewGroup) this.b.findViewById(16908290)).addView(this);
        if (!this.z) {
            ViewCompat.setAlpha(this.c, 1.0f);
        }
        i iVar = this.f;
        if (iVar != null) {
            iVar.g();
        }
        this.D = false;
    }

    public final void x(int i2, int i3) {
        int i4;
        int scrollY = i2 - this.d.getScrollY();
        int i5 = this.K;
        if (i5 == 0) {
            if (i3 != 0) {
                i4 = Math.round(Math.abs(scrollY / i3) * 1000.0f) * 4;
            } else {
                i4 = 400;
            }
            i5 = Math.min(i4, 400);
        }
        int i6 = i5;
        String str = P;
        cf7.c(str, "smoothScrollY, toScrollY=" + i2 + ", velocity=" + i3 + ", duration=" + i6);
        this.f475o.startScroll(0, this.d.getScrollY(), 0, scrollY, i6);
        ViewCompat.postInvalidateOnAnimation(this);
    }

    public final void y(boolean z) {
        if (this.n == z) {
            return;
        }
        this.n = z;
        h hVar = this.I;
        if (hVar == null) {
            return;
        }
        if (z) {
            hVar.b();
        } else {
            hVar.a();
        }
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
        if (this.y) {
            view.setBackgroundColor(getResources().getColor(R.color.background_block_normal_color));
        }
        view.setClickable(true);
        this.d.addView(view, layoutParams);
    }

    public CommonPopupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.u = true;
        this.x = false;
        this.y = true;
        this.z = false;
        this.A = true;
        this.C = true;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = true;
        this.K = 0;
        this.L = true;
        this.M = true;
        this.O = new cz4();
        this.f475o = new Scroller(getContext(), Q);
        this.j = getContext().getResources().getDimensionPixelOffset(R.dimen.common_popup_view_min_top_offset);
        this.m = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        this.J = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public CommonPopupView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = -1;
        this.u = true;
        this.x = false;
        this.y = true;
        this.z = false;
        this.A = true;
        this.C = true;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = true;
        this.K = 0;
        this.L = true;
        this.M = true;
        this.O = new cz4();
        this.f475o = new Scroller(getContext(), Q);
        this.j = getContext().getResources().getDimensionPixelOffset(R.dimen.common_popup_view_min_top_offset);
        this.m = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        this.J = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
