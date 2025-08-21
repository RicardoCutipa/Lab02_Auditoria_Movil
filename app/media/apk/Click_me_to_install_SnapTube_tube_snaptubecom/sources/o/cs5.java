package o;

import com.snaptube.player.log.PlayTrace;
import java.lang.reflect.Method;
/* loaded from: classes3.dex */
public class cs5 {
    public static final Method a;
    public static final Method b;
    public static final Method c;
    public static final Method d;
    public static final Method e;
    public static final Method f;

    static {
        Exception e2;
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6 = null;
        try {
            String str = PlayTrace.TYPE_EXCEPTION;
        } catch (Exception e3) {
            e = e3;
        }
        try {
            try {
                method2 = PlayTrace.class.getDeclaredMethod("begin", String.class);
                try {
                } catch (Exception e4) {
                    e2 = e4;
                }
            } catch (Exception e5) {
                e2 = e5;
                method = null;
                method2 = null;
                method3 = null;
                method4 = method3;
                method5 = method4;
                e2.printStackTrace();
                a = method2;
                b = method3;
                c = method4;
                d = method;
                e = method5;
                f = method6;
            }
            try {
                method3 = PlayTrace.class.getDeclaredMethod("mapUrl", String.class, String.class);
                try {
                    try {
                        method4 = PlayTrace.class.getDeclaredMethod("log", String.class, String[].class);
                        try {
                        } catch (Exception e6) {
                            e2 = e6;
                        }
                    } catch (Exception e7) {
                        e2 = e7;
                        method = null;
                        method4 = null;
                        method5 = method4;
                        e2.printStackTrace();
                        a = method2;
                        b = method3;
                        c = method4;
                        d = method;
                        e = method5;
                        f = method6;
                    }
                    try {
                        method = PlayTrace.class.getDeclaredMethod("error", String.class, Throwable.class);
                        try {
                            method5 = PlayTrace.class.getDeclaredMethod("reset", String.class);
                        } catch (Exception e8) {
                            e2 = e8;
                            method5 = null;
                        }
                    } catch (Exception e9) {
                        e2 = e9;
                        method = null;
                        method5 = null;
                        e2.printStackTrace();
                        a = method2;
                        b = method3;
                        c = method4;
                        d = method;
                        e = method5;
                        f = method6;
                    }
                } catch (Exception e10) {
                    e2 = e10;
                }
            } catch (Exception e11) {
                e2 = e11;
                method = null;
                method3 = null;
                method4 = method3;
                method5 = method4;
                e2.printStackTrace();
                a = method2;
                b = method3;
                c = method4;
                d = method;
                e = method5;
                f = method6;
            }
        } catch (Exception e12) {
            e = e12;
            e2 = e;
            method = null;
            method2 = null;
            method3 = null;
            method4 = method3;
            method5 = method4;
            e2.printStackTrace();
            a = method2;
            b = method3;
            c = method4;
            d = method;
            e = method5;
            f = method6;
        }
        try {
            method6 = PlayTrace.class.getDeclaredMethod("recordLog", String.class);
        } catch (Exception e13) {
            e2 = e13;
            e2.printStackTrace();
            a = method2;
            b = method3;
            c = method4;
            d = method;
            e = method5;
            f = method6;
        }
        a = method2;
        b = method3;
        c = method4;
        d = method;
        e = method5;
        f = method6;
    }

    public static void a(String str) {
        c(a, null, str);
    }

    public static void b(String str, Throwable th) {
        c(d, null, str, th);
    }

    public static Object c(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void d(String str, String... strArr) {
        c(c, null, str, strArr);
    }

    public static void e(String str, String str2) {
        c(b, null, str, str2);
    }

    public static void f(String str) {
        c(f, null, str);
    }

    public static void g(String str) {
        c(e, null, str);
    }
}
