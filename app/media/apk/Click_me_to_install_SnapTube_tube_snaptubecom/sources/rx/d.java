package rx;

import java.util.concurrent.TimeUnit;
import o.fu6;
import o.qr7;
import o.v3;
/* loaded from: classes5.dex */
public abstract class d {

    /* loaded from: classes5.dex */
    public static abstract class a implements qr7 {
        public long a() {
            return System.currentTimeMillis();
        }

        public abstract qr7 b(v3 v3Var);

        public abstract qr7 c(v3 v3Var, long j, TimeUnit timeUnit);

        public qr7 d(v3 v3Var, long j, long j2, TimeUnit timeUnit) {
            return fu6.a(this, v3Var, j, j2, timeUnit, null);
        }
    }

    public abstract a a();

    public long b() {
        return System.currentTimeMillis();
    }
}
