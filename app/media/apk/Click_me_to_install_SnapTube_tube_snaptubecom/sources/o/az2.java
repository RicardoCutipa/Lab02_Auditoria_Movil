package o;

import java.util.Map;
import kotlin.Pair;
import o.nh7;
/* loaded from: classes4.dex */
public final class az2 {
    public static final az2 a = new az2();
    public static final Map b;

    static {
        String d = nh7.c.h.d();
        Boolean bool = Boolean.FALSE;
        b = kotlin.collections.d.j(ca8.a(d, new Pair(bool, bool)), ca8.a(nh7.b.h.d(), new Pair(bool, bool)), ca8.a(nh7.d.h.d(), new Pair(bool, bool)), ca8.a("google", new Pair(bool, bool)));
    }

    public static final Map a() {
        return b;
    }

    public static final boolean b(String str) {
        if (str != null && wq7.w(str, "google", false, 2, null)) {
            return true;
        }
        if (str != null && wq7.w(str, nh7.c.h.d(), false, 2, null)) {
            return true;
        }
        if (str != null && wq7.w(str, nh7.b.h.d(), false, 2, null)) {
            return true;
        }
        if (str != null && wq7.w(str, nh7.d.h.d(), false, 2, null)) {
            return true;
        }
        return false;
    }
}
