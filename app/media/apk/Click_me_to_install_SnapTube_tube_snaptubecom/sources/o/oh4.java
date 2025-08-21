package o;

import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public final class oh4 {
    public static final oh4 a = new oh4();
    public static final Map b = new LinkedHashMap();

    public static final hc3 b(String str) {
        hc3 hc3Var;
        cr3.f(str, "name");
        Object obj = b.get(str);
        if (obj instanceof hc3) {
            hc3Var = (hc3) obj;
        } else {
            hc3Var = null;
        }
        if (hc3Var != null) {
            return hc3Var;
        }
        throw new IllegalArgumentException("Unknown manager:" + str);
    }

    public final boolean a(hc3 hc3Var) {
        cr3.f(hc3Var, "manager");
        Map map = b;
        String name = hc3Var.getName();
        Object obj = map.get(name);
        if (obj == null) {
            map.put(name, hc3Var);
            obj = hc3Var;
        }
        return cr3.a(obj, hc3Var);
    }
}
