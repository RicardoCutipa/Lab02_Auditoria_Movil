package o;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
/* loaded from: classes.dex */
public abstract class dy3 {
    public z81 a;
    public b b;
    public String c;
    public int d = 0;
    public String e = null;
    public int f = 0;
    public ArrayList g = new ArrayList();

    /* loaded from: classes.dex */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.a, cVar2.a);
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public final int a;
        public uj5 b;
        public final int c;
        public final int d;
        public final int e;
        public float[] f;
        public double[] g;
        public float[] h;
        public float[] i;
        public float[] j;
        public float[] k;
        public int l;
        public z81 m;
        public double[] n;

        /* renamed from: o  reason: collision with root package name */
        public double[] f549o;
        public float p;

        public b(int i, String str, int i2, int i3) {
            uj5 uj5Var = new uj5();
            this.b = uj5Var;
            this.c = 0;
            this.d = 1;
            this.e = 2;
            this.l = i;
            this.a = i2;
            uj5Var.g(i, str);
            this.f = new float[i3];
            this.g = new double[i3];
            this.h = new float[i3];
            this.i = new float[i3];
            this.j = new float[i3];
            this.k = new float[i3];
        }

        public double a(float f) {
            z81 z81Var = this.m;
            if (z81Var != null) {
                double d = f;
                z81Var.g(d, this.f549o);
                this.m.d(d, this.n);
            } else {
                double[] dArr = this.f549o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d2 = f;
            double e = this.b.e(d2, this.n[1]);
            double d3 = this.b.d(d2, this.n[1], this.f549o[1]);
            double[] dArr2 = this.f549o;
            return dArr2[0] + (e * dArr2[2]) + (d3 * this.n[2]);
        }

        public double b(float f) {
            z81 z81Var = this.m;
            if (z81Var != null) {
                z81Var.d(f, this.n);
            } else {
                double[] dArr = this.n;
                dArr[0] = this.i[0];
                dArr[1] = this.j[0];
                dArr[2] = this.f[0];
            }
            double[] dArr2 = this.n;
            return dArr2[0] + (this.b.e(f, dArr2[1]) * this.n[2]);
        }

        public void c(int i, int i2, float f, float f2, float f3, float f4) {
            this.g[i] = i2 / 100.0d;
            this.h[i] = f;
            this.i[i] = f2;
            this.j[i] = f3;
            this.f[i] = f4;
        }

        public void d(float f) {
            this.p = f;
            double[][] dArr = (double[][]) Array.newInstance(Double.TYPE, this.g.length, 3);
            float[] fArr = this.f;
            this.n = new double[fArr.length + 2];
            this.f549o = new double[fArr.length + 2];
            if (this.g[0] > 0.0d) {
                this.b.a(0.0d, this.h[0]);
            }
            double[] dArr2 = this.g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.b.a(1.0d, this.h[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                double[] dArr3 = dArr[i];
                dArr3[0] = this.i[i];
                dArr3[1] = this.j[i];
                dArr3[2] = this.f[i];
                this.b.a(this.g[i], this.h[i]);
            }
            this.b.f();
            double[] dArr4 = this.g;
            if (dArr4.length > 1) {
                this.m = z81.a(0, dArr4, dArr);
            } else {
                this.m = null;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public int a;
        public float b;
        public float c;
        public float d;
        public float e;

        public c(int i, float f, float f2, float f3, float f4) {
            this.a = i;
            this.b = f4;
            this.c = f2;
            this.d = f;
            this.e = f3;
        }
    }

    public float a(float f) {
        return (float) this.b.b(f);
    }

    public float b(float f) {
        return (float) this.b.a(f);
    }

    public void d(int i, int i2, String str, int i3, float f, float f2, float f3, float f4) {
        this.g.add(new c(i, f, f2, f3, f4));
        if (i3 != -1) {
            this.f = i3;
        }
        this.d = i2;
        this.e = str;
    }

    public void e(int i, int i2, String str, int i3, float f, float f2, float f3, float f4, Object obj) {
        this.g.add(new c(i, f, f2, f3, f4));
        if (i3 != -1) {
            this.f = i3;
        }
        this.d = i2;
        c(obj);
        this.e = str;
    }

    public void f(String str) {
        this.c = str;
    }

    public void g(float f) {
        int size = this.g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, size, 3);
        this.b = new b(this.d, this.e, this.f, size);
        Iterator it2 = this.g.iterator();
        int i = 0;
        while (it2.hasNext()) {
            c cVar = (c) it2.next();
            float f2 = cVar.d;
            dArr[i] = f2 * 0.01d;
            double[] dArr3 = dArr2[i];
            float f3 = cVar.b;
            dArr3[0] = f3;
            float f4 = cVar.c;
            dArr3[1] = f4;
            float f5 = cVar.e;
            dArr3[2] = f5;
            this.b.c(i, cVar.a, f2, f4, f5, f3);
            i++;
            dArr2 = dArr2;
        }
        this.b.d(f);
        this.a = z81.a(0, dArr, dArr2);
    }

    public boolean h() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        String str = this.c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            c cVar = (c) it2.next();
            str = str + "[" + cVar.a + " , " + decimalFormat.format(cVar.b) + "] ";
        }
        return str;
    }

    public void c(Object obj) {
    }
}
