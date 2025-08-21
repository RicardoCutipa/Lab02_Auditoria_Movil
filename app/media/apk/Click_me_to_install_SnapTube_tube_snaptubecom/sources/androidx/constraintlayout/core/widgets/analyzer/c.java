package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import o.t23;
/* loaded from: classes.dex */
public class c extends WidgetRun {
    public static int[] k = new int[2];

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

    public c(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.h.e = DependencyNode.Type.LEFT;
        this.i.e = DependencyNode.Type.RIGHT;
        this.f = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x02bd, code lost:
        if (r14 != 1) goto L131;
     */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, o.nk1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(o.nk1 r17) {
        /*
            Method dump skipped, instructions count: 1096
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.c.a(o.nk1):void");
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        ConstraintWidget M;
        ConstraintWidget M2;
        ConstraintWidget constraintWidget = this.b;
        if (constraintWidget.a) {
            this.e.d(constraintWidget.V());
        }
        if (!this.e.j) {
            ConstraintWidget.DimensionBehaviour C = this.b.C();
            this.d = C;
            if (C != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (C == dimensionBehaviour && (M2 = this.b.M()) != null && (M2.C() == ConstraintWidget.DimensionBehaviour.FIXED || M2.C() == dimensionBehaviour)) {
                    int V = (M2.V() - this.b.P.f()) - this.b.R.f();
                    b(this.h, M2.e.h, this.b.P.f());
                    b(this.i, M2.e.i, -this.b.R.f());
                    this.e.d(V);
                    return;
                } else if (this.d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.e.d(this.b.V());
                }
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour2 == dimensionBehaviour3 && (M = this.b.M()) != null && (M.C() == ConstraintWidget.DimensionBehaviour.FIXED || M.C() == dimensionBehaviour3)) {
                b(this.h, M.e.h, this.b.P.f());
                b(this.i, M.e.i, -this.b.R.f());
                return;
            }
        }
        androidx.constraintlayout.core.widgets.analyzer.a aVar = this.e;
        if (aVar.j) {
            ConstraintWidget constraintWidget2 = this.b;
            if (constraintWidget2.a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.X;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f != null) {
                    if (constraintWidget2.h0()) {
                        this.h.f = this.b.X[0].f();
                        this.i.f = -this.b.X[1].f();
                        return;
                    }
                    DependencyNode h = h(this.b.X[0]);
                    if (h != null) {
                        b(this.h, h, this.b.X[0].f());
                    }
                    DependencyNode h2 = h(this.b.X[1]);
                    if (h2 != null) {
                        b(this.i, h2, -this.b.X[1].f());
                    }
                    this.h.b = true;
                    this.i.b = true;
                    return;
                } else if (constraintAnchor2 != null) {
                    DependencyNode h3 = h(constraintAnchor);
                    if (h3 != null) {
                        b(this.h, h3, this.b.X[0].f());
                        b(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                } else {
                    ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                    if (constraintAnchor3.f != null) {
                        DependencyNode h4 = h(constraintAnchor3);
                        if (h4 != null) {
                            b(this.i, h4, -this.b.X[1].f());
                            b(this.h, this.i, -this.e.g);
                            return;
                        }
                        return;
                    } else if (!(constraintWidget2 instanceof t23) && constraintWidget2.M() != null && this.b.q(ConstraintAnchor.Type.CENTER).f == null) {
                        b(this.h, this.b.M().e.h, this.b.W());
                        b(this.i, this.h, this.e.g);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.b;
            int i = constraintWidget3.v;
            if (i != 2) {
                if (i == 3) {
                    if (constraintWidget3.w == 3) {
                        this.h.a = this;
                        this.i.a = this;
                        d dVar = constraintWidget3.f;
                        dVar.h.a = this;
                        dVar.i.a = this;
                        aVar.a = this;
                        if (constraintWidget3.j0()) {
                            this.e.l.add(this.b.f.e);
                            this.b.f.e.k.add(this.e);
                            d dVar2 = this.b.f;
                            dVar2.e.a = this;
                            this.e.l.add(dVar2.h);
                            this.e.l.add(this.b.f.i);
                            this.b.f.h.k.add(this.e);
                            this.b.f.i.k.add(this.e);
                        } else if (this.b.h0()) {
                            this.b.f.e.l.add(this.e);
                            this.e.k.add(this.b.f.e);
                        } else {
                            this.b.f.e.l.add(this.e);
                        }
                    } else {
                        androidx.constraintlayout.core.widgets.analyzer.a aVar2 = constraintWidget3.f.e;
                        aVar.l.add(aVar2);
                        aVar2.k.add(this.e);
                        this.b.f.h.k.add(this.e);
                        this.b.f.i.k.add(this.e);
                        androidx.constraintlayout.core.widgets.analyzer.a aVar3 = this.e;
                        aVar3.b = true;
                        aVar3.k.add(this.h);
                        this.e.k.add(this.i);
                        this.h.l.add(this.e);
                        this.i.l.add(this.e);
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
        }
        ConstraintWidget constraintWidget4 = this.b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.X;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f != null) {
            if (constraintWidget4.h0()) {
                this.h.f = this.b.X[0].f();
                this.i.f = -this.b.X[1].f();
                return;
            }
            DependencyNode h5 = h(this.b.X[0]);
            DependencyNode h6 = h(this.b.X[1]);
            if (h5 != null) {
                h5.b(this);
            }
            if (h6 != null) {
                h6.b(this);
            }
            this.j = WidgetRun.RunType.CENTER;
        } else if (constraintAnchor5 != null) {
            DependencyNode h7 = h(constraintAnchor4);
            if (h7 != null) {
                b(this.h, h7, this.b.X[0].f());
                c(this.i, this.h, 1, this.e);
            }
        } else {
            ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
            if (constraintAnchor6.f != null) {
                DependencyNode h8 = h(constraintAnchor6);
                if (h8 != null) {
                    b(this.i, h8, -this.b.X[1].f());
                    c(this.h, this.i, -1, this.e);
                }
            } else if (!(constraintWidget4 instanceof t23) && constraintWidget4.M() != null) {
                b(this.h, this.b.M().e.h, this.b.W());
                c(this.i, this.h, 1, this.e);
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.h;
        if (dependencyNode.j) {
            this.b.j1(dependencyNode.g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.b.v == 0) {
            return true;
        }
        return false;
    }

    public final void q(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 != 0) {
                if (i5 == 1) {
                    iArr[0] = i6;
                    iArr[1] = (int) ((i6 * f) + 0.5f);
                    return;
                }
                return;
            }
            iArr[0] = (int) ((i7 * f) + 0.5f);
            iArr[1] = i7;
            return;
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    public void r() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.b.v();
    }
}
