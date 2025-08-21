package o;

import android.graphics.Bitmap;
/* loaded from: classes.dex */
public final class sc6 {
    public final ar7 a;
    public final cy8 b;
    public final pa0 c;
    public final ma0 d;

    /* loaded from: classes.dex */
    public interface a {
        boolean a();

        Bitmap b();
    }

    public sc6(ar7 ar7Var, cy8 cy8Var, pa0 pa0Var, ma0 ma0Var) {
        cr3.f(ar7Var, "strongMemoryCache");
        cr3.f(cy8Var, "weakMemoryCache");
        cr3.f(pa0Var, "referenceCounter");
        cr3.f(ma0Var, "bitmapPool");
        this.a = ar7Var;
        this.b = cy8Var;
        this.c = pa0Var;
        this.d = ma0Var;
    }

    public final ma0 a() {
        return this.d;
    }

    public final pa0 b() {
        return this.c;
    }

    public final ar7 c() {
        return this.a;
    }

    public final cy8 d() {
        return this.b;
    }
}
