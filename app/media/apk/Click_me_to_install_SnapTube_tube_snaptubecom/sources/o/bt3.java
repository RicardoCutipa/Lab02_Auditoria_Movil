package o;

import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
import java.lang.reflect.Method;
/* loaded from: classes3.dex */
public class bt3 implements mb3 {
    public static Method a;
    public static Method b;

    static {
        e();
    }

    public static void c(String str) {
        ClassLoader contextClassLoader = PluginContextUtil.getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                Class<?> loadClass = contextClassLoader.loadClass("org.mozilla.javascript.Context");
                Object f = wb2.f(loadClass, "enter", new Object[0]);
                wb2.b(f, "setOptimizationLevel", -1);
                wb2.b(f, "compileString", str, "", 1, null);
                wb2.f(loadClass, "exit", new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
                throw e;
            }
        }
    }

    public static String d(String str, String str2, String... strArr) {
        ClassLoader contextClassLoader = PluginContextUtil.getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                Class<?> loadClass = contextClassLoader.loadClass("org.mozilla.javascript.Context");
                Object f = wb2.f(loadClass, "enter", new Object[0]);
                wb2.b(f, "setOptimizationLevel", -1);
                Object b2 = wb2.b(f, "initSafeStandardObjects", new Object[0]);
                wb2.c(f, b2, str, str2, 1, null);
                String obj = wb2.d(wb2.e(b2, str2, b2), f, b2, b2, strArr).toString();
                wb2.f(loadClass, "exit", new Object[0]);
                return obj;
            } catch (Exception e) {
                e.printStackTrace();
                throw e;
            }
        }
        return null;
    }

    public static void e() {
        ClassLoader contextClassLoader = PluginContextUtil.getContextClassLoader();
        if (contextClassLoader == null) {
            return;
        }
        try {
            Class<?> loadClass = contextClassLoader.loadClass("com.snaptubeapp.videoextractor.jsbridge.JavaScriptEnvironment");
            a = loadClass.getMethod("run", String.class, String.class, String[].class);
            b = loadClass.getMethod("compileOrThrow", String.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // o.mb3
    public String a(String str, String str2, String... strArr) {
        Method method = a;
        if (method != null) {
            return (String) method.invoke(null, str, str2, strArr);
        }
        return d(str, str2, strArr);
    }

    @Override // o.mb3
    public void b(String str) {
        Method method = b;
        if (method != null) {
            method.invoke(null, str);
        } else {
            c(str);
        }
    }
}
