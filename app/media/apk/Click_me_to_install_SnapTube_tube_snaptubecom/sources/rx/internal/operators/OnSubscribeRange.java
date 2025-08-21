package rx.internal.operators;

import java.util.concurrent.atomic.AtomicLong;
import o.nr7;
import o.x46;
import o.zz;
import rx.c;
/* loaded from: classes5.dex */
public final class OnSubscribeRange implements c.a {
    public final int a;
    public final int b;

    /* loaded from: classes5.dex */
    public static final class RangeProducer extends AtomicLong implements x46 {
        private static final long serialVersionUID = 4114392207069098388L;
        private final nr7 childSubscriber;
        private long currentIndex;
        private final int endOfRange;

        public RangeProducer(nr7 nr7Var, int i, int i2) {
            this.childSubscriber = nr7Var;
            this.currentIndex = i;
            this.endOfRange = i2;
        }

        public void fastPath() {
            long j = this.endOfRange + 1;
            nr7 nr7Var = this.childSubscriber;
            for (long j2 = this.currentIndex; j2 != j; j2++) {
                if (nr7Var.isUnsubscribed()) {
                    return;
                }
                nr7Var.onNext(Integer.valueOf((int) j2));
            }
            if (!nr7Var.isUnsubscribed()) {
                nr7Var.onCompleted();
            }
        }

        @Override // o.x46
        public void request(long j) {
            if (get() == Long.MAX_VALUE) {
                return;
            }
            if (j == Long.MAX_VALUE && compareAndSet(0L, Long.MAX_VALUE)) {
                fastPath();
            } else if (j > 0 && zz.b(this, j) == 0) {
                slowPath(j);
            }
        }

        public void slowPath(long j) {
            long j2 = this.endOfRange + 1;
            long j3 = this.currentIndex;
            nr7 nr7Var = this.childSubscriber;
            do {
                long j4 = 0;
                while (true) {
                    if (j4 != j && j3 != j2) {
                        if (nr7Var.isUnsubscribed()) {
                            return;
                        }
                        nr7Var.onNext(Integer.valueOf((int) j3));
                        j3++;
                        j4++;
                    } else if (nr7Var.isUnsubscribed()) {
                        return;
                    } else {
                        if (j3 == j2) {
                            nr7Var.onCompleted();
                            return;
                        }
                        j = get();
                        if (j == j4) {
                            this.currentIndex = j3;
                            j = addAndGet(-j4);
                        }
                    }
                }
            } while (j != 0);
        }
    }

    public OnSubscribeRange(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        nr7Var.setProducer(new RangeProducer(nr7Var, this.a, this.b));
    }
}
