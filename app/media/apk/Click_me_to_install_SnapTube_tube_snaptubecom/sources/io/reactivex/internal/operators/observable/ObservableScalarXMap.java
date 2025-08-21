package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import o.a62;
import o.bn6;
import o.kv2;
import o.nd5;
import o.pd5;
import o.sc5;
import o.vc5;
import o.ya6;
/* loaded from: classes5.dex */
public abstract class ObservableScalarXMap {

    /* loaded from: classes5.dex */
    public static final class ScalarDisposable<T> extends AtomicInteger implements ya6, Runnable {
        static final int FUSED = 1;
        static final int ON_COMPLETE = 3;
        static final int ON_NEXT = 2;
        static final int START = 0;
        private static final long serialVersionUID = 3880992722410194083L;
        final pd5 observer;
        final T value;

        public ScalarDisposable(pd5 pd5Var, T t) {
            this.observer = pd5Var;
            this.value = t;
        }

        @Override // o.ob7
        public void clear() {
            lazySet(3);
        }

        @Override // o.co1
        public void dispose() {
            set(3);
        }

        @Override // o.co1
        public boolean isDisposed() {
            if (get() == 3) {
                return true;
            }
            return false;
        }

        @Override // o.ob7
        public boolean isEmpty() {
            if (get() != 1) {
                return true;
            }
            return false;
        }

        @Override // o.ob7
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // o.ob7
        @Nullable
        public T poll() throws Exception {
            if (get() == 1) {
                lazySet(3);
                return this.value;
            }
            return null;
        }

        @Override // o.bb6
        public int requestFusion(int i) {
            if ((i & 1) != 0) {
                lazySet(1);
                return 1;
            }
            return 0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
        }

        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends vc5 {
        public final Object a;
        public final kv2 b;

        public a(Object obj, kv2 kv2Var) {
            this.a = obj;
            this.b = kv2Var;
        }

        @Override // o.vc5
        public void A(pd5 pd5Var) {
            try {
                nd5 nd5Var = (nd5) sc5.d(this.b.apply(this.a), "The mapper returned a null ObservableSource");
                if (nd5Var instanceof Callable) {
                    try {
                        Object call = ((Callable) nd5Var).call();
                        if (call == null) {
                            EmptyDisposable.complete(pd5Var);
                            return;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(pd5Var, call);
                        pd5Var.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                        return;
                    } catch (Throwable th) {
                        a62.b(th);
                        EmptyDisposable.error(th, pd5Var);
                        return;
                    }
                }
                nd5Var.a(pd5Var);
            } catch (Throwable th2) {
                EmptyDisposable.error(th2, pd5Var);
            }
        }
    }

    public static vc5 a(Object obj, kv2 kv2Var) {
        return bn6.m(new a(obj, kv2Var));
    }

    public static boolean b(nd5 nd5Var, pd5 pd5Var, kv2 kv2Var) {
        if (nd5Var instanceof Callable) {
            try {
                Object call = ((Callable) nd5Var).call();
                if (call == null) {
                    EmptyDisposable.complete(pd5Var);
                    return true;
                }
                try {
                    nd5 nd5Var2 = (nd5) sc5.d(kv2Var.apply(call), "The mapper returned a null ObservableSource");
                    if (nd5Var2 instanceof Callable) {
                        try {
                            Object call2 = ((Callable) nd5Var2).call();
                            if (call2 == null) {
                                EmptyDisposable.complete(pd5Var);
                                return true;
                            }
                            ScalarDisposable scalarDisposable = new ScalarDisposable(pd5Var, call2);
                            pd5Var.onSubscribe(scalarDisposable);
                            scalarDisposable.run();
                        } catch (Throwable th) {
                            a62.b(th);
                            EmptyDisposable.error(th, pd5Var);
                            return true;
                        }
                    } else {
                        nd5Var2.a(pd5Var);
                    }
                    return true;
                } catch (Throwable th2) {
                    a62.b(th2);
                    EmptyDisposable.error(th2, pd5Var);
                    return true;
                }
            } catch (Throwable th3) {
                a62.b(th3);
                EmptyDisposable.error(th3, pd5Var);
                return true;
            }
        }
        return false;
    }
}
