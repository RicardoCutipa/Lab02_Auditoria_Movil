package o;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import rx.internal.util.UtilityFunctions;
/* loaded from: classes5.dex */
public abstract class zz {
    public static long a(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static long b(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j2, a(j2, j)));
        return j2;
    }

    public static long c(long j, long j2) {
        long j3 = j * j2;
        if (((j | j2) >>> 31) != 0 && j2 != 0 && j3 / j2 != j) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static void d(AtomicLong atomicLong, Queue queue, nr7 nr7Var) {
        e(atomicLong, queue, nr7Var, UtilityFunctions.b());
    }

    public static void e(AtomicLong atomicLong, Queue queue, nr7 nr7Var, pu2 pu2Var) {
        long j;
        do {
            j = atomicLong.get();
            if ((j & Long.MIN_VALUE) != 0) {
                return;
            }
        } while (!atomicLong.compareAndSet(j, Long.MIN_VALUE | j));
        if (j != 0) {
            f(atomicLong, queue, nr7Var, pu2Var);
        }
    }

    public static void f(AtomicLong atomicLong, Queue queue, nr7 nr7Var, pu2 pu2Var) {
        long j = atomicLong.get();
        if (j == Long.MAX_VALUE) {
            while (!nr7Var.isUnsubscribed()) {
                Object poll = queue.poll();
                if (poll == null) {
                    nr7Var.onCompleted();
                    return;
                }
                nr7Var.onNext(pu2Var.call(poll));
            }
            return;
        }
        do {
            long j2 = Long.MIN_VALUE;
            while (true) {
                int i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                if (i != 0) {
                    if (nr7Var.isUnsubscribed()) {
                        return;
                    }
                    Object poll2 = queue.poll();
                    if (poll2 == null) {
                        nr7Var.onCompleted();
                        return;
                    } else {
                        nr7Var.onNext(pu2Var.call(poll2));
                        j2++;
                    }
                } else {
                    if (i == 0) {
                        if (nr7Var.isUnsubscribed()) {
                            return;
                        }
                        if (queue.isEmpty()) {
                            nr7Var.onCompleted();
                            return;
                        }
                    }
                    j = atomicLong.get();
                    if (j == j2) {
                        j = atomicLong.addAndGet(-(j2 & Long.MAX_VALUE));
                    }
                }
            }
        } while (j != Long.MIN_VALUE);
    }

    public static boolean g(AtomicLong atomicLong, long j, Queue queue, nr7 nr7Var) {
        return h(atomicLong, j, queue, nr7Var, UtilityFunctions.b());
    }

    public static boolean h(AtomicLong atomicLong, long j, Queue queue, nr7 nr7Var, pu2 pu2Var) {
        long j2;
        long j3;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i == 0) {
                if ((atomicLong.get() & Long.MIN_VALUE) == 0) {
                    return true;
                }
                return false;
            }
            while (true) {
                j2 = atomicLong.get();
                j3 = j2 & Long.MIN_VALUE;
                if (atomicLong.compareAndSet(j2, a(Long.MAX_VALUE & j2, j) | j3)) {
                    break;
                }
            }
            if (j2 == Long.MIN_VALUE) {
                f(atomicLong, queue, nr7Var, pu2Var);
                return false;
            } else if (j3 == 0) {
                return true;
            } else {
                return false;
            }
        }
        throw new IllegalArgumentException("n >= 0 required but it was " + j);
    }

    public static long i(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                throw new IllegalStateException("More produced than requested: " + j3);
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    public static boolean j(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (i != 0) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("n >= 0 required but it was " + j);
    }
}
