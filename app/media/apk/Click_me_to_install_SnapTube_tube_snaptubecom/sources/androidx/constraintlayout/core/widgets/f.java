package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;
/* loaded from: classes.dex */
public class f extends ConstraintWidget {
    public float T0 = -1.0f;
    public int U0 = -1;
    public int V0 = -1;
    public ConstraintAnchor W0 = this.Q;
    public int X0 = 0;
    public int Y0 = 0;
    public boolean Z0;

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public f() {
        this.Y.clear();
        this.Y.add(this.W0);
        int length = this.X.length;
        for (int i = 0; i < length; i++) {
            this.X[i] = this.W0;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.core.c cVar, boolean z) {
        boolean z2;
        d dVar = (d) M();
        if (dVar == null) {
            return;
        }
        ConstraintAnchor q = dVar.q(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor q2 = dVar.q(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.b0;
        boolean z3 = true;
        if (constraintWidget != null && constraintWidget.a0[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.X0 == 0) {
            q = dVar.q(ConstraintAnchor.Type.TOP);
            q2 = dVar.q(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.b0;
            z2 = (constraintWidget2 == null || constraintWidget2.a0[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) ? false : false;
        }
        if (this.Z0 && this.W0.n()) {
            SolverVariable q3 = cVar.q(this.W0);
            cVar.f(q3, this.W0.e());
            if (this.U0 != -1) {
                if (z2) {
                    cVar.h(cVar.q(q2), q3, 0, 5);
                }
            } else if (this.V0 != -1 && z2) {
                SolverVariable q4 = cVar.q(q2);
                cVar.h(q3, cVar.q(q), 0, 5);
                cVar.h(q4, q3, 0, 5);
            }
            this.Z0 = false;
        } else if (this.U0 != -1) {
            SolverVariable q5 = cVar.q(this.W0);
            cVar.e(q5, cVar.q(q), this.U0, 8);
            if (z2) {
                cVar.h(cVar.q(q2), q5, 0, 5);
            }
        } else if (this.V0 != -1) {
            SolverVariable q6 = cVar.q(this.W0);
            SolverVariable q7 = cVar.q(q2);
            cVar.e(q6, q7, -this.V0, 8);
            if (z2) {
                cVar.h(q6, cVar.q(q), 0, 5);
                cVar.h(q7, q6, 0, 5);
            }
        } else if (this.T0 != -1.0f) {
            cVar.d(androidx.constraintlayout.core.c.s(cVar, cVar.q(this.W0), cVar.q(q2), this.T0));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean h() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean m0() {
        return this.Z0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.n(constraintWidget, hashMap);
        f fVar = (f) constraintWidget;
        this.T0 = fVar.T0;
        this.U0 = fVar.U0;
        this.V0 = fVar.V0;
        x1(fVar.X0);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean n0() {
        return this.Z0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n1(androidx.constraintlayout.core.c cVar, boolean z) {
        if (M() == null) {
            return;
        }
        int x = cVar.x(this.W0);
        if (this.X0 == 1) {
            j1(x);
            k1(0);
            I0(M().z());
            h1(0);
            return;
        }
        j1(0);
        k1(x);
        h1(M().V());
        I0(0);
    }

    public ConstraintAnchor o1() {
        return this.W0;
    }

    public int p1() {
        return this.X0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public ConstraintAnchor q(ConstraintAnchor.Type type) {
        int i = a.a[type.ordinal()];
        if (i != 1 && i != 2) {
            if ((i == 3 || i == 4) && this.X0 == 0) {
                return this.W0;
            }
            return null;
        } else if (this.X0 == 1) {
            return this.W0;
        } else {
            return null;
        }
    }

    public int q1() {
        return this.U0;
    }

    public int r1() {
        return this.V0;
    }

    public float s1() {
        return this.T0;
    }

    public void t1(int i) {
        this.W0.t(i);
        this.Z0 = true;
    }

    public void u1(int i) {
        if (i > -1) {
            this.T0 = -1.0f;
            this.U0 = i;
            this.V0 = -1;
        }
    }

    public void v1(int i) {
        if (i > -1) {
            this.T0 = -1.0f;
            this.U0 = -1;
            this.V0 = i;
        }
    }

    public void w1(float f) {
        if (f > -1.0f) {
            this.T0 = f;
            this.U0 = -1;
            this.V0 = -1;
        }
    }

    public void x1(int i) {
        if (this.X0 == i) {
            return;
        }
        this.X0 = i;
        this.Y.clear();
        if (this.X0 == 1) {
            this.W0 = this.P;
        } else {
            this.W0 = this.Q;
        }
        this.Y.add(this.W0);
        int length = this.X.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.X[i2] = this.W0;
        }
    }
}
