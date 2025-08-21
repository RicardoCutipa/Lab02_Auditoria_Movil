package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.security.MessageDigest;
/* loaded from: classes5.dex */
public class kb0 extends ra0 {
    public static int d = 25;
    public static int e = 1;
    public int b;
    public int c;

    public kb0() {
        this(d, e);
    }

    @Override // o.ra0
    public Bitmap a(Context context, la0 la0Var, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.c;
        Bitmap bitmap2 = la0Var.get(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap2);
        int i4 = this.c;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return qd2.a(bitmap2, this.b, true);
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (obj instanceof kb0) {
            kb0 kb0Var = (kb0) obj;
            if (kb0Var.b == this.b && kb0Var.c == this.c) {
                return true;
            }
        }
        return false;
    }

    @Override // o.yx3
    public int hashCode() {
        return 737513610 + (this.b * 1000) + (this.c * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.b + ", sampling=" + this.c + ")";
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.b + this.c).getBytes(yx3.a));
    }

    public kb0(int i, int i2) {
        this.b = i;
        this.c = i2;
    }
}
