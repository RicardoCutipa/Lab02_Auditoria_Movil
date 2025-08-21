package rx.internal.schedulers;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import o.bs7;
import o.qr7;
import o.v3;
import o.xm6;
import o.xz0;
import rx.exceptions.OnErrorNotImplementedException;
/* loaded from: classes5.dex */
public final class ScheduledAction extends AtomicReference<Thread> implements Runnable, qr7 {
    private static final long serialVersionUID = -3962399486978279857L;
    final v3 action;
    final bs7 cancel;

    /* loaded from: classes5.dex */
    public static final class Remover extends AtomicBoolean implements qr7 {
        private static final long serialVersionUID = 247232374289553518L;
        final xz0 parent;
        final ScheduledAction s;

        public Remover(ScheduledAction scheduledAction, xz0 xz0Var) {
            this.s = scheduledAction;
            this.parent = xz0Var;
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.s.isUnsubscribed();
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.parent.c(this.s);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class Remover2 extends AtomicBoolean implements qr7 {
        private static final long serialVersionUID = 247232374289553518L;
        final bs7 parent;
        final ScheduledAction s;

        public Remover2(ScheduledAction scheduledAction, bs7 bs7Var) {
            this.s = scheduledAction;
            this.parent = bs7Var;
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.s.isUnsubscribed();
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.parent.b(this.s);
            }
        }
    }

    /* loaded from: classes5.dex */
    public final class a implements qr7 {
        public final Future a;

        public a(Future future) {
            this.a = future;
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.a.isCancelled();
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (ScheduledAction.this.get() != Thread.currentThread()) {
                this.a.cancel(true);
            } else {
                this.a.cancel(false);
            }
        }
    }

    public ScheduledAction(v3 v3Var) {
        this.action = v3Var;
        this.cancel = new bs7();
    }

    public void add(qr7 qr7Var) {
        this.cancel.a(qr7Var);
    }

    public void addParent(xz0 xz0Var) {
        this.cancel.a(new Remover(this, xz0Var));
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        return this.cancel.isUnsubscribed();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                lazySet(Thread.currentThread());
                this.action.call();
            } catch (Throwable th) {
                unsubscribe();
                throw th;
            }
        } catch (OnErrorNotImplementedException e) {
            signalError(new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", e));
            unsubscribe();
        } catch (Throwable th2) {
            signalError(new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th2));
            unsubscribe();
        }
        unsubscribe();
    }

    public void signalError(Throwable th) {
        xm6.j(th);
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    @Override // o.qr7
    public void unsubscribe() {
        if (!this.cancel.isUnsubscribed()) {
            this.cancel.unsubscribe();
        }
    }

    public void add(Future<?> future) {
        this.cancel.a(new a(future));
    }

    public void addParent(bs7 bs7Var) {
        this.cancel.a(new Remover2(this, bs7Var));
    }

    public ScheduledAction(v3 v3Var, xz0 xz0Var) {
        this.action = v3Var;
        this.cancel = new bs7(new Remover(this, xz0Var));
    }

    public ScheduledAction(v3 v3Var, bs7 bs7Var) {
        this.action = v3Var;
        this.cancel = new bs7(new Remover2(this, bs7Var));
    }
}
