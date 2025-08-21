package o;
/* loaded from: classes.dex */
public class mg0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public mg0(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = f9;
    }

    public static mg0 b(float f, float f2, float f3) {
        float f4 = 100.0f;
        float f5 = 1000.0f;
        mg0 mg0Var = null;
        float f6 = 1000.0f;
        float f7 = 0.0f;
        while (Math.abs(f7 - f4) > 0.01f) {
            float f8 = ((f4 - f7) / 2.0f) + f7;
            int p = e(f8, f2, f).p();
            float b = ng0.b(p);
            float abs = Math.abs(f3 - b);
            if (abs < 0.2f) {
                mg0 c = c(p);
                float a = c.a(e(c.k(), c.i(), f));
                if (a <= 1.0f) {
                    mg0Var = c;
                    f5 = abs;
                    f6 = a;
                }
            }
            if (f5 == 0.0f && f6 == 0.0f) {
                break;
            } else if (b < f3) {
                f7 = f8;
            } else {
                f4 = f8;
            }
        }
        return mg0Var;
    }

    public static mg0 c(int i) {
        return d(i, tv8.k);
    }

    public static mg0 d(int i, tv8 tv8Var) {
        float f;
        float pow;
        float[] f2 = ng0.f(i);
        float[][] fArr = ng0.a;
        float f3 = f2[0];
        float[] fArr2 = fArr[0];
        float f4 = f2[1];
        float f5 = f2[2];
        float f6 = (fArr2[0] * f3) + (fArr2[1] * f4) + (fArr2[2] * f5);
        float[] fArr3 = fArr[1];
        float f7 = (fArr3[0] * f3) + (fArr3[1] * f4) + (fArr3[2] * f5);
        float[] fArr4 = fArr[2];
        float f8 = (f3 * fArr4[0]) + (f4 * fArr4[1]) + (f5 * fArr4[2]);
        float f9 = tv8Var.i()[0] * f6;
        float f10 = tv8Var.i()[1] * f7;
        float f11 = tv8Var.i()[2] * f8;
        float pow2 = (float) Math.pow((tv8Var.c() * Math.abs(f9)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((tv8Var.c() * Math.abs(f10)) / 100.0d, 0.42d);
        float pow4 = (float) Math.pow((tv8Var.c() * Math.abs(f11)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f9) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum2 = ((Math.signum(f10) * 400.0f) * pow3) / (pow3 + 27.13f);
        float signum3 = ((Math.signum(f11) * 400.0f) * pow4) / (pow4 + 27.13f);
        double d = signum3;
        float f12 = ((float) (((signum * 11.0d) + (signum2 * (-12.0d))) + d)) / 11.0f;
        float f13 = ((float) ((signum + signum2) - (d * 2.0d))) / 9.0f;
        float f14 = signum2 * 20.0f;
        float f15 = (((signum * 20.0f) + f14) + (21.0f * signum3)) / 20.0f;
        float f16 = (((signum * 40.0f) + f14) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f13, f12)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f17 = atan2;
        float f18 = (3.1415927f * f17) / 180.0f;
        float pow5 = ((float) Math.pow((f16 * tv8Var.f()) / tv8Var.a(), tv8Var.b() * tv8Var.j())) * 100.0f;
        float d2 = tv8Var.d() * (4.0f / tv8Var.b()) * ((float) Math.sqrt(pow5 / 100.0f)) * (tv8Var.a() + 4.0f);
        if (f17 < 20.14d) {
            f = 360.0f + f17;
        } else {
            f = f17;
        }
        float pow6 = ((float) Math.pow(1.64d - Math.pow(0.29d, tv8Var.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((f * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * tv8Var.g()) * tv8Var.h()) * ((float) Math.sqrt((f12 * f12) + (f13 * f13)))) / (f15 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow5 / 100.0d));
        float d3 = pow6 * tv8Var.d();
        float sqrt = ((float) Math.sqrt((pow * tv8Var.b()) / (tv8Var.a() + 4.0f))) * 50.0f;
        float f19 = (1.7f * pow5) / ((0.007f * pow5) + 1.0f);
        float log = ((float) Math.log((0.0228f * d3) + 1.0f)) * 43.85965f;
        double d4 = f18;
        return new mg0(f17, pow6, pow5, d2, d3, sqrt, f19, log * ((float) Math.cos(d4)), log * ((float) Math.sin(d4)));
    }

    public static mg0 e(float f, float f2, float f3) {
        return f(f, f2, f3, tv8.k);
    }

    public static mg0 f(float f, float f2, float f3, tv8 tv8Var) {
        double d;
        float b = (4.0f / tv8Var.b()) * ((float) Math.sqrt(f / 100.0d)) * (tv8Var.a() + 4.0f) * tv8Var.d();
        float d2 = f2 * tv8Var.d();
        float sqrt = ((float) Math.sqrt(((f2 / ((float) Math.sqrt(d))) * tv8Var.b()) / (tv8Var.a() + 4.0f))) * 50.0f;
        float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float log = ((float) Math.log((d2 * 0.0228d) + 1.0d)) * 43.85965f;
        double d3 = (3.1415927f * f3) / 180.0f;
        return new mg0(f3, f2, f, b, d2, sqrt, f4, log * ((float) Math.cos(d3)), log * ((float) Math.sin(d3)));
    }

    public static int m(float f, float f2, float f3) {
        return n(f, f2, f3, tv8.k);
    }

    public static int n(float f, float f2, float f3, tv8 tv8Var) {
        float min;
        if (f2 >= 1.0d && Math.round(f3) > 0.0d && Math.round(f3) < 100.0d) {
            if (f < 0.0f) {
                min = 0.0f;
            } else {
                min = Math.min(360.0f, f);
            }
            float f4 = f2;
            mg0 mg0Var = null;
            float f5 = 0.0f;
            boolean z = true;
            while (Math.abs(f5 - f2) >= 0.4f) {
                mg0 b = b(min, f4, f3);
                if (z) {
                    if (b != null) {
                        return b.o(tv8Var);
                    }
                    f4 = ((f2 - f5) / 2.0f) + f5;
                    z = false;
                } else {
                    if (b == null) {
                        f2 = f4;
                    } else {
                        f5 = f4;
                        mg0Var = b;
                    }
                    f4 = ((f2 - f5) / 2.0f) + f5;
                }
            }
            if (mg0Var == null) {
                return ng0.a(f3);
            }
            return mg0Var.o(tv8Var);
        }
        return ng0.a(f3);
    }

    public float a(mg0 mg0Var) {
        float l = l() - mg0Var.l();
        float g = g() - mg0Var.g();
        float h = h() - mg0Var.h();
        return (float) (Math.pow(Math.sqrt((l * l) + (g * g) + (h * h)), 0.63d) * 1.41d);
    }

    public float g() {
        return this.h;
    }

    public float h() {
        return this.i;
    }

    public float i() {
        return this.b;
    }

    public float j() {
        return this.a;
    }

    public float k() {
        return this.c;
    }

    public float l() {
        return this.g;
    }

    public int o(tv8 tv8Var) {
        float f;
        float f2;
        if (i() != 0.0d && k() != 0.0d) {
            f = i() / ((float) Math.sqrt(k() / 100.0d));
        } else {
            f = 0.0f;
        }
        float pow = (float) Math.pow(f / Math.pow(1.64d - Math.pow(0.29d, tv8Var.e()), 0.73d), 1.1111111111111112d);
        double j = (j() * 3.1415927f) / 180.0f;
        float a = tv8Var.a() * ((float) Math.pow(k() / 100.0d, (1.0d / tv8Var.b()) / tv8Var.j()));
        float cos = ((float) (Math.cos(2.0d + j) + 3.8d)) * 0.25f * 3846.1538f * tv8Var.g() * tv8Var.h();
        float f3 = a / tv8Var.f();
        float sin = (float) Math.sin(j);
        float cos2 = (float) Math.cos(j);
        float f4 = (((0.305f + f3) * 23.0f) * pow) / (((cos * 23.0f) + ((11.0f * pow) * cos2)) + ((pow * 108.0f) * sin));
        float f5 = cos2 * f4;
        float f6 = f4 * sin;
        float f7 = f3 * 460.0f;
        float f8 = (((451.0f * f5) + f7) + (288.0f * f6)) / 1403.0f;
        float f9 = ((f7 - (891.0f * f5)) - (261.0f * f6)) / 1403.0f;
        float signum = Math.signum(f8) * (100.0f / tv8Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f8) * 27.13d) / (400.0d - Math.abs(f8))), 2.380952380952381d));
        float signum2 = Math.signum(f9) * (100.0f / tv8Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f9) * 27.13d) / (400.0d - Math.abs(f9))), 2.380952380952381d));
        float signum3 = Math.signum(((f7 - (f5 * 220.0f)) - (f6 * 6300.0f)) / 1403.0f) * (100.0f / tv8Var.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f2) * 27.13d) / (400.0d - Math.abs(f2))), 2.380952380952381d));
        float f10 = signum / tv8Var.i()[0];
        float f11 = signum2 / tv8Var.i()[1];
        float f12 = signum3 / tv8Var.i()[2];
        float[][] fArr = ng0.b;
        float[] fArr2 = fArr[0];
        float f13 = (fArr2[0] * f10) + (fArr2[1] * f11) + (fArr2[2] * f12);
        float[] fArr3 = fArr[1];
        float[] fArr4 = fArr[2];
        return iv0.d(f13, (fArr3[0] * f10) + (fArr3[1] * f11) + (fArr3[2] * f12), (f10 * fArr4[0]) + (f11 * fArr4[1]) + (f12 * fArr4[2]));
    }

    public int p() {
        return o(tv8.k);
    }
}
