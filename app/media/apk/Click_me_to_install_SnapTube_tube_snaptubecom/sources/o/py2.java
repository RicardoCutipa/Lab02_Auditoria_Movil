package o;
/* loaded from: classes4.dex */
public class py2 {
    public static py2 c;
    public long a;
    public long b;

    public static synchronized py2 a() {
        py2 py2Var;
        synchronized (py2.class) {
            try {
                if (c == null) {
                    c = new py2();
                }
                py2Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return py2Var;
    }

    public synchronized void b(long j) {
        try {
            if (this.b == 0) {
                this.b = pj7.a();
            }
            this.a += j;
        } catch (Throwable th) {
            throw th;
        }
    }
}
