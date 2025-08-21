package o;
/* loaded from: classes.dex */
public abstract class ub7 extends j70 {
    public final int b;
    public final int c;

    public ub7() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // o.ax7
    public final void l(sd7 sd7Var) {
        if (oi8.u(this.b, this.c)) {
            sd7Var.e(this.b, this.c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.b + " and height: " + this.c + ", either provide dimensions in the constructor or call override()");
    }

    public ub7(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    @Override // o.ax7
    public void e(sd7 sd7Var) {
    }
}
