package o;

import com.snaptube.util.ProductionEnv;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes4.dex */
public class wh4 {
    public Map a;

    public wh4(Map map) {
        if (map == null) {
            this.a = Collections.EMPTY_MAP;
        } else {
            this.a = map;
        }
    }

    public static Object a(Map map, String str, Class cls, Object obj) {
        Object obj2;
        if (map != null && (obj2 = map.get(str)) != null) {
            if (obj2.getClass() == cls) {
                return obj2;
            }
            ProductionEnv.d("MapHelper", String.format("get require class with %s, but get class %s", cls.getName(), obj2.getClass().getName()));
        }
        return obj;
    }

    public Boolean b(String str, Boolean bool) {
        return (Boolean) a(this.a, str, Boolean.class, bool);
    }

    public Object c(String str) {
        return this.a.get(str);
    }

    public String d(String str, String str2) {
        return (String) a(this.a, str, String.class, str2);
    }
}
