package o;

import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes5.dex */
public abstract class b13 {
    public static void a(mr7 mr7Var, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable terminate = atomicThrowable.terminate();
            if (terminate != null) {
                mr7Var.onError(terminate);
            } else {
                mr7Var.onComplete();
            }
        }
    }

    public static void b(mr7 mr7Var, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicThrowable.addThrowable(th)) {
            if (atomicInteger.getAndIncrement() == 0) {
                mr7Var.onError(atomicThrowable.terminate());
                return;
            }
            return;
        }
        bn6.p(th);
    }

    public static void c(mr7 mr7Var, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            mr7Var.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable terminate = atomicThrowable.terminate();
                if (terminate != null) {
                    mr7Var.onError(terminate);
                } else {
                    mr7Var.onComplete();
                }
            }
        }
    }
}
