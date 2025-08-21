package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import o.bn6;
import o.co1;
import o.iu6;
import o.j58;
import o.l31;
import o.m21;
import o.pd5;
import o.vc5;
/* loaded from: classes5.dex */
public final class ObservableRefCount extends vc5 {
    public final m21 a;
    public final int b;
    public final long c;
    public final TimeUnit d;
    public final iu6 e;
    public RefConnection f;

    /* loaded from: classes5.dex */
    public static final class RefConnection extends AtomicReference<co1> implements Runnable, l31 {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        boolean disconnectedEarly;
        final ObservableRefCount parent;
        long subscriberCount;
        co1 timer;

        public RefConnection(ObservableRefCount observableRefCount) {
            this.parent = observableRefCount;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.parent.H(this);
        }

        @Override // o.l31
        public void accept(co1 co1Var) throws Exception {
            DisposableHelper.replace(this, co1Var);
            synchronized (this.parent) {
                try {
                    if (this.disconnectedEarly) {
                        j58.a(this.parent.a);
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class RefCountObserver<T> extends AtomicBoolean implements pd5, co1 {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final pd5 downstream;
        final ObservableRefCount parent;
        co1 upstream;

        public RefCountObserver(pd5 pd5Var, ObservableRefCount observableRefCount, RefConnection refConnection) {
            this.downstream = pd5Var;
            this.parent = observableRefCount;
            this.connection = refConnection;
        }

        @Override // o.co1
        public void dispose() {
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.parent.F(this.connection);
            }
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // o.pd5
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.G(this.connection);
                this.downstream.onComplete();
            }
        }

        @Override // o.pd5
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.parent.G(this.connection);
                this.downstream.onError(th);
                return;
            }
            bn6.p(th);
        }

        @Override // o.pd5
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // o.pd5
        public void onSubscribe(co1 co1Var) {
            if (DisposableHelper.validate(this.upstream, co1Var)) {
                this.upstream = co1Var;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableRefCount(m21 m21Var) {
        this(m21Var, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        RefConnection refConnection;
        boolean z;
        co1 co1Var;
        synchronized (this) {
            try {
                refConnection = this.f;
                if (refConnection == null) {
                    refConnection = new RefConnection(this);
                    this.f = refConnection;
                }
                long j = refConnection.subscriberCount;
                if (j == 0 && (co1Var = refConnection.timer) != null) {
                    co1Var.dispose();
                }
                long j2 = j + 1;
                refConnection.subscriberCount = j2;
                if (!refConnection.connected && j2 == this.b) {
                    z = true;
                    refConnection.connected = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.a(new RefCountObserver(pd5Var, this, refConnection));
        if (z) {
            this.a.F(refConnection);
        }
    }

    public void F(RefConnection refConnection) {
        synchronized (this) {
            try {
                RefConnection refConnection2 = this.f;
                if (refConnection2 != null && refConnection2 == refConnection) {
                    long j = refConnection.subscriberCount - 1;
                    refConnection.subscriberCount = j;
                    if (j == 0 && refConnection.connected) {
                        if (this.c == 0) {
                            H(refConnection);
                            return;
                        }
                        SequentialDisposable sequentialDisposable = new SequentialDisposable();
                        refConnection.timer = sequentialDisposable;
                        sequentialDisposable.replace(this.e.c(refConnection, this.c, this.d));
                    }
                }
            } finally {
            }
        }
    }

    public void G(RefConnection refConnection) {
        synchronized (this) {
            try {
                RefConnection refConnection2 = this.f;
                if (refConnection2 != null && refConnection2 == refConnection) {
                    this.f = null;
                    co1 co1Var = refConnection.timer;
                    if (co1Var != null) {
                        co1Var.dispose();
                    }
                }
                long j = refConnection.subscriberCount - 1;
                refConnection.subscriberCount = j;
                if (j == 0) {
                    m21 m21Var = this.a;
                    if (m21Var instanceof co1) {
                        ((co1) m21Var).dispose();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void H(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (refConnection.subscriberCount == 0 && refConnection == this.f) {
                    this.f = null;
                    refConnection.get();
                    DisposableHelper.dispose(refConnection);
                    m21 m21Var = this.a;
                    if (m21Var instanceof co1) {
                        ((co1) m21Var).dispose();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ObservableRefCount(m21 m21Var, int i, long j, TimeUnit timeUnit, iu6 iu6Var) {
        this.a = m21Var;
        this.b = i;
        this.c = j;
        this.d = timeUnit;
        this.e = iu6Var;
    }
}
