package me.imid.swipebacklayout.lib;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import o.ew6;
import o.jl8;
/* loaded from: classes5.dex */
public class a {
    public static final Interpolator w = new animation.InterpolatorC0500a();
    public int a;
    public int b;
    public float[] d;
    public float[] e;
    public float[] f;
    public float[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public int k;
    public VelocityTracker l;
    public float m;
    public float n;
    public int p;
    public ew6 q;
    public final c r;
    public View s;
    public boolean t;
    public final ViewGroup u;
    public int c = -1;

    /* renamed from: o  reason: collision with root package name */
    public int[] f519o = {20, 20, 20, 20};
    public final Runnable v = new b();

    /* renamed from: me.imid.swipebacklayout.lib.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class animation.InterpolatorC0500a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* loaded from: classes5.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.G(0);
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class c {
        public int a(View view, int i, int i2) {
            return 0;
        }

        public int b(View view, int i, int i2) {
            return 0;
        }

        public int c(int i) {
            return i;
        }

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public void f(int i, int i2) {
        }

        public boolean g(int i) {
            return false;
        }

        public void h(int i, int i2) {
        }

        public void i(View view, int i) {
        }

        public void j(int i) {
        }

        public void k(View view, int i, int i2, int i3, int i4) {
        }

        public void l(View view, float f, float f2) {
        }

        public abstract boolean m(View view, int i);
    }

    public a(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup != null) {
            if (cVar != null) {
                this.u = viewGroup;
                this.r = cVar;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                float f = context.getResources().getDisplayMetrics().density;
                for (int i = 0; i < 4; i++) {
                    int[] iArr = this.f519o;
                    iArr[i] = (int) ((iArr[i] * f) + 0.5f);
                }
                this.b = viewConfiguration.getScaledTouchSlop();
                this.m = viewConfiguration.getScaledMaximumFlingVelocity();
                this.n = viewConfiguration.getScaledMinimumFlingVelocity();
                this.q = ew6.d(context, w);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    public static a m(ViewGroup viewGroup, c cVar) {
        return new a(viewGroup.getContext(), viewGroup, cVar);
    }

    public boolean A(View view, int i, int i2) {
        if (view == null || i < view.getLeft() || i >= view.getRight() || i2 < view.getTop() || i2 >= view.getBottom()) {
            return false;
        }
        return true;
    }

    public void B(MotionEvent motionEvent) {
        int i;
        int i2;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        int i3 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                                if (this.a == 1 && pointerId == this.c) {
                                    int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
                                    while (true) {
                                        if (i3 < pointerCount) {
                                            int pointerId2 = MotionEventCompat.getPointerId(motionEvent, i3);
                                            if (pointerId2 != this.c) {
                                                View r = r((int) MotionEventCompat.getX(motionEvent, i3), (int) MotionEventCompat.getY(motionEvent, i3));
                                                View view = this.s;
                                                if (r == view && Q(view, pointerId2)) {
                                                    i2 = this.c;
                                                    break;
                                                }
                                            }
                                            i3++;
                                        } else {
                                            i2 = -1;
                                            break;
                                        }
                                    }
                                    if (i2 == -1) {
                                        C();
                                    }
                                }
                                i(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                        float x = MotionEventCompat.getX(motionEvent, actionIndex);
                        float y = MotionEventCompat.getY(motionEvent, actionIndex);
                        E(x, y, pointerId3);
                        if (this.a == 0) {
                            Q(r((int) x, (int) y), pointerId3);
                            int i4 = this.h[pointerId3];
                            int i5 = this.p;
                            if ((i4 & i5) != 0) {
                                this.r.h(i4 & i5, pointerId3);
                                return;
                            }
                            return;
                        } else if (w((int) x, (int) y)) {
                            Q(this.s, pointerId3);
                            return;
                        } else {
                            return;
                        }
                    }
                    if (this.a == 1) {
                        n(0.0f, 0.0f);
                    }
                    a();
                    return;
                } else if (this.a == 1 && (i = this.c) >= 0) {
                    if (z(i)) {
                        int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.c);
                        float x2 = MotionEventCompat.getX(motionEvent, findPointerIndex);
                        float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                        float[] fArr = this.f;
                        int i6 = this.c;
                        int i7 = (int) (x2 - fArr[i6]);
                        int i8 = (int) (y2 - this.g[i6]);
                        p(this.s.getLeft() + i7, this.s.getTop() + i8, i7, i8);
                        F(motionEvent);
                        return;
                    }
                    return;
                } else {
                    int pointerCount2 = MotionEventCompat.getPointerCount(motionEvent);
                    while (i3 < pointerCount2) {
                        int pointerId4 = MotionEventCompat.getPointerId(motionEvent, i3);
                        if (z(pointerId4)) {
                            float x3 = MotionEventCompat.getX(motionEvent, i3);
                            float y3 = MotionEventCompat.getY(motionEvent, i3);
                            float f = x3 - this.d[pointerId4];
                            float f2 = y3 - this.e[pointerId4];
                            D(f, f2, pointerId4);
                            if (this.a != 1) {
                                View r2 = r((int) x3, (int) y3);
                                if (e(r2, f, f2) && Q(r2, pointerId4)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i3++;
                    }
                    F(motionEvent);
                    return;
                }
            }
            if (this.a == 1) {
                C();
            }
            a();
            return;
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        int pointerId5 = MotionEventCompat.getPointerId(motionEvent, 0);
        View r3 = r((int) x4, (int) y4);
        E(x4, y4, pointerId5);
        Q(r3, pointerId5);
        int i9 = this.h[pointerId5];
        int i10 = this.p;
        if ((i9 & i10) != 0) {
            this.r.h(i9 & i10, pointerId5);
        }
    }

    public final void C() {
        this.l.computeCurrentVelocity(1000, this.m);
        n(f(jl8.a(this.l, this.c), this.n, this.m), f(jl8.b(this.l, this.c), this.n, this.m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [me.imid.swipebacklayout.lib.a$c] */
    public final void D(float f, float f2, int i) {
        boolean c2 = c(f, f2, i, 1);
        boolean z = c2;
        if (c(f2, f, i, 4)) {
            z = c2 | true;
        }
        boolean z2 = z;
        if (c(f, f2, i, 2)) {
            z2 = (z ? 1 : 0) | true;
        }
        ?? r0 = z2;
        if (c(f2, f, i, 8)) {
            r0 = (z2 ? 1 : 0) | true;
        }
        if (r0 != 0) {
            int[] iArr = this.i;
            iArr[i] = iArr[i] | r0;
            this.r.f(r0, i);
        }
    }

    public final void E(float f, float f2, int i) {
        q(i);
        float[] fArr = this.d;
        this.f[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.e;
        this.g[i] = f2;
        fArr2[i] = f2;
        this.h[i] = t((int) f, (int) f2);
        this.k |= 1 << i;
    }

    public final void F(MotionEvent motionEvent) {
        int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = MotionEventCompat.getPointerId(motionEvent, i);
            if (z(pointerId)) {
                float x = MotionEventCompat.getX(motionEvent, i);
                float y = MotionEventCompat.getY(motionEvent, i);
                this.f[pointerId] = x;
                this.g[pointerId] = y;
            }
        }
    }

    public void G(int i) {
        if (this.a != i) {
            this.a = i;
            this.r.j(i);
            if (i == 0) {
                this.s = null;
            }
        }
    }

    public void H(MotionEvent motionEvent, int i) {
        int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
        for (int i2 = 0; i2 < pointerCount; i2++) {
            int pointerId = MotionEventCompat.getPointerId(motionEvent, i2);
            if (z(pointerId)) {
                float x = MotionEventCompat.getX(motionEvent, i2);
                float y = MotionEventCompat.getY(motionEvent, i2);
                if (i != 0) {
                    int[] iArr = this.i;
                    iArr[pointerId] = iArr[pointerId] | i;
                    this.r.f(i, pointerId);
                }
                if (R(r((int) x, (int) y), pointerId, true)) {
                    F(motionEvent);
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void I(int i) {
        int i2 = this.p;
        if (i2 != 15 && i2 != 0) {
            this.f519o[u(i2)] = i;
            return;
        }
        for (int i3 = 0; i3 < 4; i3++) {
            this.f519o[i3] = i;
        }
    }

    public void J(int i) {
        this.p = i;
    }

    public void K(float f) {
        this.m = f;
    }

    public void L(float f) {
        this.n = f;
    }

    public void M(Context context, float f) {
        this.b = (int) (ViewConfiguration.get(context).getScaledTouchSlop() * (1.0f / Math.max(0.0f, Math.min(1.0f, f))));
    }

    public boolean N(int i, int i2) {
        if (this.t) {
            return s(i, i2, (int) jl8.a(this.l, this.c), (int) jl8.b(this.l, this.c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public boolean O(MotionEvent motionEvent) {
        View r;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                i(MotionEventCompat.getPointerId(motionEvent, actionIndex));
                            }
                        } else {
                            int pointerId = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                            float x = MotionEventCompat.getX(motionEvent, actionIndex);
                            float y = MotionEventCompat.getY(motionEvent, actionIndex);
                            E(x, y, pointerId);
                            int i = this.a;
                            if (i == 0) {
                                int i2 = this.h[pointerId];
                                int i3 = this.p;
                                if ((i2 & i3) != 0) {
                                    this.r.h(i2 & i3, pointerId);
                                }
                            } else if (i == 2 && (r = r((int) x, (int) y)) == this.s) {
                                Q(r, pointerId);
                            }
                        }
                    }
                } else if (this.d != null && this.e != null) {
                    int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
                    for (int i4 = 0; i4 < pointerCount; i4++) {
                        int pointerId2 = MotionEventCompat.getPointerId(motionEvent, i4);
                        if (z(pointerId2)) {
                            float x2 = MotionEventCompat.getX(motionEvent, i4);
                            float y2 = MotionEventCompat.getY(motionEvent, i4);
                            float f = x2 - this.d[pointerId2];
                            float f2 = y2 - this.e[pointerId2];
                            D(f, f2, pointerId2);
                            if (this.a == 1) {
                                break;
                            }
                            View r2 = r((int) x2, (int) y2);
                            if (r2 != null && e(r2, f, f2) && Q(r2, pointerId2)) {
                                break;
                            }
                        }
                    }
                    F(motionEvent);
                }
            }
            a();
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int pointerId3 = MotionEventCompat.getPointerId(motionEvent, 0);
            E(x3, y3, pointerId3);
            View r3 = r((int) x3, (int) y3);
            if (r3 == this.s && this.a == 2) {
                Q(r3, pointerId3);
            }
            int i5 = this.h[pointerId3];
            int i6 = this.p;
            if ((i5 & i6) != 0) {
                this.r.h(i5 & i6, pointerId3);
            }
        }
        if (this.a != 1) {
            return false;
        }
        return true;
    }

    public boolean P(View view, int i, int i2) {
        this.s = view;
        this.c = -1;
        return s(i, i2, 0, 0);
    }

    public boolean Q(View view, int i) {
        return R(view, i, false);
    }

    public boolean R(View view, int i, boolean z) {
        if (view == this.s && this.c == i) {
            return true;
        }
        if (view != null) {
            if (z || this.r.m(view, i)) {
                this.c = i;
                b(view, i);
                return true;
            }
            return false;
        }
        return false;
    }

    public void a() {
        this.c = -1;
        h();
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    public void b(View view, int i) {
        if (view.getParent() == this.u) {
            this.s = view;
            this.c = i;
            this.r.i(view, i);
            G(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.u + ")");
    }

    public final boolean c(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.h[i] & i2) != i2 || (this.p & i2) == 0 || (this.j[i] & i2) == i2 || (this.i[i] & i2) == i2) {
            return false;
        }
        int i3 = this.b;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs < abs2 * 0.5f && this.r.g(i2)) {
            int[] iArr = this.j;
            iArr[i] = iArr[i] | i2;
            return false;
        } else if ((this.i[i] & i2) != 0 || abs <= this.b) {
            return false;
        } else {
            return true;
        }
    }

    public boolean d(int i, int i2) {
        boolean z;
        boolean z2;
        if (!y(i2)) {
            return false;
        }
        if ((i & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f = this.f[i2] - this.d[i2];
        float f2 = this.g[i2] - this.e[i2];
        if (z && z2) {
            int i3 = this.b;
            if ((f * f) + (f2 * f2) <= i3 * i3) {
                return false;
            }
            return true;
        } else if (z) {
            if (Math.abs(f) <= this.b) {
                return false;
            }
            return true;
        } else if (!z2 || Math.abs(f2) <= this.b) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean e(View view, float f, float f2) {
        boolean z;
        boolean z2;
        if (view == null) {
            return false;
        }
        if (this.r.d(view) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.r.e(view) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            int i = this.b;
            if ((f * f) + (f2 * f2) <= i * i) {
                return false;
            }
            return true;
        } else if (z) {
            if (Math.abs(f) <= this.b) {
                return false;
            }
            return true;
        } else if (!z2 || Math.abs(f2) <= this.b) {
            return false;
        } else {
            return true;
        }
    }

    public final float f(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        if (abs > f3) {
            if (f <= 0.0f) {
                return -f3;
            }
            return f3;
        }
        return f;
    }

    public final int g(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        if (abs > i3) {
            if (i <= 0) {
                return -i3;
            }
            return i3;
        }
        return i;
    }

    public final void h() {
        float[] fArr = this.d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.e, 0.0f);
        Arrays.fill(this.f, 0.0f);
        Arrays.fill(this.g, 0.0f);
        Arrays.fill(this.h, 0);
        Arrays.fill(this.i, 0);
        Arrays.fill(this.j, 0);
        this.k = 0;
    }

    public final void i(int i) {
        if (this.d != null && y(i)) {
            this.d[i] = 0.0f;
            this.e[i] = 0.0f;
            this.f[i] = 0.0f;
            this.g[i] = 0.0f;
            this.h[i] = 0;
            this.i[i] = 0;
            this.j[i] = 0;
            this.k = (~(1 << i)) & this.k;
        }
    }

    public final int j(int i, int i2, int i3) {
        int abs;
        if (i == 0) {
            return 0;
        }
        int width = this.u.getWidth();
        float f = width / 2;
        float o2 = f + (o(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs2 = Math.abs(i2);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(o2 / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(abs, (int) Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
    }

    public final int k(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int g = g(i3, (int) this.n, (int) this.m);
        int g2 = g(i4, (int) this.n, (int) this.m);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(g);
        int abs4 = Math.abs(g2);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (g != 0) {
            f = abs3;
            f2 = i5;
        } else {
            f = abs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (g2 != 0) {
            f3 = abs4;
            f4 = i5;
        } else {
            f3 = abs2;
            f4 = i6;
        }
        return (int) ((j(i, g, this.r.d(view)) * f5) + (j(i2, g2, this.r.e(view)) * (f3 / f4)));
    }

    public boolean l(boolean z) {
        if (this.a == 2) {
            boolean b2 = this.q.b();
            int f = this.q.f();
            int g = this.q.g();
            int left = f - this.s.getLeft();
            int top = g - this.s.getTop();
            if (left != 0) {
                this.s.offsetLeftAndRight(left);
            }
            if (top != 0) {
                this.s.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.r.k(this.s, f, g, left, top);
            }
            if (b2 && f == this.q.h() && g == this.q.i()) {
                this.q.a();
                b2 = this.q.j();
            }
            if (!b2) {
                if (z) {
                    this.u.post(this.v);
                } else {
                    G(0);
                }
            }
        }
        if (this.a != 2) {
            return false;
        }
        return true;
    }

    public final void n(float f, float f2) {
        this.t = true;
        this.r.l(this.s, f, f2);
        this.t = false;
        if (this.a == 1) {
            G(0);
        }
    }

    public final float o(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    public final void p(int i, int i2, int i3, int i4) {
        int left = this.s.getLeft();
        int top = this.s.getTop();
        if (i3 != 0) {
            i = this.r.a(this.s, i, i3);
            this.s.offsetLeftAndRight(i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.r.b(this.s, i2, i4);
            this.s.offsetTopAndBottom(i2 - top);
        }
        int i6 = i2;
        if (i3 != 0 || i4 != 0) {
            this.r.k(this.s, i5, i6, i5 - left, i6 - top);
        }
    }

    public final void q(int i) {
        float[] fArr = this.d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.d = fArr2;
            this.e = fArr3;
            this.f = fArr4;
            this.g = fArr5;
            this.h = iArr;
            this.i = iArr2;
            this.j = iArr3;
        }
    }

    public View r(int i, int i2) {
        for (int childCount = this.u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.u.getChildAt(this.r.c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean s(int i, int i2, int i3, int i4) {
        int left = this.s.getLeft();
        int top = this.s.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.q.a();
            G(0);
            return false;
        }
        this.q.k(left, top, i5, i6, k(this.s, i5, i6, i3, i4));
        G(2);
        return true;
    }

    public final int t(int i, int i2) {
        int i3 = 0;
        if (i < this.u.getLeft() + this.f519o[0]) {
            i3 = 1;
        }
        if (i2 < this.u.getTop() + this.f519o[3]) {
            i3 = 4;
        }
        if (i > this.u.getRight() - this.f519o[1]) {
            i3 = 2;
        }
        if (i2 > this.u.getBottom() - this.f519o[2]) {
            return 8;
        }
        return i3;
    }

    public final int u(int i) {
        if (i != 2) {
            if (i != 4) {
                return i != 8 ? 0 : 2;
            }
            return 3;
        }
        return 1;
    }

    public int v() {
        return this.a;
    }

    public boolean w(int i, int i2) {
        return A(this.s, i, i2);
    }

    public boolean x(int i, int i2) {
        if (y(i2) && (i & this.h[i2]) != 0) {
            return true;
        }
        return false;
    }

    public boolean y(int i) {
        if (((1 << i) & this.k) != 0) {
            return true;
        }
        return false;
    }

    public final boolean z(int i) {
        if (!y(i)) {
            Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
            return false;
        }
        return true;
    }
}
