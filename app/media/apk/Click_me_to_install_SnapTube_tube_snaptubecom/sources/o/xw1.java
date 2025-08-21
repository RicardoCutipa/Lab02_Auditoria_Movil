package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;
/* loaded from: classes.dex */
public class xw1 implements w78 {
    public final w78 b;
    public final boolean c;

    public xw1(w78 w78Var, boolean z) {
        this.b = w78Var;
        this.c = z;
    }

    public final jj6 b(Context context, jj6 jj6Var) {
        return k14.f(context.getResources(), jj6Var);
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (obj instanceof xw1) {
            return this.b.equals(((xw1) obj).b);
        }
        return false;
    }

    @Override // o.yx3
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override // o.w78
    public jj6 transform(Context context, jj6 jj6Var, int i, int i2) {
        la0 f = com.bumptech.glide.a.c(context).f();
        Drawable drawable = (Drawable) jj6Var.get();
        jj6 a = ww1.a(f, drawable, i, i2);
        if (a == null) {
            if (!this.c) {
                return jj6Var;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        jj6 transform = this.b.transform(context, a, i, i2);
        if (transform.equals(a)) {
            transform.c();
            return jj6Var;
        }
        return b(context, transform);
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.b.updateDiskCacheKey(messageDigest);
    }

    public w78 a() {
        return this;
    }
}
