package o;

import android.util.Log;
import com.mobiuspace.framework.launchconductor.Policy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public final class n04 extends Thread {
    public static final a e = new a(null);
    public static final TimeUnit f = TimeUnit.SECONDS;
    public static final int g = Runtime.getRuntime().availableProcessors();
    public final Policy a;
    public final long b;
    public final LinkedBlockingQueue c;
    public final ThreadPoolExecutor d;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ n04(Policy policy, long j, int i, nf1 nf1Var) {
        this(policy, (i & 2) != 0 ? 60L : j);
    }

    public final void a(jt3 jt3Var) {
        new Thread();
        jt3Var.a();
    }

    public final void b(jt3 jt3Var) {
        cr3.f(jt3Var, "job");
        if (isAlive()) {
            this.c.add(jt3Var);
        } else {
            a(jt3Var);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        while (true) {
            jt3 jt3Var = (jt3) this.c.poll(this.b, f);
            if (jt3Var == null || Thread.interrupted()) {
                break;
            }
            Log.d("LaunchStart-doInitQueue", "run " + jt3Var.b());
            this.d.execute(jt3Var.a());
        }
        a04.a.c(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n04(Policy policy, long j) {
        super(policy.name());
        cr3.f(policy, "policy");
        this.a = policy;
        this.b = j;
        this.c = new LinkedBlockingQueue();
        int i = g;
        TimeUnit timeUnit = f;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.d = new ThreadPoolExecutor(0, i, j, timeUnit, linkedBlockingQueue, new q04("launch-" + getName()));
    }
}
