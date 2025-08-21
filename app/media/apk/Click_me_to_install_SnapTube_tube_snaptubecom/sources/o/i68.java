package o;

import com.snaptube.taskManager.task.TaskTrace;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public class i68 {
    public static final Method a;
    public static final Method b;
    public static final Method c;
    public static final Method d;
    public static final Method e;

    static {
        Exception e2;
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5 = null;
        try {
            String str = TaskTrace.TYPE_EXCEPTION;
        } catch (Exception e3) {
            e = e3;
        }
        try {
            try {
                method2 = TaskTrace.class.getDeclaredMethod("begin", String.class);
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
                e2.printStackTrace();
                a = method2;
                b = method3;
                c = method;
                d = method4;
                e = method5;
            }
            try {
                method3 = TaskTrace.class.getDeclaredMethod("log", String.class, String[].class);
                try {
                } catch (Exception e6) {
                    e2 = e6;
                }
                try {
                    method = TaskTrace.class.getDeclaredMethod("error", String.class, Throwable.class);
                    try {
                        method4 = TaskTrace.class.getDeclaredMethod("reset", String.class);
                    } catch (Exception e7) {
                        e2 = e7;
                        method4 = null;
                    }
                } catch (Exception e8) {
                    e2 = e8;
                    method = null;
                    method4 = null;
                    e2.printStackTrace();
                    a = method2;
                    b = method3;
                    c = method;
                    d = method4;
                    e = method5;
                }
                try {
                    method5 = TaskTrace.class.getDeclaredMethod("recordLog", String.class);
                } catch (Exception e9) {
                    e2 = e9;
                    e2.printStackTrace();
                    a = method2;
                    b = method3;
                    c = method;
                    d = method4;
                    e = method5;
                }
            } catch (Exception e10) {
                e2 = e10;
                method = null;
                method3 = null;
                method4 = method3;
                e2.printStackTrace();
                a = method2;
                b = method3;
                c = method;
                d = method4;
                e = method5;
            }
        } catch (Exception e11) {
            e = e11;
            e2 = e;
            method = null;
            method2 = null;
            method3 = null;
            method4 = method3;
            e2.printStackTrace();
            a = method2;
            b = method3;
            c = method;
            d = method4;
            e = method5;
        }
        a = method2;
        b = method3;
        c = method;
        d = method4;
        e = method5;
    }

    public static void a(String str, Throwable th) {
        b(c, null, str, th);
    }

    public static Object b(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void c(String str) {
        b(e, null, str);
    }

    public static void d(String str) {
        b(d, null, str);
    }
}
