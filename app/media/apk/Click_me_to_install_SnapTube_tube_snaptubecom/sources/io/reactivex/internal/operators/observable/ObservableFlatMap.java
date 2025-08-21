package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import o.a62;
import o.bn6;
import o.c1;
import o.co1;
import o.f24;
import o.jb7;
import o.kv2;
import o.nd5;
import o.ob7;
import o.pd5;
import o.sc5;
import o.ul7;
import o.ya6;
/* loaded from: classes5.dex */
public final class ObservableFlatMap extends c1 {
    public final kv2 b;
    public final boolean c;
    public final int d;
    public final int e;

    /* loaded from: classes5.dex */
    public static final class InnerObserver<T, U> extends AtomicReference<co1> implements pd5 {
        private static final long serialVersionUID = -4606175640614850599L;
        volatile boolean done;
        int fusionMode;
        final long id;
        final MergeObserver<T, U> parent;
        volatile ob7 queue;

        public InnerObserver(MergeObserver<T, U> mergeObserver, long j) {
            this.id = j;
            this.parent = mergeObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // o.pd5
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        @Override // o.pd5
        public void onError(Throwable th) {
            if (this.parent.errors.addThrowable(th)) {
                MergeObserver<T, U> mergeObserver = this.parent;
                if (!mergeObserver.delayErrors) {
                    mergeObserver.disposeAll();
                }
                this.done = true;
                this.parent.drain();
                return;
            }
            bn6.p(th);
        }

        @Override // o.pd5
        public void onNext(U u) {
            if (this.fusionMode == 0) {
                this.parent.tryEmit(u, this);
            } else {
                this.parent.drain();
            }
        }

        @Override // o.pd5
        public void onSubscribe(co1 co1Var) {
            if (DisposableHelper.setOnce(this, co1Var) && (co1Var instanceof ya6)) {
                ya6 ya6Var = (ya6) co1Var;
                int requestFusion = ya6Var.requestFusion(7);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = ya6Var;
                    this.done = true;
                    this.parent.drain();
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = ya6Var;
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class MergeObserver<T, U> extends AtomicInteger implements co1, pd5 {
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final pd5 downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final kv2 mapper;
        final int maxConcurrency;
        final AtomicReference<InnerObserver<?, ?>[]> observers;
        volatile jb7 queue;
        Queue<nd5> sources;
        long uniqueId;
        co1 upstream;
        int wip;
        static final InnerObserver<?, ?>[] EMPTY = new InnerObserver[0];
        static final InnerObserver<?, ?>[] CANCELLED = new InnerObserver[0];

        public MergeObserver(pd5 pd5Var, kv2 kv2Var, boolean z, int i, int i2) {
            this.downstream = pd5Var;
            this.mapper = kv2Var;
            this.delayErrors = z;
            this.maxConcurrency = i;
            this.bufferSize = i2;
            if (i != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque(i);
            }
            this.observers = new AtomicReference<>(EMPTY);
        }

        public boolean addInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver[] innerObserverArr2;
            do {
                innerObserverArr = this.observers.get();
                if (innerObserverArr == CANCELLED) {
                    innerObserver.dispose();
                    return false;
                }
                int length = innerObserverArr.length;
                innerObserverArr2 = new InnerObserver[length + 1];
                System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                innerObserverArr2[length] = innerObserver;
            } while (!f24.a(this.observers, innerObserverArr, innerObserverArr2));
            return true;
        }

        public boolean checkTerminate() {
            if (this.cancelled) {
                return true;
            }
            Throwable th = this.errors.get();
            if (!this.delayErrors && th != null) {
                disposeAll();
                Throwable terminate = this.errors.terminate();
                if (terminate != ExceptionHelper.a) {
                    this.downstream.onError(terminate);
                }
                return true;
            }
            return false;
        }

        @Override // o.co1
        public void dispose() {
            Throwable terminate;
            if (!this.cancelled) {
                this.cancelled = true;
                if (disposeAll() && (terminate = this.errors.terminate()) != null && terminate != ExceptionHelper.a) {
                    bn6.p(terminate);
                }
            }
        }

        public boolean disposeAll() {
            InnerObserver<?, ?>[] andSet;
            this.upstream.dispose();
            InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
            InnerObserver<?, ?>[] innerObserverArr2 = CANCELLED;
            if (innerObserverArr == innerObserverArr2 || (andSet = this.observers.getAndSet(innerObserverArr2)) == innerObserverArr2) {
                return false;
            }
            for (InnerObserver<?, ?> innerObserver : andSet) {
                innerObserver.dispose();
            }
            return true;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:129:0x0004, code lost:
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drainLoop() {
            /*
                Method dump skipped, instructions count: 300
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableFlatMap.MergeObserver.drainLoop():void");
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // o.pd5
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // o.pd5
        public void onError(Throwable th) {
            if (this.done) {
                bn6.p(th);
            } else if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
            } else {
                bn6.p(th);
            }
        }

        @Override // o.pd5
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            try {
                nd5 nd5Var = (nd5) sc5.d(this.mapper.apply(t), "The mapper returned a null ObservableSource");
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i = this.wip;
                            if (i == this.maxConcurrency) {
                                this.sources.offer(nd5Var);
                                return;
                            }
                            this.wip = i + 1;
                        } finally {
                        }
                    }
                }
                subscribeInner(nd5Var);
            } catch (Throwable th) {
                a62.b(th);
                this.upstream.dispose();
                onError(th);
            }
        }

        @Override // o.pd5
        public void onSubscribe(co1 co1Var) {
            if (DisposableHelper.validate(this.upstream, co1Var)) {
                this.upstream = co1Var;
                this.downstream.onSubscribe(this);
            }
        }

        public void removeInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver<?, ?>[] innerObserverArr2;
            do {
                innerObserverArr = this.observers.get();
                int length = innerObserverArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (innerObserverArr[i] == innerObserver) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerObserverArr2 = EMPTY;
                } else {
                    InnerObserver<?, ?>[] innerObserverArr3 = new InnerObserver[length - 1];
                    System.arraycopy(innerObserverArr, 0, innerObserverArr3, 0, i);
                    System.arraycopy(innerObserverArr, i + 1, innerObserverArr3, i, (length - i) - 1);
                    innerObserverArr2 = innerObserverArr3;
                }
            } while (!f24.a(this.observers, innerObserverArr, innerObserverArr2));
        }

        public void subscribeInner(nd5 nd5Var) {
            boolean z;
            while (nd5Var instanceof Callable) {
                if (tryEmitScalar((Callable) nd5Var) && this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            nd5Var = this.sources.poll();
                            if (nd5Var == null) {
                                z = true;
                                this.wip--;
                            } else {
                                z = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z) {
                        drain();
                        return;
                    }
                } else {
                    return;
                }
            }
            long j = this.uniqueId;
            this.uniqueId = 1 + j;
            InnerObserver<T, U> innerObserver = new InnerObserver<>(this, j);
            if (addInner(innerObserver)) {
                nd5Var.a(innerObserver);
            }
        }

        public void tryEmit(U u, InnerObserver<T, U> innerObserver) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.downstream.onNext(u);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                ob7 ob7Var = innerObserver.queue;
                if (ob7Var == null) {
                    ob7Var = new ul7(this.bufferSize);
                    innerObserver.queue = ob7Var;
                }
                ob7Var.offer(u);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public boolean tryEmitScalar(Callable<? extends U> callable) {
            try {
                U call = callable.call();
                if (call == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.downstream.onNext(call);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    jb7 jb7Var = this.queue;
                    if (jb7Var == null) {
                        if (this.maxConcurrency == Integer.MAX_VALUE) {
                            jb7Var = new ul7(this.bufferSize);
                        } else {
                            jb7Var = new SpscArrayQueue(this.maxConcurrency);
                        }
                        this.queue = jb7Var;
                    }
                    if (!jb7Var.offer(call)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    } else if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                drainLoop();
                return true;
            } catch (Throwable th) {
                a62.b(th);
                this.errors.addThrowable(th);
                drain();
                return true;
            }
        }
    }

    public ObservableFlatMap(nd5 nd5Var, kv2 kv2Var, boolean z, int i, int i2) {
        super(nd5Var);
        this.b = kv2Var;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        if (ObservableScalarXMap.b(this.a, pd5Var, this.b)) {
            return;
        }
        this.a.a(new MergeObserver(pd5Var, this.b, this.c, this.d, this.e));
    }
}
