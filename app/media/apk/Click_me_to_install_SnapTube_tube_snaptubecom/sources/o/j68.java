package o;

import java.lang.reflect.Method;
/* loaded from: classes3.dex */
public class j68 {
    public static final Method a;
    public static final Method b;
    public static final Method c;
    public static final Method d;
    public static final Method e;
    public static final Method f;
    public static final Method g;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7 = null;
        try {
            Class<?> loadClass = ax5.a().getClassLoader().loadClass("com.snaptube.premium.extractor.TraceContext");
            try {
                method3 = loadClass.getDeclaredMethod("begin", Boolean.TYPE);
                try {
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                method = null;
                method2 = null;
                method3 = null;
                method4 = null;
                method5 = method4;
                method6 = method5;
                e.printStackTrace();
                a = method3;
                b = method4;
                c = method5;
                d = method;
                e = method2;
                f = method6;
                g = method7;
            }
            try {
                method4 = loadClass.getDeclaredMethod("log", String[].class);
                try {
                    try {
                        method5 = loadClass.getDeclaredMethod("http", String.class, String.class, String.class, String.class);
                        try {
                        } catch (Exception e4) {
                            e = e4;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        method = null;
                        method2 = null;
                        method5 = null;
                        method6 = method5;
                        e.printStackTrace();
                        a = method3;
                        b = method4;
                        c = method5;
                        d = method;
                        e = method2;
                        f = method6;
                        g = method7;
                    }
                    try {
                        method = loadClass.getDeclaredMethod("error", Throwable.class);
                    } catch (Exception e6) {
                        e = e6;
                        method = null;
                        method2 = null;
                        method6 = method2;
                        e.printStackTrace();
                        a = method3;
                        b = method4;
                        c = method5;
                        d = method;
                        e = method2;
                        f = method6;
                        g = method7;
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (Exception e8) {
                e = e8;
                method = null;
                method2 = null;
                method4 = null;
                method5 = method4;
                method6 = method5;
                e.printStackTrace();
                a = method3;
                b = method4;
                c = method5;
                d = method;
                e = method2;
                f = method6;
                g = method7;
            }
            try {
                method2 = loadClass.getDeclaredMethod("save", null);
                try {
                    method6 = loadClass.getDeclaredMethod("restore", null);
                } catch (Exception e9) {
                    e = e9;
                    method6 = null;
                }
                try {
                    method7 = loadClass.getDeclaredMethod("getItems", null);
                } catch (Exception e10) {
                    e = e10;
                    e.printStackTrace();
                    a = method3;
                    b = method4;
                    c = method5;
                    d = method;
                    e = method2;
                    f = method6;
                    g = method7;
                }
            } catch (Exception e11) {
                e = e11;
                method2 = null;
                method6 = method2;
                e.printStackTrace();
                a = method3;
                b = method4;
                c = method5;
                d = method;
                e = method2;
                f = method6;
                g = method7;
            }
        } catch (Exception e12) {
            e = e12;
        }
        a = method3;
        b = method4;
        c = method5;
        d = method;
        e = method2;
        f = method6;
        g = method7;
    }

    public static void a(String str, String str2, String str3, String str4) {
        b(c, null, str, str2, str3, str4);
    }

    public static Object b(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void c(String... strArr) {
        b(b, null, strArr);
    }
}
