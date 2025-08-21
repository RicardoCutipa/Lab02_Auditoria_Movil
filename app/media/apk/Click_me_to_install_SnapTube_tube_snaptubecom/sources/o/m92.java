package o;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.List;
import o.vo2;
/* loaded from: classes.dex */
public abstract class m92 extends androidx.core.view.a {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o  reason: collision with root package name */
    public static final vo2.a f605o = new a();
    public static final vo2.b p = new b();
    public final AccessibilityManager h;
    public final View i;
    public c j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    /* loaded from: classes.dex */
    public class a implements vo2.a {
        @Override // o.vo2.a
        /* renamed from: b */
        public void a(e3 e3Var, Rect rect) {
            e3Var.m(rect);
        }
    }

    /* loaded from: classes.dex */
    public class b implements vo2.b {
        @Override // o.vo2.b
        /* renamed from: c */
        public e3 a(ji7 ji7Var, int i) {
            return (e3) ji7Var.r(i);
        }

        @Override // o.vo2.b
        /* renamed from: d */
        public int b(ji7 ji7Var) {
            return ji7Var.q();
        }
    }

    /* loaded from: classes.dex */
    public class c extends f3 {
        public c() {
        }

        @Override // o.f3
        public e3 b(int i) {
            return e3.S(m92.this.J(i));
        }

        @Override // o.f3
        public e3 d(int i) {
            int i2;
            if (i == 2) {
                i2 = m92.this.k;
            } else {
                i2 = m92.this.l;
            }
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i2);
        }

        @Override // o.f3
        public boolean f(int i, int i2, Bundle bundle) {
            return m92.this.R(i, i2, bundle);
        }
    }

    public m92(View view) {
        if (view != null) {
            this.i = view;
            this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (ViewCompat.getImportantForAccessibility(view) == 0) {
                ViewCompat.setImportantForAccessibility(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    public static Rect D(View view, int i, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i == 130) {
                        rect.set(0, -1, width, -1);
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    rect.set(-1, 0, -1, height);
                }
            } else {
                rect.set(0, height, width, height);
            }
        } else {
            rect.set(width, 0, width, height);
        }
        return rect;
    }

    public static int H(int i) {
        if (i != 19) {
            if (i != 21) {
                if (i != 22) {
                    return 130;
                }
                return 66;
            }
            return 17;
        }
        return 33;
    }

    public final int A() {
        return this.l;
    }

    public abstract int B(float f, float f2);

    public abstract void C(List list);

    public final void E(int i) {
        F(i, 0);
    }

    public final void F(int i, int i2) {
        ViewParent parent;
        if (i != Integer.MIN_VALUE && this.h.isEnabled() && (parent = this.i.getParent()) != null) {
            AccessibilityEvent q = q(i, 2048);
            AccessibilityEventCompat.b(q, i2);
            parent.requestSendAccessibilityEvent(this.i, q);
        }
    }

    public final boolean G(Rect rect) {
        if (rect == null || rect.isEmpty() || this.i.getWindowVisibility() != 0) {
            return false;
        }
        ViewParent parent = this.i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        if (parent == null) {
            return false;
        }
        return true;
    }

    public final boolean I(int i, Rect rect) {
        e3 e3Var;
        boolean z;
        e3 e3Var2;
        ji7 y = y();
        int i2 = this.l;
        int i3 = Integer.MIN_VALUE;
        if (i2 == Integer.MIN_VALUE) {
            e3Var = null;
        } else {
            e3Var = (e3) y.g(i2);
        }
        e3 e3Var3 = e3Var;
        if (i != 1 && i != 2) {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i4 = this.l;
            if (i4 != Integer.MIN_VALUE) {
                z(i4, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.i, i, rect2);
            }
            e3Var2 = (e3) vo2.c(y, p, f605o, e3Var3, rect2, i);
        } else {
            if (ViewCompat.getLayoutDirection(this.i) == 1) {
                z = true;
            } else {
                z = false;
            }
            e3Var2 = (e3) vo2.d(y, p, f605o, e3Var3, i, z, false);
        }
        if (e3Var2 != null) {
            i3 = y.l(y.j(e3Var2));
        }
        return V(i3);
    }

    public e3 J(int i) {
        if (i == -1) {
            return u();
        }
        return t(i);
    }

    public final void K(boolean z, int i, Rect rect) {
        int i2 = this.l;
        if (i2 != Integer.MIN_VALUE) {
            o(i2);
        }
        if (z) {
            I(i, rect);
        }
    }

    public abstract boolean L(int i, int i2, Bundle bundle);

    public abstract void P(int i, e3 e3Var);

    public boolean R(int i, int i2, Bundle bundle) {
        if (i != -1) {
            return S(i, i2, bundle);
        }
        return T(i2, bundle);
    }

    public final boolean S(int i, int i2, Bundle bundle) {
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 64) {
                    if (i2 != 128) {
                        return L(i, i2, bundle);
                    }
                    return n(i);
                }
                return U(i);
            }
            return o(i);
        }
        return V(i);
    }

    public final boolean T(int i, Bundle bundle) {
        return ViewCompat.performAccessibilityAction(this.i, i, bundle);
    }

    public final boolean U(int i) {
        int i2;
        if (!this.h.isEnabled() || !this.h.isTouchExplorationEnabled() || (i2 = this.k) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            n(i2);
        }
        this.k = i;
        this.i.invalidate();
        W(i, 32768);
        return true;
    }

    public final boolean V(int i) {
        int i2;
        if ((!this.i.isFocused() && !this.i.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            o(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i;
        Q(i, true);
        W(i, 8);
        return true;
    }

    public final boolean W(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.i, q(i, i2));
    }

    public final void X(int i) {
        int i2 = this.m;
        if (i2 == i) {
            return;
        }
        this.m = i;
        W(i, 128);
        W(i2, 256);
    }

    @Override // androidx.core.view.a
    public f3 b(View view) {
        if (this.j == null) {
            this.j = new c();
        }
        return this.j;
    }

    @Override // androidx.core.view.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        M(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void g(View view, e3 e3Var) {
        super.g(view, e3Var);
        O(e3Var);
    }

    public final boolean n(int i) {
        if (this.k == i) {
            this.k = Integer.MIN_VALUE;
            this.i.invalidate();
            W(i, 65536);
            return true;
        }
        return false;
    }

    public final boolean o(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        Q(i, false);
        W(i, 8);
        return true;
    }

    public final boolean p() {
        int i = this.l;
        if (i != Integer.MIN_VALUE && L(i, 16, null)) {
            return true;
        }
        return false;
    }

    public final AccessibilityEvent q(int i, int i2) {
        if (i != -1) {
            return r(i, i2);
        }
        return s(i2);
    }

    public final AccessibilityEvent r(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        e3 J = J(i);
        obtain.getText().add(J.y());
        obtain.setContentDescription(J.s());
        obtain.setScrollable(J.M());
        obtain.setPassword(J.L());
        obtain.setEnabled(J.H());
        obtain.setChecked(J.F());
        N(i, obtain);
        if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        obtain.setClassName(J.p());
        g3.c(obtain, this.i, i);
        obtain.setPackageName(this.i.getContext().getPackageName());
        return obtain;
    }

    public final AccessibilityEvent s(int i) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
        this.i.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    public final e3 t(int i) {
        boolean z;
        e3 Q = e3.Q();
        Q.k0(true);
        Q.m0(true);
        Q.e0("android.view.View");
        Rect rect = n;
        Q.Z(rect);
        Q.a0(rect);
        Q.v0(this.i);
        P(i, Q);
        if (Q.y() == null && Q.s() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Q.m(this.e);
        if (!this.e.equals(rect)) {
            int k = Q.k();
            if ((k & 64) == 0) {
                if ((k & 128) == 0) {
                    Q.t0(this.i.getContext().getPackageName());
                    Q.E0(this.i, i);
                    if (this.k == i) {
                        Q.X(true);
                        Q.a(128);
                    } else {
                        Q.X(false);
                        Q.a(64);
                    }
                    if (this.l == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        Q.a(2);
                    } else if (Q.I()) {
                        Q.a(1);
                    }
                    Q.n0(z);
                    this.i.getLocationOnScreen(this.g);
                    Q.n(this.d);
                    if (this.d.equals(rect)) {
                        Q.m(this.d);
                        if (Q.b != -1) {
                            e3 Q2 = e3.Q();
                            for (int i2 = Q.b; i2 != -1; i2 = Q2.b) {
                                Q2.w0(this.i, -1);
                                Q2.Z(n);
                                P(i2, Q2);
                                Q2.m(this.e);
                                Rect rect2 = this.d;
                                Rect rect3 = this.e;
                                rect2.offset(rect3.left, rect3.top);
                            }
                            Q2.U();
                        }
                        this.d.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
                    }
                    if (this.i.getLocalVisibleRect(this.f)) {
                        this.f.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
                        if (this.d.intersect(this.f)) {
                            Q.a0(this.d);
                            if (G(this.d)) {
                                Q.I0(true);
                            }
                        }
                    }
                    return Q;
                }
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
    }

    public final e3 u() {
        e3 R = e3.R(this.i);
        ViewCompat.onInitializeAccessibilityNodeInfo(this.i, R);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (R.o() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            R.d(this.i, ((Integer) arrayList.get(i)).intValue());
        }
        return R;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (!this.h.isEnabled() || !this.h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7 && action != 9) {
            if (action != 10 || this.m == Integer.MIN_VALUE) {
                return false;
            }
            X(Integer.MIN_VALUE);
            return true;
        }
        int B = B(motionEvent.getX(), motionEvent.getY());
        X(B);
        if (B == Integer.MIN_VALUE) {
            return false;
        }
        return true;
    }

    public final boolean w(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 61) {
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        if (!keyEvent.hasNoModifiers()) {
                            return false;
                        }
                        int H = H(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z = false;
                        while (i < repeatCount && I(H, null)) {
                            i++;
                            z = true;
                        }
                        return z;
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
                return false;
            }
            p();
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return I(2, null);
        } else {
            if (!keyEvent.hasModifiers(1)) {
                return false;
            }
            return I(1, null);
        }
    }

    public final int x() {
        return this.k;
    }

    public final ji7 y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        ji7 ji7Var = new ji7();
        for (int i = 0; i < arrayList.size(); i++) {
            ji7Var.m(((Integer) arrayList.get(i)).intValue(), t(((Integer) arrayList.get(i)).intValue()));
        }
        return ji7Var;
    }

    public final void z(int i, Rect rect) {
        J(i).m(rect);
    }

    public void M(AccessibilityEvent accessibilityEvent) {
    }

    public void O(e3 e3Var) {
    }

    public void N(int i, AccessibilityEvent accessibilityEvent) {
    }

    public void Q(int i, boolean z) {
    }
}
