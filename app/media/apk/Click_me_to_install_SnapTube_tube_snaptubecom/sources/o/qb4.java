package o;

import com.snaptube.DataSourceMonitor;
import com.snaptube.mixed_list.data.CacheControl;
/* loaded from: classes3.dex */
public final class qb4 implements p34 {
    public final p34 a;

    public qb4(p34 p34Var) {
        cr3.f(p34Var, "mReal");
        this.a = p34Var;
    }

    @Override // o.p34
    public rx.c c(String str, int i, CacheControl cacheControl) {
        return this.a.c(str, i, cacheControl);
    }

    @Override // o.p34
    public rx.c d(String str, String str2, int i, boolean z, CacheControl cacheControl) {
        rx.c d = this.a.d(str, str2, i, z, cacheControl);
        if (d != null) {
            return d.g(DataSourceMonitor.a.h(str, str2, i, z, cacheControl));
        }
        return null;
    }
}
