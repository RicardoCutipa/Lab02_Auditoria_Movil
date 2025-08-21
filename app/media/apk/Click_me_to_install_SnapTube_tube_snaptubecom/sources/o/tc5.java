package o;

import java.security.MessageDigest;
/* loaded from: classes.dex */
public final class tc5 implements yx3 {
    public final Object b;

    public tc5(Object obj) {
        this.b = w16.d(obj);
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (obj instanceof tc5) {
            return this.b.equals(((tc5) obj).b);
        }
        return false;
    }

    @Override // o.yx3
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(yx3.a));
    }
}
