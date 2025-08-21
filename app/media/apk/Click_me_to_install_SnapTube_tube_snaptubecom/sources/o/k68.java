package o;
/* loaded from: classes4.dex */
public class k68 {
    public static void a(String str) {
        b("http", String.class, str);
    }

    public static void b(String str, Class cls, Object obj) {
        try {
            a51.a().getClassLoader().loadClass("com.snaptube.premium.search.plugin.log.TraceContext").getDeclaredMethod(str, cls).invoke(null, obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void c(String str) {
        b("log", String.class, str);
    }
}
