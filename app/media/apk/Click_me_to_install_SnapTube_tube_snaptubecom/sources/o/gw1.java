package o;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public final class gw1 implements yj6 {
    public final la0 a;
    public final yj6 b;
    public final yj6 c;

    public gw1(la0 la0Var, yj6 yj6Var, yj6 yj6Var2) {
        this.a = la0Var;
        this.b = yj6Var;
        this.c = yj6Var2;
    }

    @Override // o.yj6
    public jj6 a(jj6 jj6Var, pj5 pj5Var) {
        Drawable drawable = (Drawable) jj6Var.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(qa0.f(((BitmapDrawable) drawable).getBitmap(), this.a), pj5Var);
        }
        if (drawable instanceof ix2) {
            return this.c.a(b(jj6Var), pj5Var);
        }
        return null;
    }

    public static jj6 b(jj6 jj6Var) {
        return jj6Var;
    }
}
