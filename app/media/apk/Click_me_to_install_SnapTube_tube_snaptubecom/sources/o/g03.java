package o;

import java.io.StringReader;
import java.lang.reflect.Type;
/* loaded from: classes4.dex */
public class g03 {
    public static b03 a = new b03();

    public static Object a(String str, Class cls) {
        return c(a, str, cls);
    }

    public static Object b(String str, Type type) {
        return d(a, str, type);
    }

    public static Object c(b03 b03Var, String str, Class cls) {
        return b03Var.h(new fc6(new StringReader(str)), cls);
    }

    public static Object d(b03 b03Var, String str, Type type) {
        return b03Var.i(new fc6(new StringReader(str)), type);
    }

    public static String e(Object obj) {
        return a.x(obj);
    }
}
