package o;

import com.snaptube.mixed_list.data.CacheControl;
/* loaded from: classes3.dex */
public abstract class dg6 implements p34 {
    public final dl a;

    public dg6(dl dlVar) {
        this.a = dlVar;
    }

    @Override // o.p34
    public rx.c c(String str, int i, CacheControl cacheControl) {
        return this.a.a(str, i, e(cacheControl));
    }

    @Override // o.p34
    public rx.c d(String str, String str2, int i, boolean z, CacheControl cacheControl) {
        return this.a.b(str, str2, i, z, e(cacheControl));
    }

    public final String e(CacheControl cacheControl) {
        if (cacheControl == CacheControl.NO_CACHE) {
            return "no-cache";
        }
        if (cacheControl == CacheControl.FORCE_CACHE) {
            return "max-stale=2147483647, only-if-cached";
        }
        return null;
    }
}
