package o;
/* loaded from: classes4.dex */
public class x18 {
    public static Throwable a(Throwable th) {
        while (th != null && th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }
}
