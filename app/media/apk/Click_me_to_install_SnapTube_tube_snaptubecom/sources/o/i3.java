package o;

import androidx.paging.AccessorState;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes.dex */
public final class i3 {
    public final ReentrantLock a = new ReentrantLock();
    public final hz4 b = en7.a(d54.d.a());
    public final AccessorState c = new AccessorState();

    public final dn7 a() {
        return this.b;
    }

    public final Object b(vu2 vu2Var) {
        cr3.f(vu2Var, "block");
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            Object invoke = vu2Var.invoke(this.c);
            this.b.setValue(this.c.d());
            return invoke;
        } finally {
            reentrantLock.unlock();
        }
    }
}
