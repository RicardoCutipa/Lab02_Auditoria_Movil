package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import o.f29;
import o.ff0;
import o.vj0;
/* loaded from: classes.dex */
public class ConstraintWidget {
    public static float S0 = 0.5f;
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public boolean E;
    public boolean E0;
    public boolean F;
    public boolean F0;
    public boolean G0;
    public int H0;
    public int I0;
    public boolean J0;
    public boolean K0;
    public boolean L;
    public float[] L0;
    public ConstraintWidget[] M0;
    public ConstraintWidget[] N0;
    public ConstraintWidget O0;
    public ConstraintWidget P0;
    public int Q0;
    public int R0;
    public ConstraintAnchor W;
    public ConstraintAnchor[] X;
    public ArrayList Y;
    public boolean[] Z;
    public DimensionBehaviour[] a0;
    public ConstraintWidget b0;
    public vj0 c;
    public int c0;
    public vj0 d;
    public int d0;
    public float e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public int o0;
    public float p0;
    public float q0;
    public Object r0;
    public int s0;
    public int t0;
    public String u0;
    public String v0;
    public int w0;
    public int x0;
    public int y0;
    public int z0;
    public boolean a = false;
    public WidgetRun[] b = new WidgetRun[2];
    public androidx.constraintlayout.core.widgets.analyzer.c e = null;
    public androidx.constraintlayout.core.widgets.analyzer.d f = null;
    public boolean[] g = {true, true};
    public boolean h = false;
    public boolean i = true;
    public boolean j = false;
    public boolean k = true;
    public int l = -1;
    public int m = -1;
    public f29 n = new f29(this);

    /* renamed from: o  reason: collision with root package name */
    public boolean f19o = false;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public int s = -1;
    public int t = -1;
    public int u = 0;
    public int v = 0;
    public int w = 0;
    public int[] x = new int[2];
    public int y = 0;
    public int z = 0;
    public float A = 1.0f;
    public int B = 0;
    public int C = 0;
    public float D = 1.0f;
    public int G = -1;
    public float H = 1.0f;
    public int[] I = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float J = 0.0f;
    public boolean K = false;
    public boolean M = false;
    public int N = 0;
    public int O = 0;
    public ConstraintAnchor P = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
    public ConstraintAnchor Q = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
    public ConstraintAnchor R = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
    public ConstraintAnchor S = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
    public ConstraintAnchor T = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
    public ConstraintAnchor U = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
    public ConstraintAnchor V = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);

    /* loaded from: classes.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            b = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            a = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.W = constraintAnchor;
        this.X = new ConstraintAnchor[]{this.P, this.R, this.Q, this.S, this.T, constraintAnchor};
        this.Y = new ArrayList();
        this.Z = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.a0 = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.b0 = null;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0.0f;
        this.f0 = -1;
        this.g0 = 0;
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        float f = S0;
        this.p0 = f;
        this.q0 = f;
        this.s0 = 0;
        this.t0 = 0;
        this.u0 = null;
        this.v0 = null;
        this.G0 = false;
        this.H0 = 0;
        this.I0 = 0;
        this.L0 = new float[]{-1.0f, -1.0f};
        this.M0 = new ConstraintWidget[]{null, null};
        this.N0 = new ConstraintWidget[]{null, null};
        this.O0 = null;
        this.P0 = null;
        this.Q0 = -1;
        this.R0 = -1;
        d();
    }

    public float A() {
        return this.p0;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0087 -> B:41:0x0088). Please submit an issue!!! */
    public void A0(String str) {
        float f;
        int i = 0;
        if (str != null && str.length() != 0) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i2 = 0;
            int i3 = -1;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (!substring.equalsIgnoreCase("W")) {
                    if (substring.equalsIgnoreCase("H")) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                }
                i3 = i2;
                i2 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 >= 0 && indexOf2 < length - 1) {
                String substring2 = str.substring(i2, indexOf2);
                String substring3 = str.substring(indexOf2 + 1);
                if (substring2.length() > 0 && substring3.length() > 0) {
                    float parseFloat = Float.parseFloat(substring2);
                    float parseFloat2 = Float.parseFloat(substring3);
                    if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                        if (i3 == 1) {
                            f = Math.abs(parseFloat2 / parseFloat);
                        } else {
                            f = Math.abs(parseFloat / parseFloat2);
                        }
                    }
                }
                f = 0.0f;
            } else {
                String substring4 = str.substring(i2);
                if (substring4.length() > 0) {
                    f = Float.parseFloat(substring4);
                }
                f = 0.0f;
            }
            i = (f > i ? 1 : (f == i ? 0 : -1));
            if (i > 0) {
                this.e0 = f;
                this.f0 = i3;
                return;
            }
            return;
        }
        this.e0 = 0.0f;
    }

    public int B() {
        return this.H0;
    }

    public void B0(int i) {
        if (!this.K) {
            return;
        }
        int i2 = i - this.m0;
        int i3 = this.d0 + i2;
        this.h0 = i2;
        this.Q.t(i2);
        this.S.t(i3);
        this.T.t(i);
        this.p = true;
    }

    public DimensionBehaviour C() {
        return this.a0[0];
    }

    public void C0(int i, int i2) {
        if (this.f19o) {
            return;
        }
        this.P.t(i);
        this.R.t(i2);
        this.g0 = i;
        this.c0 = i2 - i;
        this.f19o = true;
    }

    public int D() {
        int i;
        ConstraintAnchor constraintAnchor = this.P;
        if (constraintAnchor != null) {
            i = constraintAnchor.g;
        } else {
            i = 0;
        }
        ConstraintAnchor constraintAnchor2 = this.R;
        if (constraintAnchor2 != null) {
            return i + constraintAnchor2.g;
        }
        return i;
    }

    public void D0(int i) {
        this.P.t(i);
        this.g0 = i;
    }

    public int E() {
        return this.N;
    }

    public void E0(int i) {
        this.Q.t(i);
        this.h0 = i;
    }

    public int F() {
        return this.O;
    }

    public void F0(int i, int i2) {
        if (this.p) {
            return;
        }
        this.Q.t(i);
        this.S.t(i2);
        this.h0 = i;
        this.d0 = i2 - i;
        if (this.K) {
            this.T.t(i + this.m0);
        }
        this.p = true;
    }

    public int G(int i) {
        if (i == 0) {
            return V();
        }
        if (i == 1) {
            return z();
        }
        return 0;
    }

    public void G0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.g0 = i;
        this.h0 = i2;
        if (this.t0 == 8) {
            this.c0 = 0;
            this.d0 = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.a0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i7 < (i6 = this.c0)) {
            i7 = i6;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i8 < (i5 = this.d0)) {
            i8 = i5;
        }
        this.c0 = i7;
        this.d0 = i8;
        int i9 = this.o0;
        if (i8 < i9) {
            this.d0 = i9;
        }
        int i10 = this.n0;
        if (i7 < i10) {
            this.c0 = i10;
        }
        int i11 = this.z;
        if (i11 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.c0 = Math.min(this.c0, i11);
        }
        int i12 = this.C;
        if (i12 > 0 && this.a0[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.d0 = Math.min(this.d0, i12);
        }
        int i13 = this.c0;
        if (i7 != i13) {
            this.l = i13;
        }
        int i14 = this.d0;
        if (i8 != i14) {
            this.m = i14;
        }
    }

    public int H() {
        return this.I[1];
    }

    public void H0(boolean z) {
        this.K = z;
    }

    public int I() {
        return this.I[0];
    }

    public void I0(int i) {
        this.d0 = i;
        int i2 = this.o0;
        if (i < i2) {
            this.d0 = i2;
        }
    }

    public int J() {
        return this.o0;
    }

    public void J0(float f) {
        this.p0 = f;
    }

    public int K() {
        return this.n0;
    }

    public void K0(int i) {
        this.H0 = i;
    }

    public ConstraintWidget L(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.R;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
            if (constraintAnchor4 != null && constraintAnchor4.f == constraintAnchor3) {
                return constraintAnchor4.d;
            }
            return null;
        } else if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.S).f) != null && constraintAnchor2.f == constraintAnchor) {
            return constraintAnchor2.d;
        } else {
            return null;
        }
    }

    public void L0(int i, int i2) {
        this.g0 = i;
        int i3 = i2 - i;
        this.c0 = i3;
        int i4 = this.n0;
        if (i3 < i4) {
            this.c0 = i4;
        }
    }

    public ConstraintWidget M() {
        return this.b0;
    }

    public void M0(DimensionBehaviour dimensionBehaviour) {
        this.a0[0] = dimensionBehaviour;
    }

    public ConstraintWidget N(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.P;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
            if (constraintAnchor4 != null && constraintAnchor4.f == constraintAnchor3) {
                return constraintAnchor4.d;
            }
            return null;
        } else if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.Q).f) != null && constraintAnchor2.f == constraintAnchor) {
            return constraintAnchor2.d;
        } else {
            return null;
        }
    }

    public void N0(int i, int i2, int i3, float f) {
        this.v = i;
        this.y = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.z = i3;
        this.A = f;
        if (f > 0.0f && f < 1.0f && i == 0) {
            this.v = 2;
        }
    }

    public int O() {
        return W() + this.c0;
    }

    public void O0(float f) {
        this.L0[0] = f;
    }

    public WidgetRun P(int i) {
        if (i == 0) {
            return this.e;
        }
        if (i == 1) {
            return this.f;
        }
        return null;
    }

    public void P0(int i, boolean z) {
        this.Z[i] = z;
    }

    public float Q() {
        return this.q0;
    }

    public void Q0(boolean z) {
        this.L = z;
    }

    public int R() {
        return this.I0;
    }

    public void R0(boolean z) {
        this.M = z;
    }

    public DimensionBehaviour S() {
        return this.a0[1];
    }

    public void S0(int i, int i2) {
        this.N = i;
        this.O = i2;
        V0(false);
    }

    public int T() {
        int i;
        if (this.P != null) {
            i = this.Q.g;
        } else {
            i = 0;
        }
        if (this.R != null) {
            return i + this.S.g;
        }
        return i;
    }

    public void T0(int i) {
        this.I[1] = i;
    }

    public int U() {
        return this.t0;
    }

    public void U0(int i) {
        this.I[0] = i;
    }

    public int V() {
        if (this.t0 == 8) {
            return 0;
        }
        return this.c0;
    }

    public void V0(boolean z) {
        this.i = z;
    }

    public int W() {
        ConstraintWidget constraintWidget = this.b0;
        if (constraintWidget != null && (constraintWidget instanceof d)) {
            return ((d) constraintWidget).b1 + this.g0;
        }
        return this.g0;
    }

    public void W0(int i) {
        if (i < 0) {
            this.o0 = 0;
        } else {
            this.o0 = i;
        }
    }

    public int X() {
        ConstraintWidget constraintWidget = this.b0;
        if (constraintWidget != null && (constraintWidget instanceof d)) {
            return ((d) constraintWidget).c1 + this.h0;
        }
        return this.h0;
    }

    public void X0(int i) {
        if (i < 0) {
            this.n0 = 0;
        } else {
            this.n0 = i;
        }
    }

    public boolean Y() {
        return this.K;
    }

    public void Y0(int i, int i2) {
        this.g0 = i;
        this.h0 = i2;
    }

    public boolean Z(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (i == 0) {
            if (this.P.f != null) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (this.R.f != null) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (i5 + i6 >= 2) {
                return false;
            }
            return true;
        }
        if (this.Q.f != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (this.S.f != null) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i7 = i2 + i3;
        if (this.T.f != null) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        if (i7 + i4 >= 2) {
            return false;
        }
        return true;
    }

    public void Z0(ConstraintWidget constraintWidget) {
        this.b0 = constraintWidget;
    }

    public boolean a0() {
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            if (((ConstraintAnchor) this.Y.get(i)).m()) {
                return true;
            }
        }
        return false;
    }

    public void a1(float f) {
        this.q0 = f;
    }

    public boolean b0() {
        if (this.l == -1 && this.m == -1) {
            return false;
        }
        return true;
    }

    public void b1(int i) {
        this.I0 = i;
    }

    public boolean c0(int i, int i2) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.P.f;
            if (constraintAnchor3 != null && constraintAnchor3.n() && (constraintAnchor2 = this.R.f) != null && constraintAnchor2.n() && (this.R.f.e() - this.R.f()) - (this.P.f.e() + this.P.f()) >= i2) {
                return true;
            }
            return false;
        }
        ConstraintAnchor constraintAnchor4 = this.Q.f;
        if (constraintAnchor4 != null && constraintAnchor4.n() && (constraintAnchor = this.S.f) != null && constraintAnchor.n() && (this.S.f.e() - this.S.f()) - (this.Q.f.e() + this.Q.f()) >= i2) {
            return true;
        }
        return false;
        return false;
    }

    public void c1(int i, int i2) {
        this.h0 = i;
        int i3 = i2 - i;
        this.d0 = i3;
        int i4 = this.o0;
        if (i3 < i4) {
            this.d0 = i4;
        }
    }

    public final void d() {
        this.Y.add(this.P);
        this.Y.add(this.Q);
        this.Y.add(this.R);
        this.Y.add(this.S);
        this.Y.add(this.U);
        this.Y.add(this.V);
        this.Y.add(this.W);
        this.Y.add(this.T);
    }

    public void d0(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, int i2) {
        q(type).b(constraintWidget.q(type2), i, i2, true);
    }

    public void d1(DimensionBehaviour dimensionBehaviour) {
        this.a0[1] = dimensionBehaviour;
    }

    public void e(d dVar, androidx.constraintlayout.core.c cVar, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            g.a(dVar, cVar, this);
            hashSet.remove(this);
            g(cVar, dVar.Q1(64));
        }
        if (i == 0) {
            HashSet d = this.P.d();
            if (d != null) {
                Iterator it2 = d.iterator();
                while (it2.hasNext()) {
                    ((ConstraintAnchor) it2.next()).d.e(dVar, cVar, hashSet, i, true);
                }
            }
            HashSet d2 = this.R.d();
            if (d2 != null) {
                Iterator it3 = d2.iterator();
                while (it3.hasNext()) {
                    ((ConstraintAnchor) it3.next()).d.e(dVar, cVar, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet d3 = this.Q.d();
        if (d3 != null) {
            Iterator it4 = d3.iterator();
            while (it4.hasNext()) {
                ((ConstraintAnchor) it4.next()).d.e(dVar, cVar, hashSet, i, true);
            }
        }
        HashSet d4 = this.S.d();
        if (d4 != null) {
            Iterator it5 = d4.iterator();
            while (it5.hasNext()) {
                ((ConstraintAnchor) it5.next()).d.e(dVar, cVar, hashSet, i, true);
            }
        }
        HashSet d5 = this.T.d();
        if (d5 != null) {
            Iterator it6 = d5.iterator();
            while (it6.hasNext()) {
                ((ConstraintAnchor) it6.next()).d.e(dVar, cVar, hashSet, i, true);
            }
        }
    }

    public final boolean e0(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i2 = i * 2;
        ConstraintAnchor[] constraintAnchorArr = this.X;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i2];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
        if (constraintAnchor4 != null && constraintAnchor4.f != constraintAnchor3 && (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i2 + 1]).f) != null && constraintAnchor2.f == constraintAnchor) {
            return true;
        }
        return false;
    }

    public void e1(int i, int i2, int i3, float f) {
        this.w = i;
        this.B = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.C = i3;
        this.D = f;
        if (f > 0.0f && f < 1.0f && i == 0) {
            this.w = 2;
        }
    }

    public boolean f() {
        if (!(this instanceof i) && !(this instanceof f)) {
            return false;
        }
        return true;
    }

    public boolean f0() {
        return this.q;
    }

    public void f1(float f) {
        this.L0[1] = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(androidx.constraintlayout.core.c r54, boolean r55) {
        /*
            Method dump skipped, instructions count: 1532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.g(androidx.constraintlayout.core.c, boolean):void");
    }

    public boolean g0(int i) {
        return this.Z[i];
    }

    public void g1(int i) {
        this.t0 = i;
    }

    public boolean h() {
        if (this.t0 != 8) {
            return true;
        }
        return false;
    }

    public boolean h0() {
        ConstraintAnchor constraintAnchor = this.P;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f;
        if (constraintAnchor2 == null || constraintAnchor2.f != constraintAnchor) {
            ConstraintAnchor constraintAnchor3 = this.R;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
            if (constraintAnchor4 != null && constraintAnchor4.f == constraintAnchor3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void h1(int i) {
        this.c0 = i;
        int i2 = this.n0;
        if (i < i2) {
            this.c0 = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0391 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0420 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0494 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x04f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:374:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:377:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(androidx.constraintlayout.core.c r32, boolean r33, boolean r34, boolean r35, boolean r36, androidx.constraintlayout.core.SolverVariable r37, androidx.constraintlayout.core.SolverVariable r38, androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour r39, boolean r40, androidx.constraintlayout.core.widgets.ConstraintAnchor r41, androidx.constraintlayout.core.widgets.ConstraintAnchor r42, int r43, int r44, int r45, int r46, float r47, boolean r48, boolean r49, boolean r50, boolean r51, boolean r52, int r53, int r54, int r55, int r56, float r57, boolean r58) {
        /*
            Method dump skipped, instructions count: 1332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.i(androidx.constraintlayout.core.c, boolean, boolean, boolean, boolean, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.core.widgets.ConstraintAnchor, androidx.constraintlayout.core.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public boolean i0() {
        return this.L;
    }

    public void i1(int i) {
        if (i >= 0 && i <= 3) {
            this.u = i;
        }
    }

    public void j(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        k(type, constraintWidget, type2, 0);
    }

    public boolean j0() {
        ConstraintAnchor constraintAnchor = this.Q;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f;
        if (constraintAnchor2 == null || constraintAnchor2.f != constraintAnchor) {
            ConstraintAnchor constraintAnchor3 = this.S;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
            if (constraintAnchor4 != null && constraintAnchor4.f == constraintAnchor3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void j1(int i) {
        this.g0 = i;
    }

    public void k(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 == type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                ConstraintAnchor q = q(type6);
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.RIGHT;
                ConstraintAnchor q2 = q(type7);
                ConstraintAnchor.Type type8 = ConstraintAnchor.Type.TOP;
                ConstraintAnchor q3 = q(type8);
                ConstraintAnchor.Type type9 = ConstraintAnchor.Type.BOTTOM;
                ConstraintAnchor q4 = q(type9);
                boolean z2 = true;
                if ((q != null && q.o()) || (q2 != null && q2.o())) {
                    z = false;
                } else {
                    k(type6, constraintWidget, type6, 0);
                    k(type7, constraintWidget, type7, 0);
                    z = true;
                }
                if ((q3 != null && q3.o()) || (q4 != null && q4.o())) {
                    z2 = false;
                } else {
                    k(type8, constraintWidget, type8, 0);
                    k(type9, constraintWidget, type9, 0);
                }
                if (z && z2) {
                    q(type5).a(constraintWidget.q(type5), 0);
                    return;
                } else if (z) {
                    ConstraintAnchor.Type type10 = ConstraintAnchor.Type.CENTER_X;
                    q(type10).a(constraintWidget.q(type10), 0);
                    return;
                } else if (z2) {
                    ConstraintAnchor.Type type11 = ConstraintAnchor.Type.CENTER_Y;
                    q(type11).a(constraintWidget.q(type11), 0);
                    return;
                } else {
                    return;
                }
            }
            ConstraintAnchor.Type type12 = ConstraintAnchor.Type.LEFT;
            if (type2 != type12 && type2 != ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor.Type type13 = ConstraintAnchor.Type.TOP;
                if (type2 == type13 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    k(type13, constraintWidget, type2, 0);
                    k(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    q(type5).a(constraintWidget.q(type2), 0);
                    return;
                }
                return;
            }
            k(type12, constraintWidget, type2, 0);
            k(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
            q(type5).a(constraintWidget.q(type2), 0);
            return;
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor q5 = q(type4);
            ConstraintAnchor q6 = constraintWidget.q(type2);
            ConstraintAnchor q7 = q(ConstraintAnchor.Type.RIGHT);
            q5.a(q6, 0);
            q7.a(q6, 0);
            q(type14).a(q6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor q8 = constraintWidget.q(type2);
            q(type3).a(q8, 0);
            q(ConstraintAnchor.Type.BOTTOM).a(q8, 0);
            q(type15).a(q8, 0);
        } else if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            q(type16).a(constraintWidget.q(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            q(type17).a(constraintWidget.q(type17), 0);
            q(type14).a(constraintWidget.q(type2), 0);
        } else if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            q(type18).a(constraintWidget.q(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            q(type19).a(constraintWidget.q(type19), 0);
            q(type15).a(constraintWidget.q(type2), 0);
        } else {
            ConstraintAnchor q9 = q(type);
            ConstraintAnchor q10 = constraintWidget.q(type2);
            if (q9.p(q10)) {
                ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
                if (type == type20) {
                    ConstraintAnchor q11 = q(ConstraintAnchor.Type.TOP);
                    ConstraintAnchor q12 = q(ConstraintAnchor.Type.BOTTOM);
                    if (q11 != null) {
                        q11.q();
                    }
                    if (q12 != null) {
                        q12.q();
                    }
                } else if (type != ConstraintAnchor.Type.TOP && type != ConstraintAnchor.Type.BOTTOM) {
                    if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                        ConstraintAnchor q13 = q(type5);
                        if (q13.j() != q10) {
                            q13.q();
                        }
                        ConstraintAnchor g = q(type).g();
                        ConstraintAnchor q14 = q(type14);
                        if (q14.o()) {
                            g.q();
                            q14.q();
                        }
                    }
                } else {
                    ConstraintAnchor q15 = q(type20);
                    if (q15 != null) {
                        q15.q();
                    }
                    ConstraintAnchor q16 = q(type5);
                    if (q16.j() != q10) {
                        q16.q();
                    }
                    ConstraintAnchor g2 = q(type).g();
                    ConstraintAnchor q17 = q(type15);
                    if (q17.o()) {
                        g2.q();
                        q17.q();
                    }
                }
                q9.a(q10, i);
            }
        }
    }

    public boolean k0() {
        return this.M;
    }

    public void k1(int i) {
        this.h0 = i;
    }

    public void l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        if (constraintAnchor.h() == this) {
            k(constraintAnchor.k(), constraintAnchor2.h(), constraintAnchor2.k(), i);
        }
    }

    public boolean l0() {
        if (this.i && this.t0 != 8) {
            return true;
        }
        return false;
    }

    public void l1(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.G == -1) {
            if (z3 && !z4) {
                this.G = 0;
            } else if (!z3 && z4) {
                this.G = 1;
                if (this.f0 == -1) {
                    this.H = 1.0f / this.H;
                }
            }
        }
        if (this.G == 0 && (!this.Q.o() || !this.S.o())) {
            this.G = 1;
        } else if (this.G == 1 && (!this.P.o() || !this.R.o())) {
            this.G = 0;
        }
        if (this.G == -1 && (!this.Q.o() || !this.S.o() || !this.P.o() || !this.R.o())) {
            if (this.Q.o() && this.S.o()) {
                this.G = 0;
            } else if (this.P.o() && this.R.o()) {
                this.H = 1.0f / this.H;
                this.G = 1;
            }
        }
        if (this.G == -1) {
            int i = this.y;
            if (i > 0 && this.B == 0) {
                this.G = 0;
            } else if (i == 0 && this.B > 0) {
                this.H = 1.0f / this.H;
                this.G = 1;
            }
        }
    }

    public void m(ConstraintWidget constraintWidget, float f, int i) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        d0(type, constraintWidget, type, i, 0);
        this.J = f;
    }

    public boolean m0() {
        if (!this.f19o && (!this.P.n() || !this.R.n())) {
            return false;
        }
        return true;
    }

    public void m1(boolean z, boolean z2) {
        int i;
        int i2;
        boolean k = z & this.e.k();
        boolean k2 = z2 & this.f.k();
        androidx.constraintlayout.core.widgets.analyzer.c cVar = this.e;
        int i3 = cVar.h.g;
        androidx.constraintlayout.core.widgets.analyzer.d dVar = this.f;
        int i4 = dVar.h.g;
        int i5 = cVar.i.g;
        int i6 = dVar.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (k) {
            this.g0 = i3;
        }
        if (k2) {
            this.h0 = i4;
        }
        if (this.t0 == 8) {
            this.c0 = 0;
            this.d0 = 0;
            return;
        }
        if (k) {
            if (this.a0[0] == DimensionBehaviour.FIXED && i8 < (i2 = this.c0)) {
                i8 = i2;
            }
            this.c0 = i8;
            int i10 = this.n0;
            if (i8 < i10) {
                this.c0 = i10;
            }
        }
        if (k2) {
            if (this.a0[1] == DimensionBehaviour.FIXED && i9 < (i = this.d0)) {
                i9 = i;
            }
            this.d0 = i9;
            int i11 = this.o0;
            if (i9 < i11) {
                this.d0 = i11;
            }
        }
    }

    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        this.s = constraintWidget.s;
        this.t = constraintWidget.t;
        this.v = constraintWidget.v;
        this.w = constraintWidget.w;
        int[] iArr = this.x;
        int[] iArr2 = constraintWidget.x;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.y = constraintWidget.y;
        this.z = constraintWidget.z;
        this.B = constraintWidget.B;
        this.C = constraintWidget.C;
        this.D = constraintWidget.D;
        this.E = constraintWidget.E;
        this.F = constraintWidget.F;
        this.G = constraintWidget.G;
        this.H = constraintWidget.H;
        int[] iArr3 = constraintWidget.I;
        this.I = Arrays.copyOf(iArr3, iArr3.length);
        this.J = constraintWidget.J;
        this.K = constraintWidget.K;
        this.L = constraintWidget.L;
        this.P.q();
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.a0 = (DimensionBehaviour[]) Arrays.copyOf(this.a0, 2);
        ConstraintWidget constraintWidget4 = null;
        if (this.b0 == null) {
            constraintWidget2 = null;
        } else {
            constraintWidget2 = (ConstraintWidget) hashMap.get(constraintWidget.b0);
        }
        this.b0 = constraintWidget2;
        this.c0 = constraintWidget.c0;
        this.d0 = constraintWidget.d0;
        this.e0 = constraintWidget.e0;
        this.f0 = constraintWidget.f0;
        this.g0 = constraintWidget.g0;
        this.h0 = constraintWidget.h0;
        this.i0 = constraintWidget.i0;
        this.j0 = constraintWidget.j0;
        this.k0 = constraintWidget.k0;
        this.l0 = constraintWidget.l0;
        this.m0 = constraintWidget.m0;
        this.n0 = constraintWidget.n0;
        this.o0 = constraintWidget.o0;
        this.p0 = constraintWidget.p0;
        this.q0 = constraintWidget.q0;
        this.r0 = constraintWidget.r0;
        this.s0 = constraintWidget.s0;
        this.t0 = constraintWidget.t0;
        this.u0 = constraintWidget.u0;
        this.v0 = constraintWidget.v0;
        this.w0 = constraintWidget.w0;
        this.x0 = constraintWidget.x0;
        this.y0 = constraintWidget.y0;
        this.z0 = constraintWidget.z0;
        this.A0 = constraintWidget.A0;
        this.B0 = constraintWidget.B0;
        this.C0 = constraintWidget.C0;
        this.D0 = constraintWidget.D0;
        this.E0 = constraintWidget.E0;
        this.F0 = constraintWidget.F0;
        this.H0 = constraintWidget.H0;
        this.I0 = constraintWidget.I0;
        this.J0 = constraintWidget.J0;
        this.K0 = constraintWidget.K0;
        float[] fArr = this.L0;
        float[] fArr2 = constraintWidget.L0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.M0;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.M0;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.N0;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.N0;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget5 = constraintWidget.O0;
        if (constraintWidget5 == null) {
            constraintWidget3 = null;
        } else {
            constraintWidget3 = (ConstraintWidget) hashMap.get(constraintWidget5);
        }
        this.O0 = constraintWidget3;
        ConstraintWidget constraintWidget6 = constraintWidget.P0;
        if (constraintWidget6 != null) {
            constraintWidget4 = (ConstraintWidget) hashMap.get(constraintWidget6);
        }
        this.P0 = constraintWidget4;
    }

    public boolean n0() {
        if (!this.p && (!this.Q.n() || !this.S.n())) {
            return false;
        }
        return true;
    }

    public void n1(androidx.constraintlayout.core.c cVar, boolean z) {
        androidx.constraintlayout.core.widgets.analyzer.d dVar;
        androidx.constraintlayout.core.widgets.analyzer.c cVar2;
        int x = cVar.x(this.P);
        int x2 = cVar.x(this.Q);
        int x3 = cVar.x(this.R);
        int x4 = cVar.x(this.S);
        if (z && (cVar2 = this.e) != null) {
            DependencyNode dependencyNode = cVar2.h;
            if (dependencyNode.j) {
                DependencyNode dependencyNode2 = cVar2.i;
                if (dependencyNode2.j) {
                    x = dependencyNode.g;
                    x3 = dependencyNode2.g;
                }
            }
        }
        if (z && (dVar = this.f) != null) {
            DependencyNode dependencyNode3 = dVar.h;
            if (dependencyNode3.j) {
                DependencyNode dependencyNode4 = dVar.i;
                if (dependencyNode4.j) {
                    x2 = dependencyNode3.g;
                    x4 = dependencyNode4.g;
                }
            }
        }
        int i = x4 - x2;
        if (x3 - x < 0 || i < 0 || x == Integer.MIN_VALUE || x == Integer.MAX_VALUE || x2 == Integer.MIN_VALUE || x2 == Integer.MAX_VALUE || x3 == Integer.MIN_VALUE || x3 == Integer.MAX_VALUE || x4 == Integer.MIN_VALUE || x4 == Integer.MAX_VALUE) {
            x = 0;
            x4 = 0;
            x2 = 0;
            x3 = 0;
        }
        G0(x, x2, x3, x4);
    }

    public void o(androidx.constraintlayout.core.c cVar) {
        cVar.q(this.P);
        cVar.q(this.Q);
        cVar.q(this.R);
        cVar.q(this.S);
        if (this.m0 > 0) {
            cVar.q(this.T);
        }
    }

    public boolean o0() {
        return this.r;
    }

    public void p() {
        if (this.e == null) {
            this.e = new androidx.constraintlayout.core.widgets.analyzer.c(this);
        }
        if (this.f == null) {
            this.f = new androidx.constraintlayout.core.widgets.analyzer.d(this);
        }
    }

    public void p0() {
        this.q = true;
    }

    public ConstraintAnchor q(ConstraintAnchor.Type type) {
        switch (a.a[type.ordinal()]) {
            case 1:
                return this.P;
            case 2:
                return this.Q;
            case 3:
                return this.R;
            case 4:
                return this.S;
            case 5:
                return this.T;
            case 6:
                return this.W;
            case 7:
                return this.U;
            case 8:
                return this.V;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public void q0() {
        this.r = true;
    }

    public int r() {
        return this.m0;
    }

    public boolean r0() {
        DimensionBehaviour[] dimensionBehaviourArr = this.a0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour != dimensionBehaviour2 || dimensionBehaviourArr[1] != dimensionBehaviour2) {
            return false;
        }
        return true;
    }

    public float s(int i) {
        if (i == 0) {
            return this.p0;
        }
        if (i == 1) {
            return this.q0;
        }
        return -1.0f;
    }

    public void s0() {
        this.P.q();
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.b0 = null;
        this.J = 0.0f;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0.0f;
        this.f0 = -1;
        this.g0 = 0;
        this.h0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = 0;
        float f = S0;
        this.p0 = f;
        this.q0 = f;
        DimensionBehaviour[] dimensionBehaviourArr = this.a0;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.r0 = null;
        this.s0 = 0;
        this.t0 = 0;
        this.v0 = null;
        this.E0 = false;
        this.F0 = false;
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = false;
        this.K0 = false;
        float[] fArr = this.L0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.s = -1;
        this.t = -1;
        int[] iArr = this.I;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.v = 0;
        this.w = 0;
        this.A = 1.0f;
        this.D = 1.0f;
        this.z = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        this.y = 0;
        this.B = 0;
        this.h = false;
        this.G = -1;
        this.H = 1.0f;
        this.G0 = false;
        boolean[] zArr = this.g;
        zArr[0] = true;
        zArr[1] = true;
        this.M = false;
        boolean[] zArr2 = this.Z;
        zArr2[0] = false;
        zArr2[1] = false;
        this.i = true;
        int[] iArr2 = this.x;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.l = -1;
        this.m = -1;
    }

    public int t() {
        return X() + this.d0;
    }

    public void t0() {
        u0();
        a1(S0);
        J0(S0);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.v0 == null) {
            str = "";
        } else {
            str = "type: " + this.v0 + " ";
        }
        sb.append(str);
        if (this.u0 != null) {
            str2 = "id: " + this.u0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.g0);
        sb.append(", ");
        sb.append(this.h0);
        sb.append(") - (");
        sb.append(this.c0);
        sb.append(" x ");
        sb.append(this.d0);
        sb.append(")");
        return sb.toString();
    }

    public Object u() {
        return this.r0;
    }

    public void u0() {
        ConstraintWidget M = M();
        if (M != null && (M instanceof d) && ((d) M()).I1()) {
            return;
        }
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintAnchor) this.Y.get(i)).q();
        }
    }

    public String v() {
        return this.u0;
    }

    public void v0() {
        this.f19o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        int size = this.Y.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintAnchor) this.Y.get(i)).r();
        }
    }

    public DimensionBehaviour w(int i) {
        if (i == 0) {
            return C();
        }
        if (i == 1) {
            return S();
        }
        return null;
    }

    public void w0(ff0 ff0Var) {
        this.P.s(ff0Var);
        this.Q.s(ff0Var);
        this.R.s(ff0Var);
        this.S.s(ff0Var);
        this.T.s(ff0Var);
        this.W.s(ff0Var);
        this.U.s(ff0Var);
        this.V.s(ff0Var);
    }

    public float x() {
        return this.e0;
    }

    public void x0(int i) {
        boolean z;
        this.m0 = i;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
    }

    public int y() {
        return this.f0;
    }

    public void y0(Object obj) {
        this.r0 = obj;
    }

    public int z() {
        if (this.t0 == 8) {
            return 0;
        }
        return this.d0;
    }

    public void z0(String str) {
        this.u0 = str;
    }
}
