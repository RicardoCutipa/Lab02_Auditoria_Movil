package o;

import com.snaptube.mixed_list.data.CacheControl;
/* loaded from: classes3.dex */
public class wj0 implements p34 {
    public final p34[] a;

    public wj0(p34... p34VarArr) {
        this.a = p34VarArr;
    }

    @Override // o.p34
    public rx.c c(String str, int i, CacheControl cacheControl) {
        for (p34 p34Var : this.a) {
            rx.c c = p34Var.c(str, i, cacheControl);
            if (c != null) {
                return c;
            }
        }
        return null;
    }

    @Override // o.p34
    public rx.c d(String str, String str2, int i, boolean z, CacheControl cacheControl) {
        for (p34 p34Var : this.a) {
            rx.c d = p34Var.d(str, str2, i, z, cacheControl);
            if (d != null) {
                return d;
            }
        }
        return null;
    }
}
