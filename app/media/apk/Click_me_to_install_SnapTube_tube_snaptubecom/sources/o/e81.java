package o;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
/* loaded from: classes5.dex */
public class e81 extends ra0 {
    public int b;

    @Override // o.ra0
    public Bitmap a(Context context, la0 la0Var, Bitmap bitmap, int i, int i2) {
        int max = Math.max(i, i2);
        this.b = max;
        return z78.b(la0Var, bitmap, max, max);
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if ((obj instanceof e81) && ((e81) obj).b == this.b) {
            return true;
        }
        return false;
    }

    @Override // o.yx3
    public int hashCode() {
        return (-789843280) + (this.b * 10);
    }

    public String toString() {
        return "CropSquareTransformation(size=" + this.b + ")";
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.CropSquareTransformation.1" + this.b).getBytes(yx3.a));
    }
}
