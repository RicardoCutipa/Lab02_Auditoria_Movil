package o;
/* loaded from: classes.dex */
public final class bx7 {
    public static final bx7 e;
    public static final bx7 f;
    public static final bx7 g;
    public static final bx7 h;
    public static final bx7 i;
    public static final bx7 j;
    public final float[] a;
    public final float[] b;
    public final float[] c = new float[3];
    public boolean d = true;

    static {
        bx7 bx7Var = new bx7();
        e = bx7Var;
        m(bx7Var);
        p(bx7Var);
        bx7 bx7Var2 = new bx7();
        f = bx7Var2;
        o(bx7Var2);
        p(bx7Var2);
        bx7 bx7Var3 = new bx7();
        g = bx7Var3;
        l(bx7Var3);
        p(bx7Var3);
        bx7 bx7Var4 = new bx7();
        h = bx7Var4;
        m(bx7Var4);
        n(bx7Var4);
        bx7 bx7Var5 = new bx7();
        i = bx7Var5;
        o(bx7Var5);
        n(bx7Var5);
        bx7 bx7Var6 = new bx7();
        j = bx7Var6;
        l(bx7Var6);
        n(bx7Var6);
    }

    public bx7() {
        float[] fArr = new float[3];
        this.a = fArr;
        float[] fArr2 = new float[3];
        this.b = fArr2;
        r(fArr);
        r(fArr2);
        q();
    }

    public static void l(bx7 bx7Var) {
        float[] fArr = bx7Var.b;
        fArr[1] = 0.26f;
        fArr[2] = 0.45f;
    }

    public static void m(bx7 bx7Var) {
        float[] fArr = bx7Var.b;
        fArr[0] = 0.55f;
        fArr[1] = 0.74f;
    }

    public static void n(bx7 bx7Var) {
        float[] fArr = bx7Var.a;
        fArr[1] = 0.3f;
        fArr[2] = 0.4f;
    }

    public static void o(bx7 bx7Var) {
        float[] fArr = bx7Var.b;
        fArr[0] = 0.3f;
        fArr[1] = 0.5f;
        fArr[2] = 0.7f;
    }

    public static void p(bx7 bx7Var) {
        float[] fArr = bx7Var.a;
        fArr[0] = 0.35f;
        fArr[1] = 1.0f;
    }

    public static void r(float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.5f;
        fArr[2] = 1.0f;
    }

    public float a() {
        return this.c[1];
    }

    public float b() {
        return this.b[2];
    }

    public float c() {
        return this.a[2];
    }

    public float d() {
        return this.b[0];
    }

    public float e() {
        return this.a[0];
    }

    public float f() {
        return this.c[2];
    }

    public float g() {
        return this.c[0];
    }

    public float h() {
        return this.b[1];
    }

    public float i() {
        return this.a[1];
    }

    public boolean j() {
        return this.d;
    }

    public void k() {
        int length = this.c.length;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < length; i2++) {
            float f3 = this.c[i2];
            if (f3 > 0.0f) {
                f2 += f3;
            }
        }
        if (f2 != 0.0f) {
            int length2 = this.c.length;
            for (int i3 = 0; i3 < length2; i3++) {
                float[] fArr = this.c;
                float f4 = fArr[i3];
                if (f4 > 0.0f) {
                    fArr[i3] = f4 / f2;
                }
            }
        }
    }

    public final void q() {
        float[] fArr = this.c;
        fArr[0] = 0.24f;
        fArr[1] = 0.52f;
        fArr[2] = 0.24f;
    }
}
