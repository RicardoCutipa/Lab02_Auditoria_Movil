package o;

import java.security.MessageDigest;
/* loaded from: classes.dex */
public final class gc1 implements yx3 {
    public final yx3 b;
    public final yx3 c;

    public gc1(yx3 yx3Var, yx3 yx3Var2) {
        this.b = yx3Var;
        this.c = yx3Var2;
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (!(obj instanceof gc1)) {
            return false;
        }
        gc1 gc1Var = (gc1) obj;
        if (!this.b.equals(gc1Var.b) || !this.c.equals(gc1Var.c)) {
            return false;
        }
        return true;
    }

    @Override // o.yx3
    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.b.updateDiskCacheKey(messageDigest);
        this.c.updateDiskCacheKey(messageDigest);
    }
}
