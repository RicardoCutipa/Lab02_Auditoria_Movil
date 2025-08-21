package o;

import com.snaptube.mixed_list.data.CacheControl;
/* loaded from: classes3.dex */
public class q34 implements p34 {
    public final p34 a;
    public final p34 b;

    public q34(p34 p34Var, p34 p34Var2) {
        this.b = p34Var2;
        this.a = p34Var;
    }

    @Override // o.p34
    public rx.c c(String str, int i, CacheControl cacheControl) {
        return this.a.c(str, i, cacheControl);
    }

    @Override // o.p34
    public rx.c d(String str, String str2, int i, boolean z, CacheControl cacheControl) {
        if (cacheControl == CacheControl.NO_CACHE) {
            return this.a.d(str, str2, i, z, cacheControl);
        }
        return rx.c.j(this.b.d(str, str2, i, z, cacheControl), this.a.d(str, str2, i, z, cacheControl)).D();
    }
}
