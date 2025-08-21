package o;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.a;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.ku8;
import o.qu8;
import o.vt8;
/* loaded from: classes.dex */
public class ov4 {
    public HashMap A;
    public HashMap B;
    public HashMap C;
    public my3[] D;
    public int E;
    public int F;
    public View G;
    public int H;
    public float I;
    public Interpolator J;
    public boolean K;
    public View b;
    public int c;
    public String d;
    public z81[] j;
    public z81 k;

    /* renamed from: o  reason: collision with root package name */
    public float f623o;
    public float p;
    public int[] q;
    public double[] r;
    public double[] s;
    public String[] t;
    public int[] u;
    public Rect a = new Rect();
    public int e = -1;
    public qv4 f = new qv4();
    public qv4 g = new qv4();
    public nv4 h = new nv4();
    public nv4 i = new nv4();
    public float l = Float.NaN;
    public float m = 0.0f;
    public float n = 1.0f;
    public int v = 4;
    public float[] w = new float[4];
    public ArrayList x = new ArrayList();
    public float[] y = new float[1];
    public ArrayList z = new ArrayList();

    /* loaded from: classes.dex */
    public static class a implements Interpolator {
        public final /* synthetic */ n02 a;

        public a(n02 n02Var) {
            this.a = n02Var;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.a.a(f);
        }
    }

    public ov4(View view) {
        int i = zx3.f;
        this.E = i;
        this.F = i;
        this.G = null;
        this.H = i;
        this.I = Float.NaN;
        this.J = null;
        this.K = false;
        G(view);
    }

    public static Interpolator p(Context context, int i, String str, int i2) {
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    return null;
                                }
                                return new OvershootInterpolator();
                            }
                            return new BounceInterpolator();
                        }
                        return new DecelerateInterpolator();
                    }
                    return new AccelerateInterpolator();
                }
                return new AccelerateDecelerateInterpolator();
            }
            return new a(n02.c(str));
        }
        return AnimationUtils.loadInterpolator(context, i2);
    }

    public void A(View view) {
        qv4 qv4Var = this.f;
        qv4Var.c = 0.0f;
        qv4Var.d = 0.0f;
        this.K = true;
        qv4Var.q(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.g.q(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.h.k(view);
        this.i.k(view);
    }

    public void B(Rect rect, androidx.constraintlayout.widget.a aVar, int i, int i2) {
        int i3 = aVar.d;
        if (i3 != 0) {
            z(rect, this.a, i3, i, i2);
            rect = this.a;
        }
        qv4 qv4Var = this.g;
        qv4Var.c = 1.0f;
        qv4Var.d = 1.0f;
        y(qv4Var);
        this.g.q(rect.left, rect.top, rect.width(), rect.height());
        this.g.a(aVar.A(this.c));
        this.i.j(rect, aVar, i3, this.c);
    }

    public void C(int i) {
        this.E = i;
    }

    public void D(View view) {
        qv4 qv4Var = this.f;
        qv4Var.c = 0.0f;
        qv4Var.d = 0.0f;
        qv4Var.q(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.h.k(view);
    }

    public void E(Rect rect, androidx.constraintlayout.widget.a aVar, int i, int i2) {
        int i3 = aVar.d;
        if (i3 != 0) {
            z(rect, this.a, i3, i, i2);
        }
        qv4 qv4Var = this.f;
        qv4Var.c = 0.0f;
        qv4Var.d = 0.0f;
        y(qv4Var);
        this.f.q(rect.left, rect.top, rect.width(), rect.height());
        a.C0008a A = aVar.A(this.c);
        this.f.a(A);
        this.l = A.d.g;
        this.h.j(rect, aVar, i3, this.c);
        this.F = A.f.i;
        a.c cVar = A.d;
        this.H = cVar.k;
        this.I = cVar.j;
        Context context = this.b.getContext();
        a.c cVar2 = A.d;
        this.J = p(context, cVar2.m, cVar2.l, cVar2.n);
    }

    public void F(lu8 lu8Var, View view, int i, int i2, int i3) {
        qv4 qv4Var = this.f;
        qv4Var.c = 0.0f;
        qv4Var.d = 0.0f;
        Rect rect = new Rect();
        if (i != 1) {
            if (i == 2) {
                int i4 = lu8Var.b + lu8Var.d;
                rect.left = i3 - (((lu8Var.c + lu8Var.e) + lu8Var.b()) / 2);
                rect.top = (i4 - lu8Var.a()) / 2;
                rect.right = rect.left + lu8Var.b();
                rect.bottom = rect.top + lu8Var.a();
            }
        } else {
            int i5 = lu8Var.b + lu8Var.d;
            rect.left = ((lu8Var.c + lu8Var.e) - lu8Var.b()) / 2;
            rect.top = i2 - ((i5 + lu8Var.a()) / 2);
            rect.right = rect.left + lu8Var.b();
            rect.bottom = rect.top + lu8Var.a();
        }
        this.f.q(rect.left, rect.top, rect.width(), rect.height());
        this.h.i(rect, view, i, lu8Var.a);
    }

    public void G(View view) {
        this.b = view;
        this.c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.d = ((ConstraintLayout.b) layoutParams).a();
        }
    }

    public void H(int i, int i2, float f, long j) {
        ArrayList arrayList;
        String[] strArr;
        boolean z;
        qv4 qv4Var;
        double[][] dArr;
        ConstraintAttribute constraintAttribute;
        int i3;
        qu8 h;
        ConstraintAttribute constraintAttribute2;
        int i4;
        Integer num;
        ku8 g;
        ConstraintAttribute constraintAttribute3;
        new HashSet();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashMap hashMap = new HashMap();
        int i5 = this.E;
        if (i5 != zx3.f) {
            this.f.k = i5;
        }
        this.h.g(this.i, hashSet2);
        ArrayList arrayList2 = this.z;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            arrayList = null;
            while (it2.hasNext()) {
                zx3 zx3Var = (zx3) it2.next();
                if (zx3Var instanceof jy3) {
                    jy3 jy3Var = (jy3) zx3Var;
                    w(new qv4(i, i2, jy3Var, this.f, this.g));
                    int i6 = jy3Var.g;
                    if (i6 != zx3.f) {
                        this.e = i6;
                    }
                } else if (zx3Var instanceof cy3) {
                    zx3Var.d(hashSet3);
                } else if (zx3Var instanceof ly3) {
                    zx3Var.d(hashSet);
                } else if (zx3Var instanceof my3) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((my3) zx3Var);
                } else {
                    zx3Var.h(hashMap);
                    zx3Var.d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.D = (my3[]) arrayList.toArray(new my3[0]);
        }
        char c = 1;
        if (!hashSet2.isEmpty()) {
            this.B = new HashMap();
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(RequestTimeModel.DELIMITER)[1];
                    Iterator it4 = this.z.iterator();
                    while (it4.hasNext()) {
                        zx3 zx3Var2 = (zx3) it4.next();
                        HashMap hashMap2 = zx3Var2.e;
                        if (hashMap2 != null && (constraintAttribute3 = (ConstraintAttribute) hashMap2.get(str2)) != null) {
                            sparseArray.append(zx3Var2.a, constraintAttribute3);
                        }
                    }
                    g = ku8.f(str, sparseArray);
                } else {
                    g = ku8.g(str);
                }
                if (g != null) {
                    g.d(str);
                    this.B.put(str, g);
                }
            }
            ArrayList arrayList3 = this.z;
            if (arrayList3 != null) {
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    zx3 zx3Var3 = (zx3) it5.next();
                    if (zx3Var3 instanceof ay3) {
                        zx3Var3.a(this.B);
                    }
                }
            }
            this.h.a(this.B, 0);
            this.i.a(this.B, 100);
            for (String str3 : this.B.keySet()) {
                if (hashMap.containsKey(str3) && (num = (Integer) hashMap.get(str3)) != null) {
                    i4 = num.intValue();
                } else {
                    i4 = 0;
                }
                xk7 xk7Var = (xk7) this.B.get(str3);
                if (xk7Var != null) {
                    xk7Var.e(i4);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.A == null) {
                this.A = new HashMap();
            }
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                String str4 = (String) it6.next();
                if (!this.A.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(RequestTimeModel.DELIMITER)[1];
                        Iterator it7 = this.z.iterator();
                        while (it7.hasNext()) {
                            zx3 zx3Var4 = (zx3) it7.next();
                            HashMap hashMap3 = zx3Var4.e;
                            if (hashMap3 != null && (constraintAttribute2 = (ConstraintAttribute) hashMap3.get(str5)) != null) {
                                sparseArray2.append(zx3Var4.a, constraintAttribute2);
                            }
                        }
                        h = qu8.g(str4, sparseArray2);
                    } else {
                        h = qu8.h(str4, j);
                    }
                    if (h != null) {
                        h.d(str4);
                        this.A.put(str4, h);
                    }
                }
            }
            ArrayList arrayList4 = this.z;
            if (arrayList4 != null) {
                Iterator it8 = arrayList4.iterator();
                while (it8.hasNext()) {
                    zx3 zx3Var5 = (zx3) it8.next();
                    if (zx3Var5 instanceof ly3) {
                        ((ly3) zx3Var5).U(this.A);
                    }
                }
            }
            for (String str6 : this.A.keySet()) {
                if (hashMap.containsKey(str6)) {
                    i3 = ((Integer) hashMap.get(str6)).intValue();
                } else {
                    i3 = 0;
                }
                ((qu8) this.A.get(str6)).e(i3);
            }
        }
        int size = this.x.size();
        int i7 = size + 2;
        qv4[] qv4VarArr = new qv4[i7];
        qv4VarArr[0] = this.f;
        qv4VarArr[size + 1] = this.g;
        if (this.x.size() > 0 && this.e == -1) {
            this.e = 0;
        }
        Iterator it9 = this.x.iterator();
        int i8 = 1;
        while (it9.hasNext()) {
            qv4VarArr[i8] = (qv4) it9.next();
            i8++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.g.f642o.keySet()) {
            if (this.f.f642o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.t = strArr2;
        this.u = new int[strArr2.length];
        int i9 = 0;
        while (true) {
            strArr = this.t;
            if (i9 >= strArr.length) {
                break;
            }
            String str8 = strArr[i9];
            this.u[i9] = 0;
            int i10 = 0;
            while (true) {
                if (i10 >= i7) {
                    break;
                }
                if (qv4VarArr[i10].f642o.containsKey(str8) && (constraintAttribute = (ConstraintAttribute) qv4VarArr[i10].f642o.get(str8)) != null) {
                    int[] iArr = this.u;
                    iArr[i9] = iArr[i9] + constraintAttribute.h();
                    break;
                }
                i10++;
            }
            i9++;
        }
        if (qv4VarArr[0].k != zx3.f) {
            z = true;
        } else {
            z = false;
        }
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i11 = 1; i11 < i7; i11++) {
            qv4VarArr[i11].d(qv4VarArr[i11 - 1], zArr, this.t, z);
        }
        int i12 = 0;
        for (int i13 = 1; i13 < length; i13++) {
            if (zArr[i13]) {
                i12++;
            }
        }
        this.q = new int[i12];
        int i14 = 2;
        int max = Math.max(2, i12);
        this.r = new double[max];
        this.s = new double[max];
        int i15 = 0;
        for (int i16 = 1; i16 < length; i16++) {
            if (zArr[i16]) {
                this.q[i15] = i16;
                i15++;
            }
        }
        double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, i7, this.q.length);
        double[] dArr3 = new double[i7];
        for (int i17 = 0; i17 < i7; i17++) {
            qv4VarArr[i17].f(dArr2[i17], this.q);
            dArr3[i17] = qv4VarArr[i17].c;
        }
        int i18 = 0;
        while (true) {
            int[] iArr2 = this.q;
            if (i18 >= iArr2.length) {
                break;
            }
            if (iArr2[i18] < qv4.t.length) {
                String str9 = qv4.t[this.q[i18]] + " [";
                for (int i19 = 0; i19 < i7; i19++) {
                    str9 = str9 + dArr2[i19][i18];
                }
            }
            i18++;
        }
        this.j = new z81[this.t.length + 1];
        int i20 = 0;
        while (true) {
            String[] strArr3 = this.t;
            if (i20 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i20];
            int i21 = 0;
            double[] dArr4 = null;
            int i22 = 0;
            double[][] dArr5 = null;
            while (i21 < i7) {
                if (qv4VarArr[i21].l(str10)) {
                    if (dArr5 == null) {
                        dArr4 = new double[i7];
                        int[] iArr3 = new int[i14];
                        iArr3[c] = qv4VarArr[i21].j(str10);
                        iArr3[0] = i7;
                        dArr5 = (double[][]) Array.newInstance(Double.TYPE, iArr3);
                    }
                    qv4 qv4Var2 = qv4VarArr[i21];
                    dArr = dArr2;
                    dArr4[i22] = qv4Var2.c;
                    qv4Var2.i(str10, dArr5[i22], 0);
                    i22++;
                } else {
                    dArr = dArr2;
                }
                i21++;
                dArr2 = dArr;
                i14 = 2;
                c = 1;
            }
            i20++;
            this.j[i20] = z81.a(this.e, Arrays.copyOf(dArr4, i22), (double[][]) Arrays.copyOf(dArr5, i22));
            dArr2 = dArr2;
            i14 = 2;
            c = 1;
        }
        this.j[0] = z81.a(this.e, dArr3, dArr2);
        if (qv4VarArr[0].k != zx3.f) {
            int[] iArr4 = new int[i7];
            double[] dArr6 = new double[i7];
            double[][] dArr7 = (double[][]) Array.newInstance(Double.TYPE, i7, 2);
            for (int i23 = 0; i23 < i7; i23++) {
                iArr4[i23] = qv4VarArr[i23].k;
                dArr6[i23] = qv4Var.c;
                double[] dArr8 = dArr7[i23];
                dArr8[0] = qv4Var.e;
                dArr8[1] = qv4Var.f;
            }
            this.k = z81.b(iArr4, dArr6, dArr7);
        }
        this.C = new HashMap();
        if (this.z != null) {
            Iterator it10 = hashSet3.iterator();
            float f2 = Float.NaN;
            while (it10.hasNext()) {
                String str11 = (String) it10.next();
                vt8 i24 = vt8.i(str11);
                if (i24 != null) {
                    if (i24.h() && Float.isNaN(f2)) {
                        f2 = s();
                    }
                    i24.f(str11);
                    this.C.put(str11, i24);
                }
            }
            Iterator it11 = this.z.iterator();
            while (it11.hasNext()) {
                zx3 zx3Var6 = (zx3) it11.next();
                if (zx3Var6 instanceof cy3) {
                    ((cy3) zx3Var6).Y(this.C);
                }
            }
            for (vt8 vt8Var : this.C.values()) {
                vt8Var.g(f2);
            }
        }
    }

    public void I(ov4 ov4Var) {
        this.f.t(ov4Var, ov4Var.f);
        this.g.t(ov4Var, ov4Var.g);
    }

    public void a(zx3 zx3Var) {
        this.z.add(zx3Var);
    }

    public void b(ArrayList arrayList) {
        this.z.addAll(arrayList);
    }

    public int c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] h = this.j[0].h();
        if (iArr != null) {
            Iterator it2 = this.x.iterator();
            int i = 0;
            while (it2.hasNext()) {
                iArr[i] = ((qv4) it2.next()).p;
                i++;
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < h.length; i3++) {
            this.j[0].d(h[i3], this.r);
            this.f.g(h[i3], this.q, this.r, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public void d(float[] fArr, int i) {
        xk7 xk7Var;
        xk7 xk7Var2;
        vt8 vt8Var;
        double d;
        float f;
        float f2 = 1.0f;
        float f3 = 1.0f / (i - 1);
        HashMap hashMap = this.B;
        vt8 vt8Var2 = null;
        if (hashMap == null) {
            xk7Var = null;
        } else {
            xk7Var = (xk7) hashMap.get("translationX");
        }
        HashMap hashMap2 = this.B;
        if (hashMap2 == null) {
            xk7Var2 = null;
        } else {
            xk7Var2 = (xk7) hashMap2.get("translationY");
        }
        HashMap hashMap3 = this.C;
        if (hashMap3 == null) {
            vt8Var = null;
        } else {
            vt8Var = (vt8) hashMap3.get("translationX");
        }
        HashMap hashMap4 = this.C;
        if (hashMap4 != null) {
            vt8Var2 = (vt8) hashMap4.get("translationY");
        }
        vt8 vt8Var3 = vt8Var2;
        int i2 = 0;
        while (i2 < i) {
            float f4 = i2 * f3;
            float f5 = this.n;
            float f6 = 0.0f;
            if (f5 != f2) {
                float f7 = this.m;
                if (f4 < f7) {
                    f4 = 0.0f;
                }
                if (f4 > f7 && f4 < 1.0d) {
                    f4 = Math.min((f4 - f7) * f5, f2);
                }
            }
            float f8 = f4;
            double d2 = f8;
            n02 n02Var = this.f.a;
            Iterator it2 = this.x.iterator();
            float f9 = Float.NaN;
            while (it2.hasNext()) {
                qv4 qv4Var = (qv4) it2.next();
                n02 n02Var2 = qv4Var.a;
                double d3 = d2;
                if (n02Var2 != null) {
                    float f10 = qv4Var.c;
                    if (f10 < f8) {
                        f6 = f10;
                        n02Var = n02Var2;
                    } else if (Float.isNaN(f9)) {
                        f9 = qv4Var.c;
                    }
                }
                d2 = d3;
            }
            double d4 = d2;
            if (n02Var != null) {
                if (Float.isNaN(f9)) {
                    f9 = 1.0f;
                }
                d = (((float) n02Var.a((f8 - f6) / f)) * (f9 - f6)) + f6;
            } else {
                d = d4;
            }
            this.j[0].d(d, this.r);
            z81 z81Var = this.k;
            if (z81Var != null) {
                double[] dArr = this.r;
                if (dArr.length > 0) {
                    z81Var.d(d, dArr);
                }
            }
            int i3 = i2 * 2;
            int i4 = i2;
            this.f.g(d, this.q, this.r, fArr, i3);
            if (vt8Var != null) {
                fArr[i3] = fArr[i3] + vt8Var.a(f8);
            } else if (xk7Var != null) {
                fArr[i3] = fArr[i3] + xk7Var.a(f8);
            }
            if (vt8Var3 != null) {
                int i5 = i3 + 1;
                fArr[i5] = fArr[i5] + vt8Var3.a(f8);
            } else if (xk7Var2 != null) {
                int i6 = i3 + 1;
                fArr[i6] = fArr[i6] + xk7Var2.a(f8);
            }
            i2 = i4 + 1;
            f2 = 1.0f;
        }
    }

    public void e(float f, float[] fArr, int i) {
        this.j[0].d(g(f, null), this.r);
        this.f.k(this.q, this.r, fArr, i);
    }

    public void f(boolean z) {
        float f;
        if ("button".equals(wd1.d(this.b)) && this.D != null) {
            int i = 0;
            while (true) {
                my3[] my3VarArr = this.D;
                if (i < my3VarArr.length) {
                    my3 my3Var = my3VarArr[i];
                    if (z) {
                        f = -100.0f;
                    } else {
                        f = 100.0f;
                    }
                    my3Var.y(f, this.b);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final float g(float f, float[] fArr) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f4 = this.n;
            if (f4 != 1.0d) {
                float f5 = this.m;
                if (f < f5) {
                    f = 0.0f;
                }
                if (f > f5 && f < 1.0d) {
                    f = Math.min((f - f5) * f4, 1.0f);
                }
            }
        }
        n02 n02Var = this.f.a;
        Iterator it2 = this.x.iterator();
        float f6 = Float.NaN;
        while (it2.hasNext()) {
            qv4 qv4Var = (qv4) it2.next();
            n02 n02Var2 = qv4Var.a;
            if (n02Var2 != null) {
                float f7 = qv4Var.c;
                if (f7 < f) {
                    n02Var = n02Var2;
                    f2 = f7;
                } else if (Float.isNaN(f6)) {
                    f6 = qv4Var.c;
                }
            }
        }
        if (n02Var != null) {
            if (!Float.isNaN(f6)) {
                f3 = f6;
            }
            float f8 = f3 - f2;
            double d = (f - f2) / f8;
            f = (((float) n02Var.a(d)) * f8) + f2;
            if (fArr != null) {
                fArr[0] = (float) n02Var.b(d);
            }
        }
        return f;
    }

    public int h() {
        return this.f.l;
    }

    public void i(double d, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.j[0].d(d, dArr);
        this.j[0].g(d, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f.h(d, this.q, dArr, fArr, dArr2, fArr2);
    }

    public float j() {
        return this.f623o;
    }

    public float k() {
        return this.p;
    }

    public void l(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float g = g(f, this.y);
        z81[] z81VarArr = this.j;
        int i = 0;
        if (z81VarArr != null) {
            double d = g;
            z81VarArr[0].g(d, this.s);
            this.j[0].d(d, this.r);
            float f4 = this.y[0];
            while (true) {
                dArr = this.s;
                if (i >= dArr.length) {
                    break;
                }
                dArr[i] = dArr[i] * f4;
                i++;
            }
            z81 z81Var = this.k;
            if (z81Var != null) {
                double[] dArr2 = this.r;
                if (dArr2.length > 0) {
                    z81Var.d(d, dArr2);
                    this.k.g(d, this.s);
                    this.f.r(f2, f3, fArr, this.q, this.s, this.r);
                    return;
                }
                return;
            }
            this.f.r(f2, f3, fArr, this.q, dArr, this.r);
            return;
        }
        qv4 qv4Var = this.g;
        float f5 = qv4Var.e;
        qv4 qv4Var2 = this.f;
        float f6 = f5 - qv4Var2.e;
        float f7 = qv4Var.f - qv4Var2.f;
        float f8 = (qv4Var.g - qv4Var2.g) + f6;
        float f9 = (qv4Var.h - qv4Var2.h) + f7;
        fArr[0] = (f6 * (1.0f - f2)) + (f8 * f2);
        fArr[1] = (f7 * (1.0f - f3)) + (f9 * f3);
    }

    public int m() {
        int i = this.f.b;
        Iterator it2 = this.x.iterator();
        while (it2.hasNext()) {
            i = Math.max(i, ((qv4) it2.next()).b);
        }
        return Math.max(i, this.g.b);
    }

    public float n() {
        return this.g.e;
    }

    public float o() {
        return this.g.f;
    }

    public qv4 q(int i) {
        return (qv4) this.x.get(i);
    }

    public void r(float f, int i, int i2, float f2, float f3, float[] fArr) {
        xk7 xk7Var;
        xk7 xk7Var2;
        xk7 xk7Var3;
        xk7 xk7Var4;
        xk7 xk7Var5;
        vt8 vt8Var;
        vt8 vt8Var2;
        vt8 vt8Var3;
        vt8 vt8Var4;
        float g = g(f, this.y);
        HashMap hashMap = this.B;
        vt8 vt8Var5 = null;
        if (hashMap == null) {
            xk7Var = null;
        } else {
            xk7Var = (xk7) hashMap.get("translationX");
        }
        HashMap hashMap2 = this.B;
        if (hashMap2 == null) {
            xk7Var2 = null;
        } else {
            xk7Var2 = (xk7) hashMap2.get("translationY");
        }
        HashMap hashMap3 = this.B;
        if (hashMap3 == null) {
            xk7Var3 = null;
        } else {
            xk7Var3 = (xk7) hashMap3.get("rotation");
        }
        HashMap hashMap4 = this.B;
        if (hashMap4 == null) {
            xk7Var4 = null;
        } else {
            xk7Var4 = (xk7) hashMap4.get("scaleX");
        }
        HashMap hashMap5 = this.B;
        if (hashMap5 == null) {
            xk7Var5 = null;
        } else {
            xk7Var5 = (xk7) hashMap5.get("scaleY");
        }
        HashMap hashMap6 = this.C;
        if (hashMap6 == null) {
            vt8Var = null;
        } else {
            vt8Var = (vt8) hashMap6.get("translationX");
        }
        HashMap hashMap7 = this.C;
        if (hashMap7 == null) {
            vt8Var2 = null;
        } else {
            vt8Var2 = (vt8) hashMap7.get("translationY");
        }
        HashMap hashMap8 = this.C;
        if (hashMap8 == null) {
            vt8Var3 = null;
        } else {
            vt8Var3 = (vt8) hashMap8.get("rotation");
        }
        HashMap hashMap9 = this.C;
        if (hashMap9 == null) {
            vt8Var4 = null;
        } else {
            vt8Var4 = (vt8) hashMap9.get("scaleX");
        }
        HashMap hashMap10 = this.C;
        if (hashMap10 != null) {
            vt8Var5 = (vt8) hashMap10.get("scaleY");
        }
        il8 il8Var = new il8();
        il8Var.b();
        il8Var.d(xk7Var3, g);
        il8Var.h(xk7Var, xk7Var2, g);
        il8Var.f(xk7Var4, xk7Var5, g);
        il8Var.c(vt8Var3, g);
        il8Var.g(vt8Var, vt8Var2, g);
        il8Var.e(vt8Var4, vt8Var5, g);
        z81 z81Var = this.k;
        if (z81Var != null) {
            double[] dArr = this.r;
            if (dArr.length > 0) {
                double d = g;
                z81Var.d(d, dArr);
                this.k.g(d, this.s);
                this.f.r(f2, f3, fArr, this.q, this.s, this.r);
            }
            il8Var.a(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.j != null) {
            double g2 = g(g, this.y);
            this.j[0].g(g2, this.s);
            this.j[0].d(g2, this.r);
            float f4 = this.y[0];
            while (true) {
                double[] dArr2 = this.s;
                if (i3 < dArr2.length) {
                    dArr2[i3] = dArr2[i3] * f4;
                    i3++;
                } else {
                    this.f.r(f2, f3, fArr, this.q, dArr2, this.r);
                    il8Var.a(f2, f3, i, i2, fArr);
                    return;
                }
            }
        } else {
            qv4 qv4Var = this.g;
            float f5 = qv4Var.e;
            qv4 qv4Var2 = this.f;
            float f6 = f5 - qv4Var2.e;
            float f7 = qv4Var.f - qv4Var2.f;
            vt8 vt8Var6 = vt8Var4;
            float f8 = (qv4Var.h - qv4Var2.h) + f7;
            fArr[0] = (f6 * (1.0f - f2)) + (((qv4Var.g - qv4Var2.g) + f6) * f2);
            fArr[1] = (f7 * (1.0f - f3)) + (f8 * f3);
            il8Var.b();
            il8Var.d(xk7Var3, g);
            il8Var.h(xk7Var, xk7Var2, g);
            il8Var.f(xk7Var4, xk7Var5, g);
            il8Var.c(vt8Var3, g);
            il8Var.g(vt8Var, vt8Var2, g);
            il8Var.e(vt8Var6, vt8Var5, g);
            il8Var.a(f2, f3, i, i2, fArr);
        }
    }

    public final float s() {
        char c;
        float f;
        float f2;
        float[] fArr = new float[2];
        float f3 = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        float f4 = 0.0f;
        int i = 0;
        while (i < 100) {
            float f5 = i * f3;
            double d3 = f5;
            n02 n02Var = this.f.a;
            Iterator it2 = this.x.iterator();
            float f6 = Float.NaN;
            float f7 = 0.0f;
            while (it2.hasNext()) {
                qv4 qv4Var = (qv4) it2.next();
                n02 n02Var2 = qv4Var.a;
                if (n02Var2 != null) {
                    float f8 = qv4Var.c;
                    if (f8 < f5) {
                        n02Var = n02Var2;
                        f7 = f8;
                    } else if (Float.isNaN(f6)) {
                        f6 = qv4Var.c;
                    }
                }
            }
            if (n02Var != null) {
                if (Float.isNaN(f6)) {
                    f6 = 1.0f;
                }
                d3 = (((float) n02Var.a((f5 - f7) / f2)) * (f6 - f7)) + f7;
            }
            this.j[0].d(d3, this.r);
            float f9 = f4;
            int i2 = i;
            this.f.g(d3, this.q, this.r, fArr, 0);
            if (i2 > 0) {
                c = 0;
                f = (float) (f9 + Math.hypot(d2 - fArr[1], d - fArr[0]));
            } else {
                c = 0;
                f = f9;
            }
            d = fArr[c];
            i = i2 + 1;
            f4 = f;
            d2 = fArr[1];
        }
        return f4;
    }

    public float t() {
        return this.f.e;
    }

    public String toString() {
        return " start: x: " + this.f.e + " y: " + this.f.f + " end: x: " + this.g.e + " y: " + this.g.f;
    }

    public float u() {
        return this.f.f;
    }

    public View v() {
        return this.b;
    }

    public final void w(qv4 qv4Var) {
        int binarySearch = Collections.binarySearch(this.x, qv4Var);
        if (binarySearch == 0) {
            Log.e("MotionController", " KeyPath position \"" + qv4Var.d + "\" outside of range");
        }
        this.x.add((-binarySearch) - 1, qv4Var);
    }

    public boolean x(View view, float f, long j, by3 by3Var) {
        qu8.d dVar;
        boolean z;
        char c;
        double d;
        View view2;
        float f2;
        float g = g(f, null);
        int i = this.H;
        if (i != zx3.f) {
            float f3 = 1.0f / i;
            float floor = ((float) Math.floor(g / f3)) * f3;
            float f4 = (g % f3) / f3;
            if (!Float.isNaN(this.I)) {
                f4 = (f4 + this.I) % 1.0f;
            }
            Interpolator interpolator = this.J;
            if (interpolator != null) {
                f2 = interpolator.getInterpolation(f4);
            } else if (f4 > 0.5d) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            g = (f2 * f3) + floor;
        }
        float f5 = g;
        HashMap hashMap = this.B;
        if (hashMap != null) {
            for (ku8 ku8Var : hashMap.values()) {
                ku8Var.h(view, f5);
            }
        }
        HashMap hashMap2 = this.A;
        if (hashMap2 != null) {
            dVar = null;
            boolean z2 = false;
            for (qu8 qu8Var : hashMap2.values()) {
                if (qu8Var instanceof qu8.d) {
                    dVar = (qu8.d) qu8Var;
                } else {
                    z2 |= qu8Var.i(view, f5, j, by3Var);
                }
            }
            z = z2;
        } else {
            dVar = null;
            z = false;
        }
        z81[] z81VarArr = this.j;
        if (z81VarArr != null) {
            double d2 = f5;
            z81VarArr[0].d(d2, this.r);
            this.j[0].g(d2, this.s);
            z81 z81Var = this.k;
            if (z81Var != null) {
                double[] dArr = this.r;
                if (dArr.length > 0) {
                    z81Var.d(d2, dArr);
                    this.k.g(d2, this.s);
                }
            }
            if (!this.K) {
                d = d2;
                this.f.s(f5, view, this.q, this.r, this.s, null);
            } else {
                d = d2;
            }
            if (this.F != zx3.f) {
                if (this.G == null) {
                    this.G = ((View) view.getParent()).findViewById(this.F);
                }
                if (this.G != null) {
                    float top = (view2.getTop() + this.G.getBottom()) / 2.0f;
                    float left = (this.G.getLeft() + this.G.getRight()) / 2.0f;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        view.setPivotX(left - view.getLeft());
                        view.setPivotY(top - view.getTop());
                    }
                }
            }
            HashMap hashMap3 = this.B;
            if (hashMap3 != null) {
                for (xk7 xk7Var : hashMap3.values()) {
                    if (xk7Var instanceof ku8.d) {
                        double[] dArr2 = this.s;
                        if (dArr2.length > 1) {
                            ((ku8.d) xk7Var).i(view, f5, dArr2[0], dArr2[1]);
                        }
                    }
                }
            }
            if (dVar != null) {
                double[] dArr3 = this.s;
                c = 1;
                z |= dVar.j(view, by3Var, f5, j, dArr3[0], dArr3[1]);
            } else {
                c = 1;
            }
            int i2 = 1;
            while (true) {
                z81[] z81VarArr2 = this.j;
                if (i2 >= z81VarArr2.length) {
                    break;
                }
                z81VarArr2[i2].e(d, this.w);
                ((ConstraintAttribute) this.f.f642o.get(this.t[i2 - 1])).k(view, this.w);
                i2++;
            }
            nv4 nv4Var = this.h;
            if (nv4Var.b == 0) {
                if (f5 <= 0.0f) {
                    view.setVisibility(nv4Var.c);
                } else if (f5 >= 1.0f) {
                    view.setVisibility(this.i.c);
                } else if (this.i.c != nv4Var.c) {
                    view.setVisibility(0);
                }
            }
            if (this.D != null) {
                int i3 = 0;
                while (true) {
                    my3[] my3VarArr = this.D;
                    if (i3 >= my3VarArr.length) {
                        break;
                    }
                    my3VarArr[i3].y(f5, view);
                    i3++;
                }
            }
        } else {
            c = 1;
            qv4 qv4Var = this.f;
            float f6 = qv4Var.e;
            qv4 qv4Var2 = this.g;
            float f7 = f6 + ((qv4Var2.e - f6) * f5);
            float f8 = qv4Var.f;
            float f9 = f8 + ((qv4Var2.f - f8) * f5);
            float f10 = qv4Var.g;
            float f11 = qv4Var2.g;
            float f12 = qv4Var.h;
            float f13 = qv4Var2.h;
            float f14 = f7 + 0.5f;
            int i4 = (int) f14;
            float f15 = f9 + 0.5f;
            int i5 = (int) f15;
            int i6 = (int) (f14 + ((f11 - f10) * f5) + f10);
            int i7 = (int) (f15 + ((f13 - f12) * f5) + f12);
            int i8 = i6 - i4;
            int i9 = i7 - i5;
            if (f11 != f10 || f13 != f12) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
            }
            view.layout(i4, i5, i6, i7);
        }
        HashMap hashMap4 = this.C;
        if (hashMap4 != null) {
            for (vt8 vt8Var : hashMap4.values()) {
                if (vt8Var instanceof vt8.d) {
                    double[] dArr4 = this.s;
                    ((vt8.d) vt8Var).k(view, f5, dArr4[0], dArr4[c]);
                } else {
                    vt8Var.j(view, f5);
                }
            }
        }
        return z;
    }

    public final void y(qv4 qv4Var) {
        qv4Var.q((int) this.b.getX(), (int) this.b.getY(), this.b.getWidth(), this.b.getHeight());
    }

    public void z(Rect rect, Rect rect2, int i, int i2, int i3) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        int i4 = rect.left + rect.right;
                        rect2.left = i2 - (((rect.bottom + rect.top) + rect.width()) / 2);
                        rect2.top = (i4 - rect.height()) / 2;
                        rect2.right = rect2.left + rect.width();
                        rect2.bottom = rect2.top + rect.height();
                        return;
                    }
                    return;
                }
                int i5 = rect.left + rect.right;
                rect2.left = ((rect.height() / 2) + rect.top) - (i5 / 2);
                rect2.top = i3 - ((i5 + rect.height()) / 2);
                rect2.right = rect2.left + rect.width();
                rect2.bottom = rect2.top + rect.height();
                return;
            }
            int i6 = rect.left + rect.right;
            rect2.left = i2 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i6 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        int i7 = rect.left + rect.right;
        rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
        rect2.top = i3 - ((i7 + rect.height()) / 2);
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }
}
