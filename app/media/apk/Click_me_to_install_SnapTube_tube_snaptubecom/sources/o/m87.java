package o;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes2.dex */
public final class m87 {
    public static final m87 b = new m87();
    public static final Map a = new LinkedHashMap();

    public final Map a() {
        Map unmodifiableMap = Collections.unmodifiableMap(a);
        cr3.e(unmodifiableMap, "Collections.unmodifiableMap(propertyMap)");
        return unmodifiableMap;
    }

    public final void b(String str, Object obj) {
        cr3.f(str, "key");
        cr3.f(obj, "value");
        a.put(str, obj);
    }
}
