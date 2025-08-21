package o;
/* loaded from: classes2.dex */
public abstract class nl3 {
    public ol3 a;
    public final float[] b;
    public final int[] c;

    public nl3(int i) {
        this.b = new float[i * 2];
        this.c = new int[i];
    }

    public abstract void a();

    public float b(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    public abstract void c();

    public abstract void d(ei eiVar);

    public void e(ol3 ol3Var) {
        this.a = ol3Var;
    }

    public abstract void f();

    public abstract void g();

    public abstract void h();
}
