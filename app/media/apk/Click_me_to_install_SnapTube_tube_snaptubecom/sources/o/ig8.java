package o;

import androidx.lifecycle.LiveData;
import kotlin.Pair;
/* loaded from: classes4.dex */
public final class ig8 {
    public static final ig8 a = new ig8();
    public static final cz4 b;
    public static final LiveData c;

    static {
        cz4 cz4Var = new cz4();
        b = cz4Var;
        c = cz4Var;
    }

    public final LiveData a() {
        return c;
    }

    public final void b(String str, String str2) {
        cr3.f(str, "referer");
        cr3.f(str2, "redirectedUrl");
        b.m(new Pair(str, str2));
    }
}
