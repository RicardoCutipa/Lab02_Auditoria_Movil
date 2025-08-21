package rx.internal.operators;

import java.util.concurrent.atomic.AtomicLong;
import o.nr7;
import o.x46;
import o.zz;
import rx.c;
/* loaded from: classes5.dex */
public final class OnSubscribeFromArray implements c.a {
    public final Object[] a;

    /* loaded from: classes5.dex */
    public static final class FromArrayProducer<T> extends AtomicLong implements x46 {
        private static final long serialVersionUID = 3534218984725836979L;
        final T[] array;
        final nr7 child;
        int index;

        public FromArrayProducer(nr7 nr7Var, T[] tArr) {
            this.child = nr7Var;
            this.array = tArr;
        }

        public void fastPath() {
            T[] tArr;
            nr7 nr7Var = this.child;
            for (T t : this.array) {
                if (nr7Var.isUnsubscribed()) {
                    return;
                }
                nr7Var.onNext(t);
            }
            if (nr7Var.isUnsubscribed()) {
                return;
            }
            nr7Var.onCompleted();
        }

        @Override // o.x46
        public void request(long j) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i >= 0) {
                if (j == Long.MAX_VALUE) {
                    if (zz.b(this, j) == 0) {
                        fastPath();
                        return;
                    }
                    return;
                } else if (i != 0 && zz.b(this, j) == 0) {
                    slowPath(j);
                    return;
                } else {
                    return;
                }
            }
            throw new IllegalArgumentException("n >= 0 required but it was " + j);
        }

        public void slowPath(long j) {
            nr7 nr7Var = this.child;
            T[] tArr = this.array;
            int length = tArr.length;
            int i = this.index;
            do {
                long j2 = 0;
                while (true) {
                    if (j != 0 && i != length) {
                        if (nr7Var.isUnsubscribed()) {
                            return;
                        }
                        nr7Var.onNext(tArr[i]);
                        i++;
                        if (i == length) {
                            if (!nr7Var.isUnsubscribed()) {
                                nr7Var.onCompleted();
                                return;
                            }
                            return;
                        }
                        j--;
                        j2--;
                    } else {
                        j = get() + j2;
                        if (j == 0) {
                            this.index = i;
                            j = addAndGet(j2);
                        }
                    }
                }
            } while (j != 0);
        }
    }

    public OnSubscribeFromArray(Object[] objArr) {
        this.a = objArr;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        nr7Var.setProducer(new FromArrayProducer(nr7Var, this.a));
    }
}
