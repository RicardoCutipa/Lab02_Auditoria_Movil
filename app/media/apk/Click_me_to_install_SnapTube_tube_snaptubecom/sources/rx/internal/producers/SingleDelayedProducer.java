package rx.internal.producers;

import java.util.concurrent.atomic.AtomicInteger;
import o.b62;
import o.nr7;
import o.x46;
/* loaded from: classes5.dex */
public final class SingleDelayedProducer<T> extends AtomicInteger implements x46 {
    static final int HAS_REQUEST_HAS_VALUE = 3;
    static final int HAS_REQUEST_NO_VALUE = 2;
    static final int NO_REQUEST_HAS_VALUE = 1;
    static final int NO_REQUEST_NO_VALUE = 0;
    private static final long serialVersionUID = -2873467947112093874L;
    final nr7 child;
    T value;

    public SingleDelayedProducer(nr7 nr7Var) {
        this.child = nr7Var;
    }

    public static void a(nr7 nr7Var, Object obj) {
        if (nr7Var.isUnsubscribed()) {
            return;
        }
        try {
            nr7Var.onNext(obj);
            if (nr7Var.isUnsubscribed()) {
                return;
            }
            nr7Var.onCompleted();
        } catch (Throwable th) {
            b62.g(th, nr7Var, obj);
        }
    }

    @Override // o.x46
    public void request(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i == 0) {
                return;
            }
            do {
                int i2 = get();
                if (i2 != 0) {
                    if (i2 == 1 && compareAndSet(1, 3)) {
                        a(this.child, this.value);
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
            return;
        }
        throw new IllegalArgumentException("n >= 0 required");
    }

    public void setValue(T t) {
        do {
            int i = get();
            if (i == 0) {
                this.value = t;
            } else if (i == 2 && compareAndSet(2, 3)) {
                a(this.child, t);
                return;
            } else {
                return;
            }
        } while (!compareAndSet(0, 1));
    }
}
