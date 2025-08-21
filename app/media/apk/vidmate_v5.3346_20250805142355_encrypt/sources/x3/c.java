package x3;

import i4.j;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: RunnableDisposable.java */
/* loaded from: classes.dex */
public final class c extends AtomicReference<Runnable> implements b {
    public c(j.c.a aVar) {
        super(aVar);
    }

    @Override // x3.b
    public final void g() {
        Runnable andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            andSet.run();
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        boolean z5;
        StringBuilder c6 = c.b.c("RunnableDisposable(disposed=");
        if (get() == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        c6.append(z5);
        c6.append(", ");
        c6.append(get());
        c6.append(")");
        return c6.toString();
    }
}
