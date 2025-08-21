package o;
/* loaded from: classes2.dex */
public class z18 {
    public static Throwable a(Throwable th) {
        while (th != null && th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }
}
