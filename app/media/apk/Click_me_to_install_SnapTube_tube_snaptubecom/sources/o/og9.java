package o;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.cg9;
/* loaded from: classes2.dex */
public class og9 implements cg9.a {
    public final BlockingQueue a;
    public final ThreadPoolExecutor b;
    public final ArrayDeque c = new ArrayDeque();
    public cg9 d = null;

    public og9() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.a = linkedBlockingQueue;
        this.b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    @Override // o.cg9.a
    public void a(cg9 cg9Var) {
        this.d = null;
        b();
    }

    public final void b() {
        cg9 cg9Var = (cg9) this.c.poll();
        this.d = cg9Var;
        if (cg9Var != null) {
            cg9Var.b(this.b);
        }
    }

    public void c(cg9 cg9Var) {
        cg9Var.c(this);
        this.c.add(cg9Var);
        if (this.d == null) {
            b();
        }
    }
}
