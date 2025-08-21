package rx.internal.producers;

import java.util.concurrent.atomic.AtomicBoolean;
import o.b62;
import o.nr7;
import o.x46;
/* loaded from: classes5.dex */
public final class SingleProducer<T> extends AtomicBoolean implements x46 {
    private static final long serialVersionUID = -3353584923995471404L;
    final nr7 child;
    final T value;

    public SingleProducer(nr7 nr7Var, T t) {
        this.child = nr7Var;
        this.value = t;
    }

    @Override // o.x46
    public void request(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i != 0 && compareAndSet(false, true)) {
                nr7 nr7Var = this.child;
                if (nr7Var.isUnsubscribed()) {
                    return;
                }
                T t = this.value;
                try {
                    nr7Var.onNext(t);
                    if (nr7Var.isUnsubscribed()) {
                        return;
                    }
                    nr7Var.onCompleted();
                    return;
                } catch (Throwable th) {
                    b62.g(th, nr7Var, t);
                    return;
                }
            }
            return;
        }
        throw new IllegalArgumentException("n >= 0 required");
    }
}
