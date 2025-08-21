package o;

import android.graphics.Bitmap;
import java.security.MessageDigest;
/* loaded from: classes.dex */
public class lm2 extends sa0 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(yx3.a);

    @Override // o.yx3
    public boolean equals(Object obj) {
        return obj instanceof lm2;
    }

    @Override // o.yx3
    public int hashCode() {
        return 1572326941;
    }

    @Override // o.sa0
    public Bitmap transform(la0 la0Var, Bitmap bitmap, int i, int i2) {
        return z78.f(la0Var, bitmap, i, i2);
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(b);
    }
}
