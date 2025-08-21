package o;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class e80 {
    public final ArrayList a = new ArrayList();
    public a b = new a();
    public androidx.constraintlayout.core.widgets.d c;

    /* loaded from: classes.dex */
    public static class a {
        public static int k = 0;
        public static int l = 1;
        public static int m = 2;
        public ConstraintWidget.DimensionBehaviour a;
        public ConstraintWidget.DimensionBehaviour b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();

        void b(ConstraintWidget constraintWidget, a aVar);
    }

    public e80(androidx.constraintlayout.core.widgets.d dVar) {
        this.c = dVar;
    }

    public final boolean a(b bVar, ConstraintWidget constraintWidget, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.b.a = constraintWidget.C();
        this.b.b = constraintWidget.S();
        this.b.c = constraintWidget.V();
        this.b.d = constraintWidget.z();
        a aVar = this.b;
        aVar.i = false;
        aVar.j = i;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            z = true;
        } else {
            z = false;
        }
        if (aVar.b == dimensionBehaviour2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && constraintWidget.e0 > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && constraintWidget.e0 > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 && constraintWidget.x[0] == 4) {
            aVar.a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z4 && constraintWidget.x[1] == 4) {
            aVar.b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        bVar.b(constraintWidget, aVar);
        constraintWidget.h1(this.b.e);
        constraintWidget.I0(this.b.f);
        constraintWidget.H0(this.b.h);
        constraintWidget.x0(this.b.g);
        a aVar2 = this.b;
        aVar2.j = a.k;
        return aVar2.i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008e, code lost:
        if (r8 != r9) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0095, code lost:
        if (r5.e0 <= 0.0f) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(androidx.constraintlayout.core.widgets.d r13) {
        /*
            r12 = this;
            java.util.ArrayList r0 = r13.T0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.Q1(r1)
            o.e80$b r2 = r13.F1()
            r3 = 0
            r4 = 0
        L12:
            if (r4 >= r0) goto Lb0
            java.util.ArrayList r5 = r13.T0
            java.lang.Object r5 = r5.get(r4)
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r5
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.f
            if (r6 == 0) goto L22
            goto Lac
        L22:
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.a
            if (r6 == 0) goto L28
            goto Lac
        L28:
            boolean r6 = r5.k0()
            if (r6 == 0) goto L30
            goto Lac
        L30:
            if (r1 == 0) goto L48
            androidx.constraintlayout.core.widgets.analyzer.c r6 = r5.e
            if (r6 == 0) goto L48
            androidx.constraintlayout.core.widgets.analyzer.d r7 = r5.f
            if (r7 == 0) goto L48
            androidx.constraintlayout.core.widgets.analyzer.a r6 = r6.e
            boolean r6 = r6.j
            if (r6 == 0) goto L48
            androidx.constraintlayout.core.widgets.analyzer.a r6 = r7.e
            boolean r6 = r6.j
            if (r6 == 0) goto L48
            goto Lac
        L48:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = r5.w(r3)
            r7 = 1
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = r5.w(r7)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r6 != r9) goto L61
            int r10 = r5.v
            if (r10 == r7) goto L61
            if (r8 != r9) goto L61
            int r10 = r5.w
            if (r10 == r7) goto L61
            r10 = 1
            goto L62
        L61:
            r10 = 0
        L62:
            if (r10 != 0) goto L98
            boolean r11 = r13.Q1(r7)
            if (r11 == 0) goto L98
            boolean r11 = r5 instanceof androidx.constraintlayout.core.widgets.i
            if (r11 != 0) goto L98
            if (r6 != r9) goto L7d
            int r11 = r5.v
            if (r11 != 0) goto L7d
            if (r8 == r9) goto L7d
            boolean r11 = r5.h0()
            if (r11 != 0) goto L7d
            r10 = 1
        L7d:
            if (r8 != r9) goto L8c
            int r11 = r5.w
            if (r11 != 0) goto L8c
            if (r6 == r9) goto L8c
            boolean r11 = r5.h0()
            if (r11 != 0) goto L8c
            r10 = 1
        L8c:
            if (r6 == r9) goto L90
            if (r8 != r9) goto L98
        L90:
            float r6 = r5.e0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L98
            goto L99
        L98:
            r7 = r10
        L99:
            if (r7 == 0) goto L9c
            goto Lac
        L9c:
            int r6 = o.e80.a.k
            r12.a(r2, r5, r6)
            o.qs4 r5 = r13.Z0
            if (r5 == 0) goto Lac
            long r6 = r5.a
            r8 = 1
            long r6 = r6 + r8
            r5.a = r6
        Lac:
            int r4 = r4 + 1
            goto L12
        Lb0:
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.e80.b(androidx.constraintlayout.core.widgets.d):void");
    }

    public final void c(androidx.constraintlayout.core.widgets.d dVar, String str, int i, int i2, int i3) {
        int K = dVar.K();
        int J = dVar.J();
        dVar.X0(0);
        dVar.W0(0);
        dVar.h1(i2);
        dVar.I0(i3);
        dVar.X0(K);
        dVar.W0(J);
        this.c.U1(i);
        this.c.p1();
    }

    public long d(androidx.constraintlayout.core.widgets.d dVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        boolean z;
        boolean z2;
        boolean z3;
        int i10;
        int i11;
        boolean z4;
        boolean z5;
        boolean z6;
        int i12;
        b bVar;
        int i13;
        int i14;
        int i15;
        boolean z7;
        boolean z8;
        boolean z9;
        qs4 qs4Var;
        boolean z10;
        boolean z11;
        boolean z12;
        b F1 = dVar.F1();
        int size = dVar.T0.size();
        int V = dVar.V();
        int z13 = dVar.z();
        boolean b2 = androidx.constraintlayout.core.widgets.g.b(i, 128);
        if (!b2 && !androidx.constraintlayout.core.widgets.g.b(i, 64)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            for (int i16 = 0; i16 < size; i16++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) dVar.T0.get(i16);
                ConstraintWidget.DimensionBehaviour C = constraintWidget.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (C == dimensionBehaviour) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (constraintWidget.S() == dimensionBehaviour) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z10 && z11 && constraintWidget.x() > 0.0f) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if ((constraintWidget.h0() && z12) || ((constraintWidget.j0() && z12) || (constraintWidget instanceof androidx.constraintlayout.core.widgets.i) || constraintWidget.h0() || constraintWidget.j0())) {
                    z = false;
                    break;
                }
            }
        }
        if (z && (qs4Var = androidx.constraintlayout.core.c.x) != null) {
            qs4Var.c++;
        }
        if ((i4 == 1073741824 && i6 == 1073741824) || b2) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z14 = z & z2;
        if (z14) {
            int min = Math.min(dVar.I(), i5);
            int min2 = Math.min(dVar.H(), i7);
            if (i4 == 1073741824 && dVar.V() != min) {
                dVar.h1(min);
                dVar.J1();
            }
            if (i6 == 1073741824 && dVar.z() != min2) {
                dVar.I0(min2);
                dVar.J1();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                z3 = dVar.C1(b2);
                i10 = 2;
            } else {
                boolean D1 = dVar.D1(b2);
                if (i4 == 1073741824) {
                    D1 &= dVar.E1(b2, 0);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if (i6 == 1073741824) {
                    z3 = dVar.E1(b2, 1) & D1;
                    i10++;
                } else {
                    z3 = D1;
                }
            }
            if (z3) {
                if (i4 == 1073741824) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (i6 == 1073741824) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                dVar.m1(z8, z9);
            }
        } else {
            z3 = false;
            i10 = 0;
        }
        if (!z3 || i10 != 2) {
            int G1 = dVar.G1();
            if (size > 0) {
                b(dVar);
            }
            e(dVar);
            int size2 = this.a.size();
            if (size > 0) {
                c(dVar, "First pass", 0, V, z13);
            }
            if (size2 > 0) {
                ConstraintWidget.DimensionBehaviour C2 = dVar.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (C2 == dimensionBehaviour2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (dVar.S() == dimensionBehaviour2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int max = Math.max(dVar.V(), this.c.K());
                int max2 = Math.max(dVar.z(), this.c.J());
                int i17 = 0;
                boolean z15 = false;
                while (i17 < size2) {
                    ConstraintWidget constraintWidget2 = (ConstraintWidget) this.a.get(i17);
                    if (!(constraintWidget2 instanceof androidx.constraintlayout.core.widgets.i)) {
                        i13 = G1;
                        i15 = V;
                        i14 = z13;
                    } else {
                        int V2 = constraintWidget2.V();
                        i13 = G1;
                        int z16 = constraintWidget2.z();
                        i14 = z13;
                        boolean a2 = a(F1, constraintWidget2, a.l) | z15;
                        qs4 qs4Var2 = dVar.Z0;
                        i15 = V;
                        if (qs4Var2 != null) {
                            qs4Var2.b++;
                        }
                        int V3 = constraintWidget2.V();
                        int z17 = constraintWidget2.z();
                        if (V3 != V2) {
                            constraintWidget2.h1(V3);
                            if (z4 && constraintWidget2.O() > max) {
                                max = Math.max(max, constraintWidget2.O() + constraintWidget2.q(ConstraintAnchor.Type.RIGHT).f());
                            }
                            z7 = true;
                        } else {
                            z7 = a2;
                        }
                        if (z17 != z16) {
                            constraintWidget2.I0(z17);
                            if (z5 && constraintWidget2.t() > max2) {
                                max2 = Math.max(max2, constraintWidget2.t() + constraintWidget2.q(ConstraintAnchor.Type.BOTTOM).f());
                            }
                            z7 = true;
                        }
                        z15 = z7 | ((androidx.constraintlayout.core.widgets.i) constraintWidget2).C1();
                    }
                    i17++;
                    G1 = i13;
                    z13 = i14;
                    V = i15;
                }
                int i18 = G1;
                int i19 = V;
                int i20 = z13;
                int i21 = 2;
                int i22 = 0;
                while (i22 < i21) {
                    int i23 = 0;
                    while (i23 < size2) {
                        ConstraintWidget constraintWidget3 = (ConstraintWidget) this.a.get(i23);
                        if (((constraintWidget3 instanceof t23) && !(constraintWidget3 instanceof androidx.constraintlayout.core.widgets.i)) || (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.f) || constraintWidget3.U() == 8 || ((z14 && constraintWidget3.e.e.j && constraintWidget3.f.e.j) || (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.i))) {
                            z6 = z14;
                            i12 = size2;
                            bVar = F1;
                        } else {
                            int V4 = constraintWidget3.V();
                            int z18 = constraintWidget3.z();
                            int r = constraintWidget3.r();
                            int i24 = a.l;
                            z6 = z14;
                            if (i22 == 1) {
                                i24 = a.m;
                            }
                            boolean a3 = a(F1, constraintWidget3, i24) | z15;
                            qs4 qs4Var3 = dVar.Z0;
                            i12 = size2;
                            bVar = F1;
                            if (qs4Var3 != null) {
                                qs4Var3.b++;
                            }
                            int V5 = constraintWidget3.V();
                            int z19 = constraintWidget3.z();
                            if (V5 != V4) {
                                constraintWidget3.h1(V5);
                                if (z4 && constraintWidget3.O() > max) {
                                    max = Math.max(max, constraintWidget3.O() + constraintWidget3.q(ConstraintAnchor.Type.RIGHT).f());
                                }
                                a3 = true;
                            }
                            if (z19 != z18) {
                                constraintWidget3.I0(z19);
                                if (z5 && constraintWidget3.t() > max2) {
                                    max2 = Math.max(max2, constraintWidget3.t() + constraintWidget3.q(ConstraintAnchor.Type.BOTTOM).f());
                                }
                                a3 = true;
                            }
                            if (constraintWidget3.Y() && r != constraintWidget3.r()) {
                                z15 = true;
                            } else {
                                z15 = a3;
                            }
                        }
                        i23++;
                        F1 = bVar;
                        z14 = z6;
                        size2 = i12;
                    }
                    boolean z20 = z14;
                    int i25 = size2;
                    b bVar2 = F1;
                    if (!z15) {
                        break;
                    }
                    i22++;
                    c(dVar, "intermediate pass", i22, i19, i20);
                    F1 = bVar2;
                    z14 = z20;
                    size2 = i25;
                    i21 = 2;
                    z15 = false;
                }
                i11 = i18;
            } else {
                i11 = G1;
            }
            dVar.T1(i11);
            return 0L;
        }
        return 0L;
    }

    public void e(androidx.constraintlayout.core.widgets.d dVar) {
        this.a.clear();
        int size = dVar.T0.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) dVar.T0.get(i);
            ConstraintWidget.DimensionBehaviour C = constraintWidget.C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (C == dimensionBehaviour || constraintWidget.S() == dimensionBehaviour) {
                this.a.add(constraintWidget);
            }
        }
        dVar.J1();
    }
}
