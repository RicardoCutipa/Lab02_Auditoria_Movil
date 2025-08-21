package o;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
/* loaded from: classes.dex */
public final class uh implements yx3 {
    public final int b;
    public final yx3 c;

    public uh(int i, yx3 yx3Var) {
        this.b = i;
        this.c = yx3Var;
    }

    public static yx3 a(Context context) {
        return new uh(context.getResources().getConfiguration().uiMode & 48, vs.c(context));
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (!(obj instanceof uh)) {
            return false;
        }
        uh uhVar = (uh) obj;
        if (this.b != uhVar.b || !this.c.equals(uhVar.c)) {
            return false;
        }
        return true;
    }

    @Override // o.yx3
    public int hashCode() {
        return oi8.p(this.c, this.b);
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }
}
