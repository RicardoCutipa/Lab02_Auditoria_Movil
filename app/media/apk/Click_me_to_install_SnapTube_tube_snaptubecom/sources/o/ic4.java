package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import rx.d;
import rx.exceptions.OnErrorNotImplementedException;
/* loaded from: classes5.dex */
public class ic4 extends rx.d {
    public final Handler a;

    /* loaded from: classes5.dex */
    public static class a extends d.a {
        public final Handler a;
        public final qm6 b = om6.a().b();
        public volatile boolean c;

        public a(Handler handler) {
            this.a = handler;
        }

        @Override // rx.d.a
        public qr7 b(v3 v3Var) {
            return c(v3Var, 0L, TimeUnit.MILLISECONDS);
        }

        @Override // rx.d.a
        public qr7 c(v3 v3Var, long j, TimeUnit timeUnit) {
            if (this.c) {
                return ds7.c();
            }
            b bVar = new b(this.b.c(v3Var), this.a);
            Message obtain = Message.obtain(this.a, bVar);
            obtain.obj = this;
            this.a.sendMessageDelayed(obtain, timeUnit.toMillis(j));
            if (this.c) {
                this.a.removeCallbacks(bVar);
                return ds7.c();
            }
            return bVar;
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.c;
        }

        @Override // o.qr7
        public void unsubscribe() {
            this.c = true;
            this.a.removeCallbacksAndMessages(this);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements Runnable, qr7 {
        public final v3 a;
        public final Handler b;
        public volatile boolean c;

        public b(v3 v3Var, Handler handler) {
            this.a = v3Var;
            this.b = handler;
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public void run() {
            IllegalStateException illegalStateException;
            try {
                this.a.call();
            } catch (Throwable th) {
                if (th instanceof OnErrorNotImplementedException) {
                    illegalStateException = new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", th);
                } else {
                    illegalStateException = new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th);
                }
                an6.c().b().a(illegalStateException);
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, illegalStateException);
            }
        }

        @Override // o.qr7
        public void unsubscribe() {
            this.c = true;
            this.b.removeCallbacks(this);
        }
    }

    public ic4(Looper looper) {
        this.a = new Handler(looper);
    }

    @Override // rx.d
    public d.a a() {
        return new a(this.a);
    }
}
