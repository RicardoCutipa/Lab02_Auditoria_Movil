package o;
/* loaded from: classes.dex */
public class wo7 extends pv4 {
    public xo7 a;
    public kl7 b;
    public vo7 c;

    public wo7() {
        xo7 xo7Var = new xo7();
        this.a = xo7Var;
        this.c = xo7Var;
    }

    @Override // o.pv4
    public float a() {
        return this.c.a();
    }

    public void b(float f, float f2, float f3, float f4, float f5, float f6) {
        xo7 xo7Var = this.a;
        this.c = xo7Var;
        xo7Var.d(f, f2, f3, f4, f5, f6);
    }

    public boolean c() {
        return this.c.b();
    }

    public void d(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        if (this.b == null) {
            this.b = new kl7();
        }
        kl7 kl7Var = this.b;
        this.c = kl7Var;
        kl7Var.d(f, f2, f3, f4, f5, f6, f7, i);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return this.c.getInterpolation(f);
    }
}
