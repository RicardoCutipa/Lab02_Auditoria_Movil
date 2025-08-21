package o;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class zi1 {
    public static final String d = gb4.f("DelayedWorkTracker");
    public final sz2 a;
    public final lm6 b;
    public final Map c = new HashMap();

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ p59 a;

        public a(p59 p59Var) {
            this.a = p59Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            gb4.c().a(zi1.d, String.format("Scheduling work %s", this.a.a), new Throwable[0]);
            zi1.this.a.a(this.a);
        }
    }

    public zi1(sz2 sz2Var, lm6 lm6Var) {
        this.a = sz2Var;
        this.b = lm6Var;
    }

    public void a(p59 p59Var) {
        Runnable runnable = (Runnable) this.c.remove(p59Var.a);
        if (runnable != null) {
            this.b.a(runnable);
        }
        a aVar = new a(p59Var);
        this.c.put(p59Var.a, aVar);
        long currentTimeMillis = System.currentTimeMillis();
        this.b.b(p59Var.a() - currentTimeMillis, aVar);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.c.remove(str);
        if (runnable != null) {
            this.b.a(runnable);
        }
    }
}
