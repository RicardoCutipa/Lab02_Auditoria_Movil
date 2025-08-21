package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import com.google.android.flexbox.b;
import java.util.ArrayList;
import java.util.List;
import o.en2;
/* loaded from: classes2.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements en2, RecyclerView.w.b {
    public static final Rect A = new Rect();
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean f;
    public boolean g;
    public RecyclerView.s j;
    public RecyclerView.x k;
    public c l;
    public OrientationHelper n;

    /* renamed from: o  reason: collision with root package name */
    public OrientationHelper f231o;
    public SavedState p;
    public boolean u;
    public final Context w;
    public View x;
    public int e = -1;
    public List h = new ArrayList();
    public final com.google.android.flexbox.b i = new com.google.android.flexbox.b(this);
    public b m = new b();
    public int q = -1;
    public int r = Integer.MIN_VALUE;
    public int s = Integer.MIN_VALUE;
    public int t = Integer.MIN_VALUE;
    public SparseArray v = new SparseArray();
    public int y = -1;
    public b.C0228b z = new b.C0228b();

    /* loaded from: classes2.dex */
    public class b {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;
        public boolean f;
        public boolean g;

        public b() {
            this.d = 0;
        }

        public static /* synthetic */ int l(b bVar, int i) {
            int i2 = bVar.d + i;
            bVar.d = i2;
            return i2;
        }

        public final void r() {
            int startAfterPadding;
            int width;
            if (!FlexboxLayoutManager.this.l() && FlexboxLayoutManager.this.f) {
                if (this.e) {
                    width = FlexboxLayoutManager.this.n.getEndAfterPadding();
                } else {
                    width = FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.n.getStartAfterPadding();
                }
                this.c = width;
                return;
            }
            if (this.e) {
                startAfterPadding = FlexboxLayoutManager.this.n.getEndAfterPadding();
            } else {
                startAfterPadding = FlexboxLayoutManager.this.n.getStartAfterPadding();
            }
            this.c = startAfterPadding;
        }

        public final void s(View view) {
            OrientationHelper orientationHelper = FlexboxLayoutManager.this.b == 0 ? FlexboxLayoutManager.this.f231o : FlexboxLayoutManager.this.n;
            if (!FlexboxLayoutManager.this.l() && FlexboxLayoutManager.this.f) {
                if (this.e) {
                    this.c = orientationHelper.getDecoratedStart(view) + orientationHelper.getTotalSpaceChange();
                } else {
                    this.c = orientationHelper.getDecoratedEnd(view);
                }
            } else if (this.e) {
                this.c = orientationHelper.getDecoratedEnd(view) + orientationHelper.getTotalSpaceChange();
            } else {
                this.c = orientationHelper.getDecoratedStart(view);
            }
            this.a = FlexboxLayoutManager.this.getPosition(view);
            int i = 0;
            this.g = false;
            int[] iArr = FlexboxLayoutManager.this.i.c;
            int i2 = this.a;
            if (i2 == -1) {
                i2 = 0;
            }
            int i3 = iArr[i2];
            if (i3 != -1) {
                i = i3;
            }
            this.b = i;
            if (FlexboxLayoutManager.this.h.size() > this.b) {
                this.a = ((com.google.android.flexbox.a) FlexboxLayoutManager.this.h.get(this.b)).f232o;
            }
        }

        public final void t() {
            this.a = -1;
            this.b = -1;
            this.c = Integer.MIN_VALUE;
            boolean z = false;
            this.f = false;
            this.g = false;
            if (FlexboxLayoutManager.this.l()) {
                if (FlexboxLayoutManager.this.b == 0) {
                    if (FlexboxLayoutManager.this.a == 1) {
                        z = true;
                    }
                    this.e = z;
                    return;
                }
                if (FlexboxLayoutManager.this.b == 2) {
                    z = true;
                }
                this.e = z;
            } else if (FlexboxLayoutManager.this.b == 0) {
                if (FlexboxLayoutManager.this.a == 3) {
                    z = true;
                }
                this.e = z;
            } else {
                if (FlexboxLayoutManager.this.b == 2) {
                    z = true;
                }
                this.e = z;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.a + ", mFlexLinePosition=" + this.b + ", mCoordinate=" + this.c + ", mPerpendicularCoordinate=" + this.d + ", mLayoutFromEnd=" + this.e + ", mValid=" + this.f + ", mAssignedFromSavedState=" + this.g + '}';
        }
    }

    /* loaded from: classes2.dex */
    public static class c {
        public int a;
        public boolean b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public boolean j;

        public c() {
            this.h = 1;
            this.i = 1;
        }

        public static /* synthetic */ int c(c cVar, int i) {
            int i2 = cVar.e + i;
            cVar.e = i2;
            return i2;
        }

        public static /* synthetic */ int d(c cVar, int i) {
            int i2 = cVar.e - i;
            cVar.e = i2;
            return i2;
        }

        public static /* synthetic */ int i(c cVar, int i) {
            int i2 = cVar.a - i;
            cVar.a = i2;
            return i2;
        }

        public static /* synthetic */ int l(c cVar) {
            int i = cVar.c;
            cVar.c = i + 1;
            return i;
        }

        public static /* synthetic */ int m(c cVar) {
            int i = cVar.c;
            cVar.c = i - 1;
            return i;
        }

        public static /* synthetic */ int n(c cVar, int i) {
            int i2 = cVar.c + i;
            cVar.c = i2;
            return i2;
        }

        public static /* synthetic */ int q(c cVar, int i) {
            int i2 = cVar.f + i;
            cVar.f = i2;
            return i2;
        }

        public static /* synthetic */ int u(c cVar, int i) {
            int i2 = cVar.d + i;
            cVar.d = i2;
            return i2;
        }

        public static /* synthetic */ int v(c cVar, int i) {
            int i2 = cVar.d - i;
            cVar.d = i2;
            return i2;
        }

        public final boolean D(RecyclerView.x xVar, List list) {
            int i;
            int i2 = this.d;
            if (i2 >= 0 && i2 < xVar.b() && (i = this.c) >= 0 && i < list.size()) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.a + ", mFlexLinePosition=" + this.c + ", mPosition=" + this.d + ", mOffset=" + this.e + ", mScrollingOffset=" + this.f + ", mLastScrollDelta=" + this.g + ", mItemDirection=" + this.h + ", mLayoutDirection=" + this.i + '}';
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.reverseLayout) {
                    a0(3);
                } else {
                    a0(2);
                }
            }
        } else if (properties.reverseLayout) {
            a0(1);
        } else {
            a0(0);
        }
        b0(1);
        Z(4);
        this.w = context;
    }

    private void ensureLayoutState() {
        if (this.l == null) {
            this.l = new c();
        }
    }

    public static boolean q(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != i) {
                return false;
            }
            return true;
        } else if (size < i) {
            return false;
        } else {
            return true;
        }
    }

    private boolean shouldMeasureChild(View view, int i, int i2, RecyclerView.m mVar) {
        if (!view.isLayoutRequested() && isMeasurementCacheEnabled() && q(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) mVar).width) && q(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) mVar).height)) {
            return false;
        }
        return true;
    }

    public final boolean A(View view, int i) {
        if (!l() && this.f) {
            if (this.n.getEnd() - this.n.getDecoratedStart(view) > i) {
                return false;
            }
            return true;
        } else if (this.n.getDecoratedEnd(view) > i) {
            return false;
        } else {
            return true;
        }
    }

    public final void B() {
        this.h.clear();
        this.m.t();
        this.m.d = 0;
    }

    public final void C() {
        if (this.n != null) {
            return;
        }
        if (l()) {
            if (this.b == 0) {
                this.n = OrientationHelper.createHorizontalHelper(this);
                this.f231o = OrientationHelper.createVerticalHelper(this);
                return;
            }
            this.n = OrientationHelper.createVerticalHelper(this);
            this.f231o = OrientationHelper.createHorizontalHelper(this);
        } else if (this.b == 0) {
            this.n = OrientationHelper.createVerticalHelper(this);
            this.f231o = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.n = OrientationHelper.createHorizontalHelper(this);
            this.f231o = OrientationHelper.createVerticalHelper(this);
        }
    }

    public final int D(RecyclerView.s sVar, RecyclerView.x xVar, c cVar) {
        if (cVar.f != Integer.MIN_VALUE) {
            if (cVar.a < 0) {
                c.q(cVar, cVar.a);
            }
            U(sVar, cVar);
        }
        int i = cVar.a;
        int i2 = cVar.a;
        boolean l = l();
        int i3 = 0;
        while (true) {
            if ((i2 > 0 || this.l.b) && cVar.D(xVar, this.h)) {
                com.google.android.flexbox.a aVar = (com.google.android.flexbox.a) this.h.get(cVar.c);
                cVar.d = aVar.f232o;
                i3 += R(aVar, cVar);
                if (!l && this.f) {
                    c.d(cVar, aVar.a() * cVar.i);
                } else {
                    c.c(cVar, aVar.a() * cVar.i);
                }
                i2 -= aVar.a();
            }
        }
        c.i(cVar, i3);
        if (cVar.f != Integer.MIN_VALUE) {
            c.q(cVar, i3);
            if (cVar.a < 0) {
                c.q(cVar, cVar.a);
            }
            U(sVar, cVar);
        }
        return i - cVar.a;
    }

    public final View E(int i) {
        View J = J(0, getChildCount(), i);
        if (J == null) {
            return null;
        }
        int i2 = this.i.c[getPosition(J)];
        if (i2 == -1) {
            return null;
        }
        return F(J, (com.google.android.flexbox.a) this.h.get(i2));
    }

    public final View F(View view, com.google.android.flexbox.a aVar) {
        boolean l = l();
        int i = aVar.h;
        for (int i2 = 1; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (this.f && !l) {
                    if (this.n.getDecoratedEnd(view) >= this.n.getDecoratedEnd(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.n.getDecoratedStart(view) <= this.n.getDecoratedStart(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View G(int i) {
        View J = J(getChildCount() - 1, -1, i);
        if (J == null) {
            return null;
        }
        return H(J, (com.google.android.flexbox.a) this.h.get(this.i.c[getPosition(J)]));
    }

    public final View H(View view, com.google.android.flexbox.a aVar) {
        boolean l = l();
        int childCount = (getChildCount() - aVar.h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (this.f && !l) {
                    if (this.n.getDecoratedStart(view) <= this.n.getDecoratedStart(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.n.getDecoratedEnd(view) >= this.n.getDecoratedEnd(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View I(int i, int i2, boolean z) {
        int i3;
        if (i2 > i) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        while (i != i2) {
            View childAt = getChildAt(i);
            if (Q(childAt, z)) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    public final View J(int i, int i2, int i3) {
        int i4;
        int position;
        C();
        ensureLayoutState();
        int startAfterPadding = this.n.getStartAfterPadding();
        int endAfterPadding = this.n.getEndAfterPadding();
        if (i2 > i) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i3) {
                if (((RecyclerView.m) childAt.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.n.getDecoratedStart(childAt) >= startAfterPadding && this.n.getDecoratedEnd(childAt) <= endAfterPadding) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        if (view == null) {
            return view2;
        }
        return view;
    }

    public final int K(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).bottomMargin;
    }

    public final int L(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).leftMargin;
    }

    public final int M(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).rightMargin;
    }

    public final int N(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).topMargin;
    }

    public final int O(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        boolean z;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        C();
        int i2 = 1;
        this.l.j = true;
        if (!l() && this.f) {
            z = true;
        } else {
            z = false;
        }
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int abs = Math.abs(i);
        h0(i2, abs);
        int D = this.l.f + D(sVar, xVar, this.l);
        if (D < 0) {
            return 0;
        }
        if (z) {
            if (abs > D) {
                i = (-i2) * D;
            }
        } else if (abs > D) {
            i = i2 * D;
        }
        this.n.offsetChildren(-i);
        this.l.g = i;
        return i;
    }

    public final int P(int i) {
        int height;
        int height2;
        int i2;
        if (getChildCount() != 0 && i != 0) {
            C();
            boolean l = l();
            View view = this.x;
            if (l) {
                height = view.getWidth();
            } else {
                height = view.getHeight();
            }
            if (l) {
                height2 = getWidth();
            } else {
                height2 = getHeight();
            }
            if (getLayoutDirection() == 1) {
                int abs = Math.abs(i);
                if (i < 0) {
                    i2 = Math.min((height2 + this.m.d) - height, abs);
                } else if (this.m.d + i > 0) {
                    i2 = this.m.d;
                } else {
                    return i;
                }
            } else if (i > 0) {
                return Math.min((height2 - this.m.d) - height, i);
            } else {
                if (this.m.d + i < 0) {
                    i2 = this.m.d;
                } else {
                    return i;
                }
            }
            return -i2;
        }
        return 0;
    }

    public final boolean Q(View view, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int L = L(view);
        int N = N(view);
        int M = M(view);
        int K = K(view);
        if (paddingLeft <= L && width >= M) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (L < width && M < paddingLeft) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (paddingTop <= N && height >= K) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (N < height && K < paddingTop) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z) {
            if (z2 && z4) {
                return true;
            }
            return false;
        } else if (z3 && z5) {
            return true;
        } else {
            return false;
        }
    }

    public final int R(com.google.android.flexbox.a aVar, c cVar) {
        if (l()) {
            return S(aVar, cVar);
        }
        return T(aVar, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int S(com.google.android.flexbox.a r22, com.google.android.flexbox.FlexboxLayoutManager.c r23) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.S(com.google.android.flexbox.a, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int T(com.google.android.flexbox.a r26, com.google.android.flexbox.FlexboxLayoutManager.c r27) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.T(com.google.android.flexbox.a, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    public final void U(RecyclerView.s sVar, c cVar) {
        if (!cVar.j) {
            return;
        }
        if (cVar.i == -1) {
            V(sVar, cVar);
        } else {
            W(sVar, cVar);
        }
    }

    public final void V(RecyclerView.s sVar, c cVar) {
        int childCount;
        int i;
        View childAt;
        int i2;
        if (cVar.f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(childCount - 1)) == null || (i2 = this.i.c[getPosition(childAt)]) == -1) {
            return;
        }
        com.google.android.flexbox.a aVar = (com.google.android.flexbox.a) this.h.get(i2);
        int i3 = i;
        while (true) {
            if (i3 < 0) {
                break;
            }
            View childAt2 = getChildAt(i3);
            if (childAt2 != null) {
                if (!z(childAt2, cVar.f)) {
                    break;
                } else if (aVar.f232o != getPosition(childAt2)) {
                    continue;
                } else if (i2 <= 0) {
                    childCount = i3;
                    break;
                } else {
                    i2 += cVar.i;
                    aVar = (com.google.android.flexbox.a) this.h.get(i2);
                    childCount = i3;
                }
            }
            i3--;
        }
        recycleChildren(sVar, childCount, i);
    }

    public final void W(RecyclerView.s sVar, c cVar) {
        int childCount;
        View childAt;
        if (cVar.f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        int i = this.i.c[getPosition(childAt)];
        int i2 = -1;
        if (i == -1) {
            return;
        }
        com.google.android.flexbox.a aVar = (com.google.android.flexbox.a) this.h.get(i);
        int i3 = 0;
        while (true) {
            if (i3 >= childCount) {
                break;
            }
            View childAt2 = getChildAt(i3);
            if (childAt2 != null) {
                if (!A(childAt2, cVar.f)) {
                    break;
                } else if (aVar.p != getPosition(childAt2)) {
                    continue;
                } else if (i >= this.h.size() - 1) {
                    i2 = i3;
                    break;
                } else {
                    i += cVar.i;
                    aVar = (com.google.android.flexbox.a) this.h.get(i);
                    i2 = i3;
                }
            }
            i3++;
        }
        recycleChildren(sVar, 0, i2);
    }

    public final void X() {
        int widthMode;
        boolean z;
        if (l()) {
            widthMode = getHeightMode();
        } else {
            widthMode = getWidthMode();
        }
        c cVar = this.l;
        if (widthMode != 0 && widthMode != Integer.MIN_VALUE) {
            z = false;
        } else {
            z = true;
        }
        cVar.b = z;
    }

    public final void Y() {
        boolean z;
        boolean z2;
        boolean z3;
        int layoutDirection = getLayoutDirection();
        int i = this.a;
        boolean z4 = false;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.f = false;
                        this.g = false;
                        return;
                    }
                    if (layoutDirection == 1) {
                        z4 = true;
                    }
                    this.f = z4;
                    if (this.b == 2) {
                        this.f = !z4;
                    }
                    this.g = true;
                    return;
                }
                if (layoutDirection == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f = z3;
                if (this.b == 2) {
                    this.f = !z3;
                }
                this.g = false;
                return;
            }
            if (layoutDirection != 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f = z2;
            if (this.b == 2) {
                z4 = true;
            }
            this.g = z4;
            return;
        }
        if (layoutDirection == 1) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (this.b == 2) {
            z4 = true;
        }
        this.g = z4;
    }

    public void Z(int i) {
        int i2 = this.d;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                B();
            }
            this.d = i;
            requestLayout();
        }
    }

    @Override // o.en2
    public void a(View view, int i, int i2, com.google.android.flexbox.a aVar) {
        calculateItemDecorationsForChild(view, A);
        if (l()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            aVar.e += leftDecorationWidth;
            aVar.f += leftDecorationWidth;
            return;
        }
        int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
        aVar.e += topDecorationHeight;
        aVar.f += topDecorationHeight;
    }

    public void a0(int i) {
        if (this.a != i) {
            removeAllViews();
            this.a = i;
            this.n = null;
            this.f231o = null;
            B();
            requestLayout();
        }
    }

    @Override // o.en2
    public int b(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    public void b0(int i) {
        if (i != 2) {
            int i2 = this.b;
            if (i2 != i) {
                if (i2 == 0 || i == 0) {
                    removeAllViews();
                    B();
                }
                this.b = i;
                this.n = null;
                this.f231o = null;
                requestLayout();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    @Override // o.en2
    public View c(int i) {
        View view = (View) this.v.get(i);
        if (view != null) {
            return view;
        }
        return this.j.o(i);
    }

    public final boolean c0(RecyclerView.x xVar, b bVar) {
        View E;
        int startAfterPadding;
        if (getChildCount() == 0) {
            return false;
        }
        if (bVar.e) {
            E = G(xVar.b());
        } else {
            E = E(xVar.b());
        }
        if (E != null) {
            bVar.s(E);
            if (!xVar.e() && supportsPredictiveItemAnimations()) {
                if (this.n.getDecoratedStart(E) >= this.n.getEndAfterPadding() || this.n.getDecoratedEnd(E) < this.n.getStartAfterPadding()) {
                    if (bVar.e) {
                        startAfterPadding = this.n.getEndAfterPadding();
                    } else {
                        startAfterPadding = this.n.getStartAfterPadding();
                    }
                    bVar.c = startAfterPadding;
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        int i;
        if (this.b == 0) {
            return l();
        }
        if (l()) {
            int width = getWidth();
            View view = this.x;
            if (view != null) {
                i = view.getWidth();
            } else {
                i = 0;
            }
            if (width <= i) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        int i;
        if (this.b == 0) {
            return !l();
        }
        if (l()) {
            return true;
        }
        int height = getHeight();
        View view = this.x;
        if (view != null) {
            i = view.getHeight();
        } else {
            i = 0;
        }
        if (height > i) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.m mVar) {
        return mVar instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.x xVar) {
        return computeScrollExtent(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        return computeScrollOffset(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        return computeScrollRange(xVar);
    }

    public final int computeScrollExtent(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        int b2 = xVar.b();
        C();
        View E = E(b2);
        View G = G(b2);
        if (xVar.b() == 0 || E == null || G == null) {
            return 0;
        }
        return Math.min(this.n.getTotalSpace(), this.n.getDecoratedEnd(G) - this.n.getDecoratedStart(E));
    }

    public final int computeScrollOffset(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        int b2 = xVar.b();
        View E = E(b2);
        View G = G(b2);
        if (xVar.b() != 0 && E != null && G != null) {
            int position = getPosition(E);
            int position2 = getPosition(G);
            int abs = Math.abs(this.n.getDecoratedEnd(G) - this.n.getDecoratedStart(E));
            int[] iArr = this.i.c;
            int i = iArr[position];
            if (i != 0 && i != -1) {
                return Math.round((i * (abs / ((iArr[position2] - i) + 1))) + (this.n.getStartAfterPadding() - this.n.getDecoratedStart(E)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.x xVar) {
        if (getChildCount() == 0) {
            return 0;
        }
        int b2 = xVar.b();
        View E = E(b2);
        View G = G(b2);
        if (xVar.b() == 0 || E == null || G == null) {
            return 0;
        }
        int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.n.getDecoratedEnd(G) - this.n.getDecoratedStart(E)) / ((findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1)) * xVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public PointF computeScrollVectorForPosition(int i) {
        View childAt;
        int i2;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        if (i < getPosition(childAt)) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        if (l()) {
            return new PointF(0.0f, i2);
        }
        return new PointF(i2, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.x xVar) {
        return computeScrollExtent(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        return computeScrollOffset(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        return computeScrollRange(xVar);
    }

    @Override // o.en2
    public int d(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    public final boolean d0(RecyclerView.x xVar, b bVar, SavedState savedState) {
        int i;
        View childAt;
        int decoratedStart;
        boolean z = false;
        if (!xVar.e() && (i = this.q) != -1) {
            if (i >= 0 && i < xVar.b()) {
                bVar.a = this.q;
                bVar.b = this.i.c[bVar.a];
                SavedState savedState2 = this.p;
                if (savedState2 != null && savedState2.h(xVar.b())) {
                    bVar.c = this.n.getStartAfterPadding() + savedState.b;
                    bVar.g = true;
                    bVar.b = -1;
                    return true;
                } else if (this.r == Integer.MIN_VALUE) {
                    View findViewByPosition = findViewByPosition(this.q);
                    if (findViewByPosition != null) {
                        if (this.n.getDecoratedMeasurement(findViewByPosition) > this.n.getTotalSpace()) {
                            bVar.r();
                            return true;
                        } else if (this.n.getDecoratedStart(findViewByPosition) - this.n.getStartAfterPadding() < 0) {
                            bVar.c = this.n.getStartAfterPadding();
                            bVar.e = false;
                            return true;
                        } else if (this.n.getEndAfterPadding() - this.n.getDecoratedEnd(findViewByPosition) < 0) {
                            bVar.c = this.n.getEndAfterPadding();
                            bVar.e = true;
                            return true;
                        } else {
                            if (bVar.e) {
                                decoratedStart = this.n.getDecoratedEnd(findViewByPosition) + this.n.getTotalSpaceChange();
                            } else {
                                decoratedStart = this.n.getDecoratedStart(findViewByPosition);
                            }
                            bVar.c = decoratedStart;
                        }
                    } else {
                        if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                            if (this.q < getPosition(childAt)) {
                                z = true;
                            }
                            bVar.e = z;
                        }
                        bVar.r();
                    }
                    return true;
                } else {
                    if (l() || !this.f) {
                        bVar.c = this.n.getStartAfterPadding() + this.r;
                    } else {
                        bVar.c = this.r - this.n.getEndPadding();
                    }
                    return true;
                }
            }
            this.q = -1;
            this.r = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // o.en2
    public int e(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (l()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    public final void e0(RecyclerView.x xVar, b bVar) {
        if (!d0(xVar, bVar, this.p) && !c0(xVar, bVar)) {
            bVar.r();
            bVar.a = 0;
            bVar.b = 0;
        }
    }

    public final void f0(int i) {
        if (i >= findLastVisibleItemPosition()) {
            return;
        }
        int childCount = getChildCount();
        this.i.t(childCount);
        this.i.u(childCount);
        this.i.s(childCount);
        if (i >= this.i.c.length) {
            return;
        }
        this.y = i;
        View childClosestToStart = getChildClosestToStart();
        if (childClosestToStart == null) {
            return;
        }
        this.q = getPosition(childClosestToStart);
        if (!l() && this.f) {
            this.r = this.n.getDecoratedEnd(childClosestToStart) + this.n.getEndPadding();
        } else {
            this.r = this.n.getDecoratedStart(childClosestToStart) - this.n.getStartAfterPadding();
        }
    }

    public int findFirstVisibleItemPosition() {
        View I = I(0, getChildCount(), false);
        if (I == null) {
            return -1;
        }
        return getPosition(I);
    }

    public int findLastVisibleItemPosition() {
        View I = I(getChildCount() - 1, -1, false);
        if (I == null) {
            return -1;
        }
        return getPosition(I);
    }

    public final int fixLayoutEndGap(int i, RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int i2;
        int endAfterPadding;
        if (!l() && this.f) {
            int startAfterPadding = i - this.n.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            i2 = O(startAfterPadding, sVar, xVar);
        } else {
            int endAfterPadding2 = this.n.getEndAfterPadding() - i;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            i2 = -O(-endAfterPadding2, sVar, xVar);
        }
        int i3 = i + i2;
        if (z && (endAfterPadding = this.n.getEndAfterPadding() - i3) > 0) {
            this.n.offsetChildren(endAfterPadding);
            return endAfterPadding + i2;
        }
        return i2;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.s sVar, RecyclerView.x xVar, boolean z) {
        int i2;
        int startAfterPadding;
        if (!l() && this.f) {
            int endAfterPadding = this.n.getEndAfterPadding() - i;
            if (endAfterPadding <= 0) {
                return 0;
            }
            i2 = O(-endAfterPadding, sVar, xVar);
        } else {
            int startAfterPadding2 = i - this.n.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            i2 = -O(startAfterPadding2, sVar, xVar);
        }
        int i3 = i + i2;
        if (z && (startAfterPadding = i3 - this.n.getStartAfterPadding()) > 0) {
            this.n.offsetChildren(-startAfterPadding);
            return i2 - startAfterPadding;
        }
        return i2;
    }

    @Override // o.en2
    public void g(com.google.android.flexbox.a aVar) {
    }

    public final void g0(int i) {
        int i2;
        int i3;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z = false;
        if (l()) {
            int i4 = this.s;
            if (i4 != Integer.MIN_VALUE && i4 != width) {
                z = true;
            }
            i2 = this.l.b ? this.w.getResources().getDisplayMetrics().heightPixels : this.l.a;
        } else {
            int i5 = this.t;
            if (i5 != Integer.MIN_VALUE && i5 != height) {
                z = true;
            }
            if (!this.l.b) {
                i2 = this.l.a;
            } else {
                i2 = this.w.getResources().getDisplayMetrics().widthPixels;
            }
        }
        int i6 = i2;
        this.s = width;
        this.t = height;
        int i7 = this.y;
        if (i7 == -1 && (this.q != -1 || z)) {
            if (this.m.e) {
                return;
            }
            this.h.clear();
            this.z.a();
            if (l()) {
                this.i.e(this.z, makeMeasureSpec, makeMeasureSpec2, i6, this.m.a, this.h);
            } else {
                this.i.h(this.z, makeMeasureSpec, makeMeasureSpec2, i6, this.m.a, this.h);
            }
            this.h = this.z.a;
            this.i.p(makeMeasureSpec, makeMeasureSpec2);
            this.i.X();
            b bVar = this.m;
            bVar.b = this.i.c[bVar.a];
            this.l.c = this.m.b;
            return;
        }
        if (i7 == -1) {
            i3 = this.m.a;
        } else {
            i3 = Math.min(i7, this.m.a);
        }
        int i8 = i3;
        this.z.a();
        if (l()) {
            if (this.h.size() > 0) {
                this.i.j(this.h, i8);
                this.i.b(this.z, makeMeasureSpec, makeMeasureSpec2, i6, i8, this.m.a, this.h);
            } else {
                this.i.s(i);
                this.i.d(this.z, makeMeasureSpec, makeMeasureSpec2, i6, 0, this.h);
            }
        } else if (this.h.size() > 0) {
            this.i.j(this.h, i8);
            this.i.b(this.z, makeMeasureSpec2, makeMeasureSpec, i6, i8, this.m.a, this.h);
        } else {
            this.i.s(i);
            this.i.g(this.z, makeMeasureSpec, makeMeasureSpec2, i6, 0, this.h);
        }
        this.h = this.z.a;
        this.i.q(makeMeasureSpec, makeMeasureSpec2, i8);
        this.i.Y(i8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.m generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.m generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // o.en2
    public int getAlignContent() {
        return 5;
    }

    @Override // o.en2
    public int getAlignItems() {
        return this.d;
    }

    public final View getChildClosestToStart() {
        return getChildAt(0);
    }

    @Override // o.en2
    public int getFlexDirection() {
        return this.a;
    }

    @Override // o.en2
    public int getFlexItemCount() {
        return this.k.b();
    }

    @Override // o.en2
    public List getFlexLinesInternal() {
        return this.h;
    }

    @Override // o.en2
    public int getFlexWrap() {
        return this.b;
    }

    @Override // o.en2
    public int getLargestMainSize() {
        if (this.h.size() == 0) {
            return 0;
        }
        int size = this.h.size();
        int i = Integer.MIN_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            i = Math.max(i, ((com.google.android.flexbox.a) this.h.get(i2)).e);
        }
        return i;
    }

    @Override // o.en2
    public int getMaxLine() {
        return this.e;
    }

    @Override // o.en2
    public int getSumOfCrossSize() {
        int size = this.h.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((com.google.android.flexbox.a) this.h.get(i2)).g;
        }
        return i;
    }

    @Override // o.en2
    public View h(int i) {
        return c(i);
    }

    public final void h0(int i, int i2) {
        boolean z;
        int i3;
        this.l.i = i;
        boolean l = l();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        if (!l && this.f) {
            z = true;
        } else {
            z = false;
        }
        if (i == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            this.l.e = this.n.getDecoratedEnd(childAt);
            int position = getPosition(childAt);
            View H = H(childAt, (com.google.android.flexbox.a) this.h.get(this.i.c[position]));
            this.l.h = 1;
            c cVar = this.l;
            cVar.d = position + cVar.h;
            if (this.i.c.length <= this.l.d) {
                this.l.c = -1;
            } else {
                c cVar2 = this.l;
                cVar2.c = this.i.c[cVar2.d];
            }
            if (z) {
                this.l.e = this.n.getDecoratedStart(H);
                this.l.f = (-this.n.getDecoratedStart(H)) + this.n.getStartAfterPadding();
                c cVar3 = this.l;
                cVar3.f = Math.max(cVar3.f, 0);
            } else {
                this.l.e = this.n.getDecoratedEnd(H);
                this.l.f = this.n.getDecoratedEnd(H) - this.n.getEndAfterPadding();
            }
            if ((this.l.c == -1 || this.l.c > this.h.size() - 1) && this.l.d <= getFlexItemCount()) {
                int i4 = i2 - this.l.f;
                this.z.a();
                if (i4 > 0) {
                    if (l) {
                        this.i.d(this.z, makeMeasureSpec, makeMeasureSpec2, i4, this.l.d, this.h);
                    } else {
                        this.i.g(this.z, makeMeasureSpec, makeMeasureSpec2, i4, this.l.d, this.h);
                    }
                    this.i.q(makeMeasureSpec, makeMeasureSpec2, this.l.d);
                    this.i.Y(this.l.d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 == null) {
                return;
            }
            this.l.e = this.n.getDecoratedStart(childAt2);
            int position2 = getPosition(childAt2);
            View F = F(childAt2, (com.google.android.flexbox.a) this.h.get(this.i.c[position2]));
            this.l.h = 1;
            int i5 = this.i.c[position2];
            if (i5 == -1) {
                i5 = 0;
            }
            if (i5 <= 0) {
                this.l.d = -1;
            } else {
                this.l.d = position2 - ((com.google.android.flexbox.a) this.h.get(i5 - 1)).b();
            }
            c cVar4 = this.l;
            if (i5 > 0) {
                i3 = i5 - 1;
            } else {
                i3 = 0;
            }
            cVar4.c = i3;
            if (z) {
                this.l.e = this.n.getDecoratedEnd(F);
                this.l.f = this.n.getDecoratedEnd(F) - this.n.getEndAfterPadding();
                c cVar5 = this.l;
                cVar5.f = Math.max(cVar5.f, 0);
            } else {
                this.l.e = this.n.getDecoratedStart(F);
                this.l.f = (-this.n.getDecoratedStart(F)) + this.n.getStartAfterPadding();
            }
        }
        c cVar6 = this.l;
        cVar6.a = i2 - cVar6.f;
    }

    @Override // o.en2
    public void i(int i, View view) {
        this.v.put(i, view);
    }

    public final void i0(b bVar, boolean z, boolean z2) {
        if (!z2) {
            this.l.b = false;
        } else {
            X();
        }
        if (!l() && this.f) {
            this.l.a = bVar.c - getPaddingRight();
        } else {
            this.l.a = this.n.getEndAfterPadding() - bVar.c;
        }
        this.l.d = bVar.a;
        this.l.h = 1;
        this.l.i = 1;
        this.l.e = bVar.c;
        this.l.f = Integer.MIN_VALUE;
        this.l.c = bVar.b;
        if (z && this.h.size() > 1 && bVar.b >= 0 && bVar.b < this.h.size() - 1) {
            c.l(this.l);
            c.u(this.l, ((com.google.android.flexbox.a) this.h.get(bVar.b)).b());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // o.en2
    public int j(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (l()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    public final void j0(b bVar, boolean z, boolean z2) {
        if (!z2) {
            this.l.b = false;
        } else {
            X();
        }
        if (!l() && this.f) {
            this.l.a = (this.x.getWidth() - bVar.c) - this.n.getStartAfterPadding();
        } else {
            this.l.a = bVar.c - this.n.getStartAfterPadding();
        }
        this.l.d = bVar.a;
        this.l.h = 1;
        this.l.i = -1;
        this.l.e = bVar.c;
        this.l.f = Integer.MIN_VALUE;
        this.l.c = bVar.b;
        if (z && bVar.b > 0 && this.h.size() > bVar.b) {
            c.m(this.l);
            c.v(this.l, ((com.google.android.flexbox.a) this.h.get(bVar.b)).b());
        }
    }

    @Override // o.en2
    public boolean l() {
        int i = this.a;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.x = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.s sVar) {
        super.onDetachedFromWindow(recyclerView, sVar);
        if (this.u) {
            removeAndRecycleAllViews(sVar);
            sVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        f0(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        f0(Math.min(i, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        f0(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        f0(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        int i;
        int i2;
        this.j = sVar;
        this.k = xVar;
        int b2 = xVar.b();
        if (b2 == 0 && xVar.e()) {
            return;
        }
        Y();
        C();
        ensureLayoutState();
        this.i.t(b2);
        this.i.u(b2);
        this.i.s(b2);
        this.l.j = false;
        SavedState savedState = this.p;
        if (savedState != null && savedState.h(b2)) {
            this.q = this.p.a;
        }
        if (!this.m.f || this.q != -1 || this.p != null) {
            this.m.t();
            e0(xVar, this.m);
            this.m.f = true;
        }
        detachAndScrapAttachedViews(sVar);
        if (this.m.e) {
            j0(this.m, false, true);
        } else {
            i0(this.m, false, true);
        }
        g0(b2);
        D(sVar, xVar, this.l);
        if (this.m.e) {
            i2 = this.l.e;
            i0(this.m, true, false);
            D(sVar, xVar, this.l);
            i = this.l.e;
        } else {
            i = this.l.e;
            j0(this.m, true, false);
            D(sVar, xVar, this.l);
            i2 = this.l.e;
        }
        if (getChildCount() > 0) {
            if (this.m.e) {
                fixLayoutStartGap(i2 + fixLayoutEndGap(i, sVar, xVar, true), sVar, xVar, false);
            } else {
                fixLayoutEndGap(i + fixLayoutStartGap(i2, sVar, xVar, true), sVar, xVar, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.p = null;
        this.q = -1;
        this.r = Integer.MIN_VALUE;
        this.y = -1;
        this.m.t();
        this.v.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.p = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.p != null) {
            return new SavedState(this.p);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.i();
        } else {
            View childClosestToStart = getChildClosestToStart();
            savedState.a = getPosition(childClosestToStart);
            savedState.b = this.n.getDecoratedStart(childClosestToStart) - this.n.getStartAfterPadding();
        }
        return savedState;
    }

    public final void recycleChildren(RecyclerView.s sVar, int i, int i2) {
        while (i2 >= i) {
            removeAndRecycleViewAt(i2, sVar);
            i2--;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (l() && this.b != 0) {
            int P = P(i);
            b.l(this.m, P);
            this.f231o.offsetChildren(-P);
            return P;
        }
        int O = O(i, sVar, xVar);
        this.v.clear();
        return O;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        this.q = i;
        this.r = Integer.MIN_VALUE;
        SavedState savedState = this.p;
        if (savedState != null) {
            savedState.i();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (!l() && (this.b != 0 || l())) {
            int P = P(i);
            b.l(this.m, P);
            this.f231o.offsetChildren(-P);
            return P;
        }
        int O = O(i, sVar, xVar);
        this.v.clear();
        return O;
    }

    @Override // o.en2
    public void setFlexLines(List list) {
        this.h = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i) {
        m mVar = new m(recyclerView.getContext());
        mVar.p(i);
        startSmoothScroll(mVar);
    }

    public final boolean z(View view, int i) {
        if (!l() && this.f) {
            if (this.n.getDecoratedEnd(view) > i) {
                return false;
            }
            return true;
        } else if (this.n.getDecoratedStart(view) < this.n.getEnd() - i) {
            return false;
        } else {
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public int b;

        /* loaded from: classes2.dex */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final boolean h(int i) {
            int i2 = this.a;
            if (i2 >= 0 && i2 < i) {
                return true;
            }
            return false;
        }

        public final void i() {
            this.a = -1;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.a + ", mAnchorOffset=" + this.b + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
        }

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
        }

        public SavedState(SavedState savedState) {
            this.a = savedState.a;
            this.b = savedState.b;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        f0(i);
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends RecyclerView.m implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();
        public float e;
        public float f;
        public int g;
        public float h;
        public int i;
        public int j;
        public int k;
        public int l;
        public boolean m;

        /* loaded from: classes2.dex */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = ViewCompat.MEASURED_SIZE_MASK;
            this.l = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int U() {
            return this.k;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void d0(int i) {
            this.i = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int e0() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int g() {
            return this.g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int g0() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float k() {
            return this.f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int m() {
            return this.i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int o0() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int r() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int r0() {
            return this.j;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void t(int i) {
            this.j = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float u() {
            return this.e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int w0() {
            return this.l;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.e);
            parcel.writeFloat(this.f);
            parcel.writeInt(this.g);
            parcel.writeFloat(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        public float x() {
            return this.h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean y() {
            return this.m;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = ViewCompat.MEASURED_SIZE_MASK;
            this.l = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = ViewCompat.MEASURED_SIZE_MASK;
            this.l = ViewCompat.MEASURED_SIZE_MASK;
            this.e = parcel.readFloat();
            this.f = parcel.readFloat();
            this.g = parcel.readInt();
            this.h = parcel.readFloat();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
            this.l = parcel.readInt();
            this.m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }
}
