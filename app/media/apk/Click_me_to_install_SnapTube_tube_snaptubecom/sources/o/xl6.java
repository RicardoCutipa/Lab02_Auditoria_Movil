package o;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
/* loaded from: classes.dex */
public final class xl6 extends sa0 {
    public static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(yx3.a);
    public final int b;

    public xl6(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        w16.a(z, "roundingRadius must be greater than 0.");
        this.b = i;
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (!(obj instanceof xl6) || this.b != ((xl6) obj).b) {
            return false;
        }
        return true;
    }

    @Override // o.yx3
    public int hashCode() {
        return oi8.o(-569625254, oi8.n(this.b));
    }

    @Override // o.sa0
    public Bitmap transform(la0 la0Var, Bitmap bitmap, int i, int i2) {
        return z78.o(la0Var, bitmap, this.b);
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }
}
