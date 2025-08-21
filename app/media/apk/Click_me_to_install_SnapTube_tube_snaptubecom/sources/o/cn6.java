package o;

import java.util.concurrent.ThreadFactory;
import rx.internal.util.RxThreadFactory;
/* loaded from: classes5.dex */
public class cn6 {
    public static final cn6 a = new cn6();

    public static rx.d a() {
        return b(new RxThreadFactory("RxComputationScheduler-"));
    }

    public static rx.d b(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new g52(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    public static rx.d c() {
        return d(new RxThreadFactory("RxIoScheduler-"));
    }

    public static rx.d d(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new eg0(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    public static rx.d e() {
        return f(new RxThreadFactory("RxNewThreadScheduler-"));
    }

    public static rx.d f(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new n45(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    public static cn6 h() {
        return a;
    }

    public rx.d g() {
        return null;
    }

    public rx.d i() {
        return null;
    }

    public rx.d j() {
        return null;
    }

    public v3 k(v3 v3Var) {
        return v3Var;
    }
}
