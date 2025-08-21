package o;

import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes.dex */
public final class fn1 {
    public boolean b;
    public boolean c;
    public boolean a = true;
    public final Queue d = new ArrayDeque();

    public static final void d(fn1 fn1Var, Runnable runnable) {
        cr3.f(fn1Var, "this$0");
        cr3.f(runnable, "$runnable");
        fn1Var.f(runnable);
    }

    public final boolean b() {
        if (!this.b && this.a) {
            return false;
        }
        return true;
    }

    public final void c(CoroutineContext coroutineContext, final Runnable runnable) {
        cr3.f(coroutineContext, "context");
        cr3.f(runnable, "runnable");
        fh4 q0 = nn1.c().q0();
        if (!q0.n0(coroutineContext) && !b()) {
            f(runnable);
        } else {
            q0.e0(coroutineContext, new Runnable() { // from class: o.en1
                @Override // java.lang.Runnable
                public final void run() {
                    fn1.d(fn1.this, runnable);
                }
            });
        }
    }

    public final void e() {
        if (this.c) {
            return;
        }
        try {
            this.c = true;
            while ((!this.d.isEmpty()) && b()) {
                Runnable runnable = (Runnable) this.d.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
        } finally {
            this.c = false;
        }
    }

    public final void f(Runnable runnable) {
        if (this.d.offer(runnable)) {
            e();
            return;
        }
        throw new IllegalStateException("cannot enqueue any more runnables".toString());
    }

    public final void g() {
        this.b = true;
        e();
    }

    public final void h() {
        this.a = true;
    }

    public final void i() {
        if (!this.a) {
            return;
        }
        if (!this.b) {
            this.a = false;
            e();
            return;
        }
        throw new IllegalStateException("Cannot resume a finished dispatcher".toString());
    }
}
