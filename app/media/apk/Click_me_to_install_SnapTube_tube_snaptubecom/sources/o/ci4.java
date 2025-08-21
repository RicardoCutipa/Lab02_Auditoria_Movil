package o;

import java.util.Map;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public class ci4 {
    public static final Object a(Map map, Object obj) {
        cr3.f(map, "<this>");
        if (map instanceof ai4) {
            return ((ai4) map).c(obj);
        }
        Object obj2 = map.get(obj);
        if (obj2 == null && !map.containsKey(obj)) {
            throw new NoSuchElementException("Key " + obj + " is missing in the map.");
        }
        return obj2;
    }
}
