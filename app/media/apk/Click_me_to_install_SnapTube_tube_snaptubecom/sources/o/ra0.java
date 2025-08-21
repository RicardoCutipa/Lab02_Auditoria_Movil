package o;

import android.content.Context;
import android.graphics.Bitmap;
/* loaded from: classes5.dex */
public abstract class ra0 implements w78 {
    public abstract Bitmap a(Context context, la0 la0Var, Bitmap bitmap, int i, int i2);

    @Override // o.w78
    public final jj6 transform(Context context, jj6 jj6Var, int i, int i2) {
        if (oi8.u(i, i2)) {
            la0 f = com.bumptech.glide.a.c(context).f();
            Bitmap bitmap = (Bitmap) jj6Var.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            int i3 = i;
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap a = a(context.getApplicationContext(), f, bitmap, i3, i2);
            if (!bitmap.equals(a)) {
                return qa0.f(a, f);
            }
            return jj6Var;
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
