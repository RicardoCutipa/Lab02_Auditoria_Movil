package o;

import java.security.MessageDigest;
import java.util.Map;
/* loaded from: classes.dex */
public class s32 implements yx3 {
    public final Object b;
    public final int c;
    public final int d;
    public final Class e;
    public final Class f;
    public final yx3 g;
    public final Map h;
    public final pj5 i;
    public int j;

    public s32(Object obj, yx3 yx3Var, int i, int i2, Map map, Class cls, Class cls2, pj5 pj5Var) {
        this.b = w16.d(obj);
        this.g = (yx3) w16.e(yx3Var, "Signature must not be null");
        this.c = i;
        this.d = i2;
        this.h = (Map) w16.d(map);
        this.e = (Class) w16.e(cls, "Resource class must not be null");
        this.f = (Class) w16.e(cls2, "Transcode class must not be null");
        this.i = (pj5) w16.d(pj5Var);
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (!(obj instanceof s32)) {
            return false;
        }
        s32 s32Var = (s32) obj;
        if (!this.b.equals(s32Var.b) || !this.g.equals(s32Var.g) || this.d != s32Var.d || this.c != s32Var.c || !this.h.equals(s32Var.h) || !this.e.equals(s32Var.e) || !this.f.equals(s32Var.f) || !this.i.equals(s32Var.i)) {
            return false;
        }
        return true;
    }

    @Override // o.yx3
    public int hashCode() {
        if (this.j == 0) {
            int hashCode = this.b.hashCode();
            this.j = hashCode;
            int hashCode2 = (((((hashCode * 31) + this.g.hashCode()) * 31) + this.c) * 31) + this.d;
            this.j = hashCode2;
            int hashCode3 = (hashCode2 * 31) + this.h.hashCode();
            this.j = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.e.hashCode();
            this.j = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f.hashCode();
            this.j = hashCode5;
            this.j = (hashCode5 * 31) + this.i.hashCode();
        }
        return this.j;
    }

    public String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
