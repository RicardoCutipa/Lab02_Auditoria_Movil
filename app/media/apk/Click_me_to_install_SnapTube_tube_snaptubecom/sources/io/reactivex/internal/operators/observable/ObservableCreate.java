package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import o.a62;
import o.bn6;
import o.co1;
import o.gh0;
import o.jd5;
import o.pd5;
import o.ul7;
import o.vc5;
import o.wc5;
/* loaded from: classes5.dex */
public final class ObservableCreate extends vc5 {
    public final jd5 a;

    /* loaded from: classes5.dex */
    public static final class CreateEmitter<T> extends AtomicReference<co1> implements wc5, co1 {
        private static final long serialVersionUID = -3434801548987643227L;
        final pd5 observer;

        public CreateEmitter(pd5 pd5Var) {
            this.observer = pd5Var;
        }

        @Override // o.co1
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // o.wc5, o.co1
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // o.u12
        public void onComplete() {
            if (!isDisposed()) {
                try {
                    this.observer.onComplete();
                } finally {
                    dispose();
                }
            }
        }

        @Override // o.u12
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                bn6.p(th);
            }
        }

        @Override // o.u12
        public void onNext(T t) {
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (!isDisposed()) {
                this.observer.onNext(t);
            }
        }

        public wc5 serialize() {
            return new SerializedEmitter(this);
        }

        @Override // o.wc5
        public void setCancellable(gh0 gh0Var) {
            setDisposable(new CancellableDisposable(gh0Var));
        }

        @Override // o.wc5
        public void setDisposable(co1 co1Var) {
            DisposableHelper.set(this, co1Var);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", CreateEmitter.class.getSimpleName(), super.toString());
        }

        public boolean tryOnError(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (!isDisposed()) {
                try {
                    this.observer.onError(th);
                    dispose();
                    return true;
                } catch (Throwable th2) {
                    dispose();
                    throw th2;
                }
            }
            return false;
        }
    }

    public ObservableCreate(jd5 jd5Var) {
        this.a = jd5Var;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        CreateEmitter createEmitter = new CreateEmitter(pd5Var);
        pd5Var.onSubscribe(createEmitter);
        try {
            this.a.a(createEmitter);
        } catch (Throwable th) {
            a62.b(th);
            createEmitter.onError(th);
        }
    }

    /* loaded from: classes5.dex */
    public static final class SerializedEmitter<T> extends AtomicInteger implements wc5 {
        private static final long serialVersionUID = 4883307006032401862L;
        volatile boolean done;
        final wc5 emitter;
        final AtomicThrowable error = new AtomicThrowable();
        final ul7 queue = new ul7(16);

        public SerializedEmitter(wc5 wc5Var) {
            this.emitter = wc5Var;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            boolean z;
            wc5 wc5Var = this.emitter;
            ul7 ul7Var = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            int i = 1;
            while (!wc5Var.isDisposed()) {
                if (atomicThrowable.get() != null) {
                    ul7Var.clear();
                    wc5Var.onError(atomicThrowable.terminate());
                    return;
                }
                boolean z2 = this.done;
                Object poll = ul7Var.poll();
                if (poll == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z2 && z) {
                    wc5Var.onComplete();
                    return;
                } else if (z) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    wc5Var.onNext(poll);
                }
            }
            ul7Var.clear();
        }

        @Override // o.wc5, o.co1
        public boolean isDisposed() {
            return this.emitter.isDisposed();
        }

        @Override // o.u12
        public void onComplete() {
            if (!this.emitter.isDisposed() && !this.done) {
                this.done = true;
                drain();
            }
        }

        @Override // o.u12
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                bn6.p(th);
            }
        }

        @Override // o.u12
        public void onNext(T t) {
            if (!this.emitter.isDisposed() && !this.done) {
                if (t == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.emitter.onNext(t);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    ul7 ul7Var = this.queue;
                    synchronized (ul7Var) {
                        ul7Var.offer(t);
                    }
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
                drainLoop();
            }
        }

        @Override // o.wc5
        public void setCancellable(gh0 gh0Var) {
            this.emitter.setCancellable(gh0Var);
        }

        @Override // o.wc5
        public void setDisposable(co1 co1Var) {
            this.emitter.setDisposable(co1Var);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.emitter.toString();
        }

        public boolean tryOnError(Throwable th) {
            if (!this.emitter.isDisposed() && !this.done) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.error.addThrowable(th)) {
                    this.done = true;
                    drain();
                    return true;
                }
            }
            return false;
        }

        public wc5 serialize() {
            return this;
        }
    }
}
