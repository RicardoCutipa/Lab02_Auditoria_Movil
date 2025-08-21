package o;
/* loaded from: classes.dex */
public class il8 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;

    public void a(float f, float f2, int i, int i2, float[] fArr) {
        float f3;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f4 + this.c;
        float f8 = f5 + this.d;
        float f9 = f7 + (this.a * (f - 0.5f) * 2.0f);
        float f10 = f8 + (this.b * f6);
        float radians = (float) Math.toRadians(this.e);
        double radians2 = (float) Math.toRadians(this.f);
        double d = i2 * f6;
        fArr[0] = f9 + (((float) ((((-i) * f3) * Math.sin(radians2)) - (Math.cos(radians2) * d))) * radians);
        fArr[1] = f10 + (radians * ((float) (((i * f3) * Math.cos(radians2)) - (d * Math.sin(radians2)))));
    }

    public void b() {
        this.e = 0.0f;
        this.d = 0.0f;
        this.c = 0.0f;
        this.b = 0.0f;
        this.a = 0.0f;
    }

    public void c(dy3 dy3Var, float f) {
        if (dy3Var != null) {
            this.e = dy3Var.b(f);
        }
    }

    public void d(xk7 xk7Var, float f) {
        if (xk7Var != null) {
            this.e = xk7Var.b(f);
            this.f = xk7Var.a(f);
        }
    }

    public void e(dy3 dy3Var, dy3 dy3Var2, float f) {
        if (dy3Var != null) {
            this.a = dy3Var.b(f);
        }
        if (dy3Var2 != null) {
            this.b = dy3Var2.b(f);
        }
    }

    public void f(xk7 xk7Var, xk7 xk7Var2, float f) {
        if (xk7Var != null) {
            this.a = xk7Var.b(f);
        }
        if (xk7Var2 != null) {
            this.b = xk7Var2.b(f);
        }
    }

    public void g(dy3 dy3Var, dy3 dy3Var2, float f) {
        if (dy3Var != null) {
            this.c = dy3Var.b(f);
        }
        if (dy3Var2 != null) {
            this.d = dy3Var2.b(f);
        }
    }

    public void h(xk7 xk7Var, xk7 xk7Var2, float f) {
        if (xk7Var != null) {
            this.c = xk7Var.b(f);
        }
        if (xk7Var2 != null) {
            this.d = xk7Var2.b(f);
        }
    }
}
