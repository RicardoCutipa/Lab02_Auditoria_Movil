package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import o.nk1;
import o.t23;
import o.z70;
/* loaded from: classes.dex */
public class d extends WidgetRun {
    public DependencyNode k;
    public androidx.constraintlayout.core.widgets.analyzer.a l;

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.k = dependencyNode;
        this.l = null;
        this.h.e = DependencyNode.Type.TOP;
        this.i.e = DependencyNode.Type.BOTTOM;
        dependencyNode.e = DependencyNode.Type.BASELINE;
        this.f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, o.nk1
    public void a(nk1 nk1Var) {
        androidx.constraintlayout.core.widgets.analyzer.a aVar;
        float f;
        float x;
        float f2;
        int i;
        ConstraintWidget constraintWidget;
        int i2 = a.a[this.j.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    ConstraintWidget constraintWidget2 = this.b;
                    n(nk1Var, constraintWidget2.Q, constraintWidget2.S, 1);
                    return;
                }
            } else {
                o(nk1Var);
            }
        } else {
            p(nk1Var);
        }
        androidx.constraintlayout.core.widgets.analyzer.a aVar2 = this.e;
        if (aVar2.c && !aVar2.j && this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.b;
            int i3 = constraintWidget3.w;
            if (i3 != 2) {
                if (i3 == 3 && constraintWidget3.e.e.j) {
                    int y = constraintWidget3.y();
                    if (y != -1) {
                        if (y != 0) {
                            if (y != 1) {
                                i = 0;
                                this.e.d(i);
                            } else {
                                ConstraintWidget constraintWidget4 = this.b;
                                f = constraintWidget4.e.e.g;
                                x = constraintWidget4.x();
                            }
                        } else {
                            f2 = constraintWidget.e.e.g * this.b.x();
                            i = (int) (f2 + 0.5f);
                            this.e.d(i);
                        }
                    } else {
                        ConstraintWidget constraintWidget5 = this.b;
                        f = constraintWidget5.e.e.g;
                        x = constraintWidget5.x();
                    }
                    f2 = f / x;
                    i = (int) (f2 + 0.5f);
                    this.e.d(i);
                }
            } else {
                ConstraintWidget M = constraintWidget3.M();
                if (M != null) {
                    if (M.f.e.j) {
                        this.e.d((int) ((aVar.g * this.b.D) + 0.5f));
                    }
                }
            }
        }
        DependencyNode dependencyNode = this.h;
        if (dependencyNode.c) {
            DependencyNode dependencyNode2 = this.i;
            if (dependencyNode2.c) {
                if (dependencyNode.j && dependencyNode2.j && this.e.j) {
                    return;
                }
                if (!this.e.j && this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.b;
                    if (constraintWidget6.v == 0 && !constraintWidget6.j0()) {
                        int i4 = ((DependencyNode) this.h.l.get(0)).g;
                        DependencyNode dependencyNode3 = this.h;
                        int i5 = i4 + dependencyNode3.f;
                        int i6 = ((DependencyNode) this.i.l.get(0)).g + this.i.f;
                        dependencyNode3.d(i5);
                        this.i.d(i6);
                        this.e.d(i6 - i5);
                        return;
                    }
                }
                if (!this.e.j && this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    int i7 = (((DependencyNode) this.i.l.get(0)).g + this.i.f) - (((DependencyNode) this.h.l.get(0)).g + this.h.f);
                    androidx.constraintlayout.core.widgets.analyzer.a aVar3 = this.e;
                    int i8 = aVar3.m;
                    if (i7 < i8) {
                        aVar3.d(i7);
                    } else {
                        aVar3.d(i8);
                    }
                }
                if (this.e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    DependencyNode dependencyNode4 = (DependencyNode) this.h.l.get(0);
                    DependencyNode dependencyNode5 = (DependencyNode) this.i.l.get(0);
                    int i9 = dependencyNode4.g + this.h.f;
                    int i10 = dependencyNode5.g + this.i.f;
                    float Q = this.b.Q();
                    if (dependencyNode4 == dependencyNode5) {
                        i9 = dependencyNode4.g;
                        i10 = dependencyNode5.g;
                        Q = 0.5f;
                    }
                    this.h.d((int) (i9 + 0.5f + (((i10 - i9) - this.e.g) * Q)));
                    this.i.d(this.h.g + this.e.g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        ConstraintWidget M;
        ConstraintWidget M2;
        ConstraintWidget constraintWidget = this.b;
        if (constraintWidget.a) {
            this.e.d(constraintWidget.z());
        }
        if (!this.e.j) {
            this.d = this.b.S();
            if (this.b.Y()) {
                this.l = new z70(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (M2 = this.b.M()) != null && M2.S() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int z = (M2.z() - this.b.Q.f()) - this.b.S.f();
                    b(this.h, M2.f.h, this.b.Q.f());
                    b(this.i, M2.f.i, -this.b.S.f());
                    this.e.d(z);
                    return;
                } else if (this.d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.e.d(this.b.z());
                }
            }
        } else if (this.d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (M = this.b.M()) != null && M.S() == ConstraintWidget.DimensionBehaviour.FIXED) {
            b(this.h, M.f.h, this.b.Q.f());
            b(this.i, M.f.i, -this.b.S.f());
            return;
        }
        androidx.constraintlayout.core.widgets.analyzer.a aVar = this.e;
        boolean z2 = aVar.j;
        if (z2) {
            ConstraintWidget constraintWidget2 = this.b;
            if (constraintWidget2.a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.X;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f != null) {
                    if (constraintWidget2.j0()) {
                        this.h.f = this.b.X[2].f();
                        this.i.f = -this.b.X[3].f();
                    } else {
                        DependencyNode h = h(this.b.X[2]);
                        if (h != null) {
                            b(this.h, h, this.b.X[2].f());
                        }
                        DependencyNode h2 = h(this.b.X[3]);
                        if (h2 != null) {
                            b(this.i, h2, -this.b.X[3].f());
                        }
                        this.h.b = true;
                        this.i.b = true;
                    }
                    if (this.b.Y()) {
                        b(this.k, this.h, this.b.r());
                        return;
                    }
                    return;
                } else if (constraintAnchor2 != null) {
                    DependencyNode h3 = h(constraintAnchor);
                    if (h3 != null) {
                        b(this.h, h3, this.b.X[2].f());
                        b(this.i, this.h, this.e.g);
                        if (this.b.Y()) {
                            b(this.k, this.h, this.b.r());
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                    if (constraintAnchor3.f != null) {
                        DependencyNode h4 = h(constraintAnchor3);
                        if (h4 != null) {
                            b(this.i, h4, -this.b.X[3].f());
                            b(this.h, this.i, -this.e.g);
                        }
                        if (this.b.Y()) {
                            b(this.k, this.h, this.b.r());
                            return;
                        }
                        return;
                    }
                    ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                    if (constraintAnchor4.f != null) {
                        DependencyNode h5 = h(constraintAnchor4);
                        if (h5 != null) {
                            b(this.k, h5, 0);
                            b(this.h, this.k, -this.b.r());
                            b(this.i, this.h, this.e.g);
                            return;
                        }
                        return;
                    } else if (!(constraintWidget2 instanceof t23) && constraintWidget2.M() != null && this.b.q(ConstraintAnchor.Type.CENTER).f == null) {
                        b(this.h, this.b.M().f.h, this.b.X());
                        b(this.i, this.h, this.e.g);
                        if (this.b.Y()) {
                            b(this.k, this.h, this.b.r());
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (!z2 && this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.b;
            int i = constraintWidget3.w;
            if (i != 2) {
                if (i == 3 && !constraintWidget3.j0()) {
                    ConstraintWidget constraintWidget4 = this.b;
                    if (constraintWidget4.v != 3) {
                        androidx.constraintlayout.core.widgets.analyzer.a aVar2 = constraintWidget4.e.e;
                        this.e.l.add(aVar2);
                        aVar2.k.add(this.e);
                        androidx.constraintlayout.core.widgets.analyzer.a aVar3 = this.e;
                        aVar3.b = true;
                        aVar3.k.add(this.h);
                        this.e.k.add(this.i);
                    }
                }
            } else {
                ConstraintWidget M3 = constraintWidget3.M();
                if (M3 != null) {
                    androidx.constraintlayout.core.widgets.analyzer.a aVar4 = M3.f.e;
                    this.e.l.add(aVar4);
                    aVar4.k.add(this.e);
                    androidx.constraintlayout.core.widgets.analyzer.a aVar5 = this.e;
                    aVar5.b = true;
                    aVar5.k.add(this.h);
                    this.e.k.add(this.i);
                }
            }
        } else {
            aVar.b(this);
        }
        ConstraintWidget constraintWidget5 = this.b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.X;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f != null) {
            if (constraintWidget5.j0()) {
                this.h.f = this.b.X[2].f();
                this.i.f = -this.b.X[3].f();
            } else {
                DependencyNode h6 = h(this.b.X[2]);
                DependencyNode h7 = h(this.b.X[3]);
                if (h6 != null) {
                    h6.b(this);
                }
                if (h7 != null) {
                    h7.b(this);
                }
                this.j = WidgetRun.RunType.CENTER;
            }
            if (this.b.Y()) {
                c(this.k, this.h, 1, this.l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode h8 = h(constraintAnchor5);
            if (h8 != null) {
                b(this.h, h8, this.b.X[2].f());
                c(this.i, this.h, 1, this.e);
                if (this.b.Y()) {
                    c(this.k, this.h, 1, this.l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && this.b.x() > 0.0f) {
                    c cVar = this.b.e;
                    if (cVar.d == dimensionBehaviour3) {
                        cVar.e.k.add(this.e);
                        this.e.l.add(this.b.e.e);
                        this.e.a = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f != null) {
                DependencyNode h9 = h(constraintAnchor7);
                if (h9 != null) {
                    b(this.i, h9, -this.b.X[3].f());
                    c(this.h, this.i, -1, this.e);
                    if (this.b.Y()) {
                        c(this.k, this.h, 1, this.l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f != null) {
                    DependencyNode h10 = h(constraintAnchor8);
                    if (h10 != null) {
                        b(this.k, h10, 0);
                        c(this.h, this.k, -1, this.l);
                        c(this.i, this.h, 1, this.e);
                    }
                } else if (!(constraintWidget5 instanceof t23) && constraintWidget5.M() != null) {
                    b(this.h, this.b.M().f.h, this.b.X());
                    c(this.i, this.h, 1, this.e);
                    if (this.b.Y()) {
                        c(this.k, this.h, 1, this.l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && this.b.x() > 0.0f) {
                        c cVar2 = this.b.e;
                        if (cVar2.d == dimensionBehaviour5) {
                            cVar2.e.k.add(this.e);
                            this.e.l.add(this.b.e.e);
                            this.e.a = this;
                        }
                    }
                }
            }
        }
        if (this.e.l.size() == 0) {
            this.e.c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.h;
        if (dependencyNode.j) {
            this.b.k1(dependencyNode.g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.b.w == 0) {
            return true;
        }
        return false;
    }

    public void q() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.k.c();
        this.k.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "VerticalRun " + this.b.v();
    }
}
