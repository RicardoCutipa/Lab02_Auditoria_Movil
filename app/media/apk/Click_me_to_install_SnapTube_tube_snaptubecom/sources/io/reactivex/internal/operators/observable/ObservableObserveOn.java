package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import o.a62;
import o.bn6;
import o.c1;
import o.co1;
import o.iu6;
import o.n78;
import o.nd5;
import o.ob7;
import o.pd5;
import o.ul7;
import o.ya6;
/* loaded from: classes5.dex */
public final class ObservableObserveOn extends c1 {
    public final iu6 b;
    public final boolean c;
    public final int d;

    /* loaded from: classes5.dex */
    public static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements pd5, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        final int bufferSize;
        final boolean delayError;
        volatile boolean disposed;
        volatile boolean done;
        final pd5 downstream;
        Throwable error;
        boolean outputFused;
        ob7 queue;
        int sourceMode;
        co1 upstream;
        final iu6.c worker;

        public ObserveOnObserver(pd5 pd5Var, iu6.c cVar, boolean z, int i) {
            this.downstream = pd5Var;
            this.worker = cVar;
            this.delayError = z;
            this.bufferSize = i;
        }

        public boolean checkTerminated(boolean z, boolean z2, pd5 pd5Var) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            } else if (z) {
                Throwable th = this.error;
                if (this.delayError) {
                    if (z2) {
                        this.disposed = true;
                        if (th != null) {
                            pd5Var.onError(th);
                        } else {
                            pd5Var.onComplete();
                        }
                        this.worker.dispose();
                        return true;
                    }
                    return false;
                } else if (th != null) {
                    this.disposed = true;
                    this.queue.clear();
                    pd5Var.onError(th);
                    this.worker.dispose();
                    return true;
                } else if (z2) {
                    this.disposed = true;
                    pd5Var.onComplete();
                    this.worker.dispose();
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.ob7
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.co1
        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.upstream.dispose();
                this.worker.dispose();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void drainFused() {
            int i = 1;
            while (!this.disposed) {
                boolean z = this.done;
                Throwable th = this.error;
                if (!this.delayError && z && th != null) {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if (z) {
                    this.disposed = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }

        public void drainNormal() {
            boolean z;
            ob7 ob7Var = this.queue;
            pd5 pd5Var = this.downstream;
            int i = 1;
            while (!checkTerminated(this.done, ob7Var.isEmpty(), pd5Var)) {
                while (true) {
                    boolean z2 = this.done;
                    try {
                        Object poll = ob7Var.poll();
                        if (poll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (checkTerminated(z2, z, pd5Var)) {
                            return;
                        }
                        if (z) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            pd5Var.onNext(poll);
                        }
                    } catch (Throwable th) {
                        a62.b(th);
                        this.disposed = true;
                        this.upstream.dispose();
                        ob7Var.clear();
                        pd5Var.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.co1
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.ob7
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // o.pd5
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            schedule();
        }

        @Override // o.pd5
        public void onError(Throwable th) {
            if (this.done) {
                bn6.p(th);
                return;
            }
            this.error = th;
            this.done = true;
            schedule();
        }

        @Override // o.pd5
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 2) {
                this.queue.offer(t);
            }
            schedule();
        }

        @Override // o.pd5
        public void onSubscribe(co1 co1Var) {
            if (DisposableHelper.validate(this.upstream, co1Var)) {
                this.upstream = co1Var;
                if (co1Var instanceof ya6) {
                    ya6 ya6Var = (ya6) co1Var;
                    int requestFusion = ya6Var.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = ya6Var;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        schedule();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = ya6Var;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new ul7(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.ob7
        @Nullable
        public T poll() throws Exception {
            return (T) this.queue.poll();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.bb6
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        public void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.b(this);
            }
        }
    }

    public ObservableObserveOn(nd5 nd5Var, iu6 iu6Var, boolean z, int i) {
        super(nd5Var);
        this.b = iu6Var;
        this.c = z;
        this.d = i;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        iu6 iu6Var = this.b;
        if (iu6Var instanceof n78) {
            this.a.a(pd5Var);
            return;
        }
        this.a.a(new ObserveOnObserver(pd5Var, iu6Var.a(), this.c, this.d));
    }
}
