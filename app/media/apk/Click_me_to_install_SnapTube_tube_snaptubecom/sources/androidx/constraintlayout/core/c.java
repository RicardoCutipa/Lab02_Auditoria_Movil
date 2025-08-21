package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;
import o.ff0;
import o.qs4;
/* loaded from: classes.dex */
public class c {
    public static boolean r = false;
    public static boolean s = true;
    public static boolean t = true;
    public static boolean u = true;
    public static boolean v = false;
    public static int w = 1000;
    public static qs4 x;
    public static long y;
    public static long z;
    public a d;
    public androidx.constraintlayout.core.b[] g;
    public final ff0 n;
    public a q;
    public boolean a = false;
    public int b = 0;
    public HashMap c = null;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean i = false;
    public boolean[] j = new boolean[32];
    public int k = 1;
    public int l = 0;
    public int m = 32;

    /* renamed from: o  reason: collision with root package name */
    public SolverVariable[] f18o = new SolverVariable[w];
    public int p = 0;

    /* loaded from: classes.dex */
    public interface a {
        void a(a aVar);

        SolverVariable b(c cVar, boolean[] zArr);

        void c(SolverVariable solverVariable);

        void clear();

        SolverVariable getKey();

        boolean isEmpty();
    }

    /* loaded from: classes.dex */
    public class b extends androidx.constraintlayout.core.b {
        public b(ff0 ff0Var) {
            this.e = new e(this, ff0Var);
        }
    }

    public c() {
        this.g = null;
        this.g = new androidx.constraintlayout.core.b[32];
        C();
        ff0 ff0Var = new ff0();
        this.n = ff0Var;
        this.d = new d(ff0Var);
        if (v) {
            this.q = new b(ff0Var);
        } else {
            this.q = new androidx.constraintlayout.core.b(ff0Var);
        }
    }

    public static androidx.constraintlayout.core.b s(c cVar, SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        return cVar.r().j(solverVariable, solverVariable2, f);
    }

    public static qs4 w() {
        return x;
    }

    public void A(a aVar) {
        qs4 qs4Var = x;
        if (qs4Var != null) {
            qs4Var.t++;
            qs4Var.u = Math.max(qs4Var.u, this.k);
            qs4 qs4Var2 = x;
            qs4Var2.v = Math.max(qs4Var2.v, this.l);
        }
        u(aVar);
        B(aVar, false);
        n();
    }

    public final int B(a aVar, boolean z2) {
        qs4 qs4Var = x;
        if (qs4Var != null) {
            qs4Var.h++;
        }
        for (int i = 0; i < this.k; i++) {
            this.j[i] = false;
        }
        boolean z3 = false;
        int i2 = 0;
        while (!z3) {
            qs4 qs4Var2 = x;
            if (qs4Var2 != null) {
                qs4Var2.i++;
            }
            i2++;
            if (i2 >= this.k * 2) {
                return i2;
            }
            if (aVar.getKey() != null) {
                this.j[aVar.getKey().c] = true;
            }
            SolverVariable b2 = aVar.b(this, this.j);
            if (b2 != null) {
                boolean[] zArr = this.j;
                int i3 = b2.c;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (b2 != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.l; i5++) {
                    androidx.constraintlayout.core.b bVar = this.g[i5];
                    if (bVar.a.j != SolverVariable.Type.UNRESTRICTED && !bVar.f && bVar.t(b2)) {
                        float j = bVar.e.j(b2);
                        if (j < 0.0f) {
                            float f2 = (-bVar.b) / j;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    androidx.constraintlayout.core.b bVar2 = this.g[i4];
                    bVar2.a.d = -1;
                    qs4 qs4Var3 = x;
                    if (qs4Var3 != null) {
                        qs4Var3.j++;
                    }
                    bVar2.x(b2);
                    SolverVariable solverVariable = bVar2.a;
                    solverVariable.d = i4;
                    solverVariable.i(this, bVar2);
                }
            } else {
                z3 = true;
            }
        }
        return i2;
    }

    public final void C() {
        int i = 0;
        if (v) {
            while (i < this.l) {
                androidx.constraintlayout.core.b bVar = this.g[i];
                if (bVar != null) {
                    this.n.a.b(bVar);
                }
                this.g[i] = null;
                i++;
            }
            return;
        }
        while (i < this.l) {
            androidx.constraintlayout.core.b bVar2 = this.g[i];
            if (bVar2 != null) {
                this.n.b.b(bVar2);
            }
            this.g[i] = null;
            i++;
        }
    }

    public void D() {
        ff0 ff0Var;
        int i = 0;
        while (true) {
            ff0Var = this.n;
            SolverVariable[] solverVariableArr = ff0Var.d;
            if (i >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i];
            if (solverVariable != null) {
                solverVariable.f();
            }
            i++;
        }
        ff0Var.c.c(this.f18o, this.p);
        this.p = 0;
        Arrays.fill(this.n.d, (Object) null);
        HashMap hashMap = this.c;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.b = 0;
        this.d.clear();
        this.k = 1;
        for (int i2 = 0; i2 < this.l; i2++) {
            androidx.constraintlayout.core.b bVar = this.g[i2];
            if (bVar != null) {
                bVar.c = false;
            }
        }
        C();
        this.l = 0;
        if (v) {
            this.q = new b(this.n);
        } else {
            this.q = new androidx.constraintlayout.core.b(this.n);
        }
    }

    public final SolverVariable a(SolverVariable.Type type, String str) {
        SolverVariable solverVariable = (SolverVariable) this.n.c.a();
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type, str);
            solverVariable.h(type, str);
        } else {
            solverVariable.f();
            solverVariable.h(type, str);
        }
        int i = this.p;
        int i2 = w;
        if (i >= i2) {
            int i3 = i2 * 2;
            w = i3;
            this.f18o = (SolverVariable[]) Arrays.copyOf(this.f18o, i3);
        }
        SolverVariable[] solverVariableArr = this.f18o;
        int i4 = this.p;
        this.p = i4 + 1;
        solverVariableArr[i4] = solverVariable;
        return solverVariable;
    }

    public void b(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f, int i) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable q = q(constraintWidget.q(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable q2 = q(constraintWidget.q(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable q3 = q(constraintWidget.q(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable q4 = q(constraintWidget.q(type4));
        SolverVariable q5 = q(constraintWidget2.q(type));
        SolverVariable q6 = q(constraintWidget2.q(type2));
        SolverVariable q7 = q(constraintWidget2.q(type3));
        SolverVariable q8 = q(constraintWidget2.q(type4));
        androidx.constraintlayout.core.b r2 = r();
        double d = f;
        double d2 = i;
        r2.q(q2, q4, q6, q8, (float) (Math.sin(d) * d2));
        d(r2);
        androidx.constraintlayout.core.b r3 = r();
        r3.q(q, q3, q5, q7, (float) (Math.cos(d) * d2));
        d(r3);
    }

    public void c(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        androidx.constraintlayout.core.b r2 = r();
        r2.h(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (i3 != 8) {
            r2.d(this, i3);
        }
        d(r2);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(androidx.constraintlayout.core.b r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            o.qs4 r0 = androidx.constraintlayout.core.c.x
            r1 = 1
            if (r0 == 0) goto L17
            long r3 = r0.f
            long r3 = r3 + r1
            r0.f = r3
            boolean r3 = r8.f
            if (r3 == 0) goto L17
            long r3 = r0.g
            long r3 = r3 + r1
            r0.g = r3
        L17:
            int r0 = r7.l
            r3 = 1
            int r0 = r0 + r3
            int r4 = r7.m
            if (r0 >= r4) goto L26
            int r0 = r7.k
            int r0 = r0 + r3
            int r4 = r7.f
            if (r0 < r4) goto L29
        L26:
            r7.y()
        L29:
            boolean r0 = r8.f
            r4 = 0
            if (r0 != 0) goto La1
            r8.D(r7)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L38
            return
        L38:
            r8.r()
            boolean r0 = r8.f(r7)
            if (r0 == 0) goto L98
            androidx.constraintlayout.core.SolverVariable r0 = r7.p()
            r8.a = r0
            int r5 = r7.l
            r7.l(r8)
            int r6 = r7.l
            int r5 = r5 + r3
            if (r6 != r5) goto L98
            androidx.constraintlayout.core.c$a r4 = r7.q
            r4.a(r8)
            androidx.constraintlayout.core.c$a r4 = r7.q
            r7.B(r4, r3)
            int r4 = r0.d
            r5 = -1
            if (r4 != r5) goto L99
            androidx.constraintlayout.core.SolverVariable r4 = r8.a
            if (r4 != r0) goto L76
            androidx.constraintlayout.core.SolverVariable r0 = r8.v(r0)
            if (r0 == 0) goto L76
            o.qs4 r4 = androidx.constraintlayout.core.c.x
            if (r4 == 0) goto L73
            long r5 = r4.j
            long r5 = r5 + r1
            r4.j = r5
        L73:
            r8.x(r0)
        L76:
            boolean r0 = r8.f
            if (r0 != 0) goto L7f
            androidx.constraintlayout.core.SolverVariable r0 = r8.a
            r0.i(r7, r8)
        L7f:
            boolean r0 = androidx.constraintlayout.core.c.v
            if (r0 == 0) goto L8b
            o.ff0 r0 = r7.n
            o.h06 r0 = r0.a
            r0.b(r8)
            goto L92
        L8b:
            o.ff0 r0 = r7.n
            o.h06 r0 = r0.b
            r0.b(r8)
        L92:
            int r0 = r7.l
            int r0 = r0 - r3
            r7.l = r0
            goto L99
        L98:
            r3 = 0
        L99:
            boolean r0 = r8.s()
            if (r0 != 0) goto La0
            return
        La0:
            r4 = r3
        La1:
            if (r4 != 0) goto La6
            r7.l(r8)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.c.d(androidx.constraintlayout.core.b):void");
    }

    public androidx.constraintlayout.core.b e(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        if (s && i2 == 8 && solverVariable2.g && solverVariable.d == -1) {
            solverVariable.g(this, solverVariable2.f + i);
            return null;
        }
        androidx.constraintlayout.core.b r2 = r();
        r2.n(solverVariable, solverVariable2, i);
        if (i2 != 8) {
            r2.d(this, i2);
        }
        d(r2);
        return r2;
    }

    public void f(SolverVariable solverVariable, int i) {
        if (s && solverVariable.d == -1) {
            float f = i;
            solverVariable.g(this, f);
            for (int i2 = 0; i2 < this.b + 1; i2++) {
                SolverVariable solverVariable2 = this.n.d[i2];
                if (solverVariable2 != null && solverVariable2.n && solverVariable2.f17o == solverVariable.c) {
                    solverVariable2.g(this, solverVariable2.p + f);
                }
            }
            return;
        }
        int i3 = solverVariable.d;
        if (i3 != -1) {
            androidx.constraintlayout.core.b bVar = this.g[i3];
            if (bVar.f) {
                bVar.b = i;
                return;
            } else if (bVar.e.f() == 0) {
                bVar.f = true;
                bVar.b = i;
                return;
            } else {
                androidx.constraintlayout.core.b r2 = r();
                r2.m(solverVariable, i);
                d(r2);
                return;
            }
        }
        androidx.constraintlayout.core.b r3 = r();
        r3.i(solverVariable, i);
        d(r3);
    }

    public void g(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z2) {
        androidx.constraintlayout.core.b r2 = r();
        SolverVariable t2 = t();
        t2.e = 0;
        r2.o(solverVariable, solverVariable2, t2, i);
        d(r2);
    }

    public void h(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        androidx.constraintlayout.core.b r2 = r();
        SolverVariable t2 = t();
        t2.e = 0;
        r2.o(solverVariable, solverVariable2, t2, i);
        if (i2 != 8) {
            m(r2, (int) (r2.e.j(t2) * (-1.0f)), i2);
        }
        d(r2);
    }

    public void i(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z2) {
        androidx.constraintlayout.core.b r2 = r();
        SolverVariable t2 = t();
        t2.e = 0;
        r2.p(solverVariable, solverVariable2, t2, i);
        d(r2);
    }

    public void j(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        androidx.constraintlayout.core.b r2 = r();
        SolverVariable t2 = t();
        t2.e = 0;
        r2.p(solverVariable, solverVariable2, t2, i);
        if (i2 != 8) {
            m(r2, (int) (r2.e.j(t2) * (-1.0f)), i2);
        }
        d(r2);
    }

    public void k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f, int i) {
        androidx.constraintlayout.core.b r2 = r();
        r2.k(solverVariable, solverVariable2, solverVariable3, solverVariable4, f);
        if (i != 8) {
            r2.d(this, i);
        }
        d(r2);
    }

    public final void l(androidx.constraintlayout.core.b bVar) {
        int i;
        if (t && bVar.f) {
            bVar.a.g(this, bVar.b);
        } else {
            androidx.constraintlayout.core.b[] bVarArr = this.g;
            int i2 = this.l;
            bVarArr[i2] = bVar;
            SolverVariable solverVariable = bVar.a;
            solverVariable.d = i2;
            this.l = i2 + 1;
            solverVariable.i(this, bVar);
        }
        if (t && this.a) {
            int i3 = 0;
            while (i3 < this.l) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                androidx.constraintlayout.core.b bVar2 = this.g[i3];
                if (bVar2 != null && bVar2.f) {
                    bVar2.a.g(this, bVar2.b);
                    if (v) {
                        this.n.a.b(bVar2);
                    } else {
                        this.n.b.b(bVar2);
                    }
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.l;
                        if (i4 >= i) {
                            break;
                        }
                        androidx.constraintlayout.core.b[] bVarArr2 = this.g;
                        int i6 = i4 - 1;
                        androidx.constraintlayout.core.b bVar3 = bVarArr2[i4];
                        bVarArr2[i6] = bVar3;
                        SolverVariable solverVariable2 = bVar3.a;
                        if (solverVariable2.d == i4) {
                            solverVariable2.d = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.l = i - 1;
                    i3--;
                }
                i3++;
            }
            this.a = false;
        }
    }

    public void m(androidx.constraintlayout.core.b bVar, int i, int i2) {
        bVar.e(o(i2, null), i);
    }

    public final void n() {
        for (int i = 0; i < this.l; i++) {
            androidx.constraintlayout.core.b bVar = this.g[i];
            bVar.a.f = bVar.b;
        }
    }

    public SolverVariable o(int i, String str) {
        qs4 qs4Var = x;
        if (qs4Var != null) {
            qs4Var.l++;
        }
        if (this.k + 1 >= this.f) {
            y();
        }
        SolverVariable a2 = a(SolverVariable.Type.ERROR, str);
        int i2 = this.b + 1;
        this.b = i2;
        this.k++;
        a2.c = i2;
        a2.e = i;
        this.n.d[i2] = a2;
        this.d.c(a2);
        return a2;
    }

    public SolverVariable p() {
        qs4 qs4Var = x;
        if (qs4Var != null) {
            qs4Var.n++;
        }
        if (this.k + 1 >= this.f) {
            y();
        }
        SolverVariable a2 = a(SolverVariable.Type.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        a2.c = i;
        this.n.d[i] = a2;
        return a2;
    }

    public SolverVariable q(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.k + 1 >= this.f) {
            y();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.i();
            if (solverVariable == null) {
                constraintAnchor.s(this.n);
                solverVariable = constraintAnchor.i();
            }
            int i = solverVariable.c;
            if (i == -1 || i > this.b || this.n.d[i] == null) {
                if (i != -1) {
                    solverVariable.f();
                }
                int i2 = this.b + 1;
                this.b = i2;
                this.k++;
                solverVariable.c = i2;
                solverVariable.j = SolverVariable.Type.UNRESTRICTED;
                this.n.d[i2] = solverVariable;
            }
        }
        return solverVariable;
    }

    public androidx.constraintlayout.core.b r() {
        androidx.constraintlayout.core.b bVar;
        if (v) {
            bVar = (androidx.constraintlayout.core.b) this.n.a.a();
            if (bVar == null) {
                bVar = new b(this.n);
                z++;
            } else {
                bVar.y();
            }
        } else {
            bVar = (androidx.constraintlayout.core.b) this.n.b.a();
            if (bVar == null) {
                bVar = new androidx.constraintlayout.core.b(this.n);
                y++;
            } else {
                bVar.y();
            }
        }
        SolverVariable.c();
        return bVar;
    }

    public SolverVariable t() {
        qs4 qs4Var = x;
        if (qs4Var != null) {
            qs4Var.m++;
        }
        if (this.k + 1 >= this.f) {
            y();
        }
        SolverVariable a2 = a(SolverVariable.Type.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        a2.c = i;
        this.n.d[i] = a2;
        return a2;
    }

    public final int u(a aVar) {
        for (int i = 0; i < this.l; i++) {
            androidx.constraintlayout.core.b bVar = this.g[i];
            if (bVar.a.j != SolverVariable.Type.UNRESTRICTED && bVar.b < 0.0f) {
                boolean z2 = false;
                int i2 = 0;
                while (!z2) {
                    qs4 qs4Var = x;
                    if (qs4Var != null) {
                        qs4Var.k++;
                    }
                    i2++;
                    float f = Float.MAX_VALUE;
                    int i3 = 0;
                    int i4 = -1;
                    int i5 = -1;
                    int i6 = 0;
                    while (true) {
                        if (i3 >= this.l) {
                            break;
                        }
                        androidx.constraintlayout.core.b bVar2 = this.g[i3];
                        if (bVar2.a.j != SolverVariable.Type.UNRESTRICTED && !bVar2.f && bVar2.b < 0.0f) {
                            int i7 = 9;
                            if (u) {
                                int f2 = bVar2.e.f();
                                int i8 = 0;
                                while (i8 < f2) {
                                    SolverVariable b2 = bVar2.e.b(i8);
                                    float j = bVar2.e.j(b2);
                                    if (j > 0.0f) {
                                        int i9 = 0;
                                        while (i9 < i7) {
                                            float f3 = b2.h[i9] / j;
                                            if ((f3 < f && i9 == i6) || i9 > i6) {
                                                i6 = i9;
                                                i5 = b2.c;
                                                i4 = i3;
                                                f = f3;
                                            }
                                            i9++;
                                            i7 = 9;
                                        }
                                    }
                                    i8++;
                                    i7 = 9;
                                }
                            } else {
                                for (int i10 = 1; i10 < this.k; i10++) {
                                    SolverVariable solverVariable = this.n.d[i10];
                                    float j2 = bVar2.e.j(solverVariable);
                                    if (j2 > 0.0f) {
                                        for (int i11 = 0; i11 < 9; i11++) {
                                            float f4 = solverVariable.h[i11] / j2;
                                            if ((f4 < f && i11 == i6) || i11 > i6) {
                                                i6 = i11;
                                                i4 = i3;
                                                i5 = i10;
                                                f = f4;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i3++;
                    }
                    if (i4 != -1) {
                        androidx.constraintlayout.core.b bVar3 = this.g[i4];
                        bVar3.a.d = -1;
                        qs4 qs4Var2 = x;
                        if (qs4Var2 != null) {
                            qs4Var2.j++;
                        }
                        bVar3.x(this.n.d[i5]);
                        SolverVariable solverVariable2 = bVar3.a;
                        solverVariable2.d = i4;
                        solverVariable2.i(this, bVar3);
                    } else {
                        z2 = true;
                    }
                    if (i2 > this.k / 2) {
                        z2 = true;
                    }
                }
                return i2;
            }
        }
        return 0;
    }

    public ff0 v() {
        return this.n;
    }

    public int x(Object obj) {
        SolverVariable i = ((ConstraintAnchor) obj).i();
        if (i != null) {
            return (int) (i.f + 0.5f);
        }
        return 0;
    }

    public final void y() {
        int i = this.e * 2;
        this.e = i;
        this.g = (androidx.constraintlayout.core.b[]) Arrays.copyOf(this.g, i);
        ff0 ff0Var = this.n;
        ff0Var.d = (SolverVariable[]) Arrays.copyOf(ff0Var.d, this.e);
        int i2 = this.e;
        this.j = new boolean[i2];
        this.f = i2;
        this.m = i2;
        qs4 qs4Var = x;
        if (qs4Var != null) {
            qs4Var.d++;
            qs4Var.f640o = Math.max(qs4Var.f640o, i2);
            qs4 qs4Var2 = x;
            qs4Var2.y = qs4Var2.f640o;
        }
    }

    public void z() {
        qs4 qs4Var = x;
        if (qs4Var != null) {
            qs4Var.e++;
        }
        if (this.d.isEmpty()) {
            n();
        } else if (!this.h && !this.i) {
            A(this.d);
        } else {
            qs4 qs4Var2 = x;
            if (qs4Var2 != null) {
                qs4Var2.q++;
            }
            for (int i = 0; i < this.l; i++) {
                if (!this.g[i].f) {
                    A(this.d);
                    return;
                }
            }
            qs4 qs4Var3 = x;
            if (qs4Var3 != null) {
                qs4Var3.p++;
            }
            n();
        }
    }
}
