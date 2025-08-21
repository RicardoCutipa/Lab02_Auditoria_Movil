package o;

import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes4.dex */
public class lk6 {
    public final long b;
    public boolean a = false;
    public long c = System.currentTimeMillis();
    public final cg0 d = new cg0(1, new LinkedBlockingQueue(1), 3000, "RestrictGivenPeriodExecutor");

    public lk6(long j) {
        this.b = j;
    }

    public void a() {
        this.a = true;
        this.d.shutdown();
    }
}
