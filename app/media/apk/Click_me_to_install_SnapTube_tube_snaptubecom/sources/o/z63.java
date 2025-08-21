package o;

import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class z63 extends xw5 implements hb3 {
    public z63(Class cls, Object obj, Map map) {
        super(cls, obj, map);
    }

    private static Map h() {
        HashMap hashMap = new HashMap();
        xw5.e(hashMap, "requestString#", String.class);
        return hashMap;
    }

    public static hb3 i() {
        ClassLoader contextClassLoader = PluginContextUtil.getContextClassLoader();
        if (contextClassLoader == null) {
            return hb3.b;
        }
        hb3 j = j(contextClassLoader);
        if (j == null) {
            return hb3.b;
        }
        return j;
    }

    public static hb3 j(ClassLoader classLoader) {
        try {
            return k(classLoader.loadClass("com.snaptube.premium.extractor.http.ExtractorHttpExecutorInvoke").newInstance());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static hb3 k(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new z63(cls, obj, xw5.g(cls, h()));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // o.hb3
    public boolean b() {
        return true;
    }

    @Override // o.hb3
    public Map c(String str) {
        try {
            return (Map) f("requestString#", Map.class, null, str);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            if (e instanceof InvocationTargetException) {
                throw new IOException("requestString invokeMethod error ", ((InvocationTargetException) e).getTargetException());
            }
            throw new IOException("requestString invokeMethod error ", e);
        }
    }
}
