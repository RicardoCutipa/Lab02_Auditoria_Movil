package o;
/* loaded from: classes.dex */
public class cz2 {
    public final float[] a;
    public final int[] b;

    public cz2(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public int[] a() {
        return this.b;
    }

    public float[] b() {
        return this.a;
    }

    public int c() {
        return this.b.length;
    }

    public void d(cz2 cz2Var, cz2 cz2Var2, float f) {
        if (cz2Var.b.length == cz2Var2.b.length) {
            for (int i = 0; i < cz2Var.b.length; i++) {
                this.a[i] = bu4.i(cz2Var.a[i], cz2Var2.a[i], f);
                this.b[i] = qw2.c(f, cz2Var.b[i], cz2Var2.b[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cz2Var.b.length + " vs " + cz2Var2.b.length + ")");
    }
}
