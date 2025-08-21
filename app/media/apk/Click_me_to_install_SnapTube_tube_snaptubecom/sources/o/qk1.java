package o;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import o.e80;
/* loaded from: classes.dex */
public class qk1 {
    public androidx.constraintlayout.core.widgets.d a;
    public androidx.constraintlayout.core.widgets.d d;
    public boolean b = true;
    public boolean c = true;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public e80.b g = null;
    public e80.a h = new e80.a();
    public ArrayList i = new ArrayList();

    public qk1(androidx.constraintlayout.core.widgets.d dVar) {
        this.a = dVar;
        this.d = dVar;
    }

    public final void a(DependencyNode dependencyNode, int i, int i2, DependencyNode dependencyNode2, ArrayList arrayList, km6 km6Var) {
        WidgetRun widgetRun = dependencyNode.d;
        if (widgetRun.c == null) {
            androidx.constraintlayout.core.widgets.d dVar = this.a;
            if (widgetRun != dVar.e && widgetRun != dVar.f) {
                if (km6Var == null) {
                    km6Var = new km6(widgetRun, i2);
                    arrayList.add(km6Var);
                }
                widgetRun.c = km6Var;
                km6Var.a(widgetRun);
                for (nk1 nk1Var : widgetRun.h.k) {
                    if (nk1Var instanceof DependencyNode) {
                        a((DependencyNode) nk1Var, i, 0, dependencyNode2, arrayList, km6Var);
                    }
                }
                for (nk1 nk1Var2 : widgetRun.i.k) {
                    if (nk1Var2 instanceof DependencyNode) {
                        a((DependencyNode) nk1Var2, i, 1, dependencyNode2, arrayList, km6Var);
                    }
                }
                if (i == 1 && (widgetRun instanceof androidx.constraintlayout.core.widgets.analyzer.d)) {
                    for (nk1 nk1Var3 : ((androidx.constraintlayout.core.widgets.analyzer.d) widgetRun).k.k) {
                        if (nk1Var3 instanceof DependencyNode) {
                            a((DependencyNode) nk1Var3, i, 2, dependencyNode2, arrayList, km6Var);
                        }
                    }
                }
                for (DependencyNode dependencyNode3 : widgetRun.h.l) {
                    if (dependencyNode3 == dependencyNode2) {
                        km6Var.b = true;
                    }
                    a(dependencyNode3, i, 0, dependencyNode2, arrayList, km6Var);
                }
                for (DependencyNode dependencyNode4 : widgetRun.i.l) {
                    if (dependencyNode4 == dependencyNode2) {
                        km6Var.b = true;
                    }
                    a(dependencyNode4, i, 1, dependencyNode2, arrayList, km6Var);
                }
                if (i == 1 && (widgetRun instanceof androidx.constraintlayout.core.widgets.analyzer.d)) {
                    for (DependencyNode dependencyNode5 : ((androidx.constraintlayout.core.widgets.analyzer.d) widgetRun).k.l) {
                        a(dependencyNode5, i, 2, dependencyNode2, arrayList, km6Var);
                    }
                }
            }
        }
    }

    public final boolean b(androidx.constraintlayout.core.widgets.d dVar) {
        int i;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int i2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        Iterator it2 = dVar.T0.iterator();
        while (it2.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it2.next();
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.a0;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[1];
            if (constraintWidget.U() == 8) {
                constraintWidget.a = true;
            } else {
                if (constraintWidget.A < 1.0f && dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.v = 2;
                }
                if (constraintWidget.D < 1.0f && dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.w = 2;
                }
                if (constraintWidget.x() > 0.0f) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour5 == dimensionBehaviour7 && (dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.v = 3;
                    } else if (dimensionBehaviour6 == dimensionBehaviour7 && (dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.w = 3;
                    } else if (dimensionBehaviour5 == dimensionBehaviour7 && dimensionBehaviour6 == dimensionBehaviour7) {
                        if (constraintWidget.v == 0) {
                            constraintWidget.v = 3;
                        }
                        if (constraintWidget.w == 0) {
                            constraintWidget.w = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour5 == dimensionBehaviour8 && constraintWidget.v == 1 && (constraintWidget.P.f == null || constraintWidget.R.f == null)) {
                    dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = dimensionBehaviour5;
                if (dimensionBehaviour6 == dimensionBehaviour8 && constraintWidget.w == 1 && (constraintWidget.Q.f == null || constraintWidget.S.f == null)) {
                    dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = dimensionBehaviour6;
                androidx.constraintlayout.core.widgets.analyzer.c cVar = constraintWidget.e;
                cVar.d = dimensionBehaviour9;
                int i3 = constraintWidget.v;
                cVar.a = i3;
                androidx.constraintlayout.core.widgets.analyzer.d dVar2 = constraintWidget.f;
                dVar2.d = dimensionBehaviour10;
                int i4 = constraintWidget.w;
                dVar2.a = i4;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if ((dimensionBehaviour9 != dimensionBehaviour11 && dimensionBehaviour9 != ConstraintWidget.DimensionBehaviour.FIXED && dimensionBehaviour9 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour10 != dimensionBehaviour11 && dimensionBehaviour10 != ConstraintWidget.DimensionBehaviour.FIXED && dimensionBehaviour10 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    if (dimensionBehaviour9 == dimensionBehaviour8 && (dimensionBehaviour10 == (dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour10 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i3 == 3) {
                            if (dimensionBehaviour10 == dimensionBehaviour4) {
                                l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour4, 0);
                            }
                            int z = constraintWidget.z();
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.FIXED;
                            l(constraintWidget, dimensionBehaviour12, (int) ((z * constraintWidget.e0) + 0.5f), dimensionBehaviour12, z);
                            constraintWidget.e.e.d(constraintWidget.V());
                            constraintWidget.f.e.d(constraintWidget.z());
                            constraintWidget.a = true;
                        } else if (i3 == 1) {
                            l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour10, 0);
                            constraintWidget.e.e.m = constraintWidget.V();
                        } else if (i3 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = dVar.a0[0];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour13 == dimensionBehaviour14 || dimensionBehaviour13 == dimensionBehaviour11) {
                                l(constraintWidget, dimensionBehaviour14, (int) ((constraintWidget.A * dVar.V()) + 0.5f), dimensionBehaviour10, constraintWidget.z());
                                constraintWidget.e.e.d(constraintWidget.V());
                                constraintWidget.f.e.d(constraintWidget.z());
                                constraintWidget.a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr = constraintWidget.X;
                            if (constraintAnchorArr[0].f == null || constraintAnchorArr[1].f == null) {
                                l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour10, 0);
                                constraintWidget.e.e.d(constraintWidget.V());
                                constraintWidget.f.e.d(constraintWidget.z());
                                constraintWidget.a = true;
                            }
                        }
                    }
                    if (dimensionBehaviour10 == dimensionBehaviour8 && (dimensionBehaviour9 == (dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i4 == 3) {
                            if (dimensionBehaviour9 == dimensionBehaviour3) {
                                l(constraintWidget, dimensionBehaviour3, 0, dimensionBehaviour3, 0);
                            }
                            int V = constraintWidget.V();
                            float f = constraintWidget.e0;
                            if (constraintWidget.y() == -1) {
                                f = 1.0f / f;
                            }
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = ConstraintWidget.DimensionBehaviour.FIXED;
                            l(constraintWidget, dimensionBehaviour15, V, dimensionBehaviour15, (int) ((V * f) + 0.5f));
                            constraintWidget.e.e.d(constraintWidget.V());
                            constraintWidget.f.e.d(constraintWidget.z());
                            constraintWidget.a = true;
                        } else if (i4 == 1) {
                            l(constraintWidget, dimensionBehaviour9, 0, dimensionBehaviour3, 0);
                            constraintWidget.f.e.m = constraintWidget.z();
                        } else if (i4 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = dVar.a0[1];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour16 == dimensionBehaviour17 || dimensionBehaviour16 == dimensionBehaviour11) {
                                l(constraintWidget, dimensionBehaviour9, constraintWidget.V(), dimensionBehaviour17, (int) ((constraintWidget.D * dVar.z()) + 0.5f));
                                constraintWidget.e.e.d(constraintWidget.V());
                                constraintWidget.f.e.d(constraintWidget.z());
                                constraintWidget.a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr2 = constraintWidget.X;
                            if (constraintAnchorArr2[2].f == null || constraintAnchorArr2[3].f == null) {
                                l(constraintWidget, dimensionBehaviour3, 0, dimensionBehaviour10, 0);
                                constraintWidget.e.e.d(constraintWidget.V());
                                constraintWidget.f.e.d(constraintWidget.z());
                                constraintWidget.a = true;
                            }
                        }
                    }
                    if (dimensionBehaviour9 == dimensionBehaviour8 && dimensionBehaviour10 == dimensionBehaviour8) {
                        if (i3 != 1 && i4 != 1) {
                            if (i4 == 2 && i3 == 2) {
                                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = dVar.a0;
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = dimensionBehaviourArr2[0];
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour19 = ConstraintWidget.DimensionBehaviour.FIXED;
                                if (dimensionBehaviour18 == dimensionBehaviour19 && dimensionBehaviourArr2[1] == dimensionBehaviour19) {
                                    l(constraintWidget, dimensionBehaviour19, (int) ((constraintWidget.A * dVar.V()) + 0.5f), dimensionBehaviour19, (int) ((constraintWidget.D * dVar.z()) + 0.5f));
                                    constraintWidget.e.e.d(constraintWidget.V());
                                    constraintWidget.f.e.d(constraintWidget.z());
                                    constraintWidget.a = true;
                                }
                            }
                        } else {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour20 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            l(constraintWidget, dimensionBehaviour20, 0, dimensionBehaviour20, 0);
                            constraintWidget.e.e.m = constraintWidget.V();
                            constraintWidget.f.e.m = constraintWidget.z();
                        }
                    }
                } else {
                    int V2 = constraintWidget.V();
                    if (dimensionBehaviour9 == dimensionBehaviour11) {
                        i = (dVar.V() - constraintWidget.P.g) - constraintWidget.R.g;
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i = V2;
                        dimensionBehaviour = dimensionBehaviour9;
                    }
                    int z2 = constraintWidget.z();
                    if (dimensionBehaviour10 == dimensionBehaviour11) {
                        i2 = (dVar.z() - constraintWidget.Q.g) - constraintWidget.S.g;
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i2 = z2;
                        dimensionBehaviour2 = dimensionBehaviour10;
                    }
                    l(constraintWidget, dimensionBehaviour, i, dimensionBehaviour2, i2);
                    constraintWidget.e.e.d(constraintWidget.V());
                    constraintWidget.f.e.d(constraintWidget.z());
                    constraintWidget.a = true;
                }
            }
        }
        return false;
    }

    public void c() {
        d(this.e);
        this.i.clear();
        km6.h = 0;
        i(this.a.e, 0, this.i);
        i(this.a.f, 1, this.i);
        this.b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.d.e.f();
        this.d.f.f();
        arrayList.add(this.d.e);
        arrayList.add(this.d.f);
        Iterator it2 = this.d.T0.iterator();
        HashSet hashSet = null;
        while (it2.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it2.next();
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                arrayList.add(new y03(constraintWidget));
            } else {
                if (constraintWidget.h0()) {
                    if (constraintWidget.c == null) {
                        constraintWidget.c = new vj0(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.c);
                } else {
                    arrayList.add(constraintWidget.e);
                }
                if (constraintWidget.j0()) {
                    if (constraintWidget.d == null) {
                        constraintWidget.d = new vj0(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.d);
                } else {
                    arrayList.add(constraintWidget.f);
                }
                if (constraintWidget instanceof u23) {
                    arrayList.add(new androidx.constraintlayout.core.widgets.analyzer.b(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((WidgetRun) it3.next()).f();
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it4.next();
            if (widgetRun.b != this.d) {
                widgetRun.d();
            }
        }
    }

    public final int e(androidx.constraintlayout.core.widgets.d dVar, int i) {
        int size = this.i.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = Math.max(j, ((km6) this.i.get(i2)).b(dVar, i));
        }
        return (int) j;
    }

    public boolean f(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.b || this.c) {
            Iterator it2 = this.a.T0.iterator();
            while (it2.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it2.next();
                constraintWidget.p();
                constraintWidget.a = false;
                constraintWidget.e.r();
                constraintWidget.f.q();
            }
            this.a.p();
            androidx.constraintlayout.core.widgets.d dVar = this.a;
            dVar.a = false;
            dVar.e.r();
            this.a.f.q();
            this.c = false;
        }
        if (b(this.d)) {
            return false;
        }
        this.a.j1(0);
        this.a.k1(0);
        ConstraintWidget.DimensionBehaviour w = this.a.w(0);
        ConstraintWidget.DimensionBehaviour w2 = this.a.w(1);
        if (this.b) {
            c();
        }
        int W = this.a.W();
        int X = this.a.X();
        this.a.e.h.d(W);
        this.a.f.h.d(X);
        m();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (w == dimensionBehaviour || w2 == dimensionBehaviour) {
            if (z) {
                Iterator it3 = this.e.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    } else if (!((WidgetRun) it3.next()).m()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z && w == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.a.M0(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar2 = this.a;
                dVar2.h1(e(dVar2, 0));
                androidx.constraintlayout.core.widgets.d dVar3 = this.a;
                dVar3.e.e.d(dVar3.V());
            }
            if (z && w2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.a.d1(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar4 = this.a;
                dVar4.I0(e(dVar4, 1));
                androidx.constraintlayout.core.widgets.d dVar5 = this.a;
                dVar5.f.e.d(dVar5.z());
            }
        }
        androidx.constraintlayout.core.widgets.d dVar6 = this.a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar6.a0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour2 != dimensionBehaviour3 && dimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            z2 = false;
        } else {
            int V = dVar6.V() + W;
            this.a.e.i.d(V);
            this.a.e.e.d(V - W);
            m();
            androidx.constraintlayout.core.widgets.d dVar7 = this.a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dVar7.a0[1];
            if (dimensionBehaviour4 == dimensionBehaviour3 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int z4 = dVar7.z() + X;
                this.a.f.i.d(z4);
                this.a.f.e.d(z4 - X);
            }
            m();
            z2 = true;
        }
        Iterator it4 = this.e.iterator();
        while (it4.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it4.next();
            if (widgetRun.b != this.a || widgetRun.g) {
                widgetRun.e();
            }
        }
        Iterator it5 = this.e.iterator();
        while (true) {
            if (it5.hasNext()) {
                WidgetRun widgetRun2 = (WidgetRun) it5.next();
                if (z2 || widgetRun2.b != this.a) {
                    if (!widgetRun2.h.j) {
                        break;
                    }
                    if (!widgetRun2.i.j) {
                        if (!(widgetRun2 instanceof y03)) {
                            break;
                        }
                    }
                    if (!widgetRun2.e.j && !(widgetRun2 instanceof vj0) && !(widgetRun2 instanceof y03)) {
                        break;
                    }
                }
            } else {
                z3 = true;
                break;
            }
        }
        this.a.M0(w);
        this.a.d1(w2);
        return z3;
    }

    public boolean g(boolean z) {
        if (this.b) {
            Iterator it2 = this.a.T0.iterator();
            while (it2.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it2.next();
                constraintWidget.p();
                constraintWidget.a = false;
                androidx.constraintlayout.core.widgets.analyzer.c cVar = constraintWidget.e;
                cVar.e.j = false;
                cVar.g = false;
                cVar.r();
                androidx.constraintlayout.core.widgets.analyzer.d dVar = constraintWidget.f;
                dVar.e.j = false;
                dVar.g = false;
                dVar.q();
            }
            this.a.p();
            androidx.constraintlayout.core.widgets.d dVar2 = this.a;
            dVar2.a = false;
            androidx.constraintlayout.core.widgets.analyzer.c cVar2 = dVar2.e;
            cVar2.e.j = false;
            cVar2.g = false;
            cVar2.r();
            androidx.constraintlayout.core.widgets.analyzer.d dVar3 = this.a.f;
            dVar3.e.j = false;
            dVar3.g = false;
            dVar3.q();
            c();
        }
        if (b(this.d)) {
            return false;
        }
        this.a.j1(0);
        this.a.k1(0);
        this.a.e.h.d(0);
        this.a.f.h.d(0);
        return true;
    }

    public boolean h(boolean z, int i) {
        boolean z2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z3 = false;
        ConstraintWidget.DimensionBehaviour w = this.a.w(0);
        ConstraintWidget.DimensionBehaviour w2 = this.a.w(1);
        int W = this.a.W();
        int X = this.a.X();
        if (z && (w == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || w2 == dimensionBehaviour)) {
            Iterator it2 = this.e.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                WidgetRun widgetRun = (WidgetRun) it2.next();
                if (widgetRun.f == i && !widgetRun.m()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && w == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.a.M0(ConstraintWidget.DimensionBehaviour.FIXED);
                    androidx.constraintlayout.core.widgets.d dVar = this.a;
                    dVar.h1(e(dVar, 0));
                    androidx.constraintlayout.core.widgets.d dVar2 = this.a;
                    dVar2.e.e.d(dVar2.V());
                }
            } else if (z && w2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.a.d1(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar3 = this.a;
                dVar3.I0(e(dVar3, 1));
                androidx.constraintlayout.core.widgets.d dVar4 = this.a;
                dVar4.f.e.d(dVar4.z());
            }
        }
        if (i == 0) {
            androidx.constraintlayout.core.widgets.d dVar5 = this.a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar5.a0[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int V = dVar5.V() + W;
                this.a.e.i.d(V);
                this.a.e.e.d(V - W);
                z2 = true;
            }
            z2 = false;
        } else {
            androidx.constraintlayout.core.widgets.d dVar6 = this.a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dVar6.a0[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int z4 = dVar6.z() + X;
                this.a.f.i.d(z4);
                this.a.f.e.d(z4 - X);
                z2 = true;
            }
            z2 = false;
        }
        m();
        Iterator it3 = this.e.iterator();
        while (it3.hasNext()) {
            WidgetRun widgetRun2 = (WidgetRun) it3.next();
            if (widgetRun2.f == i && (widgetRun2.b != this.a || widgetRun2.g)) {
                widgetRun2.e();
            }
        }
        Iterator it4 = this.e.iterator();
        while (true) {
            if (it4.hasNext()) {
                WidgetRun widgetRun3 = (WidgetRun) it4.next();
                if (widgetRun3.f == i && (z2 || widgetRun3.b != this.a)) {
                    if (!widgetRun3.h.j) {
                        break;
                    } else if (!widgetRun3.i.j) {
                        break;
                    } else if (!(widgetRun3 instanceof vj0) && !widgetRun3.e.j) {
                        break;
                    }
                }
            } else {
                z3 = true;
                break;
            }
        }
        this.a.M0(w);
        this.a.d1(w2);
        return z3;
    }

    public final void i(WidgetRun widgetRun, int i, ArrayList arrayList) {
        for (nk1 nk1Var : widgetRun.h.k) {
            if (nk1Var instanceof DependencyNode) {
                a((DependencyNode) nk1Var, i, 0, widgetRun.i, arrayList, null);
            } else if (nk1Var instanceof WidgetRun) {
                a(((WidgetRun) nk1Var).h, i, 0, widgetRun.i, arrayList, null);
            }
        }
        for (nk1 nk1Var2 : widgetRun.i.k) {
            if (nk1Var2 instanceof DependencyNode) {
                a((DependencyNode) nk1Var2, i, 1, widgetRun.h, arrayList, null);
            } else if (nk1Var2 instanceof WidgetRun) {
                a(((WidgetRun) nk1Var2).i, i, 1, widgetRun.h, arrayList, null);
            }
        }
        if (i == 1) {
            for (nk1 nk1Var3 : ((androidx.constraintlayout.core.widgets.analyzer.d) widgetRun).k.k) {
                if (nk1Var3 instanceof DependencyNode) {
                    a((DependencyNode) nk1Var3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    public void j() {
        this.b = true;
    }

    public void k() {
        this.c = true;
    }

    public final void l(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        e80.a aVar = this.h;
        aVar.a = dimensionBehaviour;
        aVar.b = dimensionBehaviour2;
        aVar.c = i;
        aVar.d = i2;
        this.g.b(constraintWidget, aVar);
        constraintWidget.h1(this.h.e);
        constraintWidget.I0(this.h.f);
        constraintWidget.H0(this.h.h);
        constraintWidget.x0(this.h.g);
    }

    public void m() {
        boolean z;
        androidx.constraintlayout.core.widgets.analyzer.a aVar;
        Iterator it2 = this.a.T0.iterator();
        while (it2.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it2.next();
            if (!constraintWidget.a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.a0;
                boolean z2 = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i = constraintWidget.v;
                int i2 = constraintWidget.w;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour != dimensionBehaviour3 && (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || i != 1)) {
                    z = false;
                } else {
                    z = true;
                }
                if (dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i2 == 1)) {
                    z2 = true;
                }
                androidx.constraintlayout.core.widgets.analyzer.a aVar2 = constraintWidget.e.e;
                boolean z3 = aVar2.j;
                androidx.constraintlayout.core.widgets.analyzer.a aVar3 = constraintWidget.f.e;
                boolean z4 = aVar3.j;
                if (z3 && z4) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    l(constraintWidget, dimensionBehaviour4, aVar2.g, dimensionBehaviour4, aVar3.g);
                    constraintWidget.a = true;
                } else if (z3 && z2) {
                    l(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, aVar2.g, dimensionBehaviour3, aVar3.g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f.e.m = constraintWidget.z();
                    } else {
                        constraintWidget.f.e.d(constraintWidget.z());
                        constraintWidget.a = true;
                    }
                } else if (z4 && z) {
                    l(constraintWidget, dimensionBehaviour3, aVar2.g, ConstraintWidget.DimensionBehaviour.FIXED, aVar3.g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.e.e.m = constraintWidget.V();
                    } else {
                        constraintWidget.e.e.d(constraintWidget.V());
                        constraintWidget.a = true;
                    }
                }
                if (constraintWidget.a && (aVar = constraintWidget.f.l) != null) {
                    aVar.d(constraintWidget.r());
                }
            }
        }
    }

    public void n(e80.b bVar) {
        this.g = bVar;
    }
}
