package com.tobiasrohloff.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.web.NoCrashWebView;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import o.t25;
import o.w25;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0001<B\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB%\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\n2\u0006\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010$J\u000f\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010\u000fJ\u0017\u0010%\u001a\u00020\r2\u0006\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010\u0014J\u000f\u0010&\u001a\u00020\u0018H\u0016¢\u0006\u0004\b&\u0010\u001fJ\u0017\u0010&\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\"J9\u0010-\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.JA\u0010-\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010/J3\u00103\u001a\u00020\u00182\u0006\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b3\u00104J;\u00103\u001a\u00020\u00182\u0006\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u00105J'\u00108\u001a\u00020\u00182\u0006\u00107\u001a\u0002062\u0006\u0010\u0012\u001a\u0002062\u0006\u00102\u001a\u00020\u0018H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u00182\u0006\u00107\u001a\u0002062\u0006\u0010\u0012\u001a\u000206H\u0016¢\u0006\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010ER\u0016\u0010G\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010BR\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010BR\u0018\u0010K\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010JR\u0016\u0010M\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010BR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/tobiasrohloff/view/FixedNestedScrollWebView;", "Lcom/snaptube/premium/web/NoCrashWebView;", "Lo/t25;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "e", "()V", f.c, "g", "velocityY", "d", "(I)V", "computeScroll", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "enabled", "setNestedScrollingEnabled", "(Z)V", "isNestedScrollingEnabled", "()Z", "axes", "startNestedScroll", "(I)Z", "type", "(II)Z", "stopNestedScroll", "hasNestedScrollingParent", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "", "offsetInWindow", "dispatchNestedScroll", "(IIII[I)Z", "(IIII[II)Z", "dx", "dy", "consumed", "dispatchNestedPreScroll", "(II[I[I)Z", "(II[I[II)Z", "", "velocityX", "dispatchNestedFling", "(FFZ)Z", "dispatchNestedPreFling", "(FF)Z", "a", "[I", "mScrollConsumed", "b", "mScrollOffset", c.a, "I", "mLastMotionY", "Landroid/view/VelocityTracker;", "Landroid/view/VelocityTracker;", "mVelocityTracker", "mMinimumVelocity", "mMaximumVelocity", "Landroid/widget/OverScroller;", "Landroid/widget/OverScroller;", "mScroller", h.a, "mLastScrollerY", "Lo/w25;", "i", "Lo/w25;", "mChildHelper", "j", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class FixedNestedScrollWebView extends NoCrashWebView implements t25 {
    public static final a j = new a(null);
    public static final String k;
    public final int[] a;
    public final int[] b;
    public int c;
    public VelocityTracker d;
    public int e;
    public int f;
    public OverScroller g;
    public int h;
    public w25 i;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        String simpleName = FixedNestedScrollWebView.class.getSimpleName();
        cr3.e(simpleName, "FixedNestedScrollWebView::class.java.simpleName");
        k = simpleName;
    }

    public FixedNestedScrollWebView(@Nullable Context context) {
        super(context);
        this.a = new int[2];
        this.b = new int[2];
        e();
    }

    private final void e() {
        this.i = new w25(this);
        setNestedScrollingEnabled(true);
        this.g = new OverScroller(getContext());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.e = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private final void f() {
        if (this.d == null) {
            this.d = VelocityTracker.obtain();
        }
    }

    private final void g() {
        VelocityTracker velocityTracker = this.d;
        if (velocityTracker != null) {
            cr3.c(velocityTracker);
            velocityTracker.recycle();
            this.d = null;
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        int i;
        int i2;
        super.computeScroll();
        OverScroller overScroller = this.g;
        cr3.c(overScroller);
        if (overScroller.computeScrollOffset()) {
            OverScroller overScroller2 = this.g;
            cr3.c(overScroller2);
            overScroller2.getCurrX();
            OverScroller overScroller3 = this.g;
            cr3.c(overScroller3);
            int currY = overScroller3.getCurrY();
            int i3 = currY - this.h;
            if (i3 != 0) {
                int scrollY = getScrollY();
                if (scrollY == 0) {
                    i2 = i3;
                    i = 0;
                } else {
                    int i4 = scrollY + i3;
                    if (i4 < 0) {
                        i = -scrollY;
                        i2 = i4;
                    } else {
                        i = i3;
                        i2 = 0;
                    }
                }
                dispatchNestedScroll(0, i, 0, i2, null, 1);
            }
            this.h = currY;
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        if (hasNestedScrollingParent(1)) {
            stopNestedScroll(1);
        }
        this.h = 0;
    }

    public final void d(int i) {
        startNestedScroll(2, 1);
        OverScroller overScroller = this.g;
        cr3.c(overScroller);
        overScroller.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
        this.h = getScrollY();
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.c(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.k();
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.m();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        cr3.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        f();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        stopNestedScroll();
                        g();
                    }
                } else {
                    int rawY = (int) motionEvent.getRawY();
                    int i2 = this.c - rawY;
                    if (dispatchNestedPreScroll(0, i2, this.a, this.b)) {
                        obtain.offsetLocation(0.0f, this.a[1]);
                    }
                    this.c = rawY;
                    int scrollY = getScrollY();
                    if (scrollY == 0) {
                        i = i2;
                    } else {
                        int i3 = scrollY + i2;
                        if (i3 < 0) {
                            obtain.offsetLocation(0.0f, -i3);
                            i = i3;
                        } else {
                            i = 0;
                        }
                    }
                    VelocityTracker velocityTracker = this.d;
                    cr3.c(velocityTracker);
                    velocityTracker.addMovement(obtain);
                    boolean onTouchEvent = super.onTouchEvent(obtain);
                    dispatchNestedScroll(0, i2 - i, 0, i, this.b);
                    return onTouchEvent;
                }
            } else {
                VelocityTracker velocityTracker2 = this.d;
                cr3.c(velocityTracker2);
                velocityTracker2.computeCurrentVelocity(1000, this.f);
                int yVelocity = (int) velocityTracker2.getYVelocity();
                if (Math.abs(yVelocity) > this.e) {
                    d(-yVelocity);
                }
                stopNestedScroll();
                g();
            }
        } else {
            this.c = (int) motionEvent.getRawY();
            startNestedScroll(2);
            VelocityTracker velocityTracker3 = this.d;
            cr3.c(velocityTracker3);
            velocityTracker3.addMovement(obtain);
            OverScroller overScroller = this.g;
            cr3.c(overScroller);
            overScroller.computeScrollOffset();
            OverScroller overScroller2 = this.g;
            cr3.c(overScroller2);
            if (!overScroller2.isFinished()) {
                OverScroller overScroller3 = this.g;
                cr3.c(overScroller3);
                overScroller3.abortAnimation();
            }
        }
        return super.onTouchEvent(obtain);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        w25Var.n(z);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.p(i);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        w25Var.r();
    }

    @Override // o.t25
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.d(i, i2, iArr, iArr2, i3);
    }

    @Override // o.t25
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.g(i, i2, i3, i4, iArr, i5);
    }

    @Override // o.t25
    public boolean hasNestedScrollingParent(int i) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.l(i);
    }

    @Override // o.t25
    public boolean startNestedScroll(int i, int i2) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        return w25Var.q(i, i2);
    }

    @Override // o.t25
    public void stopNestedScroll(int i) {
        w25 w25Var = this.i;
        cr3.c(w25Var);
        w25Var.s(i);
    }

    public FixedNestedScrollWebView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new int[2];
        this.b = new int[2];
        e();
    }

    public FixedNestedScrollWebView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new int[2];
        this.b = new int[2];
        e();
    }
}
