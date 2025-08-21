package o;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class xw5 {
    public final Class d;
    public final Object e;
    public final Map f;

    public xw5(Class cls, Object obj, Map map) {
        this.d = cls;
        this.e = obj;
        this.f = map;
    }

    public static void e(Map map, String str, Class... clsArr) {
        List list;
        if (clsArr.length > 0) {
            list = Arrays.asList(clsArr);
        } else {
            list = null;
        }
        map.put(str, list);
    }

    public static Map g(Class cls, Map map) {
        Method method;
        HashMap hashMap = new HashMap();
        if (cls != null && map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String substring = str.substring(0, str.indexOf("#"));
                if (entry.getValue() == null) {
                    method = cls.getMethod(substring, null);
                } else {
                    method = cls.getMethod(substring, (Class[]) ((List) entry.getValue()).toArray());
                }
                hashMap.put(str, method);
            }
        }
        return hashMap;
    }

    public Object f(String str, Class cls, Object obj, Object... objArr) {
        Map map = this.f;
        if (map == null) {
            return obj;
        }
        if (this.e == null) {
            return obj;
        }
        Method method = (Method) map.get(str);
        if (method != null) {
            Object invoke = method.invoke(this.e, objArr);
            if (invoke == null) {
                return obj;
            }
            if (cls.isAssignableFrom(invoke.getClass())) {
                return invoke;
            }
            throw new UnsupportedClassVersionError("class is not assignable from " + invoke.getClass().getName() + " to " + cls.getName());
        }
        throw new NoSuchMethodException("method not found: " + str);
    }
}
