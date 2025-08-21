package o;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
/* loaded from: classes.dex */
public class mx2 implements w78 {
    public final w78 b;

    public mx2(w78 w78Var) {
        this.b = (w78) w16.d(w78Var);
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (obj instanceof mx2) {
            return this.b.equals(((mx2) obj).b);
        }
        return false;
    }

    @Override // o.yx3
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override // o.w78
    public jj6 transform(Context context, jj6 jj6Var, int i, int i2) {
        ix2 ix2Var = (ix2) jj6Var.get();
        qa0 qa0Var = new qa0(ix2Var.e(), com.bumptech.glide.a.c(context).f());
        jj6 transform = this.b.transform(context, qa0Var, i, i2);
        if (!qa0Var.equals(transform)) {
            qa0Var.c();
        }
        ix2Var.m(this.b, (Bitmap) transform.get());
        return jj6Var;
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.b.updateDiskCacheKey(messageDigest);
    }
}
