package o;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public abstract class sa0 implements w78 {
    public abstract Bitmap transform(la0 la0Var, Bitmap bitmap, int i, int i2);

    @Override // o.w78
    @NonNull
    public final jj6 transform(@NonNull Context context, @NonNull jj6 jj6Var, int i, int i2) {
        if (oi8.u(i, i2)) {
            la0 f = com.bumptech.glide.a.c(context).f();
            Bitmap bitmap = (Bitmap) jj6Var.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap transform = transform(f, bitmap, i, i2);
            return bitmap.equals(transform) ? jj6Var : qa0.f(transform, f);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
