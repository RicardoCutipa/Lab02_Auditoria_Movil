package o;
/* loaded from: classes.dex */
public class kl7 implements vo7 {
    public double c;
    public double d;
    public double e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public double a = 0.5d;
    public boolean b = false;
    public int k = 0;

    @Override // o.vo7
    public float a() {
        return 0.0f;
    }

    @Override // o.vo7
    public boolean b() {
        double d = this.g - this.d;
        double d2 = this.c;
        double d3 = this.h;
        if (Math.sqrt((((d3 * d3) * this.i) + ((d2 * d) * d)) / d2) <= this.j) {
            return true;
        }
        return false;
    }

    public final void c(double d) {
        double d2 = this.c;
        double d3 = this.a;
        int sqrt = (int) ((9.0d / ((Math.sqrt(d2 / this.i) * d) * 4.0d)) + 1.0d);
        double d4 = d / sqrt;
        int i = 0;
        while (i < sqrt) {
            float f = this.g;
            double d5 = this.d;
            float f2 = this.h;
            double d6 = d2;
            float f3 = this.i;
            double d7 = d3;
            double d8 = f2 + ((((((-d2) * (f - d5)) - (f2 * d3)) / f3) * d4) / 2.0d);
            double d9 = ((((-((f + ((d4 * d8) / 2.0d)) - d5)) * d6) - (d8 * d7)) / f3) * d4;
            float f4 = (float) (f2 + d9);
            this.h = f4;
            float f5 = (float) (f + ((f2 + (d9 / 2.0d)) * d4));
            this.g = f5;
            int i2 = this.k;
            if (i2 > 0) {
                if (f5 < 0.0f && (i2 & 1) == 1) {
                    this.g = -f5;
                    this.h = -f4;
                }
                float f6 = this.g;
                if (f6 > 1.0f && (i2 & 2) == 2) {
                    this.g = 2.0f - f6;
                    this.h = -this.h;
                }
            }
            i++;
            d2 = d6;
            d3 = d7;
        }
    }

    public void d(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        this.d = f2;
        this.a = f6;
        this.b = false;
        this.g = f;
        this.e = f3;
        this.c = f5;
        this.i = f4;
        this.j = f7;
        this.k = i;
        this.f = 0.0f;
    }

    @Override // o.vo7
    public float getInterpolation(float f) {
        c(f - this.f);
        this.f = f;
        return this.g;
    }
}
