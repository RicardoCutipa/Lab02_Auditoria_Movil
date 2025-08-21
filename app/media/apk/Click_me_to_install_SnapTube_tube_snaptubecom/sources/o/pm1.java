package o;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;
import o.e80;
/* loaded from: classes.dex */
public class pm1 {
    public static e80.a a = new e80.a();
    public static int b = 0;
    public static int c = 0;

    public static boolean a(int i, ConstraintWidget constraintWidget) {
        androidx.constraintlayout.core.widgets.d dVar;
        boolean z;
        boolean z2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour C = constraintWidget.C();
        ConstraintWidget.DimensionBehaviour S = constraintWidget.S();
        if (constraintWidget.M() != null) {
            dVar = (androidx.constraintlayout.core.widgets.d) constraintWidget.M();
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (dVar != null) {
            dVar.S();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (C != dimensionBehaviour5 && !constraintWidget.m0() && C != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && ((C != (dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) || constraintWidget.v != 0 || constraintWidget.e0 != 0.0f || !constraintWidget.Z(0)) && (C != dimensionBehaviour2 || constraintWidget.v != 1 || !constraintWidget.c0(0, constraintWidget.V())))) {
            z = false;
        } else {
            z = true;
        }
        if (S != dimensionBehaviour5 && !constraintWidget.n0() && S != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && ((S != (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) || constraintWidget.w != 0 || constraintWidget.e0 != 0.0f || !constraintWidget.Z(1)) && (C != dimensionBehaviour || constraintWidget.w != 1 || !constraintWidget.c0(1, constraintWidget.z())))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (constraintWidget.e0 > 0.0f && (z || z2)) {
            return true;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    public static void b(int i, ConstraintWidget constraintWidget, e80.b bVar, boolean z) {
        boolean z2;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        if (constraintWidget.f0()) {
            return;
        }
        b++;
        if (!(constraintWidget instanceof androidx.constraintlayout.core.widgets.d) && constraintWidget.l0()) {
            int i2 = i + 1;
            if (a(i2, constraintWidget)) {
                androidx.constraintlayout.core.widgets.d.P1(i2, constraintWidget, bVar, new e80.a(), e80.a.k);
            }
        }
        ConstraintAnchor q = constraintWidget.q(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor q2 = constraintWidget.q(ConstraintAnchor.Type.RIGHT);
        int e = q.e();
        int e2 = q2.e();
        if (q.d() != null && q.n()) {
            Iterator it2 = q.d().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor constraintAnchor6 = (ConstraintAnchor) it2.next();
                ConstraintWidget constraintWidget2 = constraintAnchor6.d;
                int i3 = i + 1;
                boolean a2 = a(i3, constraintWidget2);
                if (constraintWidget2.l0() && a2) {
                    androidx.constraintlayout.core.widgets.d.P1(i3, constraintWidget2, bVar, new e80.a(), e80.a.k);
                }
                ConstraintWidget.DimensionBehaviour C = constraintWidget2.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (C == dimensionBehaviour && !a2) {
                    if (constraintWidget2.C() == dimensionBehaviour && constraintWidget2.z >= 0 && constraintWidget2.y >= 0 && (constraintWidget2.U() == 8 || (constraintWidget2.v == 0 && constraintWidget2.x() == 0.0f))) {
                        if (!constraintWidget2.h0() && !constraintWidget2.k0() && ((constraintAnchor6 == constraintWidget2.P && (constraintAnchor5 = constraintWidget2.R.f) != null && constraintAnchor5.n()) || (constraintAnchor6 == constraintWidget2.R && (constraintAnchor4 = constraintWidget2.P.f) != null && constraintAnchor4.n()))) {
                            if (!constraintWidget2.h0()) {
                                e(i3, constraintWidget, bVar, constraintWidget2, z);
                            }
                        }
                    }
                } else if (!constraintWidget2.l0()) {
                    ConstraintAnchor constraintAnchor7 = constraintWidget2.P;
                    if (constraintAnchor6 == constraintAnchor7 && constraintWidget2.R.f == null) {
                        int f = constraintAnchor7.f() + e;
                        constraintWidget2.C0(f, constraintWidget2.V() + f);
                        b(i3, constraintWidget2, bVar, z);
                    } else {
                        ConstraintAnchor constraintAnchor8 = constraintWidget2.R;
                        if (constraintAnchor6 == constraintAnchor8 && constraintAnchor7.f == null) {
                            int f2 = e - constraintAnchor8.f();
                            constraintWidget2.C0(f2 - constraintWidget2.V(), f2);
                            b(i3, constraintWidget2, bVar, z);
                        } else if (constraintAnchor6 == constraintAnchor7 && (constraintAnchor3 = constraintAnchor8.f) != null && constraintAnchor3.n() && !constraintWidget2.h0()) {
                            d(i3, bVar, constraintWidget2, z);
                        }
                    }
                }
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
            return;
        }
        if (q2.d() != null && q2.n()) {
            Iterator it3 = q2.d().iterator();
            while (it3.hasNext()) {
                ConstraintAnchor constraintAnchor9 = (ConstraintAnchor) it3.next();
                ConstraintWidget constraintWidget3 = constraintAnchor9.d;
                int i4 = i + 1;
                boolean a3 = a(i4, constraintWidget3);
                if (constraintWidget3.l0() && a3) {
                    androidx.constraintlayout.core.widgets.d.P1(i4, constraintWidget3, bVar, new e80.a(), e80.a.k);
                }
                if ((constraintAnchor9 == constraintWidget3.P && (constraintAnchor2 = constraintWidget3.R.f) != null && constraintAnchor2.n()) || (constraintAnchor9 == constraintWidget3.R && (constraintAnchor = constraintWidget3.P.f) != null && constraintAnchor.n())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ConstraintWidget.DimensionBehaviour C2 = constraintWidget3.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (C2 == dimensionBehaviour2 && !a3) {
                    if (constraintWidget3.C() == dimensionBehaviour2 && constraintWidget3.z >= 0 && constraintWidget3.y >= 0 && (constraintWidget3.U() == 8 || (constraintWidget3.v == 0 && constraintWidget3.x() == 0.0f))) {
                        if (!constraintWidget3.h0() && !constraintWidget3.k0() && z2 && !constraintWidget3.h0()) {
                            e(i4, constraintWidget, bVar, constraintWidget3, z);
                        }
                    }
                } else if (!constraintWidget3.l0()) {
                    ConstraintAnchor constraintAnchor10 = constraintWidget3.P;
                    if (constraintAnchor9 == constraintAnchor10 && constraintWidget3.R.f == null) {
                        int f3 = constraintAnchor10.f() + e2;
                        constraintWidget3.C0(f3, constraintWidget3.V() + f3);
                        b(i4, constraintWidget3, bVar, z);
                    } else {
                        ConstraintAnchor constraintAnchor11 = constraintWidget3.R;
                        if (constraintAnchor9 == constraintAnchor11 && constraintAnchor10.f == null) {
                            int f4 = e2 - constraintAnchor11.f();
                            constraintWidget3.C0(f4 - constraintWidget3.V(), f4);
                            b(i4, constraintWidget3, bVar, z);
                        } else if (z2 && !constraintWidget3.h0()) {
                            d(i4, bVar, constraintWidget3, z);
                        }
                    }
                }
            }
        }
        constraintWidget.p0();
    }

    public static void c(int i, androidx.constraintlayout.core.widgets.a aVar, e80.b bVar, int i2, boolean z) {
        if (aVar.q1()) {
            if (i2 == 0) {
                b(i + 1, aVar, bVar, z);
            } else {
                i(i + 1, aVar, bVar);
            }
        }
    }

    public static void d(int i, e80.b bVar, ConstraintWidget constraintWidget, boolean z) {
        float f;
        float A = constraintWidget.A();
        int e = constraintWidget.P.f.e();
        int e2 = constraintWidget.R.f.e();
        int f2 = constraintWidget.P.f() + e;
        int f3 = e2 - constraintWidget.R.f();
        if (e == e2) {
            A = 0.5f;
        } else {
            e = f2;
            e2 = f3;
        }
        int V = constraintWidget.V();
        int i2 = (e2 - e) - V;
        if (e > e2) {
            i2 = (e - e2) - V;
        }
        if (i2 > 0) {
            f = (A * i2) + 0.5f;
        } else {
            f = A * i2;
        }
        int i3 = ((int) f) + e;
        int i4 = i3 + V;
        if (e > e2) {
            i4 = i3 - V;
        }
        constraintWidget.C0(i3, i4);
        b(i + 1, constraintWidget, bVar, z);
    }

    public static void e(int i, ConstraintWidget constraintWidget, e80.b bVar, ConstraintWidget constraintWidget2, boolean z) {
        int V;
        float A = constraintWidget2.A();
        int e = constraintWidget2.P.f.e() + constraintWidget2.P.f();
        int e2 = constraintWidget2.R.f.e() - constraintWidget2.R.f();
        if (e2 >= e) {
            int V2 = constraintWidget2.V();
            if (constraintWidget2.U() != 8) {
                int i2 = constraintWidget2.v;
                if (i2 == 2) {
                    if (constraintWidget instanceof androidx.constraintlayout.core.widgets.d) {
                        V = constraintWidget.V();
                    } else {
                        V = constraintWidget.M().V();
                    }
                    V2 = (int) (constraintWidget2.A() * 0.5f * V);
                } else if (i2 == 0) {
                    V2 = e2 - e;
                }
                V2 = Math.max(constraintWidget2.y, V2);
                int i3 = constraintWidget2.z;
                if (i3 > 0) {
                    V2 = Math.min(i3, V2);
                }
            }
            int i4 = e + ((int) ((A * ((e2 - e) - V2)) + 0.5f));
            constraintWidget2.C0(i4, V2 + i4);
            b(i + 1, constraintWidget2, bVar, z);
        }
    }

    public static void f(int i, e80.b bVar, ConstraintWidget constraintWidget) {
        float f;
        float Q = constraintWidget.Q();
        int e = constraintWidget.Q.f.e();
        int e2 = constraintWidget.S.f.e();
        int f2 = constraintWidget.Q.f() + e;
        int f3 = e2 - constraintWidget.S.f();
        if (e == e2) {
            Q = 0.5f;
        } else {
            e = f2;
            e2 = f3;
        }
        int z = constraintWidget.z();
        int i2 = (e2 - e) - z;
        if (e > e2) {
            i2 = (e - e2) - z;
        }
        if (i2 > 0) {
            f = (Q * i2) + 0.5f;
        } else {
            f = Q * i2;
        }
        int i3 = (int) f;
        int i4 = e + i3;
        int i5 = i4 + z;
        if (e > e2) {
            i4 = e - i3;
            i5 = i4 - z;
        }
        constraintWidget.F0(i4, i5);
        i(i + 1, constraintWidget, bVar);
    }

    public static void g(int i, ConstraintWidget constraintWidget, e80.b bVar, ConstraintWidget constraintWidget2) {
        int z;
        float Q = constraintWidget2.Q();
        int e = constraintWidget2.Q.f.e() + constraintWidget2.Q.f();
        int e2 = constraintWidget2.S.f.e() - constraintWidget2.S.f();
        if (e2 >= e) {
            int z2 = constraintWidget2.z();
            if (constraintWidget2.U() != 8) {
                int i2 = constraintWidget2.w;
                if (i2 == 2) {
                    if (constraintWidget instanceof androidx.constraintlayout.core.widgets.d) {
                        z = constraintWidget.z();
                    } else {
                        z = constraintWidget.M().z();
                    }
                    z2 = (int) (Q * 0.5f * z);
                } else if (i2 == 0) {
                    z2 = e2 - e;
                }
                z2 = Math.max(constraintWidget2.B, z2);
                int i3 = constraintWidget2.C;
                if (i3 > 0) {
                    z2 = Math.min(i3, z2);
                }
            }
            int i4 = e + ((int) ((Q * ((e2 - e) - z2)) + 0.5f));
            constraintWidget2.F0(i4, z2 + i4);
            i(i + 1, constraintWidget2, bVar);
        }
    }

    public static void h(androidx.constraintlayout.core.widgets.d dVar, e80.b bVar) {
        ConstraintWidget.DimensionBehaviour C = dVar.C();
        ConstraintWidget.DimensionBehaviour S = dVar.S();
        b = 0;
        c = 0;
        dVar.v0();
        ArrayList o1 = dVar.o1();
        int size = o1.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintWidget) o1.get(i)).v0();
        }
        boolean M1 = dVar.M1();
        if (C == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.C0(0, dVar.V());
        } else {
            dVar.D0(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) o1.get(i2);
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
                if (fVar.p1() == 1) {
                    if (fVar.q1() != -1) {
                        fVar.t1(fVar.q1());
                    } else if (fVar.r1() != -1 && dVar.m0()) {
                        fVar.t1(dVar.V() - fVar.r1());
                    } else if (dVar.m0()) {
                        fVar.t1((int) ((fVar.s1() * dVar.V()) + 0.5f));
                    }
                    z = true;
                }
            } else if ((constraintWidget instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) constraintWidget).u1() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) o1.get(i3);
                if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.f) {
                    androidx.constraintlayout.core.widgets.f fVar2 = (androidx.constraintlayout.core.widgets.f) constraintWidget2;
                    if (fVar2.p1() == 1) {
                        b(0, fVar2, bVar, M1);
                    }
                }
            }
        }
        b(0, dVar, bVar, M1);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) o1.get(i4);
                if (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) constraintWidget3;
                    if (aVar.u1() == 0) {
                        c(0, aVar, bVar, 0, M1);
                    }
                }
            }
        }
        if (S == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.F0(0, dVar.z());
        } else {
            dVar.E0(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget4 = (ConstraintWidget) o1.get(i5);
            if (constraintWidget4 instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar3 = (androidx.constraintlayout.core.widgets.f) constraintWidget4;
                if (fVar3.p1() == 0) {
                    if (fVar3.q1() != -1) {
                        fVar3.t1(fVar3.q1());
                    } else if (fVar3.r1() != -1 && dVar.n0()) {
                        fVar3.t1(dVar.z() - fVar3.r1());
                    } else if (dVar.n0()) {
                        fVar3.t1((int) ((fVar3.s1() * dVar.z()) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) constraintWidget4).u1() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) o1.get(i6);
                if (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.f) {
                    androidx.constraintlayout.core.widgets.f fVar4 = (androidx.constraintlayout.core.widgets.f) constraintWidget5;
                    if (fVar4.p1() == 0) {
                        i(1, fVar4, bVar);
                    }
                }
            }
        }
        i(0, dVar, bVar);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) o1.get(i7);
                if (constraintWidget6 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) constraintWidget6;
                    if (aVar2.u1() == 1) {
                        c(0, aVar2, bVar, 1, M1);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            ConstraintWidget constraintWidget7 = (ConstraintWidget) o1.get(i8);
            if (constraintWidget7.l0() && a(0, constraintWidget7)) {
                androidx.constraintlayout.core.widgets.d.P1(0, constraintWidget7, bVar, a, e80.a.k);
                if (constraintWidget7 instanceof androidx.constraintlayout.core.widgets.f) {
                    if (((androidx.constraintlayout.core.widgets.f) constraintWidget7).p1() == 0) {
                        i(0, constraintWidget7, bVar);
                    } else {
                        b(0, constraintWidget7, bVar, M1);
                    }
                } else {
                    b(0, constraintWidget7, bVar, M1);
                    i(0, constraintWidget7, bVar);
                }
            }
        }
    }

    public static void i(int i, ConstraintWidget constraintWidget, e80.b bVar) {
        boolean z;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        if (constraintWidget.o0()) {
            return;
        }
        c++;
        if (!(constraintWidget instanceof androidx.constraintlayout.core.widgets.d) && constraintWidget.l0()) {
            int i2 = i + 1;
            if (a(i2, constraintWidget)) {
                androidx.constraintlayout.core.widgets.d.P1(i2, constraintWidget, bVar, new e80.a(), e80.a.k);
            }
        }
        ConstraintAnchor q = constraintWidget.q(ConstraintAnchor.Type.TOP);
        ConstraintAnchor q2 = constraintWidget.q(ConstraintAnchor.Type.BOTTOM);
        int e = q.e();
        int e2 = q2.e();
        if (q.d() != null && q.n()) {
            Iterator it2 = q.d().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor constraintAnchor6 = (ConstraintAnchor) it2.next();
                ConstraintWidget constraintWidget2 = constraintAnchor6.d;
                int i3 = i + 1;
                boolean a2 = a(i3, constraintWidget2);
                if (constraintWidget2.l0() && a2) {
                    androidx.constraintlayout.core.widgets.d.P1(i3, constraintWidget2, bVar, new e80.a(), e80.a.k);
                }
                ConstraintWidget.DimensionBehaviour S = constraintWidget2.S();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (S == dimensionBehaviour && !a2) {
                    if (constraintWidget2.S() == dimensionBehaviour && constraintWidget2.C >= 0 && constraintWidget2.B >= 0 && (constraintWidget2.U() == 8 || (constraintWidget2.w == 0 && constraintWidget2.x() == 0.0f))) {
                        if (!constraintWidget2.j0() && !constraintWidget2.k0() && ((constraintAnchor6 == constraintWidget2.Q && (constraintAnchor5 = constraintWidget2.S.f) != null && constraintAnchor5.n()) || (constraintAnchor6 == constraintWidget2.S && (constraintAnchor4 = constraintWidget2.Q.f) != null && constraintAnchor4.n()))) {
                            if (!constraintWidget2.j0()) {
                                g(i3, constraintWidget, bVar, constraintWidget2);
                            }
                        }
                    }
                } else if (!constraintWidget2.l0()) {
                    ConstraintAnchor constraintAnchor7 = constraintWidget2.Q;
                    if (constraintAnchor6 == constraintAnchor7 && constraintWidget2.S.f == null) {
                        int f = constraintAnchor7.f() + e;
                        constraintWidget2.F0(f, constraintWidget2.z() + f);
                        i(i3, constraintWidget2, bVar);
                    } else {
                        ConstraintAnchor constraintAnchor8 = constraintWidget2.S;
                        if (constraintAnchor6 == constraintAnchor8 && constraintAnchor8.f == null) {
                            int f2 = e - constraintAnchor8.f();
                            constraintWidget2.F0(f2 - constraintWidget2.z(), f2);
                            i(i3, constraintWidget2, bVar);
                        } else if (constraintAnchor6 == constraintAnchor7 && (constraintAnchor3 = constraintAnchor8.f) != null && constraintAnchor3.n()) {
                            f(i3, bVar, constraintWidget2);
                        }
                    }
                }
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
            return;
        }
        if (q2.d() != null && q2.n()) {
            Iterator it3 = q2.d().iterator();
            while (it3.hasNext()) {
                ConstraintAnchor constraintAnchor9 = (ConstraintAnchor) it3.next();
                ConstraintWidget constraintWidget3 = constraintAnchor9.d;
                int i4 = i + 1;
                boolean a3 = a(i4, constraintWidget3);
                if (constraintWidget3.l0() && a3) {
                    androidx.constraintlayout.core.widgets.d.P1(i4, constraintWidget3, bVar, new e80.a(), e80.a.k);
                }
                if ((constraintAnchor9 == constraintWidget3.Q && (constraintAnchor2 = constraintWidget3.S.f) != null && constraintAnchor2.n()) || (constraintAnchor9 == constraintWidget3.S && (constraintAnchor = constraintWidget3.Q.f) != null && constraintAnchor.n())) {
                    z = true;
                } else {
                    z = false;
                }
                ConstraintWidget.DimensionBehaviour S2 = constraintWidget3.S();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (S2 == dimensionBehaviour2 && !a3) {
                    if (constraintWidget3.S() == dimensionBehaviour2 && constraintWidget3.C >= 0 && constraintWidget3.B >= 0 && (constraintWidget3.U() == 8 || (constraintWidget3.w == 0 && constraintWidget3.x() == 0.0f))) {
                        if (!constraintWidget3.j0() && !constraintWidget3.k0() && z && !constraintWidget3.j0()) {
                            g(i4, constraintWidget, bVar, constraintWidget3);
                        }
                    }
                } else if (!constraintWidget3.l0()) {
                    ConstraintAnchor constraintAnchor10 = constraintWidget3.Q;
                    if (constraintAnchor9 == constraintAnchor10 && constraintWidget3.S.f == null) {
                        int f3 = constraintAnchor10.f() + e2;
                        constraintWidget3.F0(f3, constraintWidget3.z() + f3);
                        i(i4, constraintWidget3, bVar);
                    } else {
                        ConstraintAnchor constraintAnchor11 = constraintWidget3.S;
                        if (constraintAnchor9 == constraintAnchor11 && constraintAnchor10.f == null) {
                            int f4 = e2 - constraintAnchor11.f();
                            constraintWidget3.F0(f4 - constraintWidget3.z(), f4);
                            i(i4, constraintWidget3, bVar);
                        } else if (z && !constraintWidget3.j0()) {
                            f(i4, bVar, constraintWidget3);
                        }
                    }
                }
            }
        }
        ConstraintAnchor q3 = constraintWidget.q(ConstraintAnchor.Type.BASELINE);
        if (q3.d() != null && q3.n()) {
            int e3 = q3.e();
            Iterator it4 = q3.d().iterator();
            while (it4.hasNext()) {
                ConstraintAnchor constraintAnchor12 = (ConstraintAnchor) it4.next();
                ConstraintWidget constraintWidget4 = constraintAnchor12.d;
                int i5 = i + 1;
                boolean a4 = a(i5, constraintWidget4);
                if (constraintWidget4.l0() && a4) {
                    androidx.constraintlayout.core.widgets.d.P1(i5, constraintWidget4, bVar, new e80.a(), e80.a.k);
                }
                if (constraintWidget4.S() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a4) {
                    if (!constraintWidget4.l0() && constraintAnchor12 == constraintWidget4.T) {
                        constraintWidget4.B0(constraintAnchor12.f() + e3);
                        i(i5, constraintWidget4, bVar);
                    }
                }
            }
        }
        constraintWidget.q0();
    }
}
