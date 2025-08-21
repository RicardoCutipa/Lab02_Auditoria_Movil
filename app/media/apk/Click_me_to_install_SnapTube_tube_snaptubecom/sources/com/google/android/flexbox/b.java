package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import o.en2;
import o.gi4;
import o.yz0;
/* loaded from: classes2.dex */
public class b {
    public final en2 a;
    public boolean[] b;
    public int[] c;
    public long[] d;
    public long[] e;

    /* renamed from: com.google.android.flexbox.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0228b {
        public List a;
        public int b;

        public void a() {
            this.a = null;
            this.b = 0;
        }
    }

    /* loaded from: classes2.dex */
    public static class c implements Comparable {
        public int a;
        public int b;

        public c() {
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(c cVar) {
            int i = this.b;
            int i2 = cVar.b;
            if (i != i2) {
                return i - i2;
            }
            return this.a - cVar.a;
        }

        public String toString() {
            return "Order{order=" + this.b + ", index=" + this.a + '}';
        }
    }

    public b(en2 en2Var) {
        this.a = en2Var;
    }

    public final int A(int i, FlexItem flexItem, int i2) {
        en2 en2Var = this.a;
        int b = en2Var.b(i, en2Var.getPaddingLeft() + this.a.getPaddingRight() + flexItem.g0() + flexItem.o0() + i2, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(b);
        if (size > flexItem.U()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.U(), View.MeasureSpec.getMode(b));
        }
        if (size < flexItem.m()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.m(), View.MeasureSpec.getMode(b));
        }
        return b;
    }

    public final int B(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.e0();
        }
        return flexItem.o0();
    }

    public final int C(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.o0();
        }
        return flexItem.e0();
    }

    public final int D(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.r();
        }
        return flexItem.g0();
    }

    public final int E(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.g0();
        }
        return flexItem.r();
    }

    public final int F(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getHeight();
        }
        return flexItem.getWidth();
    }

    public final int G(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getWidth();
        }
        return flexItem.getHeight();
    }

    public final int H(boolean z) {
        if (z) {
            return this.a.getPaddingBottom();
        }
        return this.a.getPaddingEnd();
    }

    public final int I(boolean z) {
        if (z) {
            return this.a.getPaddingEnd();
        }
        return this.a.getPaddingBottom();
    }

    public final int J(boolean z) {
        if (z) {
            return this.a.getPaddingTop();
        }
        return this.a.getPaddingStart();
    }

    public final int K(boolean z) {
        if (z) {
            return this.a.getPaddingStart();
        }
        return this.a.getPaddingTop();
    }

    public final int L(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    public final int M(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    public final boolean N(int i, int i2, com.google.android.flexbox.a aVar) {
        if (i == i2 - 1 && aVar.c() != 0) {
            return true;
        }
        return false;
    }

    public boolean O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View c2 = this.a.c(i);
            if (c2 != null && ((FlexItem) c2.getLayoutParams()).getOrder() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    public final boolean P(View view, int i, int i2, int i3, int i4, FlexItem flexItem, int i5, int i6, int i7) {
        if (this.a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.y()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.a.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int j = this.a.j(view, i5, i6);
        if (j > 0) {
            i4 += j;
        }
        if (i2 >= i3 + i4) {
            return false;
        }
        return true;
    }

    public void Q(View view, com.google.android.flexbox.a aVar, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.a.getAlignItems();
        if (flexItem.g() != -1) {
            alignItems = flexItem.g();
        }
        int i5 = aVar.g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3) {
                        if (alignItems != 4) {
                            return;
                        }
                    } else if (this.a.getFlexWrap() != 2) {
                        int max = Math.max(aVar.l - view.getBaseline(), flexItem.r());
                        view.layout(i, i2 + max, i3, i4 + max);
                        return;
                    } else {
                        int max2 = Math.max((aVar.l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.e0());
                        view.layout(i, i2 - max2, i3, i4 - max2);
                        return;
                    }
                } else {
                    int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.r()) - flexItem.e0()) / 2;
                    if (this.a.getFlexWrap() != 2) {
                        int i6 = i2 + measuredHeight;
                        view.layout(i, i6, i3, view.getMeasuredHeight() + i6);
                        return;
                    }
                    int i7 = i2 - measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                }
            } else if (this.a.getFlexWrap() != 2) {
                int i8 = i2 + i5;
                view.layout(i, (i8 - view.getMeasuredHeight()) - flexItem.e0(), i3, i8 - flexItem.e0());
                return;
            } else {
                view.layout(i, (i2 - i5) + view.getMeasuredHeight() + flexItem.r(), i3, (i4 - i5) + view.getMeasuredHeight() + flexItem.r());
                return;
            }
        }
        if (this.a.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.r(), i3, i4 + flexItem.r());
        } else {
            view.layout(i, i2 - flexItem.e0(), i3, i4 - flexItem.e0());
        }
    }

    public void R(View view, com.google.android.flexbox.a aVar, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.a.getAlignItems();
        if (flexItem.g() != -1) {
            alignItems = flexItem.g();
        }
        int i5 = aVar.g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3 && alignItems != 4) {
                        return;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int measuredWidth = (((i5 - view.getMeasuredWidth()) + gi4.b(marginLayoutParams)) - gi4.a(marginLayoutParams)) / 2;
                    if (!z) {
                        view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                        return;
                    } else {
                        view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                        return;
                    }
                }
            } else if (!z) {
                view.layout(((i + i5) - view.getMeasuredWidth()) - flexItem.o0(), i2, ((i3 + i5) - view.getMeasuredWidth()) - flexItem.o0(), i4);
                return;
            } else {
                view.layout((i - i5) + view.getMeasuredWidth() + flexItem.g0(), i2, (i3 - i5) + view.getMeasuredWidth() + flexItem.g0(), i4);
                return;
            }
        }
        if (!z) {
            view.layout(i + flexItem.g0(), i2, i3 + flexItem.g0(), i4);
        } else {
            view.layout(i - flexItem.o0(), i2, i3 - flexItem.o0(), i4);
        }
    }

    public long S(int i, int i2) {
        return (i & 4294967295L) | (i2 << 32);
    }

    public final void T(int i, int i2, com.google.android.flexbox.a aVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8 = aVar.e;
        float f = aVar.k;
        float f2 = 0.0f;
        if (f > 0.0f && i3 <= i8) {
            float f3 = (i8 - i3) / f;
            aVar.e = i4 + aVar.f;
            if (!z) {
                aVar.g = Integer.MIN_VALUE;
            }
            int i9 = 0;
            boolean z2 = false;
            int i10 = 0;
            float f4 = 0.0f;
            while (i9 < aVar.h) {
                int i11 = aVar.f232o + i9;
                View h = this.a.h(i11);
                if (h == null || h.getVisibility() == 8) {
                    i5 = i8;
                    i6 = i9;
                } else {
                    FlexItem flexItem = (FlexItem) h.getLayoutParams();
                    int flexDirection = this.a.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        i5 = i8;
                        int i12 = i9;
                        int measuredWidth = h.getMeasuredWidth();
                        long[] jArr = this.e;
                        if (jArr != null) {
                            measuredWidth = y(jArr[i11]);
                        }
                        int measuredHeight = h.getMeasuredHeight();
                        long[] jArr2 = this.e;
                        if (jArr2 != null) {
                            measuredHeight = x(jArr2[i11]);
                        }
                        if (!this.b[i11] && flexItem.k() > 0.0f) {
                            float k = measuredWidth - (flexItem.k() * f3);
                            i6 = i12;
                            if (i6 == aVar.h - 1) {
                                k += f4;
                                f4 = 0.0f;
                            }
                            int round = Math.round(k);
                            if (round < flexItem.m()) {
                                round = flexItem.m();
                                this.b[i11] = true;
                                aVar.k -= flexItem.k();
                                z2 = true;
                            } else {
                                f4 += k - round;
                                double d = f4;
                                if (d > 1.0d) {
                                    round++;
                                    f4 -= 1.0f;
                                } else if (d < -1.0d) {
                                    round--;
                                    f4 += 1.0f;
                                }
                            }
                            int z3 = z(i2, flexItem, aVar.m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            h.measure(makeMeasureSpec, z3);
                            int measuredWidth2 = h.getMeasuredWidth();
                            int measuredHeight2 = h.getMeasuredHeight();
                            Z(i11, makeMeasureSpec, z3, h);
                            this.a.i(i11, h);
                            measuredWidth = measuredWidth2;
                            measuredHeight = measuredHeight2;
                        } else {
                            i6 = i12;
                        }
                        int max = Math.max(i10, measuredHeight + flexItem.r() + flexItem.e0() + this.a.e(h));
                        aVar.e += measuredWidth + flexItem.g0() + flexItem.o0();
                        i7 = max;
                    } else {
                        int measuredHeight3 = h.getMeasuredHeight();
                        long[] jArr3 = this.e;
                        if (jArr3 != null) {
                            measuredHeight3 = x(jArr3[i11]);
                        }
                        int measuredWidth3 = h.getMeasuredWidth();
                        long[] jArr4 = this.e;
                        if (jArr4 != null) {
                            measuredWidth3 = y(jArr4[i11]);
                        }
                        if (!this.b[i11] && flexItem.k() > f2) {
                            float k2 = measuredHeight3 - (flexItem.k() * f3);
                            if (i9 == aVar.h - 1) {
                                k2 += f4;
                                f4 = 0.0f;
                            }
                            int round2 = Math.round(k2);
                            if (round2 < flexItem.r0()) {
                                round2 = flexItem.r0();
                                this.b[i11] = true;
                                aVar.k -= flexItem.k();
                                i5 = i8;
                                i6 = i9;
                                z2 = true;
                            } else {
                                f4 += k2 - round2;
                                i5 = i8;
                                i6 = i9;
                                double d2 = f4;
                                if (d2 > 1.0d) {
                                    round2++;
                                    f4 -= 1.0f;
                                } else if (d2 < -1.0d) {
                                    round2--;
                                    f4 += 1.0f;
                                }
                            }
                            int A = A(i, flexItem, aVar.m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            h.measure(A, makeMeasureSpec2);
                            measuredWidth3 = h.getMeasuredWidth();
                            int measuredHeight4 = h.getMeasuredHeight();
                            Z(i11, A, makeMeasureSpec2, h);
                            this.a.i(i11, h);
                            measuredHeight3 = measuredHeight4;
                        } else {
                            i5 = i8;
                            i6 = i9;
                        }
                        i7 = Math.max(i10, measuredWidth3 + flexItem.g0() + flexItem.o0() + this.a.e(h));
                        aVar.e += measuredHeight3 + flexItem.r() + flexItem.e0();
                    }
                    aVar.g = Math.max(aVar.g, i7);
                    i10 = i7;
                }
                i9 = i6 + 1;
                i8 = i5;
                f2 = 0.0f;
            }
            int i13 = i8;
            if (z2 && i13 != aVar.e) {
                T(i, i2, aVar, i3, i4, true);
            }
        }
    }

    public final int[] U(int i, List list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        Iterator it2 = list.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            c cVar = (c) it2.next();
            int i3 = cVar.a;
            iArr[i2] = i3;
            sparseIntArray.append(i3, cVar.b);
            i2++;
        }
        return iArr;
    }

    public final void V(View view, int i, int i2) {
        int measuredHeight;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i - flexItem.g0()) - flexItem.o0()) - this.a.e(view), flexItem.m()), flexItem.U());
        long[] jArr = this.e;
        if (jArr != null) {
            measuredHeight = x(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        Z(i2, makeMeasureSpec2, makeMeasureSpec, view);
        this.a.i(i2, view);
    }

    public final void W(View view, int i, int i2) {
        int measuredWidth;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i - flexItem.r()) - flexItem.e0()) - this.a.e(view), flexItem.r0()), flexItem.w0());
        long[] jArr = this.e;
        if (jArr != null) {
            measuredWidth = y(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        Z(i2, makeMeasureSpec, makeMeasureSpec2, view);
        this.a.i(i2, view);
    }

    public void X() {
        Y(0);
    }

    public void Y(int i) {
        int i2;
        View h;
        if (i >= this.a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.a.getFlexDirection();
        if (this.a.getAlignItems() == 4) {
            int[] iArr = this.c;
            if (iArr != null) {
                i2 = iArr[i];
            } else {
                i2 = 0;
            }
            List flexLinesInternal = this.a.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            while (i2 < size) {
                com.google.android.flexbox.a aVar = (com.google.android.flexbox.a) flexLinesInternal.get(i2);
                int i3 = aVar.h;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = aVar.f232o + i4;
                    if (i4 < this.a.getFlexItemCount() && (h = this.a.h(i5)) != null && h.getVisibility() != 8) {
                        FlexItem flexItem = (FlexItem) h.getLayoutParams();
                        if (flexItem.g() == -1 || flexItem.g() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                                }
                                V(h, aVar.g, i5);
                            } else {
                                W(h, aVar.g, i5);
                            }
                        }
                    }
                }
                i2++;
            }
            return;
        }
        for (com.google.android.flexbox.a aVar2 : this.a.getFlexLinesInternal()) {
            for (Integer num : aVar2.n) {
                View h2 = this.a.h(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                    }
                    V(h2, aVar2.g, num.intValue());
                } else {
                    W(h2, aVar2.g, num.intValue());
                }
            }
        }
    }

    public final void Z(int i, int i2, int i3, View view) {
        long[] jArr = this.d;
        if (jArr != null) {
            jArr[i] = S(i2, i3);
        }
        long[] jArr2 = this.e;
        if (jArr2 != null) {
            jArr2[i] = S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void a(List list, com.google.android.flexbox.a aVar, int i, int i2) {
        aVar.m = i2;
        this.a.g(aVar);
        aVar.p = i;
        list.add(aVar);
    }

    public void b(C0228b c0228b, int i, int i2, int i3, int i4, int i5, List list) {
        ArrayList arrayList;
        boolean z;
        int i6;
        C0228b c0228b2;
        int i7;
        int i8;
        int i9;
        List list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z2;
        boolean z3;
        int i16;
        int i17;
        int i18;
        com.google.android.flexbox.a aVar;
        int i19;
        int i20 = i;
        int i21 = i2;
        int i22 = i5;
        boolean l = this.a.l();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (list == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = list;
        }
        c0228b.a = arrayList;
        if (i22 == -1) {
            z = true;
        } else {
            z = false;
        }
        int K = K(l);
        int I = I(l);
        int J = J(l);
        int H = H(l);
        com.google.android.flexbox.a aVar2 = new com.google.android.flexbox.a();
        int i23 = i4;
        aVar2.f232o = i23;
        int i24 = I + K;
        aVar2.e = i24;
        int flexItemCount = this.a.getFlexItemCount();
        boolean z4 = z;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = Integer.MIN_VALUE;
        while (true) {
            if (i23 < flexItemCount) {
                View h = this.a.h(i23);
                if (h == null) {
                    if (N(i23, flexItemCount, aVar2)) {
                        a(arrayList, aVar2, i23, i25);
                    }
                } else if (h.getVisibility() == 8) {
                    aVar2.i++;
                    aVar2.h++;
                    if (N(i23, flexItemCount, aVar2)) {
                        a(arrayList, aVar2, i23, i25);
                    }
                } else {
                    if (h instanceof CompoundButton) {
                        v((CompoundButton) h);
                    }
                    FlexItem flexItem = (FlexItem) h.getLayoutParams();
                    int i29 = flexItemCount;
                    if (flexItem.g() == 4) {
                        aVar2.n.add(Integer.valueOf(i23));
                    }
                    int G = G(flexItem, l);
                    if (flexItem.x() != -1.0f && mode == 1073741824) {
                        G = Math.round(size * flexItem.x());
                    }
                    if (l) {
                        int b = this.a.b(i20, i24 + E(flexItem, true) + C(flexItem, true), G);
                        i7 = size;
                        i8 = mode;
                        int d = this.a.d(i21, J + H + D(flexItem, true) + B(flexItem, true) + i25, F(flexItem, true));
                        h.measure(b, d);
                        Z(i23, b, d, h);
                        i9 = b;
                    } else {
                        i7 = size;
                        i8 = mode;
                        int b2 = this.a.b(i21, J + H + D(flexItem, false) + B(flexItem, false) + i25, F(flexItem, false));
                        int d2 = this.a.d(i20, E(flexItem, false) + i24 + C(flexItem, false), G);
                        h.measure(b2, d2);
                        Z(i23, b2, d2, h);
                        i9 = d2;
                    }
                    this.a.i(i23, h);
                    i(h, i23);
                    i26 = View.combineMeasuredStates(i26, h.getMeasuredState());
                    int i30 = i25;
                    int i31 = i24;
                    com.google.android.flexbox.a aVar3 = aVar2;
                    int i32 = i23;
                    list2 = arrayList;
                    int i33 = i9;
                    if (P(h, i8, i7, aVar2.e, C(flexItem, l) + M(h, l) + E(flexItem, l), flexItem, i32, i27, arrayList.size())) {
                        i23 = i32;
                        if (aVar3.c() > 0) {
                            if (i23 > 0) {
                                i19 = i23 - 1;
                                aVar = aVar3;
                            } else {
                                aVar = aVar3;
                                i19 = 0;
                            }
                            a(list2, aVar, i19, i30);
                            i25 = aVar.g + i30;
                        } else {
                            i25 = i30;
                        }
                        if (l) {
                            if (flexItem.getHeight() == -1) {
                                en2 en2Var = this.a;
                                i10 = i2;
                                i13 = -1;
                                view = h;
                                view.measure(i33, en2Var.d(i10, en2Var.getPaddingTop() + this.a.getPaddingBottom() + flexItem.r() + flexItem.e0() + i25, flexItem.getHeight()));
                                i(view, i23);
                            } else {
                                i10 = i2;
                                view = h;
                                i13 = -1;
                            }
                        } else {
                            i10 = i2;
                            view = h;
                            i13 = -1;
                            if (flexItem.getWidth() == -1) {
                                en2 en2Var2 = this.a;
                                view.measure(en2Var2.b(i10, en2Var2.getPaddingLeft() + this.a.getPaddingRight() + flexItem.g0() + flexItem.o0() + i25, flexItem.getWidth()), i33);
                                i(view, i23);
                            }
                        }
                        aVar2 = new com.google.android.flexbox.a();
                        i12 = 1;
                        aVar2.h = 1;
                        i11 = i31;
                        aVar2.e = i11;
                        aVar2.f232o = i23;
                        i14 = 0;
                        i15 = Integer.MIN_VALUE;
                    } else {
                        i10 = i2;
                        i23 = i32;
                        view = h;
                        aVar2 = aVar3;
                        i11 = i31;
                        i12 = 1;
                        i13 = -1;
                        aVar2.h++;
                        i14 = i27 + 1;
                        i25 = i30;
                        i15 = i28;
                    }
                    boolean z5 = aVar2.q;
                    if (flexItem.u() != 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    aVar2.q = z5 | z2;
                    boolean z6 = aVar2.r;
                    if (flexItem.k() != 0.0f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    aVar2.r = z6 | z3;
                    int[] iArr = this.c;
                    if (iArr != null) {
                        iArr[i23] = list2.size();
                    }
                    aVar2.e += M(view, l) + E(flexItem, l) + C(flexItem, l);
                    aVar2.j += flexItem.u();
                    aVar2.k += flexItem.k();
                    this.a.a(view, i23, i14, aVar2);
                    int max = Math.max(i15, L(view, l) + D(flexItem, l) + B(flexItem, l) + this.a.e(view));
                    aVar2.g = Math.max(aVar2.g, max);
                    if (l) {
                        if (this.a.getFlexWrap() != 2) {
                            aVar2.l = Math.max(aVar2.l, view.getBaseline() + flexItem.r());
                        } else {
                            aVar2.l = Math.max(aVar2.l, (view.getMeasuredHeight() - view.getBaseline()) + flexItem.e0());
                        }
                    }
                    i16 = i29;
                    if (N(i23, i16, aVar2)) {
                        a(list2, aVar2, i23, i25);
                        i25 += aVar2.g;
                    }
                    i17 = i5;
                    if (i17 != i13 && list2.size() > 0 && ((com.google.android.flexbox.a) list2.get(list2.size() - i12)).p >= i17 && i23 >= i17 && !z4) {
                        i25 = -aVar2.a();
                        i18 = i3;
                        z4 = true;
                    } else {
                        i18 = i3;
                    }
                    if (i25 > i18 && z4) {
                        c0228b2 = c0228b;
                        i6 = i26;
                        break;
                    }
                    i27 = i14;
                    i28 = max;
                    i23++;
                    i20 = i;
                    flexItemCount = i16;
                    i21 = i10;
                    i24 = i11;
                    arrayList = list2;
                    size = i7;
                    mode = i8;
                    i22 = i17;
                }
                i7 = size;
                i8 = mode;
                i10 = i21;
                i17 = i22;
                i11 = i24;
                list2 = arrayList;
                i16 = flexItemCount;
                i23++;
                i20 = i;
                flexItemCount = i16;
                i21 = i10;
                i24 = i11;
                arrayList = list2;
                size = i7;
                mode = i8;
                i22 = i17;
            } else {
                i6 = i26;
                c0228b2 = c0228b;
                break;
            }
        }
        c0228b2.b = i6;
    }

    public void c(C0228b c0228b, int i, int i2) {
        b(c0228b, i, i2, Integer.MAX_VALUE, 0, -1, null);
    }

    public void d(C0228b c0228b, int i, int i2, int i3, int i4, List list) {
        b(c0228b, i, i2, i3, i4, -1, list);
    }

    public void e(C0228b c0228b, int i, int i2, int i3, int i4, List list) {
        b(c0228b, i, i2, i3, 0, i4, list);
    }

    public void f(C0228b c0228b, int i, int i2) {
        b(c0228b, i2, i, Integer.MAX_VALUE, 0, -1, null);
    }

    public void g(C0228b c0228b, int i, int i2, int i3, int i4, List list) {
        b(c0228b, i2, i, i3, i4, -1, list);
    }

    public void h(C0228b c0228b, int i, int i2, int i3, int i4, List list) {
        b(c0228b, i2, i, i3, 0, i4, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.m()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.m()
        L19:
            r3 = 1
            goto L27
        L1b:
            int r3 = r0.U()
            if (r1 <= r3) goto L26
            int r1 = r0.U()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.r0()
            if (r2 >= r5) goto L32
            int r2 = r0.r0()
            goto L3e
        L32:
            int r5 = r0.w0()
            if (r2 <= r5) goto L3d
            int r2 = r0.w0()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.Z(r8, r1, r0, r7)
            o.en2 r0 = r6.a
            r0.i(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.b.i(android.view.View, int):void");
    }

    public void j(List list, int i) {
        int i2 = this.c[i];
        if (i2 == -1) {
            i2 = 0;
        }
        if (list.size() > i2) {
            list.subList(i2, list.size()).clear();
        }
        int[] iArr = this.c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.d;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    public final List k(List list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.a aVar = new com.google.android.flexbox.a();
        aVar.g = (i - i2) / 2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == 0) {
                arrayList.add(aVar);
            }
            arrayList.add((com.google.android.flexbox.a) list.get(i3));
            if (i3 == list.size() - 1) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public final List l(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            c cVar = new c();
            cVar.b = ((FlexItem) this.a.c(i2).getLayoutParams()).getOrder();
            cVar.a = i2;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public int[] m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.a.getFlexItemCount();
        return U(flexItemCount, l(flexItemCount), sparseIntArray);
    }

    public int[] n(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.a.getFlexItemCount();
        List l = l(flexItemCount);
        c cVar = new c();
        if (view != null && (layoutParams instanceof FlexItem)) {
            cVar.b = ((FlexItem) layoutParams).getOrder();
        } else {
            cVar.b = 1;
        }
        if (i != -1 && i != flexItemCount) {
            if (i < this.a.getFlexItemCount()) {
                cVar.a = i;
                while (i < flexItemCount) {
                    ((c) l.get(i)).a++;
                    i++;
                }
            } else {
                cVar.a = flexItemCount;
            }
        } else {
            cVar.a = flexItemCount;
        }
        l.add(cVar);
        return U(flexItemCount + 1, l, sparseIntArray);
    }

    public void o(int i, int i2, int i3) {
        int i4;
        int i5;
        int flexDirection = this.a.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            i4 = View.MeasureSpec.getMode(i);
            i5 = View.MeasureSpec.getSize(i);
        } else {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            i4 = mode;
            i5 = size;
        }
        List<com.google.android.flexbox.a> flexLinesInternal = this.a.getFlexLinesInternal();
        if (i4 == 1073741824) {
            int sumOfCrossSize = this.a.getSumOfCrossSize() + i3;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                ((com.google.android.flexbox.a) flexLinesInternal.get(0)).g = i5 - i3;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.a.getAlignContent();
                if (alignContent != 1) {
                    if (alignContent != 2) {
                        if (alignContent != 3) {
                            if (alignContent != 4) {
                                if (alignContent == 5 && sumOfCrossSize < i5) {
                                    float size2 = (i5 - sumOfCrossSize) / flexLinesInternal.size();
                                    int size3 = flexLinesInternal.size();
                                    float f = 0.0f;
                                    while (i6 < size3) {
                                        com.google.android.flexbox.a aVar = (com.google.android.flexbox.a) flexLinesInternal.get(i6);
                                        float f2 = aVar.g + size2;
                                        if (i6 == flexLinesInternal.size() - 1) {
                                            f2 += f;
                                            f = 0.0f;
                                        }
                                        int round = Math.round(f2);
                                        f += f2 - round;
                                        if (f > 1.0f) {
                                            round++;
                                            f -= 1.0f;
                                        } else if (f < -1.0f) {
                                            round--;
                                            f += 1.0f;
                                        }
                                        aVar.g = round;
                                        i6++;
                                    }
                                    return;
                                }
                                return;
                            } else if (sumOfCrossSize >= i5) {
                                this.a.setFlexLines(k(flexLinesInternal, i5, sumOfCrossSize));
                                return;
                            } else {
                                int size4 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                                ArrayList arrayList = new ArrayList();
                                com.google.android.flexbox.a aVar2 = new com.google.android.flexbox.a();
                                aVar2.g = size4;
                                for (com.google.android.flexbox.a aVar3 : flexLinesInternal) {
                                    arrayList.add(aVar2);
                                    arrayList.add(aVar3);
                                    arrayList.add(aVar2);
                                }
                                this.a.setFlexLines(arrayList);
                                return;
                            }
                        } else if (sumOfCrossSize < i5) {
                            float size5 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                            ArrayList arrayList2 = new ArrayList();
                            int size6 = flexLinesInternal.size();
                            float f3 = 0.0f;
                            while (i6 < size6) {
                                arrayList2.add((com.google.android.flexbox.a) flexLinesInternal.get(i6));
                                if (i6 != flexLinesInternal.size() - 1) {
                                    com.google.android.flexbox.a aVar4 = new com.google.android.flexbox.a();
                                    if (i6 == flexLinesInternal.size() - 2) {
                                        aVar4.g = Math.round(f3 + size5);
                                        f3 = 0.0f;
                                    } else {
                                        aVar4.g = Math.round(size5);
                                    }
                                    int i7 = aVar4.g;
                                    f3 += size5 - i7;
                                    if (f3 > 1.0f) {
                                        aVar4.g = i7 + 1;
                                        f3 -= 1.0f;
                                    } else if (f3 < -1.0f) {
                                        aVar4.g = i7 - 1;
                                        f3 += 1.0f;
                                    }
                                    arrayList2.add(aVar4);
                                }
                                i6++;
                            }
                            this.a.setFlexLines(arrayList2);
                            return;
                        } else {
                            return;
                        }
                    }
                    this.a.setFlexLines(k(flexLinesInternal, i5, sumOfCrossSize));
                    return;
                }
                int i8 = i5 - sumOfCrossSize;
                com.google.android.flexbox.a aVar5 = new com.google.android.flexbox.a();
                aVar5.g = i8;
                flexLinesInternal.add(0, aVar5);
            }
        }
    }

    public void p(int i, int i2) {
        q(i, i2, 0);
    }

    public void q(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i4;
        r(this.a.getFlexItemCount());
        if (i3 >= this.a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.a.getFlexDirection();
        int flexDirection2 = this.a.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = this.a.getLargestMainSize();
            }
            paddingLeft = this.a.getPaddingTop();
            paddingRight = this.a.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.a.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.a.getPaddingLeft();
            paddingRight = this.a.getPaddingRight();
        }
        int i5 = paddingLeft + paddingRight;
        int[] iArr = this.c;
        if (iArr != null) {
            i4 = iArr[i3];
        } else {
            i4 = 0;
        }
        List flexLinesInternal = this.a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i4 < size2) {
            com.google.android.flexbox.a aVar = (com.google.android.flexbox.a) flexLinesInternal.get(i4);
            int i6 = aVar.e;
            if (i6 < size && aVar.q) {
                w(i, i2, aVar, size, i5, false);
            } else if (i6 > size && aVar.r) {
                T(i, i2, aVar, size, i5, false);
            }
            i4++;
        }
    }

    public final void r(int i) {
        boolean[] zArr = this.b;
        if (zArr == null) {
            this.b = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.b = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public void s(int i) {
        int[] iArr = this.c;
        if (iArr == null) {
            this.c = new int[Math.max(i, 10)];
        } else if (iArr.length < i) {
            this.c = Arrays.copyOf(this.c, Math.max(iArr.length * 2, i));
        }
    }

    public void t(int i) {
        long[] jArr = this.d;
        if (jArr == null) {
            this.d = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.d = Arrays.copyOf(this.d, Math.max(jArr.length * 2, i));
        }
    }

    public void u(int i) {
        long[] jArr = this.e;
        if (jArr == null) {
            this.e = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.e = Arrays.copyOf(this.e, Math.max(jArr.length * 2, i));
        }
    }

    public final void v(CompoundButton compoundButton) {
        int minimumWidth;
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int m = flexItem.m();
        int r0 = flexItem.r0();
        Drawable a2 = yz0.a(compoundButton);
        int i = 0;
        if (a2 == null) {
            minimumWidth = 0;
        } else {
            minimumWidth = a2.getMinimumWidth();
        }
        if (a2 != null) {
            i = a2.getMinimumHeight();
        }
        if (m == -1) {
            m = minimumWidth;
        }
        flexItem.d0(m);
        if (r0 == -1) {
            r0 = i;
        }
        flexItem.t(r0);
    }

    public final void w(int i, int i2, com.google.android.flexbox.a aVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        double d;
        int i8;
        double d2;
        float f = aVar.j;
        float f2 = 0.0f;
        if (f > 0.0f && i3 >= (i5 = aVar.e)) {
            float f3 = (i3 - i5) / f;
            aVar.e = i4 + aVar.f;
            if (!z) {
                aVar.g = Integer.MIN_VALUE;
            }
            int i9 = 0;
            boolean z2 = false;
            int i10 = 0;
            float f4 = 0.0f;
            while (i9 < aVar.h) {
                int i11 = aVar.f232o + i9;
                View h = this.a.h(i11);
                if (h == null || h.getVisibility() == 8) {
                    i6 = i5;
                } else {
                    FlexItem flexItem = (FlexItem) h.getLayoutParams();
                    int flexDirection = this.a.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        int i12 = i5;
                        int measuredWidth = h.getMeasuredWidth();
                        long[] jArr = this.e;
                        if (jArr != null) {
                            measuredWidth = y(jArr[i11]);
                        }
                        int measuredHeight = h.getMeasuredHeight();
                        long[] jArr2 = this.e;
                        i6 = i12;
                        if (jArr2 != null) {
                            measuredHeight = x(jArr2[i11]);
                        }
                        if (!this.b[i11] && flexItem.u() > 0.0f) {
                            float u = measuredWidth + (flexItem.u() * f3);
                            if (i9 == aVar.h - 1) {
                                u += f4;
                                f4 = 0.0f;
                            }
                            int round = Math.round(u);
                            if (round > flexItem.U()) {
                                round = flexItem.U();
                                this.b[i11] = true;
                                aVar.j -= flexItem.u();
                                z2 = true;
                            } else {
                                f4 += u - round;
                                double d3 = f4;
                                if (d3 > 1.0d) {
                                    round++;
                                    d = d3 - 1.0d;
                                } else if (d3 < -1.0d) {
                                    round--;
                                    d = d3 + 1.0d;
                                }
                                f4 = (float) d;
                            }
                            int z3 = z(i2, flexItem, aVar.m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            h.measure(makeMeasureSpec, z3);
                            int measuredWidth2 = h.getMeasuredWidth();
                            int measuredHeight2 = h.getMeasuredHeight();
                            Z(i11, makeMeasureSpec, z3, h);
                            this.a.i(i11, h);
                            measuredWidth = measuredWidth2;
                            measuredHeight = measuredHeight2;
                        }
                        int max = Math.max(i10, measuredHeight + flexItem.r() + flexItem.e0() + this.a.e(h));
                        aVar.e += measuredWidth + flexItem.g0() + flexItem.o0();
                        i7 = max;
                    } else {
                        int measuredHeight3 = h.getMeasuredHeight();
                        long[] jArr3 = this.e;
                        if (jArr3 != null) {
                            measuredHeight3 = x(jArr3[i11]);
                        }
                        int measuredWidth3 = h.getMeasuredWidth();
                        long[] jArr4 = this.e;
                        if (jArr4 != null) {
                            measuredWidth3 = y(jArr4[i11]);
                        }
                        if (!this.b[i11] && flexItem.u() > f2) {
                            float u2 = measuredHeight3 + (flexItem.u() * f3);
                            if (i9 == aVar.h - 1) {
                                u2 += f4;
                                f4 = 0.0f;
                            }
                            int round2 = Math.round(u2);
                            if (round2 > flexItem.w0()) {
                                round2 = flexItem.w0();
                                this.b[i11] = true;
                                aVar.j -= flexItem.u();
                                i8 = i5;
                                z2 = true;
                            } else {
                                f4 += u2 - round2;
                                i8 = i5;
                                double d4 = f4;
                                if (d4 > 1.0d) {
                                    round2++;
                                    d2 = d4 - 1.0d;
                                } else if (d4 < -1.0d) {
                                    round2--;
                                    d2 = d4 + 1.0d;
                                }
                                f4 = (float) d2;
                            }
                            int A = A(i, flexItem, aVar.m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            h.measure(A, makeMeasureSpec2);
                            measuredWidth3 = h.getMeasuredWidth();
                            int measuredHeight4 = h.getMeasuredHeight();
                            Z(i11, A, makeMeasureSpec2, h);
                            this.a.i(i11, h);
                            measuredHeight3 = measuredHeight4;
                        } else {
                            i8 = i5;
                        }
                        i7 = Math.max(i10, measuredWidth3 + flexItem.g0() + flexItem.o0() + this.a.e(h));
                        aVar.e += measuredHeight3 + flexItem.r() + flexItem.e0();
                        i6 = i8;
                    }
                    aVar.g = Math.max(aVar.g, i7);
                    i10 = i7;
                }
                i9++;
                i5 = i6;
                f2 = 0.0f;
            }
            int i13 = i5;
            if (z2 && i13 != aVar.e) {
                w(i, i2, aVar, i3, i4, true);
            }
        }
    }

    public int x(long j) {
        return (int) (j >> 32);
    }

    public int y(long j) {
        return (int) j;
    }

    public final int z(int i, FlexItem flexItem, int i2) {
        en2 en2Var = this.a;
        int d = en2Var.d(i, en2Var.getPaddingTop() + this.a.getPaddingBottom() + flexItem.r() + flexItem.e0() + i2, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(d);
        if (size > flexItem.w0()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.w0(), View.MeasureSpec.getMode(d));
        }
        if (size < flexItem.r0()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.r0(), View.MeasureSpec.getMode(d));
        }
        return d;
    }
}
