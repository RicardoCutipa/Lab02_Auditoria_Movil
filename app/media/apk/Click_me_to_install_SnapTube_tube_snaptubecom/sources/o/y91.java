package o;

import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public abstract class y91 implements ax7 {
    public final int a;
    public final int b;
    public ei6 c;

    public y91() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // o.ax7
    public final ei6 b() {
        return this.c;
    }

    @Override // o.ax7
    public final void k(ei6 ei6Var) {
        this.c = ei6Var;
    }

    @Override // o.ax7
    public final void l(sd7 sd7Var) {
        sd7Var.e(this.a, this.b);
    }

    public y91(int i, int i2) {
        if (oi8.u(i, i2)) {
            this.a = i;
            this.b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // o.h24
    public void onDestroy() {
    }

    @Override // o.h24
    public void onStart() {
    }

    @Override // o.h24
    public void onStop() {
    }

    @Override // o.ax7
    public final void e(sd7 sd7Var) {
    }

    @Override // o.ax7
    public void n(Drawable drawable) {
    }

    @Override // o.ax7
    public void s(Drawable drawable) {
    }
}
