package o;
/* loaded from: classes5.dex */
public abstract class wm6 {
    public final String b(Object obj) {
        try {
            return c(obj);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return obj.getClass().getName() + ".errorRendering";
        } catch (Throwable th) {
            b62.e(th);
            return obj.getClass().getName() + ".errorRendering";
        }
    }

    public String c(Object obj) {
        return null;
    }

    public void a(Throwable th) {
    }
}
