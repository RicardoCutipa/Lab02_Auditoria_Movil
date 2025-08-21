package o;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.vf9;
/* loaded from: classes2.dex */
public class jg9 implements vf9.a {
    public final BlockingQueue a;
    public final ThreadPoolExecutor b;
    public final ArrayDeque c = new ArrayDeque();
    public vf9 d = null;

    public jg9() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.a = linkedBlockingQueue;
        this.b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    @Override // o.vf9.a
    public void a(vf9 vf9Var) {
        this.d = null;
        b();
    }

    public final void b() {
        vf9 vf9Var = (vf9) this.c.poll();
        this.d = vf9Var;
        if (vf9Var != null) {
            vf9Var.b(this.b);
        }
    }

    public void c(vf9 vf9Var) {
        vf9Var.c(this);
        this.c.add(vf9Var);
        if (this.d == null) {
            b();
        }
    }
}
