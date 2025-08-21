package o;

import java.util.Map;
/* loaded from: classes3.dex */
public abstract class xh4 {
    public static final void a(Map map, String str, Object obj) {
        cr3.f(str, "key");
        if (!ma8.m(map)) {
            map = null;
        }
        if (map != null) {
            map.put(str, obj);
        }
    }
}
