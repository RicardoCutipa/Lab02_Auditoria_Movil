package rx.internal.operators;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import o.b62;
import o.nr7;
import o.x46;
import o.zz;
import rx.c;
/* loaded from: classes5.dex */
public final class OnSubscribeFromIterable implements c.a {
    public final Iterable a;

    /* loaded from: classes5.dex */
    public static final class IterableProducer<T> extends AtomicLong implements x46 {
        private static final long serialVersionUID = -8730475647105475802L;

        /* renamed from: it  reason: collision with root package name */
        private final Iterator<? extends T> f706it;

        /* renamed from: o  reason: collision with root package name */
        private final nr7 f707o;

        public IterableProducer(nr7 nr7Var, Iterator<? extends T> it2) {
            this.f707o = nr7Var;
            this.f706it = it2;
        }

        public void fastPath() {
            nr7 nr7Var = this.f707o;
            Iterator<? extends T> it2 = this.f706it;
            while (!nr7Var.isUnsubscribed()) {
                try {
                    nr7Var.onNext(it2.next());
                    if (nr7Var.isUnsubscribed()) {
                        return;
                    }
                    try {
                        if (!it2.hasNext()) {
                            if (!nr7Var.isUnsubscribed()) {
                                nr7Var.onCompleted();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        b62.f(th, nr7Var);
                        return;
                    }
                } catch (Throwable th2) {
                    b62.f(th2, nr7Var);
                    return;
                }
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
            nr7 nr7Var = this.f707o;
            Iterator<? extends T> it2 = this.f706it;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 != j) {
                        if (nr7Var.isUnsubscribed()) {
                            return;
                        }
                        try {
                            nr7Var.onNext(it2.next());
                            if (nr7Var.isUnsubscribed()) {
                                return;
                            }
                            try {
                                if (!it2.hasNext()) {
                                    if (!nr7Var.isUnsubscribed()) {
                                        nr7Var.onCompleted();
                                        return;
                                    }
                                    return;
                                }
                                j2++;
                            } catch (Throwable th) {
                                b62.f(th, nr7Var);
                                return;
                            }
                        } catch (Throwable th2) {
                            b62.f(th2, nr7Var);
                            return;
                        }
                    } else {
                        j = get();
                        if (j2 == j) {
                            j = zz.i(this, j2);
                        }
                    }
                }
            } while (j != 0);
        }
    }

    public OnSubscribeFromIterable(Iterable iterable) {
        if (iterable != null) {
            this.a = iterable;
            return;
        }
        throw new NullPointerException("iterable must not be null");
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        try {
            Iterator it2 = this.a.iterator();
            boolean hasNext = it2.hasNext();
            if (!nr7Var.isUnsubscribed()) {
                if (!hasNext) {
                    nr7Var.onCompleted();
                } else {
                    nr7Var.setProducer(new IterableProducer(nr7Var, it2));
                }
            }
        } catch (Throwable th) {
            b62.f(th, nr7Var);
        }
    }
}
