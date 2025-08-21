package o;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import o.iu6;
/* loaded from: classes5.dex */
public final class i13 extends iu6 {
    public final Handler b;
    public final boolean c;

    /* loaded from: classes5.dex */
    public static final class a extends iu6.c {
        public final Handler a;
        public final boolean b;
        public volatile boolean c;

        public a(Handler handler, boolean z) {
            this.a = handler;
            this.b = z;
        }

        @Override // o.iu6.c
        public co1 c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable != null) {
                if (timeUnit != null) {
                    if (this.c) {
                        return io.reactivex.disposables.a.a();
                    }
                    b bVar = new b(this.a, bn6.r(runnable));
                    Message obtain = Message.obtain(this.a, bVar);
                    obtain.obj = this;
                    if (this.b) {
                        obtain.setAsynchronous(true);
                    }
                    this.a.sendMessageDelayed(obtain, timeUnit.toMillis(j));
                    if (this.c) {
                        this.a.removeCallbacks(bVar);
                        return io.reactivex.disposables.a.a();
                    }
                    return bVar;
                }
                throw new NullPointerException("unit == null");
            }
            throw new NullPointerException("run == null");
        }

        @Override // o.co1
        public void dispose() {
            this.c = true;
            this.a.removeCallbacksAndMessages(this);
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.c;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements Runnable, co1 {
        public final Handler a;
        public final Runnable b;
        public volatile boolean c;

        public b(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }

        @Override // o.co1
        public void dispose() {
            this.a.removeCallbacks(this);
            this.c = true;
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
            } catch (Throwable th) {
                bn6.p(th);
            }
        }
    }

    public i13(Handler handler, boolean z) {
        this.b = handler;
        this.c = z;
    }

    @Override // o.iu6
    public iu6.c a() {
        return new a(this.b, this.c);
    }

    @Override // o.iu6
    public co1 c(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable != null) {
            if (timeUnit != null) {
                b bVar = new b(this.b, bn6.r(runnable));
                Message obtain = Message.obtain(this.b, bVar);
                if (this.c) {
                    obtain.setAsynchronous(true);
                }
                this.b.sendMessageDelayed(obtain, timeUnit.toMillis(j));
                return bVar;
            }
            throw new NullPointerException("unit == null");
        }
        throw new NullPointerException("run == null");
    }
}
