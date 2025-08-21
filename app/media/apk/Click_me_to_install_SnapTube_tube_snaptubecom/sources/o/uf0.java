package o;

import android.view.ViewTreeObserver;
/* loaded from: classes4.dex */
public abstract class uf0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public int a;
    public int b;

    public uf0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final void c(int i) {
        this.b = i;
    }

    public final void d(int i) {
        this.a = i;
    }
}
