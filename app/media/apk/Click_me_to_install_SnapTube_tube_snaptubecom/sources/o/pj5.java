package o;

import java.security.MessageDigest;
/* loaded from: classes.dex */
public final class pj5 implements yx3 {
    public final mt b = new xf0();

    public static void d(ej5 ej5Var, Object obj, MessageDigest messageDigest) {
        ej5Var.g(obj, messageDigest);
    }

    public Object a(ej5 ej5Var) {
        if (this.b.containsKey(ej5Var)) {
            return this.b.get(ej5Var);
        }
        return ej5Var.c();
    }

    public void b(pj5 pj5Var) {
        this.b.k(pj5Var.b);
    }

    public pj5 c(ej5 ej5Var, Object obj) {
        this.b.put(ej5Var, obj);
        return this;
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (obj instanceof pj5) {
            return this.b.equals(((pj5) obj).b);
        }
        return false;
    }

    @Override // o.yx3
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.b + '}';
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (int i = 0; i < this.b.size(); i++) {
            d((ej5) this.b.j(i), this.b.n(i), messageDigest);
        }
    }
}
