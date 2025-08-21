package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class c {
    public ConstraintWidget a;
    public ConstraintWidget b;
    public ConstraintWidget c;
    public ConstraintWidget d;
    public ConstraintWidget e;
    public ConstraintWidget f;
    public ConstraintWidget g;
    public ArrayList h;
    public int i;
    public int j;
    public float k = 0.0f;
    public int l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f20o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;

    public c(ConstraintWidget constraintWidget, int i, boolean z) {
        this.a = constraintWidget;
        this.p = i;
        this.q = z;
    }

    public static boolean c(ConstraintWidget constraintWidget, int i) {
        int i2;
        if (constraintWidget.U() != 8 && constraintWidget.a0[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && ((i2 = constraintWidget.x[i]) == 0 || i2 == 3)) {
            return true;
        }
        return false;
    }

    public void a() {
        if (!this.v) {
            b();
        }
        this.v = true;
    }

    public final void b() {
        int i = this.p * 2;
        ConstraintWidget constraintWidget = this.a;
        boolean z = true;
        this.f20o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z2 = false;
        while (!z2) {
            this.i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget.N0;
            int i2 = this.p;
            ConstraintWidget constraintWidget3 = null;
            constraintWidgetArr[i2] = null;
            constraintWidget.M0[i2] = null;
            if (constraintWidget.U() != 8) {
                this.l++;
                ConstraintWidget.DimensionBehaviour w = constraintWidget.w(this.p);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (w != dimensionBehaviour) {
                    this.m += constraintWidget.G(this.p);
                }
                int f = this.m + constraintWidget.X[i].f();
                this.m = f;
                int i3 = i + 1;
                this.m = f + constraintWidget.X[i3].f();
                int f2 = this.n + constraintWidget.X[i].f();
                this.n = f2;
                this.n = f2 + constraintWidget.X[i3].f();
                if (this.b == null) {
                    this.b = constraintWidget;
                }
                this.d = constraintWidget;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.a0;
                int i4 = this.p;
                if (dimensionBehaviourArr[i4] == dimensionBehaviour) {
                    int i5 = constraintWidget.x[i4];
                    if (i5 == 0 || i5 == 3 || i5 == 2) {
                        this.j++;
                        float f3 = constraintWidget.L0[i4];
                        if (f3 > 0.0f) {
                            this.k += f3;
                        }
                        if (c(constraintWidget, i4)) {
                            if (f3 < 0.0f) {
                                this.r = true;
                            } else {
                                this.s = true;
                            }
                            if (this.h == null) {
                                this.h = new ArrayList();
                            }
                            this.h.add(constraintWidget);
                        }
                        if (this.f == null) {
                            this.f = constraintWidget;
                        }
                        ConstraintWidget constraintWidget4 = this.g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.M0[this.p] = constraintWidget;
                        }
                        this.g = constraintWidget;
                    }
                    if (this.p == 0) {
                        if (constraintWidget.v != 0) {
                            this.f20o = false;
                        } else if (constraintWidget.y != 0 || constraintWidget.z != 0) {
                            this.f20o = false;
                        }
                    } else if (constraintWidget.w != 0) {
                        this.f20o = false;
                    } else if (constraintWidget.B != 0 || constraintWidget.C != 0) {
                        this.f20o = false;
                    }
                    if (constraintWidget.e0 != 0.0f) {
                        this.f20o = false;
                        this.u = true;
                    }
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.N0[this.p] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.X[i + 1].f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.d;
                ConstraintAnchor constraintAnchor2 = constraintWidget5.X[i].f;
                if (constraintAnchor2 != null && constraintAnchor2.d == constraintWidget) {
                    constraintWidget3 = constraintWidget5;
                }
            }
            if (constraintWidget3 == null) {
                constraintWidget3 = constraintWidget;
                z2 = true;
            }
            constraintWidget2 = constraintWidget;
            constraintWidget = constraintWidget3;
        }
        ConstraintWidget constraintWidget6 = this.b;
        if (constraintWidget6 != null) {
            this.m -= constraintWidget6.X[i].f();
        }
        ConstraintWidget constraintWidget7 = this.d;
        if (constraintWidget7 != null) {
            this.m -= constraintWidget7.X[i + 1].f();
        }
        this.c = constraintWidget;
        if (this.p == 0 && this.q) {
            this.e = constraintWidget;
        } else {
            this.e = this.a;
        }
        this.t = (this.s && this.r) ? false : false;
    }
}
