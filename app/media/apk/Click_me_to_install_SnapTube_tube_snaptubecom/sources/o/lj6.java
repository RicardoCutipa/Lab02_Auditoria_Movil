package o;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
/* loaded from: classes.dex */
public final class lj6 implements yx3 {
    public static final ie4 j = new ie4(50);
    public final nt b;
    public final yx3 c;
    public final yx3 d;
    public final int e;
    public final int f;
    public final Class g;
    public final pj5 h;
    public final w78 i;

    public lj6(nt ntVar, yx3 yx3Var, yx3 yx3Var2, int i, int i2, w78 w78Var, Class cls, pj5 pj5Var) {
        this.b = ntVar;
        this.c = yx3Var;
        this.d = yx3Var2;
        this.e = i;
        this.f = i2;
        this.i = w78Var;
        this.g = cls;
        this.h = pj5Var;
    }

    public final byte[] a() {
        ie4 ie4Var = j;
        byte[] bArr = (byte[]) ie4Var.g(this.g);
        if (bArr == null) {
            byte[] bytes = this.g.getName().getBytes(yx3.a);
            ie4Var.k(this.g, bytes);
            return bytes;
        }
        return bArr;
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (!(obj instanceof lj6)) {
            return false;
        }
        lj6 lj6Var = (lj6) obj;
        if (this.f != lj6Var.f || this.e != lj6Var.e || !oi8.d(this.i, lj6Var.i) || !this.g.equals(lj6Var.g) || !this.c.equals(lj6Var.c) || !this.d.equals(lj6Var.d) || !this.h.equals(lj6Var.h)) {
            return false;
        }
        return true;
    }

    @Override // o.yx3
    public int hashCode() {
        int hashCode = (((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f;
        w78 w78Var = this.i;
        if (w78Var != null) {
            hashCode = (hashCode * 31) + w78Var.hashCode();
        }
        return (((hashCode * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.b.e(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.updateDiskCacheKey(messageDigest);
        this.c.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        w78 w78Var = this.i;
        if (w78Var != null) {
            w78Var.updateDiskCacheKey(messageDigest);
        }
        this.h.updateDiskCacheKey(messageDigest);
        messageDigest.update(a());
        this.b.put(bArr);
    }
}
