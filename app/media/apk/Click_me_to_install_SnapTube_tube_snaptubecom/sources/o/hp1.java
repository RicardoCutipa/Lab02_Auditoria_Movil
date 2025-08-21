package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class hp1 extends o36 {
    public double[] a;
    public int b;

    public hp1(double[] dArr) {
        cr3.f(dArr, "bufferWithData");
        this.a = dArr;
        this.b = dArr.length;
        b(10);
    }

    @Override // o.o36
    public void b(int i) {
        double[] dArr = this.a;
        if (dArr.length < i) {
            double[] copyOf = Arrays.copyOf(dArr, tb6.c(i, dArr.length * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = copyOf;
        }
    }

    @Override // o.o36
    public int d() {
        return this.b;
    }

    public final void e(double d) {
        o36.c(this, 0, 1, null);
        double[] dArr = this.a;
        int d2 = d();
        this.b = d2 + 1;
        dArr[d2] = d;
    }

    @Override // o.o36
    /* renamed from: f */
    public double[] a() {
        double[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}
