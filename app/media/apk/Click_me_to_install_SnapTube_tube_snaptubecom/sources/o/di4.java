package o;

import java.util.Collections;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
/* loaded from: classes5.dex */
public class di4 extends ci4 {
    public static Map b(Map map) {
        cr3.f(map, "builder");
        return ((MapBuilder) map).build();
    }

    public static Map c(int i) {
        return new MapBuilder(i);
    }

    public static int d(int i) {
        if (i >= 0) {
            if (i < 3) {
                return i + 1;
            }
            if (i < 1073741824) {
                return (int) ((i / 0.75f) + 1.0f);
            }
            return Integer.MAX_VALUE;
        }
        return i;
    }

    public static Map e(Pair pair) {
        cr3.f(pair, "pair");
        Map singletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        cr3.e(singletonMap, "singletonMap(...)");
        return singletonMap;
    }

    public static final Map f(Map map) {
        cr3.f(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        cr3.e(singletonMap, "with(...)");
        return singletonMap;
    }
}
