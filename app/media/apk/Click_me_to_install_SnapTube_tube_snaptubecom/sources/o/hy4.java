package o;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
/* loaded from: classes.dex */
public class hy4 implements w78 {
    public final Collection b;

    public hy4(w78... w78VarArr) {
        if (w78VarArr.length != 0) {
            this.b = Arrays.asList(w78VarArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (obj instanceof hy4) {
            return this.b.equals(((hy4) obj).b);
        }
        return false;
    }

    @Override // o.yx3
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override // o.w78
    public jj6 transform(Context context, jj6 jj6Var, int i, int i2) {
        jj6 jj6Var2 = jj6Var;
        for (w78 w78Var : this.b) {
            jj6 transform = w78Var.transform(context, jj6Var2, i, i2);
            if (jj6Var2 != null && !jj6Var2.equals(jj6Var) && !jj6Var2.equals(transform)) {
                jj6Var2.c();
            }
            jj6Var2 = transform;
        }
        return jj6Var2;
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (w78 w78Var : this.b) {
            w78Var.updateDiskCacheKey(messageDigest);
        }
    }
}
