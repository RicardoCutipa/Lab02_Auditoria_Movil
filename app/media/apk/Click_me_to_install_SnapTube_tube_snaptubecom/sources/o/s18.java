package o;
/* loaded from: classes3.dex */
public abstract class s18 {
    public static final Throwable a(Throwable th, Throwable th2) {
        cr3.f(th2, "throwable");
        if (th == null) {
            return th2;
        }
        while (th.getCause() != null) {
            th = th.getCause();
            cr3.c(th);
        }
        th.initCause(th2);
        return th;
    }

    public static final String b(Throwable th) {
        if (th == null) {
            return "";
        }
        String simpleName = th.getClass().getSimpleName();
        String message = th.getMessage();
        return simpleName + ": " + message;
    }
}
