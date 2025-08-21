package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;
/* loaded from: classes.dex */
public class e extends i {
    public ConstraintWidget[] F1;
    public int i1 = -1;
    public int j1 = -1;
    public int k1 = -1;
    public int l1 = -1;
    public int m1 = -1;
    public int n1 = -1;
    public float o1 = 0.5f;
    public float p1 = 0.5f;
    public float q1 = 0.5f;
    public float r1 = 0.5f;
    public float s1 = 0.5f;
    public float t1 = 0.5f;
    public int u1 = 0;
    public int v1 = 0;
    public int w1 = 2;
    public int x1 = 2;
    public int y1 = 0;
    public int z1 = -1;
    public int A1 = 0;
    public ArrayList B1 = new ArrayList();
    public ConstraintWidget[] C1 = null;
    public ConstraintWidget[] D1 = null;
    public int[] E1 = null;
    public int G1 = 0;

    /* loaded from: classes.dex */
    public class a {
        public int a;
        public ConstraintAnchor d;
        public ConstraintAnchor e;
        public ConstraintAnchor f;
        public ConstraintAnchor g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int q;
        public ConstraintWidget b = null;
        public int c = 0;
        public int l = 0;
        public int m = 0;
        public int n = 0;

        /* renamed from: o  reason: collision with root package name */
        public int f21o = 0;
        public int p = 0;

        public a(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2) {
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.q = 0;
            this.a = i;
            this.d = constraintAnchor;
            this.e = constraintAnchor2;
            this.f = constraintAnchor3;
            this.g = constraintAnchor4;
            this.h = e.this.w1();
            this.i = e.this.y1();
            this.j = e.this.x1();
            this.k = e.this.v1();
            this.q = i2;
        }

        public void b(ConstraintWidget constraintWidget) {
            int i = 0;
            if (this.a == 0) {
                int i2 = e.this.i2(constraintWidget, this.q);
                if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.p++;
                    i2 = 0;
                }
                int i3 = e.this.u1;
                if (constraintWidget.U() != 8) {
                    i = i3;
                }
                this.l += i2 + i;
                int h2 = e.this.h2(constraintWidget, this.q);
                if (this.b == null || this.c < h2) {
                    this.b = constraintWidget;
                    this.c = h2;
                    this.m = h2;
                }
            } else {
                int i22 = e.this.i2(constraintWidget, this.q);
                int h22 = e.this.h2(constraintWidget, this.q);
                if (constraintWidget.S() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.p++;
                    h22 = 0;
                }
                int i4 = e.this.v1;
                if (constraintWidget.U() != 8) {
                    i = i4;
                }
                this.m += h22 + i;
                if (this.b == null || this.c < i22) {
                    this.b = constraintWidget;
                    this.c = i22;
                    this.l = i22;
                }
            }
            this.f21o++;
        }

        public void c() {
            this.c = 0;
            this.b = null;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            this.f21o = 0;
            this.p = 0;
        }

        public void d(boolean z, int i, boolean z2) {
            boolean z3;
            ConstraintWidget constraintWidget;
            int i2;
            float f;
            float f2;
            int i3;
            int i4;
            int i5 = this.f21o;
            for (int i6 = 0; i6 < i5 && this.n + i6 < e.this.G1; i6++) {
                ConstraintWidget constraintWidget2 = e.this.F1[this.n + i6];
                if (constraintWidget2 != null) {
                    constraintWidget2.u0();
                }
            }
            if (i5 != 0 && this.b != null) {
                if (z2 && i == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i7 = -1;
                int i8 = -1;
                for (int i9 = 0; i9 < i5; i9++) {
                    if (z) {
                        i4 = (i5 - 1) - i9;
                    } else {
                        i4 = i9;
                    }
                    if (this.n + i4 >= e.this.G1) {
                        break;
                    }
                    if (e.this.F1[this.n + i4].U() == 0) {
                        if (i7 == -1) {
                            i7 = i9;
                        }
                        i8 = i9;
                    }
                }
                ConstraintWidget constraintWidget3 = null;
                if (this.a == 0) {
                    ConstraintWidget constraintWidget4 = this.b;
                    constraintWidget4.b1(e.this.j1);
                    int i10 = this.i;
                    if (i > 0) {
                        i10 += e.this.v1;
                    }
                    constraintWidget4.Q.a(this.e, i10);
                    if (z2) {
                        constraintWidget4.S.a(this.g, this.k);
                    }
                    if (i > 0) {
                        this.e.d.S.a(constraintWidget4.Q, 0);
                    }
                    if (e.this.x1 == 3 && !constraintWidget4.Y()) {
                        for (int i11 = 0; i11 < i5; i11++) {
                            if (z) {
                                i3 = (i5 - 1) - i11;
                            } else {
                                i3 = i11;
                            }
                            if (this.n + i3 >= e.this.G1) {
                                break;
                            }
                            constraintWidget = e.this.F1[this.n + i3];
                            if (constraintWidget.Y()) {
                                break;
                            }
                        }
                    }
                    constraintWidget = constraintWidget4;
                    int i12 = 0;
                    while (i12 < i5) {
                        if (z) {
                            i2 = (i5 - 1) - i12;
                        } else {
                            i2 = i12;
                        }
                        if (this.n + i2 < e.this.G1) {
                            ConstraintWidget constraintWidget5 = e.this.F1[this.n + i2];
                            if (i12 == 0) {
                                constraintWidget5.l(constraintWidget5.P, this.d, this.h);
                            }
                            if (i2 == 0) {
                                int i13 = e.this.i1;
                                float f3 = e.this.o1;
                                if (z) {
                                    f3 = 1.0f - f3;
                                }
                                if (this.n == 0 && e.this.k1 != -1) {
                                    i13 = e.this.k1;
                                    if (z) {
                                        f2 = e.this.q1;
                                        f = 1.0f - f2;
                                        f3 = f;
                                    } else {
                                        f = e.this.q1;
                                        f3 = f;
                                    }
                                } else if (z2 && e.this.m1 != -1) {
                                    i13 = e.this.m1;
                                    if (z) {
                                        f2 = e.this.s1;
                                        f = 1.0f - f2;
                                        f3 = f;
                                    } else {
                                        f = e.this.s1;
                                        f3 = f;
                                    }
                                }
                                constraintWidget5.K0(i13);
                                constraintWidget5.J0(f3);
                            }
                            if (i12 == i5 - 1) {
                                constraintWidget5.l(constraintWidget5.R, this.f, this.j);
                            }
                            if (constraintWidget3 != null) {
                                constraintWidget5.P.a(constraintWidget3.R, e.this.u1);
                                if (i12 == i7) {
                                    constraintWidget5.P.u(this.h);
                                }
                                constraintWidget3.R.a(constraintWidget5.P, 0);
                                if (i12 == i8 + 1) {
                                    constraintWidget3.R.u(this.j);
                                }
                            }
                            if (constraintWidget5 != constraintWidget4) {
                                if (e.this.x1 != 3 || !constraintWidget.Y() || constraintWidget5 == constraintWidget || !constraintWidget5.Y()) {
                                    int i14 = e.this.x1;
                                    if (i14 != 0) {
                                        if (i14 != 1) {
                                            if (z3) {
                                                constraintWidget5.Q.a(this.e, this.i);
                                                constraintWidget5.S.a(this.g, this.k);
                                            } else {
                                                constraintWidget5.Q.a(constraintWidget4.Q, 0);
                                                constraintWidget5.S.a(constraintWidget4.S, 0);
                                            }
                                        } else {
                                            constraintWidget5.S.a(constraintWidget4.S, 0);
                                        }
                                    } else {
                                        constraintWidget5.Q.a(constraintWidget4.Q, 0);
                                    }
                                } else {
                                    constraintWidget5.T.a(constraintWidget.T, 0);
                                }
                            }
                            i12++;
                            constraintWidget3 = constraintWidget5;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                ConstraintWidget constraintWidget6 = this.b;
                constraintWidget6.K0(e.this.i1);
                int i15 = this.h;
                if (i > 0) {
                    i15 += e.this.u1;
                }
                if (z) {
                    constraintWidget6.R.a(this.f, i15);
                    if (z2) {
                        constraintWidget6.P.a(this.d, this.j);
                    }
                    if (i > 0) {
                        this.f.d.P.a(constraintWidget6.R, 0);
                    }
                } else {
                    constraintWidget6.P.a(this.d, i15);
                    if (z2) {
                        constraintWidget6.R.a(this.f, this.j);
                    }
                    if (i > 0) {
                        this.d.d.R.a(constraintWidget6.P, 0);
                    }
                }
                int i16 = 0;
                while (i16 < i5 && this.n + i16 < e.this.G1) {
                    ConstraintWidget constraintWidget7 = e.this.F1[this.n + i16];
                    if (i16 == 0) {
                        constraintWidget7.l(constraintWidget7.Q, this.e, this.i);
                        int i17 = e.this.j1;
                        float f4 = e.this.p1;
                        if (this.n == 0 && e.this.l1 != -1) {
                            i17 = e.this.l1;
                            f4 = e.this.r1;
                        } else if (z2 && e.this.n1 != -1) {
                            i17 = e.this.n1;
                            f4 = e.this.t1;
                        }
                        constraintWidget7.b1(i17);
                        constraintWidget7.a1(f4);
                    }
                    if (i16 == i5 - 1) {
                        constraintWidget7.l(constraintWidget7.S, this.g, this.k);
                    }
                    if (constraintWidget3 != null) {
                        constraintWidget7.Q.a(constraintWidget3.S, e.this.v1);
                        if (i16 == i7) {
                            constraintWidget7.Q.u(this.i);
                        }
                        constraintWidget3.S.a(constraintWidget7.Q, 0);
                        if (i16 == i8 + 1) {
                            constraintWidget3.S.u(this.k);
                        }
                    }
                    if (constraintWidget7 != constraintWidget6) {
                        if (z) {
                            int i18 = e.this.w1;
                            if (i18 != 0) {
                                if (i18 != 1) {
                                    if (i18 == 2) {
                                        constraintWidget7.P.a(constraintWidget6.P, 0);
                                        constraintWidget7.R.a(constraintWidget6.R, 0);
                                    }
                                } else {
                                    constraintWidget7.P.a(constraintWidget6.P, 0);
                                }
                            } else {
                                constraintWidget7.R.a(constraintWidget6.R, 0);
                            }
                        } else {
                            int i19 = e.this.w1;
                            if (i19 != 0) {
                                if (i19 != 1) {
                                    if (i19 == 2) {
                                        if (z3) {
                                            constraintWidget7.P.a(this.d, this.h);
                                            constraintWidget7.R.a(this.f, this.j);
                                        } else {
                                            constraintWidget7.P.a(constraintWidget6.P, 0);
                                            constraintWidget7.R.a(constraintWidget6.R, 0);
                                        }
                                    }
                                } else {
                                    constraintWidget7.R.a(constraintWidget6.R, 0);
                                }
                            } else {
                                constraintWidget7.P.a(constraintWidget6.P, 0);
                            }
                            i16++;
                            constraintWidget3 = constraintWidget7;
                        }
                    }
                    i16++;
                    constraintWidget3 = constraintWidget7;
                }
            }
        }

        public int e() {
            if (this.a == 1) {
                return this.m - e.this.v1;
            }
            return this.m;
        }

        public int f() {
            if (this.a == 0) {
                return this.l - e.this.u1;
            }
            return this.l;
        }

        public void g(int i) {
            int i2 = this.p;
            if (i2 == 0) {
                return;
            }
            int i3 = this.f21o;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3 && this.n + i5 < e.this.G1; i5++) {
                ConstraintWidget constraintWidget = e.this.F1[this.n + i5];
                if (this.a == 0) {
                    if (constraintWidget != null && constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.v == 0) {
                        e.this.A1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i4, constraintWidget.S(), constraintWidget.z());
                    }
                } else if (constraintWidget != null && constraintWidget.S() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.w == 0) {
                    e.this.A1(constraintWidget, constraintWidget.C(), constraintWidget.V(), ConstraintWidget.DimensionBehaviour.FIXED, i4);
                }
            }
            h();
        }

        public final void h() {
            this.l = 0;
            this.m = 0;
            this.b = null;
            this.c = 0;
            int i = this.f21o;
            for (int i2 = 0; i2 < i && this.n + i2 < e.this.G1; i2++) {
                ConstraintWidget constraintWidget = e.this.F1[this.n + i2];
                if (this.a != 0) {
                    int i22 = e.this.i2(constraintWidget, this.q);
                    int h2 = e.this.h2(constraintWidget, this.q);
                    int i3 = e.this.v1;
                    if (constraintWidget.U() == 8) {
                        i3 = 0;
                    }
                    this.m += h2 + i3;
                    if (this.b == null || this.c < i22) {
                        this.b = constraintWidget;
                        this.c = i22;
                        this.l = i22;
                    }
                } else {
                    int V = constraintWidget.V();
                    int i4 = e.this.u1;
                    if (constraintWidget.U() == 8) {
                        i4 = 0;
                    }
                    this.l += V + i4;
                    int h22 = e.this.h2(constraintWidget, this.q);
                    if (this.b == null || this.c < h22) {
                        this.b = constraintWidget;
                        this.c = h22;
                        this.m = h22;
                    }
                }
            }
        }

        public void i(int i) {
            this.n = i;
        }

        public void j(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.d = constraintAnchor;
            this.e = constraintAnchor2;
            this.f = constraintAnchor3;
            this.g = constraintAnchor4;
            this.h = i2;
            this.i = i3;
            this.j = i4;
            this.k = i5;
            this.q = i6;
        }
    }

    public void A2(int i) {
        this.x1 = i;
    }

    public void B2(float f) {
        this.p1 = f;
    }

    public void C2(int i) {
        this.v1 = i;
    }

    public void D2(int i) {
        this.j1 = i;
    }

    public void E2(int i) {
        this.y1 = i;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.core.c cVar, boolean z) {
        boolean z2;
        boolean z3;
        super.g(cVar, z);
        if (M() != null && ((d) M()).M1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = this.y1;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    g2(z2);
                }
            } else {
                int size = this.B1.size();
                for (int i2 = 0; i2 < size; i2++) {
                    a aVar = (a) this.B1.get(i2);
                    if (i2 == size - 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    aVar.d(z2, i2, z3);
                }
            }
        } else if (this.B1.size() > 0) {
            ((a) this.B1.get(0)).d(z2, 0, true);
        }
        D1(false);
    }

    public final void g2(boolean z) {
        ConstraintWidget constraintWidget;
        float f;
        int i;
        if (this.E1 != null && this.D1 != null && this.C1 != null) {
            for (int i2 = 0; i2 < this.G1; i2++) {
                this.F1[i2].u0();
            }
            int[] iArr = this.E1;
            int i3 = iArr[0];
            int i4 = iArr[1];
            float f2 = this.o1;
            ConstraintWidget constraintWidget2 = null;
            int i5 = 0;
            while (i5 < i3) {
                if (z) {
                    i = (i3 - i5) - 1;
                    f = 1.0f - this.o1;
                } else {
                    f = f2;
                    i = i5;
                }
                ConstraintWidget constraintWidget3 = this.D1[i];
                if (constraintWidget3 != null && constraintWidget3.U() != 8) {
                    if (i5 == 0) {
                        constraintWidget3.l(constraintWidget3.P, this.P, w1());
                        constraintWidget3.K0(this.i1);
                        constraintWidget3.J0(f);
                    }
                    if (i5 == i3 - 1) {
                        constraintWidget3.l(constraintWidget3.R, this.R, x1());
                    }
                    if (i5 > 0 && constraintWidget2 != null) {
                        constraintWidget3.l(constraintWidget3.P, constraintWidget2.R, this.u1);
                        constraintWidget2.l(constraintWidget2.R, constraintWidget3.P, 0);
                    }
                    constraintWidget2 = constraintWidget3;
                }
                i5++;
                f2 = f;
            }
            for (int i6 = 0; i6 < i4; i6++) {
                ConstraintWidget constraintWidget4 = this.C1[i6];
                if (constraintWidget4 != null && constraintWidget4.U() != 8) {
                    if (i6 == 0) {
                        constraintWidget4.l(constraintWidget4.Q, this.Q, y1());
                        constraintWidget4.b1(this.j1);
                        constraintWidget4.a1(this.p1);
                    }
                    if (i6 == i4 - 1) {
                        constraintWidget4.l(constraintWidget4.S, this.S, v1());
                    }
                    if (i6 > 0 && constraintWidget2 != null) {
                        constraintWidget4.l(constraintWidget4.Q, constraintWidget2.S, this.v1);
                        constraintWidget2.l(constraintWidget2.S, constraintWidget4.Q, 0);
                    }
                    constraintWidget2 = constraintWidget4;
                }
            }
            for (int i7 = 0; i7 < i3; i7++) {
                for (int i8 = 0; i8 < i4; i8++) {
                    int i9 = (i8 * i3) + i7;
                    if (this.A1 == 1) {
                        i9 = (i7 * i4) + i8;
                    }
                    ConstraintWidget[] constraintWidgetArr = this.F1;
                    if (i9 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i9]) != null && constraintWidget.U() != 8) {
                        ConstraintWidget constraintWidget5 = this.D1[i7];
                        ConstraintWidget constraintWidget6 = this.C1[i8];
                        if (constraintWidget != constraintWidget5) {
                            constraintWidget.l(constraintWidget.P, constraintWidget5.P, 0);
                            constraintWidget.l(constraintWidget.R, constraintWidget5.R, 0);
                        }
                        if (constraintWidget != constraintWidget6) {
                            constraintWidget.l(constraintWidget.Q, constraintWidget6.Q, 0);
                            constraintWidget.l(constraintWidget.S, constraintWidget6.S, 0);
                        }
                    }
                }
            }
        }
    }

    public final int h2(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.S() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.w;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.D * i);
                if (i3 != constraintWidget.z()) {
                    constraintWidget.V0(true);
                    A1(constraintWidget, constraintWidget.C(), constraintWidget.V(), ConstraintWidget.DimensionBehaviour.FIXED, i3);
                }
                return i3;
            } else if (i2 == 1) {
                return constraintWidget.z();
            } else {
                if (i2 == 3) {
                    return (int) ((constraintWidget.V() * constraintWidget.e0) + 0.5f);
                }
            }
        }
        return constraintWidget.z();
    }

    public final int i2(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.v;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.A * i);
                if (i3 != constraintWidget.V()) {
                    constraintWidget.V0(true);
                    A1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i3, constraintWidget.S(), constraintWidget.z());
                }
                return i3;
            } else if (i2 == 1) {
                return constraintWidget.V();
            } else {
                if (i2 == 3) {
                    return (int) ((constraintWidget.z() * constraintWidget.e0) + 0.5f);
                }
            }
        }
        return constraintWidget.V();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2(androidx.constraintlayout.core.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.e.j2(androidx.constraintlayout.core.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    public final void k2(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        ConstraintAnchor constraintAnchor;
        int x1;
        ConstraintAnchor constraintAnchor2;
        int v1;
        int i7;
        if (i == 0) {
            return;
        }
        this.B1.clear();
        a aVar = new a(i2, this.P, this.Q, this.R, this.S, i3);
        this.B1.add(aVar);
        if (i2 == 0) {
            i4 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i9 < i) {
                ConstraintWidget constraintWidget = constraintWidgetArr[i9];
                int i22 = i2(constraintWidget, i3);
                if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i10 = i4;
                boolean z = (i8 == i3 || (this.u1 + i8) + i22 > i3) && aVar.b != null;
                if (!z && i9 > 0 && (i7 = this.z1) > 0 && i9 % i7 == 0) {
                    z = true;
                }
                if (z) {
                    aVar = new a(i2, this.P, this.Q, this.R, this.S, i3);
                    aVar.i(i9);
                    this.B1.add(aVar);
                } else if (i9 > 0) {
                    i8 += this.u1 + i22;
                    aVar.b(constraintWidget);
                    i9++;
                    i4 = i10;
                }
                i8 = i22;
                aVar.b(constraintWidget);
                i9++;
                i4 = i10;
            }
        } else {
            i4 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < i) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i12];
                int h2 = h2(constraintWidget2, i3);
                if (constraintWidget2.S() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i13 = i4;
                boolean z2 = (i11 == i3 || (this.v1 + i11) + h2 > i3) && aVar.b != null;
                if (!z2 && i12 > 0 && (i5 = this.z1) > 0 && i12 % i5 == 0) {
                    z2 = true;
                }
                if (z2) {
                    aVar = new a(i2, this.P, this.Q, this.R, this.S, i3);
                    aVar.i(i12);
                    this.B1.add(aVar);
                } else if (i12 > 0) {
                    i11 += this.v1 + h2;
                    aVar.b(constraintWidget2);
                    i12++;
                    i4 = i13;
                }
                i11 = h2;
                aVar.b(constraintWidget2);
                i12++;
                i4 = i13;
            }
        }
        int size = this.B1.size();
        ConstraintAnchor constraintAnchor3 = this.P;
        ConstraintAnchor constraintAnchor4 = this.Q;
        ConstraintAnchor constraintAnchor5 = this.R;
        ConstraintAnchor constraintAnchor6 = this.S;
        int w1 = w1();
        int y1 = y1();
        int x12 = x1();
        int v12 = v1();
        ConstraintWidget.DimensionBehaviour C = C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z3 = C == dimensionBehaviour || S() == dimensionBehaviour;
        if (i4 > 0 && z3) {
            for (int i14 = 0; i14 < size; i14++) {
                a aVar2 = (a) this.B1.get(i14);
                if (i2 == 0) {
                    aVar2.g(i3 - aVar2.f());
                } else {
                    aVar2.g(i3 - aVar2.e());
                }
            }
        }
        int i15 = y1;
        int i16 = x12;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = w1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i21 = v12;
        while (i19 < size) {
            a aVar3 = (a) this.B1.get(i19);
            if (i2 == 0) {
                if (i19 < size - 1) {
                    constraintAnchor2 = ((a) this.B1.get(i19 + 1)).b.Q;
                    v1 = 0;
                } else {
                    constraintAnchor2 = this.S;
                    v1 = v1();
                }
                ConstraintAnchor constraintAnchor9 = aVar3.b.S;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i23 = i17;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i24 = i18;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i6 = i19;
                aVar3.j(i2, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i20, i15, i16, v1, i3);
                int max = Math.max(i24, aVar3.f());
                i17 = i23 + aVar3.e();
                if (i6 > 0) {
                    i17 += this.v1;
                }
                constraintAnchor8 = constraintAnchor11;
                i18 = max;
                constraintAnchor7 = constraintAnchor9;
                i15 = 0;
                constraintAnchor = constraintAnchor14;
                int i25 = v1;
                constraintAnchor6 = constraintAnchor2;
                i21 = i25;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i26 = i17;
                int i27 = i18;
                i6 = i19;
                if (i6 < size - 1) {
                    constraintAnchor = ((a) this.B1.get(i6 + 1)).b.P;
                    x1 = 0;
                } else {
                    constraintAnchor = this.R;
                    x1 = x1();
                }
                ConstraintAnchor constraintAnchor16 = aVar3.b.R;
                aVar3.j(i2, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i20, i15, x1, i21, i3);
                i18 = i27 + aVar3.f();
                int max2 = Math.max(i26, aVar3.e());
                if (i6 > 0) {
                    i18 += this.u1;
                }
                i17 = max2;
                i16 = x1;
                constraintAnchor8 = constraintAnchor16;
                i20 = 0;
            }
            i19 = i6 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = i18;
        iArr[1] = i17;
    }

    public final void l2(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        a aVar;
        if (i == 0) {
            return;
        }
        if (this.B1.size() == 0) {
            aVar = new a(i2, this.P, this.Q, this.R, this.S, i3);
            this.B1.add(aVar);
        } else {
            a aVar2 = (a) this.B1.get(0);
            aVar2.c();
            aVar = aVar2;
            aVar.j(i2, this.P, this.Q, this.R, this.S, w1(), y1(), x1(), v1(), i3);
        }
        for (int i4 = 0; i4 < i; i4++) {
            aVar.b(constraintWidgetArr[i4]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void m2(float f) {
        this.q1 = f;
    }

    @Override // o.u23, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.n(constraintWidget, hashMap);
        e eVar = (e) constraintWidget;
        this.i1 = eVar.i1;
        this.j1 = eVar.j1;
        this.k1 = eVar.k1;
        this.l1 = eVar.l1;
        this.m1 = eVar.m1;
        this.n1 = eVar.n1;
        this.o1 = eVar.o1;
        this.p1 = eVar.p1;
        this.q1 = eVar.q1;
        this.r1 = eVar.r1;
        this.s1 = eVar.s1;
        this.t1 = eVar.t1;
        this.u1 = eVar.u1;
        this.v1 = eVar.v1;
        this.w1 = eVar.w1;
        this.x1 = eVar.x1;
        this.y1 = eVar.y1;
        this.z1 = eVar.z1;
        this.A1 = eVar.A1;
    }

    public void n2(int i) {
        this.k1 = i;
    }

    public void o2(float f) {
        this.r1 = f;
    }

    public void p2(int i) {
        this.l1 = i;
    }

    public void q2(int i) {
        this.w1 = i;
    }

    public void r2(float f) {
        this.o1 = f;
    }

    public void s2(int i) {
        this.u1 = i;
    }

    public void t2(int i) {
        this.i1 = i;
    }

    public void u2(float f) {
        this.s1 = f;
    }

    public void v2(int i) {
        this.m1 = i;
    }

    public void w2(float f) {
        this.t1 = f;
    }

    public void x2(int i) {
        this.n1 = i;
    }

    public void y2(int i) {
        this.z1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0105  */
    @Override // androidx.constraintlayout.core.widgets.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z1(int r19, int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.e.z1(int, int, int, int):void");
    }

    public void z2(int i) {
        this.A1 = i;
    }
}
