package o;

import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class tz extends xw5 implements a93 {
    public tz(Class cls, Object obj, Map map) {
        super(cls, obj, map);
    }

    public static Map h() {
        HashMap hashMap = new HashMap();
        xw5.e(hashMap, "loadUrl#", String.class);
        xw5.e(hashMap, "getWebView#", new Class[0]);
        return hashMap;
    }

    public static tz i(ClassLoader classLoader) {
        try {
            try {
                return j(classLoader.loadClass("com.snaptube.premium.extractor.backgroundweb.BackgroundWebExtraInvoke").newInstance());
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    public static tz j(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new tz(cls, obj, xw5.g(cls, h()));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static a93 k() {
        ClassLoader contextClassLoader = PluginContextUtil.getContextClassLoader();
        if (contextClassLoader == null) {
            return a93.a;
        }
        tz i = i(contextClassLoader);
        if (i == null) {
            return a93.a;
        }
        return i;
    }

    @Override // o.a93
    public boolean d(String str) {
        try {
            return ((Boolean) f("loadUrl#", Boolean.class, null, str)).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }
}
