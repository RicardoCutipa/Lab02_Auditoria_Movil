package o;

import com.google.android.exoplayer2.upstream.cache.Cache;
/* loaded from: classes4.dex */
public final class gq implements a76 {
    public final vp a;
    public final a76 b;
    public final a76 c;
    public final a76 d;

    public gq(vp vpVar, a76 a76Var, a76 a76Var2, a76 a76Var3) {
        this.a = vpVar;
        this.b = a76Var;
        this.c = a76Var2;
        this.d = a76Var3;
    }

    public static com.google.android.exoplayer2.upstream.cache.a a(vp vpVar, ee5 ee5Var, Cache cache, a00 a00Var) {
        return (com.google.android.exoplayer2.upstream.cache.a) d26.d(vpVar.k(ee5Var, cache, a00Var));
    }

    public static gq b(vp vpVar, a76 a76Var, a76 a76Var2, a76 a76Var3) {
        return new gq(vpVar, a76Var, a76Var2, a76Var3);
    }

    @Override // o.a76
    /* renamed from: c */
    public com.google.android.exoplayer2.upstream.cache.a get() {
        return a(this.a, (ee5) this.b.get(), (Cache) this.c.get(), (a00) this.d.get());
    }
}
