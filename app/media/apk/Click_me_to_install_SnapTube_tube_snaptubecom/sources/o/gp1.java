package o;

import java.util.Random;
/* loaded from: classes2.dex */
public class gp1 {
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public float a;
    public float b;
    public float c;
    public Random d;

    public gp1() {
        g();
    }

    public void a() {
        this.a -= (float) ((this.a * g) / f());
        this.b -= (float) ((this.b * g) / f());
    }

    public void b() {
        if (f() < e / 16) {
            g();
        } else {
            a();
        }
    }

    public float c() {
        return this.c;
    }

    public float d() {
        return this.a;
    }

    public float e() {
        return this.b;
    }

    public double f() {
        float f2 = this.a;
        float f3 = this.b;
        return Math.sqrt((f2 * f2) + (f3 * f3));
    }

    public void g() {
        double tan;
        double d;
        double tan2;
        double tan3;
        if (this.d == null) {
            this.d = new Random();
        }
        float nextFloat = this.d.nextFloat();
        int i2 = h;
        int i3 = i;
        this.c = (int) ((nextFloat * (i2 - i3)) + i3);
        int nextInt = this.d.nextInt(360);
        if (nextInt < 90) {
            this.b = (((-f) / 2) - this.c) - this.d.nextInt(50);
            int i4 = nextInt - 45;
            if (i4 < 0) {
                tan3 = -Math.tan((i4 * 3.141592653589793d) / 360.0d);
            } else {
                tan3 = Math.tan((i4 * 3.141592653589793d) / 180.0d);
            }
            this.a = (int) ((tan3 * e) / 2.0d);
        } else if (nextInt < 180) {
            this.a = (e / 2) + this.c + this.d.nextInt(50);
            int i5 = nextInt - 135;
            if (i5 < 0) {
                tan2 = -Math.tan((i5 * 3.141592653589793d) / 180.0d);
            } else {
                tan2 = Math.tan((i5 * 3.141592653589793d) / 180.0d);
            }
            this.b = (int) ((tan2 * f) / 2.0d);
        } else if (nextInt < 270) {
            this.b = (f / 2) + this.c + this.d.nextInt(50);
            int i6 = nextInt - 225;
            if (i6 < 0) {
                d = Math.tan((i6 * 3.141592653589793d) / 180.0d);
            } else {
                d = -Math.tan((i6 * 3.141592653589793d) / 180.0d);
            }
            this.a = (int) ((d * e) / 2.0d);
        } else {
            this.a = (((-e) / 2) - this.c) - this.d.nextInt(50);
            int i7 = nextInt - 315;
            if (i7 > 0) {
                tan = -Math.tan((i7 * 3.141592653589793d) / 180.0d);
            } else {
                tan = Math.tan((i7 * 3.141592653589793d) / 180.0d);
            }
            this.b = (int) ((tan * f) / 2.0d);
        }
    }
}
