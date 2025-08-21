package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;
import o.u23;
/* loaded from: classes.dex */
public class a extends u23 {
    public int V0 = 0;
    public boolean W0 = true;
    public int X0 = 0;
    public boolean Y0 = false;

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.core.c cVar, boolean z) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ConstraintAnchor[] constraintAnchorArr2 = this.X;
        constraintAnchorArr2[0] = this.P;
        constraintAnchorArr2[2] = this.Q;
        constraintAnchorArr2[1] = this.R;
        constraintAnchorArr2[3] = this.S;
        int i6 = 0;
        while (true) {
            constraintAnchorArr = this.X;
            if (i6 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor = constraintAnchorArr[i6];
            constraintAnchor.i = cVar.q(constraintAnchor);
            i6++;
        }
        int i7 = this.V0;
        if (i7 >= 0 && i7 < 4) {
            ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i7];
            if (!this.Y0) {
                q1();
            }
            if (this.Y0) {
                this.Y0 = false;
                int i8 = this.V0;
                if (i8 != 0 && i8 != 1) {
                    if (i8 == 2 || i8 == 3) {
                        cVar.f(this.Q.i, this.h0);
                        cVar.f(this.S.i, this.h0);
                        return;
                    }
                    return;
                }
                cVar.f(this.P.i, this.g0);
                cVar.f(this.R.i, this.g0);
                return;
            }
            for (int i9 = 0; i9 < this.U0; i9++) {
                ConstraintWidget constraintWidget = this.T0[i9];
                if ((this.W0 || constraintWidget.h()) && ((((i4 = this.V0) == 0 || i4 == 1) && constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.P.f != null && constraintWidget.R.f != null) || (((i5 = this.V0) == 2 || i5 == 3) && constraintWidget.S() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.Q.f != null && constraintWidget.S.f != null))) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
            if (!this.P.l() && !this.R.l()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!this.Q.l() && !this.S.l()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z2 && (((i3 = this.V0) == 0 && z3) || ((i3 == 2 && z4) || ((i3 == 1 && z3) || (i3 == 3 && z4))))) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                i = 4;
            } else {
                i = 5;
            }
            for (int i10 = 0; i10 < this.U0; i10++) {
                ConstraintWidget constraintWidget2 = this.T0[i10];
                if (this.W0 || constraintWidget2.h()) {
                    SolverVariable q = cVar.q(constraintWidget2.X[this.V0]);
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.X;
                    int i11 = this.V0;
                    ConstraintAnchor constraintAnchor3 = constraintAnchorArr3[i11];
                    constraintAnchor3.i = q;
                    ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
                    if (constraintAnchor4 != null && constraintAnchor4.d == this) {
                        i2 = constraintAnchor3.g;
                    } else {
                        i2 = 0;
                    }
                    if (i11 != 0 && i11 != 2) {
                        cVar.g(constraintAnchor2.i, q, this.X0 + i2, z2);
                    } else {
                        cVar.i(constraintAnchor2.i, q, this.X0 - i2, z2);
                    }
                    cVar.e(constraintAnchor2.i, q, this.X0 + i2, i);
                }
            }
            int i12 = this.V0;
            if (i12 == 0) {
                cVar.e(this.R.i, this.P.i, 0, 8);
                cVar.e(this.P.i, this.b0.R.i, 0, 4);
                cVar.e(this.P.i, this.b0.P.i, 0, 0);
            } else if (i12 == 1) {
                cVar.e(this.P.i, this.R.i, 0, 8);
                cVar.e(this.P.i, this.b0.P.i, 0, 4);
                cVar.e(this.P.i, this.b0.R.i, 0, 0);
            } else if (i12 == 2) {
                cVar.e(this.S.i, this.Q.i, 0, 8);
                cVar.e(this.Q.i, this.b0.S.i, 0, 4);
                cVar.e(this.Q.i, this.b0.Q.i, 0, 0);
            } else if (i12 == 3) {
                cVar.e(this.Q.i, this.S.i, 0, 8);
                cVar.e(this.Q.i, this.b0.Q.i, 0, 4);
                cVar.e(this.Q.i, this.b0.S.i, 0, 0);
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean h() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean m0() {
        return this.Y0;
    }

    @Override // o.u23, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.n(constraintWidget, hashMap);
        a aVar = (a) constraintWidget;
        this.V0 = aVar.V0;
        this.W0 = aVar.W0;
        this.X0 = aVar.X0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean n0() {
        return this.Y0;
    }

    public boolean q1() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.U0;
            if (i4 >= i) {
                break;
            }
            ConstraintWidget constraintWidget = this.T0[i4];
            if ((this.W0 || constraintWidget.h()) && ((((i2 = this.V0) == 0 || i2 == 1) && !constraintWidget.m0()) || (((i3 = this.V0) == 2 || i3 == 3) && !constraintWidget.n0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.U0; i6++) {
            ConstraintWidget constraintWidget2 = this.T0[i6];
            if (this.W0 || constraintWidget2.h()) {
                if (!z2) {
                    int i7 = this.V0;
                    if (i7 == 0) {
                        i5 = constraintWidget2.q(ConstraintAnchor.Type.LEFT).e();
                    } else if (i7 == 1) {
                        i5 = constraintWidget2.q(ConstraintAnchor.Type.RIGHT).e();
                    } else if (i7 == 2) {
                        i5 = constraintWidget2.q(ConstraintAnchor.Type.TOP).e();
                    } else if (i7 == 3) {
                        i5 = constraintWidget2.q(ConstraintAnchor.Type.BOTTOM).e();
                    }
                    z2 = true;
                }
                int i8 = this.V0;
                if (i8 == 0) {
                    i5 = Math.min(i5, constraintWidget2.q(ConstraintAnchor.Type.LEFT).e());
                } else if (i8 == 1) {
                    i5 = Math.max(i5, constraintWidget2.q(ConstraintAnchor.Type.RIGHT).e());
                } else if (i8 == 2) {
                    i5 = Math.min(i5, constraintWidget2.q(ConstraintAnchor.Type.TOP).e());
                } else if (i8 == 3) {
                    i5 = Math.max(i5, constraintWidget2.q(ConstraintAnchor.Type.BOTTOM).e());
                }
            }
        }
        int i9 = i5 + this.X0;
        int i10 = this.V0;
        if (i10 != 0 && i10 != 1) {
            F0(i9, i9);
        } else {
            C0(i9, i9);
        }
        this.Y0 = true;
        return true;
    }

    public boolean r1() {
        return this.W0;
    }

    public int s1() {
        return this.V0;
    }

    public int t1() {
        return this.X0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + v() + " {";
        for (int i = 0; i < this.U0; i++) {
            ConstraintWidget constraintWidget = this.T0[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.v();
        }
        return str + "}";
    }

    public int u1() {
        int i = this.V0;
        if (i != 0 && i != 1) {
            if (i == 2 || i == 3) {
                return 1;
            }
            return -1;
        }
        return 0;
    }

    public void v1() {
        for (int i = 0; i < this.U0; i++) {
            ConstraintWidget constraintWidget = this.T0[i];
            if (this.W0 || constraintWidget.h()) {
                int i2 = this.V0;
                if (i2 != 0 && i2 != 1) {
                    if (i2 == 2 || i2 == 3) {
                        constraintWidget.P0(1, true);
                    }
                } else {
                    constraintWidget.P0(0, true);
                }
            }
        }
    }

    public void w1(boolean z) {
        this.W0 = z;
    }

    public void x1(int i) {
        this.V0 = i;
    }

    public void y1(int i) {
        this.X0 = i;
    }
}
