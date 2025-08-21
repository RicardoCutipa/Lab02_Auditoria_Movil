package o;

import com.snaptube.dataadapter.youtube.HttpException;
/* loaded from: classes3.dex */
public final class w63 {
    public static final w63 a = new w63();

    public static final boolean b(Throwable th) {
        if (c(th) == 401) {
            return true;
        }
        return false;
    }

    public static final int c(Throwable th) {
        while (th != null) {
            if (th instanceof HttpException) {
                return ((HttpException) th).getStatusCode();
            }
            if (cr3.a(th.getClass().getName(), "com.snaptube.dataadapter.youtube.HttpException")) {
                return a.a(th);
            }
            th = th.getCause();
        }
        return -1;
    }

    public final int a(Object obj) {
        try {
            Object i = ne6.n(obj).b("getStatusCode").i();
            cr3.e(i, "on(obj)\n        .call(\"g…atusCode\")\n        .get()");
            return ((Number) i).intValue();
        } catch (Exception unused) {
            return -1;
        }
    }
}
