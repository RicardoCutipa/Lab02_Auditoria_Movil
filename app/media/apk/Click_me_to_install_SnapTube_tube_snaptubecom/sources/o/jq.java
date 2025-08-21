package o;

import com.google.android.exoplayer2.upstream.cache.Cache;
/* loaded from: classes4.dex */
public final class jq implements a76 {
    public final vp a;

    public jq(vp vpVar) {
        this.a = vpVar;
    }

    public static jq a(vp vpVar) {
        return new jq(vpVar);
    }

    public static Cache b(vp vpVar) {
        return (Cache) d26.d(vpVar.n());
    }

    @Override // o.a76
    /* renamed from: c */
    public Cache get() {
        return b(this.a);
    }
}
