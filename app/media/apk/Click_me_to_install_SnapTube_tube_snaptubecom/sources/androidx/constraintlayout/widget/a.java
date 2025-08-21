package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.n02;
import o.u23;
import o.wd1;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class a {
    public static final int[] h = {0, 4, 8};
    public static SparseIntArray i = new SparseIntArray();
    public static SparseIntArray j = new SparseIntArray();
    public boolean a;
    public String b;
    public String c = "";
    public int d = 0;
    public HashMap e = new HashMap();
    public boolean f = true;
    public HashMap g = new HashMap();

    /* renamed from: androidx.constraintlayout.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0008a {
        public int a;
        public String b;
        public final d c = new d();
        public final c d = new c();
        public final b e = new b();
        public final e f = new e();
        public HashMap g = new HashMap();
        public C0009a h;

        /* renamed from: androidx.constraintlayout.widget.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0009a {
            public int[] a = new int[10];
            public int[] b = new int[10];
            public int c = 0;
            public int[] d = new int[10];
            public float[] e = new float[10];
            public int f = 0;
            public int[] g = new int[5];
            public String[] h = new String[5];
            public int i = 0;
            public int[] j = new int[4];
            public boolean[] k = new boolean[4];
            public int l = 0;

            public void a(int i, float f) {
                int i2 = this.f;
                int[] iArr = this.d;
                if (i2 >= iArr.length) {
                    this.d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.e;
                    this.e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.d;
                int i3 = this.f;
                iArr2[i3] = i;
                float[] fArr2 = this.e;
                this.f = i3 + 1;
                fArr2[i3] = f;
            }

            public void b(int i, int i2) {
                int i3 = this.c;
                int[] iArr = this.a;
                if (i3 >= iArr.length) {
                    this.a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.b;
                    this.b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.a;
                int i4 = this.c;
                iArr3[i4] = i;
                int[] iArr4 = this.b;
                this.c = i4 + 1;
                iArr4[i4] = i2;
            }

            public void c(int i, String str) {
                int i2 = this.i;
                int[] iArr = this.g;
                if (i2 >= iArr.length) {
                    this.g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.h;
                    this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.g;
                int i3 = this.i;
                iArr2[i3] = i;
                String[] strArr2 = this.h;
                this.i = i3 + 1;
                strArr2[i3] = str;
            }

            public void d(int i, boolean z) {
                int i2 = this.l;
                int[] iArr = this.j;
                if (i2 >= iArr.length) {
                    this.j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.k;
                    this.k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.j;
                int i3 = this.l;
                iArr2[i3] = i;
                boolean[] zArr2 = this.k;
                this.l = i3 + 1;
                zArr2[i3] = z;
            }

            public void e(C0008a c0008a) {
                for (int i = 0; i < this.c; i++) {
                    a.P(c0008a, this.a[i], this.b[i]);
                }
                for (int i2 = 0; i2 < this.f; i2++) {
                    a.O(c0008a, this.d[i2], this.e[i2]);
                }
                for (int i3 = 0; i3 < this.i; i3++) {
                    a.Q(c0008a, this.g[i3], this.h[i3]);
                }
                for (int i4 = 0; i4 < this.l; i4++) {
                    a.R(c0008a, this.j[i4], this.k[i4]);
                }
            }
        }

        public void d(C0008a c0008a) {
            C0009a c0009a = this.h;
            if (c0009a != null) {
                c0009a.e(c0008a);
            }
        }

        public void e(ConstraintLayout.b bVar) {
            b bVar2 = this.e;
            bVar.d = bVar2.i;
            bVar.e = bVar2.j;
            bVar.f = bVar2.k;
            bVar.g = bVar2.l;
            bVar.h = bVar2.m;
            bVar.i = bVar2.n;
            bVar.j = bVar2.f38o;
            bVar.k = bVar2.p;
            bVar.l = bVar2.q;
            bVar.m = bVar2.r;
            bVar.n = bVar2.s;
            bVar.r = bVar2.t;
            bVar.s = bVar2.u;
            bVar.t = bVar2.v;
            bVar.u = bVar2.w;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.G;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.I;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.J;
            bVar.z = bVar2.S;
            bVar.A = bVar2.R;
            bVar.w = bVar2.O;
            bVar.y = bVar2.Q;
            bVar.F = bVar2.x;
            bVar.G = bVar2.y;
            bVar.f37o = bVar2.A;
            bVar.p = bVar2.B;
            bVar.q = bVar2.C;
            bVar.H = bVar2.z;
            bVar.W = bVar2.D;
            bVar.X = bVar2.E;
            bVar.L = bVar2.U;
            bVar.K = bVar2.V;
            bVar.N = bVar2.X;
            bVar.M = bVar2.W;
            bVar.Z = bVar2.m0;
            bVar.a0 = bVar2.n0;
            bVar.O = bVar2.Y;
            bVar.P = bVar2.Z;
            bVar.S = bVar2.a0;
            bVar.T = bVar2.b0;
            bVar.Q = bVar2.c0;
            bVar.R = bVar2.d0;
            bVar.U = bVar2.e0;
            bVar.V = bVar2.f0;
            bVar.Y = bVar2.F;
            bVar.c = bVar2.h;
            bVar.a = bVar2.f;
            bVar.b = bVar2.g;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.d;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.e;
            String str = bVar2.l0;
            if (str != null) {
                bVar.b0 = str;
            }
            bVar.c0 = bVar2.p0;
            bVar.setMarginStart(bVar2.L);
            bVar.setMarginEnd(this.e.K);
            bVar.c();
        }

        /* renamed from: f */
        public C0008a clone() {
            C0008a c0008a = new C0008a();
            c0008a.e.a(this.e);
            c0008a.d.a(this.d);
            c0008a.c.a(this.c);
            c0008a.f.a(this.f);
            c0008a.a = this.a;
            c0008a.h = this.h;
            return c0008a;
        }

        public final void g(int i, ConstraintLayout.b bVar) {
            this.a = i;
            b bVar2 = this.e;
            bVar2.i = bVar.d;
            bVar2.j = bVar.e;
            bVar2.k = bVar.f;
            bVar2.l = bVar.g;
            bVar2.m = bVar.h;
            bVar2.n = bVar.i;
            bVar2.f38o = bVar.j;
            bVar2.p = bVar.k;
            bVar2.q = bVar.l;
            bVar2.r = bVar.m;
            bVar2.s = bVar.n;
            bVar2.t = bVar.r;
            bVar2.u = bVar.s;
            bVar2.v = bVar.t;
            bVar2.w = bVar.u;
            bVar2.x = bVar.F;
            bVar2.y = bVar.G;
            bVar2.z = bVar.H;
            bVar2.A = bVar.f37o;
            bVar2.B = bVar.p;
            bVar2.C = bVar.q;
            bVar2.D = bVar.W;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.h = bVar.c;
            bVar2.f = bVar.a;
            bVar2.g = bVar.b;
            bVar2.d = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.e = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.G = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.J = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.M = bVar.C;
            bVar2.U = bVar.L;
            bVar2.V = bVar.K;
            bVar2.X = bVar.N;
            bVar2.W = bVar.M;
            bVar2.m0 = bVar.Z;
            bVar2.n0 = bVar.a0;
            bVar2.Y = bVar.O;
            bVar2.Z = bVar.P;
            bVar2.a0 = bVar.S;
            bVar2.b0 = bVar.T;
            bVar2.c0 = bVar.Q;
            bVar2.d0 = bVar.R;
            bVar2.e0 = bVar.U;
            bVar2.f0 = bVar.V;
            bVar2.l0 = bVar.b0;
            bVar2.O = bVar.w;
            bVar2.Q = bVar.y;
            bVar2.N = bVar.v;
            bVar2.P = bVar.x;
            bVar2.S = bVar.z;
            bVar2.R = bVar.A;
            bVar2.T = bVar.B;
            bVar2.p0 = bVar.c0;
            bVar2.K = bVar.getMarginEnd();
            this.e.L = bVar.getMarginStart();
        }

        public final void h(int i, Constraints.a aVar) {
            g(i, aVar);
            this.c.d = aVar.w0;
            e eVar = this.f;
            eVar.b = aVar.z0;
            eVar.c = aVar.A0;
            eVar.d = aVar.B0;
            eVar.e = aVar.C0;
            eVar.f = aVar.D0;
            eVar.g = aVar.E0;
            eVar.h = aVar.F0;
            eVar.j = aVar.G0;
            eVar.k = aVar.H0;
            eVar.l = aVar.I0;
            eVar.n = aVar.y0;
            eVar.m = aVar.x0;
        }

        public final void i(ConstraintHelper constraintHelper, int i, Constraints.a aVar) {
            h(i, aVar);
            if (constraintHelper instanceof Barrier) {
                b bVar = this.e;
                bVar.i0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.g0 = barrier.getType();
                this.e.j0 = barrier.getReferencedIds();
                this.e.h0 = barrier.getMargin();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static SparseIntArray q0;
        public int d;
        public int e;
        public int[] j0;
        public String k0;
        public String l0;
        public boolean a = false;
        public boolean b = false;
        public boolean c = false;
        public int f = -1;
        public int g = -1;
        public float h = -1.0f;
        public int i = -1;
        public int j = -1;
        public int k = -1;
        public int l = -1;
        public int m = -1;
        public int n = -1;

        /* renamed from: o  reason: collision with root package name */
        public int f38o = -1;
        public int p = -1;
        public int q = -1;
        public int r = -1;
        public int s = -1;
        public int t = -1;
        public int u = -1;
        public int v = -1;
        public int w = -1;
        public float x = 0.5f;
        public float y = 0.5f;
        public String z = null;
        public int A = -1;
        public int B = 0;
        public float C = 0.0f;
        public int D = -1;
        public int E = -1;
        public int F = -1;
        public int G = 0;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = Integer.MIN_VALUE;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public float U = -1.0f;
        public float V = -1.0f;
        public int W = 0;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;
        public int a0 = -1;
        public int b0 = -1;
        public int c0 = -1;
        public int d0 = -1;
        public float e0 = 1.0f;
        public float f0 = 1.0f;
        public int g0 = -1;
        public int h0 = 0;
        public int i0 = -1;
        public boolean m0 = false;
        public boolean n0 = false;
        public boolean o0 = true;
        public int p0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            q0 = sparseIntArray;
            sparseIntArray.append(R$styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            q0.append(R$styleable.Layout_layout_constraintLeft_toRightOf, 25);
            q0.append(R$styleable.Layout_layout_constraintRight_toLeftOf, 28);
            q0.append(R$styleable.Layout_layout_constraintRight_toRightOf, 29);
            q0.append(R$styleable.Layout_layout_constraintTop_toTopOf, 35);
            q0.append(R$styleable.Layout_layout_constraintTop_toBottomOf, 34);
            q0.append(R$styleable.Layout_layout_constraintBottom_toTopOf, 4);
            q0.append(R$styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            q0.append(R$styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            q0.append(R$styleable.Layout_layout_editor_absoluteX, 6);
            q0.append(R$styleable.Layout_layout_editor_absoluteY, 7);
            q0.append(R$styleable.Layout_layout_constraintGuide_begin, 17);
            q0.append(R$styleable.Layout_layout_constraintGuide_end, 18);
            q0.append(R$styleable.Layout_layout_constraintGuide_percent, 19);
            q0.append(R$styleable.Layout_android_orientation, 26);
            q0.append(R$styleable.Layout_layout_constraintStart_toEndOf, 31);
            q0.append(R$styleable.Layout_layout_constraintStart_toStartOf, 32);
            q0.append(R$styleable.Layout_layout_constraintEnd_toStartOf, 10);
            q0.append(R$styleable.Layout_layout_constraintEnd_toEndOf, 9);
            q0.append(R$styleable.Layout_layout_goneMarginLeft, 13);
            q0.append(R$styleable.Layout_layout_goneMarginTop, 16);
            q0.append(R$styleable.Layout_layout_goneMarginRight, 14);
            q0.append(R$styleable.Layout_layout_goneMarginBottom, 11);
            q0.append(R$styleable.Layout_layout_goneMarginStart, 15);
            q0.append(R$styleable.Layout_layout_goneMarginEnd, 12);
            q0.append(R$styleable.Layout_layout_constraintVertical_weight, 38);
            q0.append(R$styleable.Layout_layout_constraintHorizontal_weight, 37);
            q0.append(R$styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            q0.append(R$styleable.Layout_layout_constraintVertical_chainStyle, 40);
            q0.append(R$styleable.Layout_layout_constraintHorizontal_bias, 20);
            q0.append(R$styleable.Layout_layout_constraintVertical_bias, 36);
            q0.append(R$styleable.Layout_layout_constraintDimensionRatio, 5);
            q0.append(R$styleable.Layout_layout_constraintLeft_creator, 76);
            q0.append(R$styleable.Layout_layout_constraintTop_creator, 76);
            q0.append(R$styleable.Layout_layout_constraintRight_creator, 76);
            q0.append(R$styleable.Layout_layout_constraintBottom_creator, 76);
            q0.append(R$styleable.Layout_layout_constraintBaseline_creator, 76);
            q0.append(R$styleable.Layout_android_layout_marginLeft, 23);
            q0.append(R$styleable.Layout_android_layout_marginRight, 27);
            q0.append(R$styleable.Layout_android_layout_marginStart, 30);
            q0.append(R$styleable.Layout_android_layout_marginEnd, 8);
            q0.append(R$styleable.Layout_android_layout_marginTop, 33);
            q0.append(R$styleable.Layout_android_layout_marginBottom, 2);
            q0.append(R$styleable.Layout_android_layout_width, 22);
            q0.append(R$styleable.Layout_android_layout_height, 21);
            q0.append(R$styleable.Layout_layout_constraintWidth, 41);
            q0.append(R$styleable.Layout_layout_constraintHeight, 42);
            q0.append(R$styleable.Layout_layout_constrainedWidth, 41);
            q0.append(R$styleable.Layout_layout_constrainedHeight, 42);
            q0.append(R$styleable.Layout_layout_wrapBehaviorInParent, 97);
            q0.append(R$styleable.Layout_layout_constraintCircle, 61);
            q0.append(R$styleable.Layout_layout_constraintCircleRadius, 62);
            q0.append(R$styleable.Layout_layout_constraintCircleAngle, 63);
            q0.append(R$styleable.Layout_layout_constraintWidth_percent, 69);
            q0.append(R$styleable.Layout_layout_constraintHeight_percent, 70);
            q0.append(R$styleable.Layout_chainUseRtl, 71);
            q0.append(R$styleable.Layout_barrierDirection, 72);
            q0.append(R$styleable.Layout_barrierMargin, 73);
            q0.append(R$styleable.Layout_constraint_referenced_ids, 74);
            q0.append(R$styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void a(b bVar) {
            this.a = bVar.a;
            this.d = bVar.d;
            this.b = bVar.b;
            this.e = bVar.e;
            this.f = bVar.f;
            this.g = bVar.g;
            this.h = bVar.h;
            this.i = bVar.i;
            this.j = bVar.j;
            this.k = bVar.k;
            this.l = bVar.l;
            this.m = bVar.m;
            this.n = bVar.n;
            this.f38o = bVar.f38o;
            this.p = bVar.p;
            this.q = bVar.q;
            this.r = bVar.r;
            this.s = bVar.s;
            this.t = bVar.t;
            this.u = bVar.u;
            this.v = bVar.v;
            this.w = bVar.w;
            this.x = bVar.x;
            this.y = bVar.y;
            this.z = bVar.z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.a0 = bVar.a0;
            this.b0 = bVar.b0;
            this.c0 = bVar.c0;
            this.d0 = bVar.d0;
            this.e0 = bVar.e0;
            this.f0 = bVar.f0;
            this.g0 = bVar.g0;
            this.h0 = bVar.h0;
            this.i0 = bVar.i0;
            this.l0 = bVar.l0;
            int[] iArr = bVar.j0;
            if (iArr != null && bVar.k0 == null) {
                this.j0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.j0 = null;
            }
            this.k0 = bVar.k0;
            this.m0 = bVar.m0;
            this.n0 = bVar.n0;
            this.o0 = bVar.o0;
            this.p0 = bVar.p0;
        }

        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Layout);
            this.b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                int i2 = q0.get(index);
                if (i2 != 80) {
                    if (i2 != 81) {
                        if (i2 != 97) {
                            switch (i2) {
                                case 1:
                                    this.q = a.G(obtainStyledAttributes, index, this.q);
                                    continue;
                                case 2:
                                    this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                                    continue;
                                case 3:
                                    this.p = a.G(obtainStyledAttributes, index, this.p);
                                    continue;
                                case 4:
                                    this.f38o = a.G(obtainStyledAttributes, index, this.f38o);
                                    continue;
                                case 5:
                                    this.z = obtainStyledAttributes.getString(index);
                                    continue;
                                case 6:
                                    this.D = obtainStyledAttributes.getDimensionPixelOffset(index, this.D);
                                    continue;
                                case 7:
                                    this.E = obtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                                    continue;
                                case 8:
                                    this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                                    continue;
                                case 9:
                                    this.w = a.G(obtainStyledAttributes, index, this.w);
                                    continue;
                                case 10:
                                    this.v = a.G(obtainStyledAttributes, index, this.v);
                                    continue;
                                case 11:
                                    this.Q = obtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                                    continue;
                                case 12:
                                    this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                                    continue;
                                case 13:
                                    this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                    continue;
                                case 14:
                                    this.P = obtainStyledAttributes.getDimensionPixelSize(index, this.P);
                                    continue;
                                case 15:
                                    this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                                    continue;
                                case 16:
                                    this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                                    continue;
                                case 17:
                                    this.f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                                    continue;
                                case 18:
                                    this.g = obtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                                    continue;
                                case 19:
                                    this.h = obtainStyledAttributes.getFloat(index, this.h);
                                    continue;
                                case 20:
                                    this.x = obtainStyledAttributes.getFloat(index, this.x);
                                    continue;
                                case 21:
                                    this.e = obtainStyledAttributes.getLayoutDimension(index, this.e);
                                    continue;
                                case 22:
                                    this.d = obtainStyledAttributes.getLayoutDimension(index, this.d);
                                    continue;
                                case 23:
                                    this.G = obtainStyledAttributes.getDimensionPixelSize(index, this.G);
                                    continue;
                                case 24:
                                    this.i = a.G(obtainStyledAttributes, index, this.i);
                                    continue;
                                case 25:
                                    this.j = a.G(obtainStyledAttributes, index, this.j);
                                    continue;
                                case 26:
                                    this.F = obtainStyledAttributes.getInt(index, this.F);
                                    continue;
                                case 27:
                                    this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                                    continue;
                                case 28:
                                    this.k = a.G(obtainStyledAttributes, index, this.k);
                                    continue;
                                case 29:
                                    this.l = a.G(obtainStyledAttributes, index, this.l);
                                    continue;
                                case 30:
                                    this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                                    continue;
                                case 31:
                                    this.t = a.G(obtainStyledAttributes, index, this.t);
                                    continue;
                                case 32:
                                    this.u = a.G(obtainStyledAttributes, index, this.u);
                                    continue;
                                case 33:
                                    this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                                    continue;
                                case 34:
                                    this.n = a.G(obtainStyledAttributes, index, this.n);
                                    continue;
                                case 35:
                                    this.m = a.G(obtainStyledAttributes, index, this.m);
                                    continue;
                                case 36:
                                    this.y = obtainStyledAttributes.getFloat(index, this.y);
                                    continue;
                                case 37:
                                    this.V = obtainStyledAttributes.getFloat(index, this.V);
                                    continue;
                                case 38:
                                    this.U = obtainStyledAttributes.getFloat(index, this.U);
                                    continue;
                                case 39:
                                    this.W = obtainStyledAttributes.getInt(index, this.W);
                                    continue;
                                case 40:
                                    this.X = obtainStyledAttributes.getInt(index, this.X);
                                    continue;
                                case 41:
                                    a.H(this, obtainStyledAttributes, index, 0);
                                    continue;
                                case 42:
                                    a.H(this, obtainStyledAttributes, index, 1);
                                    continue;
                                default:
                                    switch (i2) {
                                        case 54:
                                            this.Y = obtainStyledAttributes.getInt(index, this.Y);
                                            continue;
                                        case 55:
                                            this.Z = obtainStyledAttributes.getInt(index, this.Z);
                                            continue;
                                        case 56:
                                            this.a0 = obtainStyledAttributes.getDimensionPixelSize(index, this.a0);
                                            continue;
                                        case 57:
                                            this.b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.b0);
                                            continue;
                                        case 58:
                                            this.c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.c0);
                                            continue;
                                        case 59:
                                            this.d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.d0);
                                            continue;
                                        default:
                                            switch (i2) {
                                                case 61:
                                                    this.A = a.G(obtainStyledAttributes, index, this.A);
                                                    continue;
                                                case 62:
                                                    this.B = obtainStyledAttributes.getDimensionPixelSize(index, this.B);
                                                    continue;
                                                case 63:
                                                    this.C = obtainStyledAttributes.getFloat(index, this.C);
                                                    continue;
                                                default:
                                                    switch (i2) {
                                                        case 69:
                                                            this.e0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                                            continue;
                                                        case 70:
                                                            this.f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                                            continue;
                                                        case 71:
                                                            Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                            continue;
                                                        case 72:
                                                            this.g0 = obtainStyledAttributes.getInt(index, this.g0);
                                                            continue;
                                                        case 73:
                                                            this.h0 = obtainStyledAttributes.getDimensionPixelSize(index, this.h0);
                                                            continue;
                                                        case 74:
                                                            this.k0 = obtainStyledAttributes.getString(index);
                                                            continue;
                                                        case 75:
                                                            this.o0 = obtainStyledAttributes.getBoolean(index, this.o0);
                                                            continue;
                                                        case 76:
                                                            Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + q0.get(index));
                                                            continue;
                                                        case 77:
                                                            this.l0 = obtainStyledAttributes.getString(index);
                                                            continue;
                                                        default:
                                                            switch (i2) {
                                                                case 91:
                                                                    this.r = a.G(obtainStyledAttributes, index, this.r);
                                                                    continue;
                                                                case 92:
                                                                    this.s = a.G(obtainStyledAttributes, index, this.s);
                                                                    continue;
                                                                case 93:
                                                                    this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                                                                    continue;
                                                                case 94:
                                                                    this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                                                                    continue;
                                                                default:
                                                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + q0.get(index));
                                                                    continue;
                                                                    continue;
                                                                    continue;
                                                                    continue;
                                                                    continue;
                                                            }
                                                    }
                                            }
                                    }
                            }
                        } else {
                            this.p0 = obtainStyledAttributes.getInt(index, this.p0);
                        }
                    } else {
                        this.n0 = obtainStyledAttributes.getBoolean(index, this.n0);
                    }
                } else {
                    this.m0 = obtainStyledAttributes.getBoolean(index, this.m0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: o  reason: collision with root package name */
        public static SparseIntArray f39o;
        public boolean a = false;
        public int b = -1;
        public int c = 0;
        public String d = null;
        public int e = -1;
        public int f = 0;
        public float g = Float.NaN;
        public int h = -1;
        public float i = Float.NaN;
        public float j = Float.NaN;
        public int k = -1;
        public String l = null;
        public int m = -3;
        public int n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f39o = sparseIntArray;
            sparseIntArray.append(R$styleable.Motion_motionPathRotate, 1);
            f39o.append(R$styleable.Motion_pathMotionArc, 2);
            f39o.append(R$styleable.Motion_transitionEasing, 3);
            f39o.append(R$styleable.Motion_drawPath, 4);
            f39o.append(R$styleable.Motion_animateRelativeTo, 5);
            f39o.append(R$styleable.Motion_animateCircleAngleTo, 6);
            f39o.append(R$styleable.Motion_motionStagger, 7);
            f39o.append(R$styleable.Motion_quantizeMotionSteps, 8);
            f39o.append(R$styleable.Motion_quantizeMotionPhase, 9);
            f39o.append(R$styleable.Motion_quantizeMotionInterpolator, 10);
        }

        public void a(c cVar) {
            this.a = cVar.a;
            this.b = cVar.b;
            this.d = cVar.d;
            this.e = cVar.e;
            this.f = cVar.f;
            this.i = cVar.i;
            this.g = cVar.g;
            this.h = cVar.h;
        }

        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Motion);
            this.a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f39o.get(index)) {
                    case 1:
                        this.i = obtainStyledAttributes.getFloat(index, this.i);
                        break;
                    case 2:
                        this.e = obtainStyledAttributes.getInt(index, this.e);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.d = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.d = n02.c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.b = a.G(obtainStyledAttributes, index, this.b);
                        break;
                    case 6:
                        this.c = obtainStyledAttributes.getInteger(index, this.c);
                        break;
                    case 7:
                        this.g = obtainStyledAttributes.getFloat(index, this.g);
                        break;
                    case 8:
                        this.k = obtainStyledAttributes.getInteger(index, this.k);
                        break;
                    case 9:
                        this.j = obtainStyledAttributes.getFloat(index, this.j);
                        break;
                    case 10:
                        int i2 = obtainStyledAttributes.peekValue(index).type;
                        if (i2 == 1) {
                            int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                            this.n = resourceId;
                            if (resourceId != -1) {
                                this.m = -2;
                                break;
                            } else {
                                break;
                            }
                        } else if (i2 == 3) {
                            String string = obtainStyledAttributes.getString(index);
                            this.l = string;
                            if (string.indexOf("/") > 0) {
                                this.n = obtainStyledAttributes.getResourceId(index, -1);
                                this.m = -2;
                                break;
                            } else {
                                this.m = -1;
                                break;
                            }
                        } else {
                            this.m = obtainStyledAttributes.getInteger(index, this.n);
                            break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public boolean a = false;
        public int b = 0;
        public int c = 0;
        public float d = 1.0f;
        public float e = Float.NaN;

        public void a(d dVar) {
            this.a = dVar.a;
            this.b = dVar.b;
            this.d = dVar.d;
            this.e = dVar.e;
            this.c = dVar.c;
        }

        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PropertySet);
            this.a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R$styleable.PropertySet_android_alpha) {
                    this.d = obtainStyledAttributes.getFloat(index, this.d);
                } else if (index == R$styleable.PropertySet_android_visibility) {
                    this.b = obtainStyledAttributes.getInt(index, this.b);
                    this.b = a.h[this.b];
                } else if (index == R$styleable.PropertySet_visibilityMode) {
                    this.c = obtainStyledAttributes.getInt(index, this.c);
                } else if (index == R$styleable.PropertySet_motionProgress) {
                    this.e = obtainStyledAttributes.getFloat(index, this.e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: o  reason: collision with root package name */
        public static SparseIntArray f40o;
        public boolean a = false;
        public float b = 0.0f;
        public float c = 0.0f;
        public float d = 0.0f;
        public float e = 1.0f;
        public float f = 1.0f;
        public float g = Float.NaN;
        public float h = Float.NaN;
        public int i = -1;
        public float j = 0.0f;
        public float k = 0.0f;
        public float l = 0.0f;
        public boolean m = false;
        public float n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f40o = sparseIntArray;
            sparseIntArray.append(R$styleable.Transform_android_rotation, 1);
            f40o.append(R$styleable.Transform_android_rotationX, 2);
            f40o.append(R$styleable.Transform_android_rotationY, 3);
            f40o.append(R$styleable.Transform_android_scaleX, 4);
            f40o.append(R$styleable.Transform_android_scaleY, 5);
            f40o.append(R$styleable.Transform_android_transformPivotX, 6);
            f40o.append(R$styleable.Transform_android_transformPivotY, 7);
            f40o.append(R$styleable.Transform_android_translationX, 8);
            f40o.append(R$styleable.Transform_android_translationY, 9);
            f40o.append(R$styleable.Transform_android_translationZ, 10);
            f40o.append(R$styleable.Transform_android_elevation, 11);
            f40o.append(R$styleable.Transform_transformPivotTarget, 12);
        }

        public void a(e eVar) {
            this.a = eVar.a;
            this.b = eVar.b;
            this.c = eVar.c;
            this.d = eVar.d;
            this.e = eVar.e;
            this.f = eVar.f;
            this.g = eVar.g;
            this.h = eVar.h;
            this.i = eVar.i;
            this.j = eVar.j;
            this.k = eVar.k;
            this.l = eVar.l;
            this.m = eVar.m;
            this.n = eVar.n;
        }

        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transform);
            this.a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f40o.get(index)) {
                    case 1:
                        this.b = obtainStyledAttributes.getFloat(index, this.b);
                        break;
                    case 2:
                        this.c = obtainStyledAttributes.getFloat(index, this.c);
                        break;
                    case 3:
                        this.d = obtainStyledAttributes.getFloat(index, this.d);
                        break;
                    case 4:
                        this.e = obtainStyledAttributes.getFloat(index, this.e);
                        break;
                    case 5:
                        this.f = obtainStyledAttributes.getFloat(index, this.f);
                        break;
                    case 6:
                        this.g = obtainStyledAttributes.getDimension(index, this.g);
                        break;
                    case 7:
                        this.h = obtainStyledAttributes.getDimension(index, this.h);
                        break;
                    case 8:
                        this.j = obtainStyledAttributes.getDimension(index, this.j);
                        break;
                    case 9:
                        this.k = obtainStyledAttributes.getDimension(index, this.k);
                        break;
                    case 10:
                        this.l = obtainStyledAttributes.getDimension(index, this.l);
                        break;
                    case 11:
                        this.m = true;
                        this.n = obtainStyledAttributes.getDimension(index, this.n);
                        break;
                    case 12:
                        this.i = a.G(obtainStyledAttributes, index, this.i);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        i.append(R$styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        i.append(R$styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        i.append(R$styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        i.append(R$styleable.Constraint_layout_constraintRight_toRightOf, 30);
        i.append(R$styleable.Constraint_layout_constraintTop_toTopOf, 36);
        i.append(R$styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        i.append(R$styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        i.append(R$styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        i.append(R$styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        i.append(R$styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        i.append(R$styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        i.append(R$styleable.Constraint_layout_editor_absoluteX, 6);
        i.append(R$styleable.Constraint_layout_editor_absoluteY, 7);
        i.append(R$styleable.Constraint_layout_constraintGuide_begin, 17);
        i.append(R$styleable.Constraint_layout_constraintGuide_end, 18);
        i.append(R$styleable.Constraint_layout_constraintGuide_percent, 19);
        i.append(R$styleable.Constraint_android_orientation, 27);
        i.append(R$styleable.Constraint_layout_constraintStart_toEndOf, 32);
        i.append(R$styleable.Constraint_layout_constraintStart_toStartOf, 33);
        i.append(R$styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        i.append(R$styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        i.append(R$styleable.Constraint_layout_goneMarginLeft, 13);
        i.append(R$styleable.Constraint_layout_goneMarginTop, 16);
        i.append(R$styleable.Constraint_layout_goneMarginRight, 14);
        i.append(R$styleable.Constraint_layout_goneMarginBottom, 11);
        i.append(R$styleable.Constraint_layout_goneMarginStart, 15);
        i.append(R$styleable.Constraint_layout_goneMarginEnd, 12);
        i.append(R$styleable.Constraint_layout_constraintVertical_weight, 40);
        i.append(R$styleable.Constraint_layout_constraintHorizontal_weight, 39);
        i.append(R$styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        i.append(R$styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        i.append(R$styleable.Constraint_layout_constraintHorizontal_bias, 20);
        i.append(R$styleable.Constraint_layout_constraintVertical_bias, 37);
        i.append(R$styleable.Constraint_layout_constraintDimensionRatio, 5);
        i.append(R$styleable.Constraint_layout_constraintLeft_creator, 87);
        i.append(R$styleable.Constraint_layout_constraintTop_creator, 87);
        i.append(R$styleable.Constraint_layout_constraintRight_creator, 87);
        i.append(R$styleable.Constraint_layout_constraintBottom_creator, 87);
        i.append(R$styleable.Constraint_layout_constraintBaseline_creator, 87);
        i.append(R$styleable.Constraint_android_layout_marginLeft, 24);
        i.append(R$styleable.Constraint_android_layout_marginRight, 28);
        i.append(R$styleable.Constraint_android_layout_marginStart, 31);
        i.append(R$styleable.Constraint_android_layout_marginEnd, 8);
        i.append(R$styleable.Constraint_android_layout_marginTop, 34);
        i.append(R$styleable.Constraint_android_layout_marginBottom, 2);
        i.append(R$styleable.Constraint_android_layout_width, 23);
        i.append(R$styleable.Constraint_android_layout_height, 21);
        i.append(R$styleable.Constraint_layout_constraintWidth, 95);
        i.append(R$styleable.Constraint_layout_constraintHeight, 96);
        i.append(R$styleable.Constraint_android_visibility, 22);
        i.append(R$styleable.Constraint_android_alpha, 43);
        i.append(R$styleable.Constraint_android_elevation, 44);
        i.append(R$styleable.Constraint_android_rotationX, 45);
        i.append(R$styleable.Constraint_android_rotationY, 46);
        i.append(R$styleable.Constraint_android_rotation, 60);
        i.append(R$styleable.Constraint_android_scaleX, 47);
        i.append(R$styleable.Constraint_android_scaleY, 48);
        i.append(R$styleable.Constraint_android_transformPivotX, 49);
        i.append(R$styleable.Constraint_android_transformPivotY, 50);
        i.append(R$styleable.Constraint_android_translationX, 51);
        i.append(R$styleable.Constraint_android_translationY, 52);
        i.append(R$styleable.Constraint_android_translationZ, 53);
        i.append(R$styleable.Constraint_layout_constraintWidth_default, 54);
        i.append(R$styleable.Constraint_layout_constraintHeight_default, 55);
        i.append(R$styleable.Constraint_layout_constraintWidth_max, 56);
        i.append(R$styleable.Constraint_layout_constraintHeight_max, 57);
        i.append(R$styleable.Constraint_layout_constraintWidth_min, 58);
        i.append(R$styleable.Constraint_layout_constraintHeight_min, 59);
        i.append(R$styleable.Constraint_layout_constraintCircle, 61);
        i.append(R$styleable.Constraint_layout_constraintCircleRadius, 62);
        i.append(R$styleable.Constraint_layout_constraintCircleAngle, 63);
        i.append(R$styleable.Constraint_animateRelativeTo, 64);
        i.append(R$styleable.Constraint_transitionEasing, 65);
        i.append(R$styleable.Constraint_drawPath, 66);
        i.append(R$styleable.Constraint_transitionPathRotate, 67);
        i.append(R$styleable.Constraint_motionStagger, 79);
        i.append(R$styleable.Constraint_android_id, 38);
        i.append(R$styleable.Constraint_motionProgress, 68);
        i.append(R$styleable.Constraint_layout_constraintWidth_percent, 69);
        i.append(R$styleable.Constraint_layout_constraintHeight_percent, 70);
        i.append(R$styleable.Constraint_layout_wrapBehaviorInParent, 97);
        i.append(R$styleable.Constraint_chainUseRtl, 71);
        i.append(R$styleable.Constraint_barrierDirection, 72);
        i.append(R$styleable.Constraint_barrierMargin, 73);
        i.append(R$styleable.Constraint_constraint_referenced_ids, 74);
        i.append(R$styleable.Constraint_barrierAllowsGoneWidgets, 75);
        i.append(R$styleable.Constraint_pathMotionArc, 76);
        i.append(R$styleable.Constraint_layout_constraintTag, 77);
        i.append(R$styleable.Constraint_visibilityMode, 78);
        i.append(R$styleable.Constraint_layout_constrainedWidth, 80);
        i.append(R$styleable.Constraint_layout_constrainedHeight, 81);
        i.append(R$styleable.Constraint_polarRelativeTo, 82);
        i.append(R$styleable.Constraint_transformPivotTarget, 83);
        i.append(R$styleable.Constraint_quantizeMotionSteps, 84);
        i.append(R$styleable.Constraint_quantizeMotionPhase, 85);
        i.append(R$styleable.Constraint_quantizeMotionInterpolator, 86);
        SparseIntArray sparseIntArray = j;
        int i2 = R$styleable.ConstraintOverride_layout_editor_absoluteY;
        sparseIntArray.append(i2, 6);
        j.append(i2, 7);
        j.append(R$styleable.ConstraintOverride_android_orientation, 27);
        j.append(R$styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        j.append(R$styleable.ConstraintOverride_layout_goneMarginTop, 16);
        j.append(R$styleable.ConstraintOverride_layout_goneMarginRight, 14);
        j.append(R$styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        j.append(R$styleable.ConstraintOverride_layout_goneMarginStart, 15);
        j.append(R$styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        j.append(R$styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        j.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        j.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        j.append(R$styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        j.append(R$styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        j.append(R$styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        j.append(R$styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        j.append(R$styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        j.append(R$styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        j.append(R$styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        j.append(R$styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        j.append(R$styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        j.append(R$styleable.ConstraintOverride_android_layout_marginLeft, 24);
        j.append(R$styleable.ConstraintOverride_android_layout_marginRight, 28);
        j.append(R$styleable.ConstraintOverride_android_layout_marginStart, 31);
        j.append(R$styleable.ConstraintOverride_android_layout_marginEnd, 8);
        j.append(R$styleable.ConstraintOverride_android_layout_marginTop, 34);
        j.append(R$styleable.ConstraintOverride_android_layout_marginBottom, 2);
        j.append(R$styleable.ConstraintOverride_android_layout_width, 23);
        j.append(R$styleable.ConstraintOverride_android_layout_height, 21);
        j.append(R$styleable.ConstraintOverride_layout_constraintWidth, 95);
        j.append(R$styleable.ConstraintOverride_layout_constraintHeight, 96);
        j.append(R$styleable.ConstraintOverride_android_visibility, 22);
        j.append(R$styleable.ConstraintOverride_android_alpha, 43);
        j.append(R$styleable.ConstraintOverride_android_elevation, 44);
        j.append(R$styleable.ConstraintOverride_android_rotationX, 45);
        j.append(R$styleable.ConstraintOverride_android_rotationY, 46);
        j.append(R$styleable.ConstraintOverride_android_rotation, 60);
        j.append(R$styleable.ConstraintOverride_android_scaleX, 47);
        j.append(R$styleable.ConstraintOverride_android_scaleY, 48);
        j.append(R$styleable.ConstraintOverride_android_transformPivotX, 49);
        j.append(R$styleable.ConstraintOverride_android_transformPivotY, 50);
        j.append(R$styleable.ConstraintOverride_android_translationX, 51);
        j.append(R$styleable.ConstraintOverride_android_translationY, 52);
        j.append(R$styleable.ConstraintOverride_android_translationZ, 53);
        j.append(R$styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        j.append(R$styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        j.append(R$styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        j.append(R$styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        j.append(R$styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        j.append(R$styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        j.append(R$styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        j.append(R$styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        j.append(R$styleable.ConstraintOverride_animateRelativeTo, 64);
        j.append(R$styleable.ConstraintOverride_transitionEasing, 65);
        j.append(R$styleable.ConstraintOverride_drawPath, 66);
        j.append(R$styleable.ConstraintOverride_transitionPathRotate, 67);
        j.append(R$styleable.ConstraintOverride_motionStagger, 79);
        j.append(R$styleable.ConstraintOverride_android_id, 38);
        j.append(R$styleable.ConstraintOverride_motionTarget, 98);
        j.append(R$styleable.ConstraintOverride_motionProgress, 68);
        j.append(R$styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        j.append(R$styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        j.append(R$styleable.ConstraintOverride_chainUseRtl, 71);
        j.append(R$styleable.ConstraintOverride_barrierDirection, 72);
        j.append(R$styleable.ConstraintOverride_barrierMargin, 73);
        j.append(R$styleable.ConstraintOverride_constraint_referenced_ids, 74);
        j.append(R$styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        j.append(R$styleable.ConstraintOverride_pathMotionArc, 76);
        j.append(R$styleable.ConstraintOverride_layout_constraintTag, 77);
        j.append(R$styleable.ConstraintOverride_visibilityMode, 78);
        j.append(R$styleable.ConstraintOverride_layout_constrainedWidth, 80);
        j.append(R$styleable.ConstraintOverride_layout_constrainedHeight, 81);
        j.append(R$styleable.ConstraintOverride_polarRelativeTo, 82);
        j.append(R$styleable.ConstraintOverride_transformPivotTarget, 83);
        j.append(R$styleable.ConstraintOverride_quantizeMotionSteps, 84);
        j.append(R$styleable.ConstraintOverride_quantizeMotionPhase, 85);
        j.append(R$styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        j.append(R$styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    public static int G(TypedArray typedArray, int i2, int i3) {
        int resourceId = typedArray.getResourceId(i2, i3);
        if (resourceId == -1) {
            return typedArray.getInt(i2, -1);
        }
        return resourceId;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
        if (r4 == (-1)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void H(java.lang.Object r3, android.content.res.TypedArray r4, int r5, int r6) {
        /*
            if (r3 != 0) goto L3
            return
        L3:
            android.util.TypedValue r0 = r4.peekValue(r5)
            int r0 = r0.type
            r1 = 3
            if (r0 == r1) goto L6f
            r1 = 5
            r2 = 0
            if (r0 == r1) goto L28
            int r4 = r4.getInt(r5, r2)
            r5 = -4
            r0 = -2
            if (r4 == r5) goto L24
            r5 = -3
            if (r4 == r5) goto L20
            if (r4 == r0) goto L22
            r5 = -1
            if (r4 == r5) goto L22
        L20:
            r4 = 0
            goto L2d
        L22:
            r2 = r4
            goto L20
        L24:
            r2 = 1
            r4 = 1
            r2 = -2
            goto L2d
        L28:
            int r4 = r4.getDimensionPixelSize(r5, r2)
            goto L22
        L2d:
            boolean r5 = r3 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r5 == 0) goto L3f
            androidx.constraintlayout.widget.ConstraintLayout$b r3 = (androidx.constraintlayout.widget.ConstraintLayout.b) r3
            if (r6 != 0) goto L3a
            r3.width = r2
            r3.Z = r4
            goto L6e
        L3a:
            r3.height = r2
            r3.a0 = r4
            goto L6e
        L3f:
            boolean r5 = r3 instanceof androidx.constraintlayout.widget.a.b
            if (r5 == 0) goto L51
            androidx.constraintlayout.widget.a$b r3 = (androidx.constraintlayout.widget.a.b) r3
            if (r6 != 0) goto L4c
            r3.d = r2
            r3.m0 = r4
            goto L6e
        L4c:
            r3.e = r2
            r3.n0 = r4
            goto L6e
        L51:
            boolean r5 = r3 instanceof androidx.constraintlayout.widget.a.C0008a.C0009a
            if (r5 == 0) goto L6e
            androidx.constraintlayout.widget.a$a$a r3 = (androidx.constraintlayout.widget.a.C0008a.C0009a) r3
            if (r6 != 0) goto L64
            r5 = 23
            r3.b(r5, r2)
            r5 = 80
            r3.d(r5, r4)
            goto L6e
        L64:
            r5 = 21
            r3.b(r5, r2)
            r5 = 81
            r3.d(r5, r4)
        L6e:
            return
        L6f:
            java.lang.String r4 = r4.getString(r5)
            I(r3, r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.a.H(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void I(Object obj, String str, int i2) {
        if (str == null) {
            return;
        }
        int indexOf = str.indexOf(61);
        int length = str.length();
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            String substring2 = str.substring(indexOf + 1);
            if (substring2.length() > 0) {
                String trim = substring.trim();
                String trim2 = substring2.trim();
                if ("ratio".equalsIgnoreCase(trim)) {
                    if (obj instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                        }
                        J(bVar, trim2);
                        return;
                    } else if (obj instanceof b) {
                        ((b) obj).z = trim2;
                        return;
                    } else if (obj instanceof C0008a.C0009a) {
                        ((C0008a.C0009a) obj).c(5, trim2);
                        return;
                    } else {
                        return;
                    }
                }
                try {
                    if ("weight".equalsIgnoreCase(trim)) {
                        float parseFloat = Float.parseFloat(trim2);
                        if (obj instanceof ConstraintLayout.b) {
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                            if (i2 == 0) {
                                ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                                bVar2.K = parseFloat;
                            } else {
                                ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                                bVar2.L = parseFloat;
                            }
                        } else if (obj instanceof b) {
                            b bVar3 = (b) obj;
                            if (i2 == 0) {
                                bVar3.d = 0;
                                bVar3.V = parseFloat;
                            } else {
                                bVar3.e = 0;
                                bVar3.U = parseFloat;
                            }
                        } else if (obj instanceof C0008a.C0009a) {
                            C0008a.C0009a c0009a = (C0008a.C0009a) obj;
                            if (i2 == 0) {
                                c0009a.b(23, 0);
                                c0009a.a(39, parseFloat);
                            } else {
                                c0009a.b(21, 0);
                                c0009a.a(40, parseFloat);
                            }
                        }
                    } else if ("parent".equalsIgnoreCase(trim)) {
                        float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                        if (obj instanceof ConstraintLayout.b) {
                            ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                            if (i2 == 0) {
                                ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                                bVar4.U = max;
                                bVar4.O = 2;
                            } else {
                                ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                                bVar4.V = max;
                                bVar4.P = 2;
                            }
                        } else if (obj instanceof b) {
                            b bVar5 = (b) obj;
                            if (i2 == 0) {
                                bVar5.d = 0;
                                bVar5.e0 = max;
                                bVar5.Y = 2;
                            } else {
                                bVar5.e = 0;
                                bVar5.f0 = max;
                                bVar5.Z = 2;
                            }
                        } else if (obj instanceof C0008a.C0009a) {
                            C0008a.C0009a c0009a2 = (C0008a.C0009a) obj;
                            if (i2 == 0) {
                                c0009a2.b(23, 0);
                                c0009a2.b(54, 2);
                            } else {
                                c0009a2.b(21, 0);
                                c0009a2.b(55, 2);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
    }

    public static void J(ConstraintLayout.b bVar, String str) {
        float f = Float.NaN;
        int i2 = -1;
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i3 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    i2 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    i2 = 1;
                }
                i3 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 >= 0 && indexOf2 < length - 1) {
                    String substring2 = str.substring(i3, indexOf2);
                    String substring3 = str.substring(indexOf2 + 1);
                    if (substring2.length() > 0 && substring3.length() > 0) {
                        float parseFloat = Float.parseFloat(substring2);
                        float parseFloat2 = Float.parseFloat(substring3);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            f = i2 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                        }
                    }
                } else {
                    String substring4 = str.substring(i3);
                    if (substring4.length() > 0) {
                        f = Float.parseFloat(substring4);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.H = str;
        bVar.I = f;
        bVar.J = i2;
    }

    public static void L(Context context, C0008a c0008a, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        C0008a.C0009a c0009a = new C0008a.C0009a();
        c0008a.h = c0009a;
        c0008a.d.a = false;
        c0008a.e.b = false;
        c0008a.c.a = false;
        c0008a.f.a = false;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            switch (j.get(index)) {
                case 2:
                    c0009a.b(2, typedArray.getDimensionPixelSize(index, c0008a.e.J));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + i.get(index));
                    break;
                case 5:
                    c0009a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0009a.b(6, typedArray.getDimensionPixelOffset(index, c0008a.e.D));
                    break;
                case 7:
                    c0009a.b(7, typedArray.getDimensionPixelOffset(index, c0008a.e.E));
                    break;
                case 8:
                    c0009a.b(8, typedArray.getDimensionPixelSize(index, c0008a.e.K));
                    break;
                case 11:
                    c0009a.b(11, typedArray.getDimensionPixelSize(index, c0008a.e.Q));
                    break;
                case 12:
                    c0009a.b(12, typedArray.getDimensionPixelSize(index, c0008a.e.R));
                    break;
                case 13:
                    c0009a.b(13, typedArray.getDimensionPixelSize(index, c0008a.e.N));
                    break;
                case 14:
                    c0009a.b(14, typedArray.getDimensionPixelSize(index, c0008a.e.P));
                    break;
                case 15:
                    c0009a.b(15, typedArray.getDimensionPixelSize(index, c0008a.e.S));
                    break;
                case 16:
                    c0009a.b(16, typedArray.getDimensionPixelSize(index, c0008a.e.O));
                    break;
                case 17:
                    c0009a.b(17, typedArray.getDimensionPixelOffset(index, c0008a.e.f));
                    break;
                case 18:
                    c0009a.b(18, typedArray.getDimensionPixelOffset(index, c0008a.e.g));
                    break;
                case 19:
                    c0009a.a(19, typedArray.getFloat(index, c0008a.e.h));
                    break;
                case 20:
                    c0009a.a(20, typedArray.getFloat(index, c0008a.e.x));
                    break;
                case 21:
                    c0009a.b(21, typedArray.getLayoutDimension(index, c0008a.e.e));
                    break;
                case 22:
                    c0009a.b(22, h[typedArray.getInt(index, c0008a.c.b)]);
                    break;
                case 23:
                    c0009a.b(23, typedArray.getLayoutDimension(index, c0008a.e.d));
                    break;
                case 24:
                    c0009a.b(24, typedArray.getDimensionPixelSize(index, c0008a.e.G));
                    break;
                case 27:
                    c0009a.b(27, typedArray.getInt(index, c0008a.e.F));
                    break;
                case 28:
                    c0009a.b(28, typedArray.getDimensionPixelSize(index, c0008a.e.H));
                    break;
                case 31:
                    c0009a.b(31, typedArray.getDimensionPixelSize(index, c0008a.e.L));
                    break;
                case 34:
                    c0009a.b(34, typedArray.getDimensionPixelSize(index, c0008a.e.I));
                    break;
                case 37:
                    c0009a.a(37, typedArray.getFloat(index, c0008a.e.y));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, c0008a.a);
                    c0008a.a = resourceId;
                    c0009a.b(38, resourceId);
                    break;
                case 39:
                    c0009a.a(39, typedArray.getFloat(index, c0008a.e.V));
                    break;
                case 40:
                    c0009a.a(40, typedArray.getFloat(index, c0008a.e.U));
                    break;
                case 41:
                    c0009a.b(41, typedArray.getInt(index, c0008a.e.W));
                    break;
                case 42:
                    c0009a.b(42, typedArray.getInt(index, c0008a.e.X));
                    break;
                case 43:
                    c0009a.a(43, typedArray.getFloat(index, c0008a.c.d));
                    break;
                case 44:
                    c0009a.d(44, true);
                    c0009a.a(44, typedArray.getDimension(index, c0008a.f.n));
                    break;
                case 45:
                    c0009a.a(45, typedArray.getFloat(index, c0008a.f.c));
                    break;
                case 46:
                    c0009a.a(46, typedArray.getFloat(index, c0008a.f.d));
                    break;
                case 47:
                    c0009a.a(47, typedArray.getFloat(index, c0008a.f.e));
                    break;
                case 48:
                    c0009a.a(48, typedArray.getFloat(index, c0008a.f.f));
                    break;
                case 49:
                    c0009a.a(49, typedArray.getDimension(index, c0008a.f.g));
                    break;
                case 50:
                    c0009a.a(50, typedArray.getDimension(index, c0008a.f.h));
                    break;
                case 51:
                    c0009a.a(51, typedArray.getDimension(index, c0008a.f.j));
                    break;
                case 52:
                    c0009a.a(52, typedArray.getDimension(index, c0008a.f.k));
                    break;
                case 53:
                    c0009a.a(53, typedArray.getDimension(index, c0008a.f.l));
                    break;
                case 54:
                    c0009a.b(54, typedArray.getInt(index, c0008a.e.Y));
                    break;
                case 55:
                    c0009a.b(55, typedArray.getInt(index, c0008a.e.Z));
                    break;
                case 56:
                    c0009a.b(56, typedArray.getDimensionPixelSize(index, c0008a.e.a0));
                    break;
                case 57:
                    c0009a.b(57, typedArray.getDimensionPixelSize(index, c0008a.e.b0));
                    break;
                case 58:
                    c0009a.b(58, typedArray.getDimensionPixelSize(index, c0008a.e.c0));
                    break;
                case 59:
                    c0009a.b(59, typedArray.getDimensionPixelSize(index, c0008a.e.d0));
                    break;
                case 60:
                    c0009a.a(60, typedArray.getFloat(index, c0008a.f.b));
                    break;
                case 62:
                    c0009a.b(62, typedArray.getDimensionPixelSize(index, c0008a.e.B));
                    break;
                case 63:
                    c0009a.a(63, typedArray.getFloat(index, c0008a.e.C));
                    break;
                case 64:
                    c0009a.b(64, G(typedArray, index, c0008a.d.b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0009a.c(65, typedArray.getString(index));
                        break;
                    } else {
                        c0009a.c(65, n02.c[typedArray.getInteger(index, 0)]);
                        break;
                    }
                case 66:
                    c0009a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0009a.a(67, typedArray.getFloat(index, c0008a.d.i));
                    break;
                case 68:
                    c0009a.a(68, typedArray.getFloat(index, c0008a.c.e));
                    break;
                case 69:
                    c0009a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0009a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0009a.b(72, typedArray.getInt(index, c0008a.e.g0));
                    break;
                case 73:
                    c0009a.b(73, typedArray.getDimensionPixelSize(index, c0008a.e.h0));
                    break;
                case 74:
                    c0009a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0009a.d(75, typedArray.getBoolean(index, c0008a.e.o0));
                    break;
                case 76:
                    c0009a.b(76, typedArray.getInt(index, c0008a.d.e));
                    break;
                case 77:
                    c0009a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    c0009a.b(78, typedArray.getInt(index, c0008a.c.c));
                    break;
                case 79:
                    c0009a.a(79, typedArray.getFloat(index, c0008a.d.g));
                    break;
                case 80:
                    c0009a.d(80, typedArray.getBoolean(index, c0008a.e.m0));
                    break;
                case 81:
                    c0009a.d(81, typedArray.getBoolean(index, c0008a.e.n0));
                    break;
                case 82:
                    c0009a.b(82, typedArray.getInteger(index, c0008a.d.c));
                    break;
                case 83:
                    c0009a.b(83, G(typedArray, index, c0008a.f.i));
                    break;
                case 84:
                    c0009a.b(84, typedArray.getInteger(index, c0008a.d.k));
                    break;
                case 85:
                    c0009a.a(85, typedArray.getFloat(index, c0008a.d.j));
                    break;
                case 86:
                    int i3 = typedArray.peekValue(index).type;
                    if (i3 == 1) {
                        c0008a.d.n = typedArray.getResourceId(index, -1);
                        c0009a.b(89, c0008a.d.n);
                        c cVar = c0008a.d;
                        if (cVar.n != -1) {
                            cVar.m = -2;
                            c0009a.b(88, -2);
                            break;
                        } else {
                            break;
                        }
                    } else if (i3 == 3) {
                        c0008a.d.l = typedArray.getString(index);
                        c0009a.c(90, c0008a.d.l);
                        if (c0008a.d.l.indexOf("/") > 0) {
                            c0008a.d.n = typedArray.getResourceId(index, -1);
                            c0009a.b(89, c0008a.d.n);
                            c0008a.d.m = -2;
                            c0009a.b(88, -2);
                            break;
                        } else {
                            c0008a.d.m = -1;
                            c0009a.b(88, -1);
                            break;
                        }
                    } else {
                        c cVar2 = c0008a.d;
                        cVar2.m = typedArray.getInteger(index, cVar2.n);
                        c0009a.b(88, c0008a.d.m);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + i.get(index));
                    break;
                case 93:
                    c0009a.b(93, typedArray.getDimensionPixelSize(index, c0008a.e.M));
                    break;
                case 94:
                    c0009a.b(94, typedArray.getDimensionPixelSize(index, c0008a.e.T));
                    break;
                case 95:
                    H(c0009a, typedArray, index, 0);
                    break;
                case 96:
                    H(c0009a, typedArray, index, 1);
                    break;
                case 97:
                    c0009a.b(97, typedArray.getInt(index, c0008a.e.p0));
                    break;
                case 98:
                    if (MotionLayout.x1) {
                        int resourceId2 = typedArray.getResourceId(index, c0008a.a);
                        c0008a.a = resourceId2;
                        if (resourceId2 == -1) {
                            c0008a.b = typedArray.getString(index);
                            break;
                        } else {
                            break;
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        c0008a.b = typedArray.getString(index);
                        break;
                    } else {
                        c0008a.a = typedArray.getResourceId(index, c0008a.a);
                        break;
                    }
            }
        }
    }

    public static void O(C0008a c0008a, int i2, float f) {
        if (i2 != 19) {
            if (i2 != 20) {
                if (i2 != 37) {
                    if (i2 != 60) {
                        if (i2 != 63) {
                            if (i2 != 79) {
                                if (i2 != 85) {
                                    if (i2 != 87) {
                                        if (i2 != 39) {
                                            if (i2 != 40) {
                                                switch (i2) {
                                                    case 43:
                                                        c0008a.c.d = f;
                                                        return;
                                                    case 44:
                                                        e eVar = c0008a.f;
                                                        eVar.n = f;
                                                        eVar.m = true;
                                                        return;
                                                    case 45:
                                                        c0008a.f.c = f;
                                                        return;
                                                    case 46:
                                                        c0008a.f.d = f;
                                                        return;
                                                    case 47:
                                                        c0008a.f.e = f;
                                                        return;
                                                    case 48:
                                                        c0008a.f.f = f;
                                                        return;
                                                    case 49:
                                                        c0008a.f.g = f;
                                                        return;
                                                    case 50:
                                                        c0008a.f.h = f;
                                                        return;
                                                    case 51:
                                                        c0008a.f.j = f;
                                                        return;
                                                    case 52:
                                                        c0008a.f.k = f;
                                                        return;
                                                    case 53:
                                                        c0008a.f.l = f;
                                                        return;
                                                    default:
                                                        switch (i2) {
                                                            case 67:
                                                                c0008a.d.i = f;
                                                                return;
                                                            case 68:
                                                                c0008a.c.e = f;
                                                                return;
                                                            case 69:
                                                                c0008a.e.e0 = f;
                                                                return;
                                                            case 70:
                                                                c0008a.e.f0 = f;
                                                                return;
                                                            default:
                                                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                                                return;
                                                        }
                                                }
                                            }
                                            c0008a.e.U = f;
                                            return;
                                        }
                                        c0008a.e.V = f;
                                        return;
                                    }
                                    return;
                                }
                                c0008a.d.j = f;
                                return;
                            }
                            c0008a.d.g = f;
                            return;
                        }
                        c0008a.e.C = f;
                        return;
                    }
                    c0008a.f.b = f;
                    return;
                }
                c0008a.e.y = f;
                return;
            }
            c0008a.e.x = f;
            return;
        }
        c0008a.e.h = f;
    }

    public static void P(C0008a c0008a, int i2, int i3) {
        if (i2 != 6) {
            if (i2 != 7) {
                if (i2 != 8) {
                    if (i2 != 27) {
                        if (i2 != 28) {
                            if (i2 != 41) {
                                if (i2 != 42) {
                                    if (i2 != 61) {
                                        if (i2 != 62) {
                                            if (i2 != 72) {
                                                if (i2 != 73) {
                                                    switch (i2) {
                                                        case 2:
                                                            c0008a.e.J = i3;
                                                            return;
                                                        case 11:
                                                            c0008a.e.Q = i3;
                                                            return;
                                                        case 12:
                                                            c0008a.e.R = i3;
                                                            return;
                                                        case 13:
                                                            c0008a.e.N = i3;
                                                            return;
                                                        case 14:
                                                            c0008a.e.P = i3;
                                                            return;
                                                        case 15:
                                                            c0008a.e.S = i3;
                                                            return;
                                                        case 16:
                                                            c0008a.e.O = i3;
                                                            return;
                                                        case 17:
                                                            c0008a.e.f = i3;
                                                            return;
                                                        case 18:
                                                            c0008a.e.g = i3;
                                                            return;
                                                        case 31:
                                                            c0008a.e.L = i3;
                                                            return;
                                                        case 34:
                                                            c0008a.e.I = i3;
                                                            return;
                                                        case 38:
                                                            c0008a.a = i3;
                                                            return;
                                                        case 64:
                                                            c0008a.d.b = i3;
                                                            return;
                                                        case 66:
                                                            c0008a.d.f = i3;
                                                            return;
                                                        case 76:
                                                            c0008a.d.e = i3;
                                                            return;
                                                        case 78:
                                                            c0008a.c.c = i3;
                                                            return;
                                                        case 93:
                                                            c0008a.e.M = i3;
                                                            return;
                                                        case 94:
                                                            c0008a.e.T = i3;
                                                            return;
                                                        case 97:
                                                            c0008a.e.p0 = i3;
                                                            return;
                                                        default:
                                                            switch (i2) {
                                                                case 21:
                                                                    c0008a.e.e = i3;
                                                                    return;
                                                                case 22:
                                                                    c0008a.c.b = i3;
                                                                    return;
                                                                case 23:
                                                                    c0008a.e.d = i3;
                                                                    return;
                                                                case 24:
                                                                    c0008a.e.G = i3;
                                                                    return;
                                                                default:
                                                                    switch (i2) {
                                                                        case 54:
                                                                            c0008a.e.Y = i3;
                                                                            return;
                                                                        case 55:
                                                                            c0008a.e.Z = i3;
                                                                            return;
                                                                        case 56:
                                                                            c0008a.e.a0 = i3;
                                                                            return;
                                                                        case 57:
                                                                            c0008a.e.b0 = i3;
                                                                            return;
                                                                        case 58:
                                                                            c0008a.e.c0 = i3;
                                                                            return;
                                                                        case 59:
                                                                            c0008a.e.d0 = i3;
                                                                            return;
                                                                        default:
                                                                            switch (i2) {
                                                                                case 82:
                                                                                    c0008a.d.c = i3;
                                                                                    return;
                                                                                case 83:
                                                                                    c0008a.f.i = i3;
                                                                                    return;
                                                                                case 84:
                                                                                    c0008a.d.k = i3;
                                                                                    return;
                                                                                default:
                                                                                    switch (i2) {
                                                                                        case 87:
                                                                                            return;
                                                                                        case 88:
                                                                                            c0008a.d.m = i3;
                                                                                            return;
                                                                                        case 89:
                                                                                            c0008a.d.n = i3;
                                                                                            return;
                                                                                        default:
                                                                                            Log.w("ConstraintSet", "Unknown attribute 0x");
                                                                                            return;
                                                                                    }
                                                                            }
                                                                    }
                                                            }
                                                    }
                                                }
                                                c0008a.e.h0 = i3;
                                                return;
                                            }
                                            c0008a.e.g0 = i3;
                                            return;
                                        }
                                        c0008a.e.B = i3;
                                        return;
                                    }
                                    c0008a.e.A = i3;
                                    return;
                                }
                                c0008a.e.X = i3;
                                return;
                            }
                            c0008a.e.W = i3;
                            return;
                        }
                        c0008a.e.H = i3;
                        return;
                    }
                    c0008a.e.F = i3;
                    return;
                }
                c0008a.e.K = i3;
                return;
            }
            c0008a.e.E = i3;
            return;
        }
        c0008a.e.D = i3;
    }

    public static void Q(C0008a c0008a, int i2, String str) {
        if (i2 != 5) {
            if (i2 != 65) {
                if (i2 != 74) {
                    if (i2 != 77) {
                        if (i2 != 87) {
                            if (i2 != 90) {
                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                return;
                            } else {
                                c0008a.d.l = str;
                                return;
                            }
                        }
                        return;
                    }
                    c0008a.e.l0 = str;
                    return;
                }
                b bVar = c0008a.e;
                bVar.k0 = str;
                bVar.j0 = null;
                return;
            }
            c0008a.d.d = str;
            return;
        }
        c0008a.e.z = str;
    }

    public static void R(C0008a c0008a, int i2, boolean z) {
        if (i2 != 44) {
            if (i2 != 75) {
                if (i2 != 87) {
                    if (i2 != 80) {
                        if (i2 != 81) {
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            return;
                        } else {
                            c0008a.e.n0 = z;
                            return;
                        }
                    }
                    c0008a.e.m0 = z;
                    return;
                }
                return;
            }
            c0008a.e.o0 = z;
            return;
        }
        c0008a.f.m = z;
    }

    public static C0008a m(Context context, XmlPullParser xmlPullParser) {
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        C0008a c0008a = new C0008a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(asAttributeSet, R$styleable.ConstraintOverride);
        L(context, c0008a, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return c0008a;
    }

    public C0008a A(int i2) {
        return w(i2);
    }

    public int B(int i2) {
        return w(i2).c.b;
    }

    public int C(int i2) {
        return w(i2).c.c;
    }

    public int D(int i2) {
        return w(i2).e.d;
    }

    public void E(Context context, int i2) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    if (eventType != 2) {
                        continue;
                    } else {
                        String name = xml.getName();
                        C0008a v = v(context, Xml.asAttributeSet(xml), false);
                        if (name.equalsIgnoreCase("Guideline")) {
                            v.e.a = true;
                        }
                        this.g.put(Integer.valueOf(v.a), v);
                        continue;
                    }
                } else {
                    xml.getName();
                    continue;
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x01cf, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void F(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.a.F(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public final void K(Context context, C0008a c0008a, TypedArray typedArray, boolean z) {
        if (z) {
            L(context, c0008a, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            if (index != R$styleable.Constraint_android_id && R$styleable.Constraint_android_layout_marginStart != index && R$styleable.Constraint_android_layout_marginEnd != index) {
                c0008a.d.a = true;
                c0008a.e.b = true;
                c0008a.c.a = true;
                c0008a.f.a = true;
            }
            switch (i.get(index)) {
                case 1:
                    b bVar = c0008a.e;
                    bVar.q = G(typedArray, index, bVar.q);
                    break;
                case 2:
                    b bVar2 = c0008a.e;
                    bVar2.J = typedArray.getDimensionPixelSize(index, bVar2.J);
                    break;
                case 3:
                    b bVar3 = c0008a.e;
                    bVar3.p = G(typedArray, index, bVar3.p);
                    break;
                case 4:
                    b bVar4 = c0008a.e;
                    bVar4.f38o = G(typedArray, index, bVar4.f38o);
                    break;
                case 5:
                    c0008a.e.z = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = c0008a.e;
                    bVar5.D = typedArray.getDimensionPixelOffset(index, bVar5.D);
                    break;
                case 7:
                    b bVar6 = c0008a.e;
                    bVar6.E = typedArray.getDimensionPixelOffset(index, bVar6.E);
                    break;
                case 8:
                    b bVar7 = c0008a.e;
                    bVar7.K = typedArray.getDimensionPixelSize(index, bVar7.K);
                    break;
                case 9:
                    b bVar8 = c0008a.e;
                    bVar8.w = G(typedArray, index, bVar8.w);
                    break;
                case 10:
                    b bVar9 = c0008a.e;
                    bVar9.v = G(typedArray, index, bVar9.v);
                    break;
                case 11:
                    b bVar10 = c0008a.e;
                    bVar10.Q = typedArray.getDimensionPixelSize(index, bVar10.Q);
                    break;
                case 12:
                    b bVar11 = c0008a.e;
                    bVar11.R = typedArray.getDimensionPixelSize(index, bVar11.R);
                    break;
                case 13:
                    b bVar12 = c0008a.e;
                    bVar12.N = typedArray.getDimensionPixelSize(index, bVar12.N);
                    break;
                case 14:
                    b bVar13 = c0008a.e;
                    bVar13.P = typedArray.getDimensionPixelSize(index, bVar13.P);
                    break;
                case 15:
                    b bVar14 = c0008a.e;
                    bVar14.S = typedArray.getDimensionPixelSize(index, bVar14.S);
                    break;
                case 16:
                    b bVar15 = c0008a.e;
                    bVar15.O = typedArray.getDimensionPixelSize(index, bVar15.O);
                    break;
                case 17:
                    b bVar16 = c0008a.e;
                    bVar16.f = typedArray.getDimensionPixelOffset(index, bVar16.f);
                    break;
                case 18:
                    b bVar17 = c0008a.e;
                    bVar17.g = typedArray.getDimensionPixelOffset(index, bVar17.g);
                    break;
                case 19:
                    b bVar18 = c0008a.e;
                    bVar18.h = typedArray.getFloat(index, bVar18.h);
                    break;
                case 20:
                    b bVar19 = c0008a.e;
                    bVar19.x = typedArray.getFloat(index, bVar19.x);
                    break;
                case 21:
                    b bVar20 = c0008a.e;
                    bVar20.e = typedArray.getLayoutDimension(index, bVar20.e);
                    break;
                case 22:
                    d dVar = c0008a.c;
                    dVar.b = typedArray.getInt(index, dVar.b);
                    d dVar2 = c0008a.c;
                    dVar2.b = h[dVar2.b];
                    break;
                case 23:
                    b bVar21 = c0008a.e;
                    bVar21.d = typedArray.getLayoutDimension(index, bVar21.d);
                    break;
                case 24:
                    b bVar22 = c0008a.e;
                    bVar22.G = typedArray.getDimensionPixelSize(index, bVar22.G);
                    break;
                case 25:
                    b bVar23 = c0008a.e;
                    bVar23.i = G(typedArray, index, bVar23.i);
                    break;
                case 26:
                    b bVar24 = c0008a.e;
                    bVar24.j = G(typedArray, index, bVar24.j);
                    break;
                case 27:
                    b bVar25 = c0008a.e;
                    bVar25.F = typedArray.getInt(index, bVar25.F);
                    break;
                case 28:
                    b bVar26 = c0008a.e;
                    bVar26.H = typedArray.getDimensionPixelSize(index, bVar26.H);
                    break;
                case 29:
                    b bVar27 = c0008a.e;
                    bVar27.k = G(typedArray, index, bVar27.k);
                    break;
                case 30:
                    b bVar28 = c0008a.e;
                    bVar28.l = G(typedArray, index, bVar28.l);
                    break;
                case 31:
                    b bVar29 = c0008a.e;
                    bVar29.L = typedArray.getDimensionPixelSize(index, bVar29.L);
                    break;
                case 32:
                    b bVar30 = c0008a.e;
                    bVar30.t = G(typedArray, index, bVar30.t);
                    break;
                case 33:
                    b bVar31 = c0008a.e;
                    bVar31.u = G(typedArray, index, bVar31.u);
                    break;
                case 34:
                    b bVar32 = c0008a.e;
                    bVar32.I = typedArray.getDimensionPixelSize(index, bVar32.I);
                    break;
                case 35:
                    b bVar33 = c0008a.e;
                    bVar33.n = G(typedArray, index, bVar33.n);
                    break;
                case 36:
                    b bVar34 = c0008a.e;
                    bVar34.m = G(typedArray, index, bVar34.m);
                    break;
                case 37:
                    b bVar35 = c0008a.e;
                    bVar35.y = typedArray.getFloat(index, bVar35.y);
                    break;
                case 38:
                    c0008a.a = typedArray.getResourceId(index, c0008a.a);
                    break;
                case 39:
                    b bVar36 = c0008a.e;
                    bVar36.V = typedArray.getFloat(index, bVar36.V);
                    break;
                case 40:
                    b bVar37 = c0008a.e;
                    bVar37.U = typedArray.getFloat(index, bVar37.U);
                    break;
                case 41:
                    b bVar38 = c0008a.e;
                    bVar38.W = typedArray.getInt(index, bVar38.W);
                    break;
                case 42:
                    b bVar39 = c0008a.e;
                    bVar39.X = typedArray.getInt(index, bVar39.X);
                    break;
                case 43:
                    d dVar3 = c0008a.c;
                    dVar3.d = typedArray.getFloat(index, dVar3.d);
                    break;
                case 44:
                    e eVar = c0008a.f;
                    eVar.m = true;
                    eVar.n = typedArray.getDimension(index, eVar.n);
                    break;
                case 45:
                    e eVar2 = c0008a.f;
                    eVar2.c = typedArray.getFloat(index, eVar2.c);
                    break;
                case 46:
                    e eVar3 = c0008a.f;
                    eVar3.d = typedArray.getFloat(index, eVar3.d);
                    break;
                case 47:
                    e eVar4 = c0008a.f;
                    eVar4.e = typedArray.getFloat(index, eVar4.e);
                    break;
                case 48:
                    e eVar5 = c0008a.f;
                    eVar5.f = typedArray.getFloat(index, eVar5.f);
                    break;
                case 49:
                    e eVar6 = c0008a.f;
                    eVar6.g = typedArray.getDimension(index, eVar6.g);
                    break;
                case 50:
                    e eVar7 = c0008a.f;
                    eVar7.h = typedArray.getDimension(index, eVar7.h);
                    break;
                case 51:
                    e eVar8 = c0008a.f;
                    eVar8.j = typedArray.getDimension(index, eVar8.j);
                    break;
                case 52:
                    e eVar9 = c0008a.f;
                    eVar9.k = typedArray.getDimension(index, eVar9.k);
                    break;
                case 53:
                    e eVar10 = c0008a.f;
                    eVar10.l = typedArray.getDimension(index, eVar10.l);
                    break;
                case 54:
                    b bVar40 = c0008a.e;
                    bVar40.Y = typedArray.getInt(index, bVar40.Y);
                    break;
                case 55:
                    b bVar41 = c0008a.e;
                    bVar41.Z = typedArray.getInt(index, bVar41.Z);
                    break;
                case 56:
                    b bVar42 = c0008a.e;
                    bVar42.a0 = typedArray.getDimensionPixelSize(index, bVar42.a0);
                    break;
                case 57:
                    b bVar43 = c0008a.e;
                    bVar43.b0 = typedArray.getDimensionPixelSize(index, bVar43.b0);
                    break;
                case 58:
                    b bVar44 = c0008a.e;
                    bVar44.c0 = typedArray.getDimensionPixelSize(index, bVar44.c0);
                    break;
                case 59:
                    b bVar45 = c0008a.e;
                    bVar45.d0 = typedArray.getDimensionPixelSize(index, bVar45.d0);
                    break;
                case 60:
                    e eVar11 = c0008a.f;
                    eVar11.b = typedArray.getFloat(index, eVar11.b);
                    break;
                case 61:
                    b bVar46 = c0008a.e;
                    bVar46.A = G(typedArray, index, bVar46.A);
                    break;
                case 62:
                    b bVar47 = c0008a.e;
                    bVar47.B = typedArray.getDimensionPixelSize(index, bVar47.B);
                    break;
                case 63:
                    b bVar48 = c0008a.e;
                    bVar48.C = typedArray.getFloat(index, bVar48.C);
                    break;
                case 64:
                    c cVar = c0008a.d;
                    cVar.b = G(typedArray, index, cVar.b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0008a.d.d = typedArray.getString(index);
                        break;
                    } else {
                        c0008a.d.d = n02.c[typedArray.getInteger(index, 0)];
                        break;
                    }
                case 66:
                    c0008a.d.f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = c0008a.d;
                    cVar2.i = typedArray.getFloat(index, cVar2.i);
                    break;
                case 68:
                    d dVar4 = c0008a.c;
                    dVar4.e = typedArray.getFloat(index, dVar4.e);
                    break;
                case 69:
                    c0008a.e.e0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    c0008a.e.f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = c0008a.e;
                    bVar49.g0 = typedArray.getInt(index, bVar49.g0);
                    break;
                case 73:
                    b bVar50 = c0008a.e;
                    bVar50.h0 = typedArray.getDimensionPixelSize(index, bVar50.h0);
                    break;
                case 74:
                    c0008a.e.k0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = c0008a.e;
                    bVar51.o0 = typedArray.getBoolean(index, bVar51.o0);
                    break;
                case 76:
                    c cVar3 = c0008a.d;
                    cVar3.e = typedArray.getInt(index, cVar3.e);
                    break;
                case 77:
                    c0008a.e.l0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = c0008a.c;
                    dVar5.c = typedArray.getInt(index, dVar5.c);
                    break;
                case 79:
                    c cVar4 = c0008a.d;
                    cVar4.g = typedArray.getFloat(index, cVar4.g);
                    break;
                case 80:
                    b bVar52 = c0008a.e;
                    bVar52.m0 = typedArray.getBoolean(index, bVar52.m0);
                    break;
                case 81:
                    b bVar53 = c0008a.e;
                    bVar53.n0 = typedArray.getBoolean(index, bVar53.n0);
                    break;
                case 82:
                    c cVar5 = c0008a.d;
                    cVar5.c = typedArray.getInteger(index, cVar5.c);
                    break;
                case 83:
                    e eVar12 = c0008a.f;
                    eVar12.i = G(typedArray, index, eVar12.i);
                    break;
                case 84:
                    c cVar6 = c0008a.d;
                    cVar6.k = typedArray.getInteger(index, cVar6.k);
                    break;
                case 85:
                    c cVar7 = c0008a.d;
                    cVar7.j = typedArray.getFloat(index, cVar7.j);
                    break;
                case 86:
                    int i3 = typedArray.peekValue(index).type;
                    if (i3 == 1) {
                        c0008a.d.n = typedArray.getResourceId(index, -1);
                        c cVar8 = c0008a.d;
                        if (cVar8.n != -1) {
                            cVar8.m = -2;
                            break;
                        } else {
                            break;
                        }
                    } else if (i3 == 3) {
                        c0008a.d.l = typedArray.getString(index);
                        if (c0008a.d.l.indexOf("/") > 0) {
                            c0008a.d.n = typedArray.getResourceId(index, -1);
                            c0008a.d.m = -2;
                            break;
                        } else {
                            c0008a.d.m = -1;
                            break;
                        }
                    } else {
                        c cVar9 = c0008a.d;
                        cVar9.m = typedArray.getInteger(index, cVar9.n);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + i.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + i.get(index));
                    break;
                case 91:
                    b bVar54 = c0008a.e;
                    bVar54.r = G(typedArray, index, bVar54.r);
                    break;
                case 92:
                    b bVar55 = c0008a.e;
                    bVar55.s = G(typedArray, index, bVar55.s);
                    break;
                case 93:
                    b bVar56 = c0008a.e;
                    bVar56.M = typedArray.getDimensionPixelSize(index, bVar56.M);
                    break;
                case 94:
                    b bVar57 = c0008a.e;
                    bVar57.T = typedArray.getDimensionPixelSize(index, bVar57.T);
                    break;
                case 95:
                    H(c0008a.e, typedArray, index, 0);
                    break;
                case 96:
                    H(c0008a.e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = c0008a.e;
                    bVar58.p0 = typedArray.getInt(index, bVar58.p0);
                    break;
            }
        }
        b bVar59 = c0008a.e;
        if (bVar59.k0 != null) {
            bVar59.j0 = null;
        }
    }

    public void M(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.g.containsKey(Integer.valueOf(id))) {
                this.g.put(Integer.valueOf(id), new C0008a());
            }
            C0008a c0008a = (C0008a) this.g.get(Integer.valueOf(id));
            if (c0008a != null) {
                if (!c0008a.e.b) {
                    c0008a.g(id, bVar);
                    if (childAt instanceof ConstraintHelper) {
                        c0008a.e.j0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            c0008a.e.o0 = barrier.getAllowsGoneWidget();
                            c0008a.e.g0 = barrier.getType();
                            c0008a.e.h0 = barrier.getMargin();
                        }
                    }
                    c0008a.e.b = true;
                }
                d dVar = c0008a.c;
                if (!dVar.a) {
                    dVar.b = childAt.getVisibility();
                    c0008a.c.d = childAt.getAlpha();
                    c0008a.c.a = true;
                }
                e eVar = c0008a.f;
                if (!eVar.a) {
                    eVar.a = true;
                    eVar.b = childAt.getRotation();
                    c0008a.f.c = childAt.getRotationX();
                    c0008a.f.d = childAt.getRotationY();
                    c0008a.f.e = childAt.getScaleX();
                    c0008a.f.f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = c0008a.f;
                        eVar2.g = pivotX;
                        eVar2.h = pivotY;
                    }
                    c0008a.f.j = childAt.getTranslationX();
                    c0008a.f.k = childAt.getTranslationY();
                    c0008a.f.l = childAt.getTranslationZ();
                    e eVar3 = c0008a.f;
                    if (eVar3.m) {
                        eVar3.n = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void N(a aVar) {
        for (Integer num : aVar.g.keySet()) {
            num.intValue();
            C0008a c0008a = (C0008a) aVar.g.get(num);
            if (!this.g.containsKey(num)) {
                this.g.put(num, new C0008a());
            }
            C0008a c0008a2 = (C0008a) this.g.get(num);
            if (c0008a2 != null) {
                b bVar = c0008a2.e;
                if (!bVar.b) {
                    bVar.a(c0008a.e);
                }
                d dVar = c0008a2.c;
                if (!dVar.a) {
                    dVar.a(c0008a.c);
                }
                e eVar = c0008a2.f;
                if (!eVar.a) {
                    eVar.a(c0008a.f);
                }
                c cVar = c0008a2.d;
                if (!cVar.a) {
                    cVar.a(c0008a.d);
                }
                for (String str : c0008a.g.keySet()) {
                    if (!c0008a2.g.containsKey(str)) {
                        c0008a2.g.put(str, c0008a.g.get(str));
                    }
                }
            }
        }
    }

    public void S(boolean z) {
        this.f = z;
    }

    public void T(boolean z) {
        this.a = z;
    }

    public final String U(int i2) {
        switch (i2) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return VerticalAlignment.TOP;
            case 4:
                return VerticalAlignment.BOTTOM;
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return TtmlNode.END;
            default:
                return "undefined";
        }
    }

    public void g(ConstraintLayout constraintLayout) {
        C0008a c0008a;
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!this.g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + wd1.d(childAt));
            } else if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else {
                if (this.g.containsKey(Integer.valueOf(id)) && (c0008a = (C0008a) this.g.get(Integer.valueOf(id))) != null) {
                    ConstraintAttribute.j(childAt, c0008a.g);
                }
            }
        }
    }

    public void h(a aVar) {
        for (C0008a c0008a : aVar.g.values()) {
            if (c0008a.h != null) {
                if (c0008a.b != null) {
                    for (Integer num : this.g.keySet()) {
                        C0008a x = x(num.intValue());
                        String str = x.e.l0;
                        if (str != null && c0008a.b.matches(str)) {
                            c0008a.h.e(x);
                            x.g.putAll((HashMap) c0008a.g.clone());
                        }
                    }
                } else {
                    c0008a.h.e(x(c0008a.a));
                }
            }
        }
    }

    public void i(ConstraintLayout constraintLayout) {
        k(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void j(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.b bVar, SparseArray sparseArray) {
        C0008a c0008a;
        int id = constraintHelper.getId();
        if (this.g.containsKey(Integer.valueOf(id)) && (c0008a = (C0008a) this.g.get(Integer.valueOf(id))) != null && (constraintWidget instanceof u23)) {
            constraintHelper.l(c0008a, (u23) constraintWidget, bVar, sparseArray);
        }
    }

    public void k(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.g.keySet());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!this.g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + wd1.d(childAt));
            } else if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else {
                if (id != -1) {
                    if (this.g.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        C0008a c0008a = (C0008a) this.g.get(Integer.valueOf(id));
                        if (c0008a != null) {
                            if (childAt instanceof Barrier) {
                                c0008a.e.i0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(c0008a.e.g0);
                                barrier.setMargin(c0008a.e.h0);
                                barrier.setAllowsGoneWidget(c0008a.e.o0);
                                b bVar = c0008a.e;
                                int[] iArr = bVar.j0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.k0;
                                    if (str != null) {
                                        bVar.j0 = u(barrier, str);
                                        barrier.setReferencedIds(c0008a.e.j0);
                                    }
                                }
                            }
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                            bVar2.c();
                            c0008a.e(bVar2);
                            if (z) {
                                ConstraintAttribute.j(childAt, c0008a.g);
                            }
                            childAt.setLayoutParams(bVar2);
                            d dVar = c0008a.c;
                            if (dVar.c == 0) {
                                childAt.setVisibility(dVar.b);
                            }
                            childAt.setAlpha(c0008a.c.d);
                            childAt.setRotation(c0008a.f.b);
                            childAt.setRotationX(c0008a.f.c);
                            childAt.setRotationY(c0008a.f.d);
                            childAt.setScaleX(c0008a.f.e);
                            childAt.setScaleY(c0008a.f.f);
                            e eVar = c0008a.f;
                            if (eVar.i != -1) {
                                View findViewById = ((View) childAt.getParent()).findViewById(c0008a.f.i);
                                if (findViewById != null) {
                                    float top = (findViewById.getTop() + findViewById.getBottom()) / 2.0f;
                                    float left = (findViewById.getLeft() + findViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(left - childAt.getLeft());
                                        childAt.setPivotY(top - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.g)) {
                                    childAt.setPivotX(c0008a.f.g);
                                }
                                if (!Float.isNaN(c0008a.f.h)) {
                                    childAt.setPivotY(c0008a.f.h);
                                }
                            }
                            childAt.setTranslationX(c0008a.f.j);
                            childAt.setTranslationY(c0008a.f.k);
                            childAt.setTranslationZ(c0008a.f.l);
                            e eVar2 = c0008a.f;
                            if (eVar2.m) {
                                childAt.setElevation(eVar2.n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            C0008a c0008a2 = (C0008a) this.g.get(num);
            if (c0008a2 != null) {
                if (c0008a2.e.i0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = c0008a2.e;
                    int[] iArr2 = bVar3.j0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.k0;
                        if (str2 != null) {
                            bVar3.j0 = u(barrier2, str2);
                            barrier2.setReferencedIds(c0008a2.e.j0);
                        }
                    }
                    barrier2.setType(c0008a2.e.g0);
                    barrier2.setMargin(c0008a2.e.h0);
                    ConstraintLayout.b generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.s();
                    c0008a2.e(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
                if (c0008a2.e.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    c0008a2.e(generateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, generateDefaultLayoutParams2);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = constraintLayout.getChildAt(i3);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).f(constraintLayout);
            }
        }
    }

    public void l(int i2, ConstraintLayout.b bVar) {
        C0008a c0008a;
        if (this.g.containsKey(Integer.valueOf(i2)) && (c0008a = (C0008a) this.g.get(Integer.valueOf(i2))) != null) {
            c0008a.e(bVar);
        }
    }

    public void n(int i2, int i3) {
        C0008a c0008a;
        if (!this.g.containsKey(Integer.valueOf(i2)) || (c0008a = (C0008a) this.g.get(Integer.valueOf(i2))) == null) {
            return;
        }
        switch (i3) {
            case 1:
                b bVar = c0008a.e;
                bVar.j = -1;
                bVar.i = -1;
                bVar.G = -1;
                bVar.N = Integer.MIN_VALUE;
                return;
            case 2:
                b bVar2 = c0008a.e;
                bVar2.l = -1;
                bVar2.k = -1;
                bVar2.H = -1;
                bVar2.P = Integer.MIN_VALUE;
                return;
            case 3:
                b bVar3 = c0008a.e;
                bVar3.n = -1;
                bVar3.m = -1;
                bVar3.I = 0;
                bVar3.O = Integer.MIN_VALUE;
                return;
            case 4:
                b bVar4 = c0008a.e;
                bVar4.f38o = -1;
                bVar4.p = -1;
                bVar4.J = 0;
                bVar4.Q = Integer.MIN_VALUE;
                return;
            case 5:
                b bVar5 = c0008a.e;
                bVar5.q = -1;
                bVar5.r = -1;
                bVar5.s = -1;
                bVar5.M = 0;
                bVar5.T = Integer.MIN_VALUE;
                return;
            case 6:
                b bVar6 = c0008a.e;
                bVar6.t = -1;
                bVar6.u = -1;
                bVar6.L = 0;
                bVar6.S = Integer.MIN_VALUE;
                return;
            case 7:
                b bVar7 = c0008a.e;
                bVar7.v = -1;
                bVar7.w = -1;
                bVar7.K = 0;
                bVar7.R = Integer.MIN_VALUE;
                return;
            case 8:
                b bVar8 = c0008a.e;
                bVar8.C = -1.0f;
                bVar8.B = -1;
                bVar8.A = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void o(Context context, int i2) {
        p((ConstraintLayout) LayoutInflater.from(context).inflate(i2, (ViewGroup) null));
    }

    public void p(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.g.clear();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.g.containsKey(Integer.valueOf(id))) {
                this.g.put(Integer.valueOf(id), new C0008a());
            }
            C0008a c0008a = (C0008a) this.g.get(Integer.valueOf(id));
            if (c0008a != null) {
                c0008a.g = ConstraintAttribute.c(this.e, childAt);
                c0008a.g(id, bVar);
                c0008a.c.b = childAt.getVisibility();
                c0008a.c.d = childAt.getAlpha();
                c0008a.f.b = childAt.getRotation();
                c0008a.f.c = childAt.getRotationX();
                c0008a.f.d = childAt.getRotationY();
                c0008a.f.e = childAt.getScaleX();
                c0008a.f.f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = c0008a.f;
                    eVar.g = pivotX;
                    eVar.h = pivotY;
                }
                c0008a.f.j = childAt.getTranslationX();
                c0008a.f.k = childAt.getTranslationY();
                c0008a.f.l = childAt.getTranslationZ();
                e eVar2 = c0008a.f;
                if (eVar2.m) {
                    eVar2.n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    c0008a.e.o0 = barrier.getAllowsGoneWidget();
                    c0008a.e.j0 = barrier.getReferencedIds();
                    c0008a.e.g0 = barrier.getType();
                    c0008a.e.h0 = barrier.getMargin();
                }
            }
        }
    }

    public void q(a aVar) {
        this.g.clear();
        for (Integer num : aVar.g.keySet()) {
            C0008a c0008a = (C0008a) aVar.g.get(num);
            if (c0008a != null) {
                this.g.put(num, c0008a.clone());
            }
        }
    }

    public void r(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.g.clear();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraints.getChildAt(i2);
            Constraints.a aVar = (Constraints.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.g.containsKey(Integer.valueOf(id))) {
                this.g.put(Integer.valueOf(id), new C0008a());
            }
            C0008a c0008a = (C0008a) this.g.get(Integer.valueOf(id));
            if (c0008a != null) {
                if (childAt instanceof ConstraintHelper) {
                    c0008a.i((ConstraintHelper) childAt, id, aVar);
                }
                c0008a.h(id, aVar);
            }
        }
    }

    public void s(int i2, int i3, int i4, int i5) {
        if (!this.g.containsKey(Integer.valueOf(i2))) {
            this.g.put(Integer.valueOf(i2), new C0008a());
        }
        C0008a c0008a = (C0008a) this.g.get(Integer.valueOf(i2));
        if (c0008a == null) {
            return;
        }
        switch (i3) {
            case 1:
                if (i5 == 1) {
                    b bVar = c0008a.e;
                    bVar.i = i4;
                    bVar.j = -1;
                    return;
                } else if (i5 == 2) {
                    b bVar2 = c0008a.e;
                    bVar2.j = i4;
                    bVar2.i = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + U(i5) + " undefined");
                }
            case 2:
                if (i5 == 1) {
                    b bVar3 = c0008a.e;
                    bVar3.k = i4;
                    bVar3.l = -1;
                    return;
                } else if (i5 == 2) {
                    b bVar4 = c0008a.e;
                    bVar4.l = i4;
                    bVar4.k = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + U(i5) + " undefined");
                }
            case 3:
                if (i5 == 3) {
                    b bVar5 = c0008a.e;
                    bVar5.m = i4;
                    bVar5.n = -1;
                    bVar5.q = -1;
                    bVar5.r = -1;
                    bVar5.s = -1;
                    return;
                } else if (i5 == 4) {
                    b bVar6 = c0008a.e;
                    bVar6.n = i4;
                    bVar6.m = -1;
                    bVar6.q = -1;
                    bVar6.r = -1;
                    bVar6.s = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + U(i5) + " undefined");
                }
            case 4:
                if (i5 == 4) {
                    b bVar7 = c0008a.e;
                    bVar7.p = i4;
                    bVar7.f38o = -1;
                    bVar7.q = -1;
                    bVar7.r = -1;
                    bVar7.s = -1;
                    return;
                } else if (i5 == 3) {
                    b bVar8 = c0008a.e;
                    bVar8.f38o = i4;
                    bVar8.p = -1;
                    bVar8.q = -1;
                    bVar8.r = -1;
                    bVar8.s = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + U(i5) + " undefined");
                }
            case 5:
                if (i5 == 5) {
                    b bVar9 = c0008a.e;
                    bVar9.q = i4;
                    bVar9.p = -1;
                    bVar9.f38o = -1;
                    bVar9.m = -1;
                    bVar9.n = -1;
                    return;
                } else if (i5 == 3) {
                    b bVar10 = c0008a.e;
                    bVar10.r = i4;
                    bVar10.p = -1;
                    bVar10.f38o = -1;
                    bVar10.m = -1;
                    bVar10.n = -1;
                    return;
                } else if (i5 == 4) {
                    b bVar11 = c0008a.e;
                    bVar11.s = i4;
                    bVar11.p = -1;
                    bVar11.f38o = -1;
                    bVar11.m = -1;
                    bVar11.n = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + U(i5) + " undefined");
                }
            case 6:
                if (i5 == 6) {
                    b bVar12 = c0008a.e;
                    bVar12.u = i4;
                    bVar12.t = -1;
                    return;
                } else if (i5 == 7) {
                    b bVar13 = c0008a.e;
                    bVar13.t = i4;
                    bVar13.u = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + U(i5) + " undefined");
                }
            case 7:
                if (i5 == 7) {
                    b bVar14 = c0008a.e;
                    bVar14.w = i4;
                    bVar14.v = -1;
                    return;
                } else if (i5 == 6) {
                    b bVar15 = c0008a.e;
                    bVar15.v = i4;
                    bVar15.w = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + U(i5) + " undefined");
                }
            default:
                throw new IllegalArgumentException(U(i3) + " to " + U(i5) + " unknown");
        }
    }

    public void t(int i2, int i3, int i4, float f) {
        b bVar = w(i2).e;
        bVar.A = i3;
        bVar.B = i4;
        bVar.C = f;
    }

    public final int[] u(View view, String str) {
        int i2;
        Object V;
        String[] split = str.split(RequestTimeModel.DELIMITER);
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i3 = 0;
        int i4 = 0;
        while (i3 < split.length) {
            String trim = split[i3].trim();
            try {
                i2 = R$id.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i2 = 0;
            }
            if (i2 == 0) {
                i2 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i2 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (V = ((ConstraintLayout) view.getParent()).V(0, trim)) != null && (V instanceof Integer)) {
                i2 = ((Integer) V).intValue();
            }
            iArr[i4] = i2;
            i3++;
            i4++;
        }
        if (i4 != split.length) {
            return Arrays.copyOf(iArr, i4);
        }
        return iArr;
    }

    public final C0008a v(Context context, AttributeSet attributeSet, boolean z) {
        int[] iArr;
        C0008a c0008a = new C0008a();
        if (z) {
            iArr = R$styleable.ConstraintOverride;
        } else {
            iArr = R$styleable.Constraint;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        K(context, c0008a, obtainStyledAttributes, z);
        obtainStyledAttributes.recycle();
        return c0008a;
    }

    public final C0008a w(int i2) {
        if (!this.g.containsKey(Integer.valueOf(i2))) {
            this.g.put(Integer.valueOf(i2), new C0008a());
        }
        return (C0008a) this.g.get(Integer.valueOf(i2));
    }

    public C0008a x(int i2) {
        if (this.g.containsKey(Integer.valueOf(i2))) {
            return (C0008a) this.g.get(Integer.valueOf(i2));
        }
        return null;
    }

    public int y(int i2) {
        return w(i2).e.e;
    }

    public int[] z() {
        Integer[] numArr = (Integer[]) this.g.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = numArr[i2].intValue();
        }
        return iArr;
    }
}
