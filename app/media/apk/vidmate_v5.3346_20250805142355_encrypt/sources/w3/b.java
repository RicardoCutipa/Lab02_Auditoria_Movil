package w3;

import a4.c;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import v3.i;
/* compiled from: HandlerScheduler.java */
/* loaded from: classes.dex */
public final class b extends i {

    /* renamed from: a  reason: collision with root package name */
    public final Handler f4584a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4585b = false;

    /* compiled from: HandlerScheduler.java */
    /* loaded from: classes.dex */
    public static final class a extends i.b {

        /* renamed from: a  reason: collision with root package name */
        public final Handler f4586a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f4587b;

        /* renamed from: c  reason: collision with root package name */
        public volatile boolean f4588c;

        public a(Handler handler, boolean z5) {
            this.f4586a = handler;
            this.f4587b = z5;
        }

        @Override // v3.i.b
        @SuppressLint({"NewApi"})
        public final x3.b a(Runnable runnable, long j6, TimeUnit timeUnit) {
            c cVar = c.INSTANCE;
            if (runnable != null) {
                if (timeUnit != null) {
                    if (this.f4588c) {
                        return cVar;
                    }
                    Handler handler = this.f4586a;
                    RunnableC0064b runnableC0064b = new RunnableC0064b(handler, runnable);
                    Message obtain = Message.obtain(handler, runnableC0064b);
                    obtain.obj = this;
                    if (this.f4587b) {
                        obtain.setAsynchronous(true);
                    }
                    this.f4586a.sendMessageDelayed(obtain, timeUnit.toMillis(j6));
                    if (this.f4588c) {
                        this.f4586a.removeCallbacks(runnableC0064b);
                        return cVar;
                    }
                    return runnableC0064b;
                }
                throw new NullPointerException("unit == null");
            }
            throw new NullPointerException("run == null");
        }

        @Override // x3.b
        public final void g() {
            this.f4588c = true;
            this.f4586a.removeCallbacksAndMessages(this);
        }
    }

    /* compiled from: HandlerScheduler.java */
    /* renamed from: w3.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class RunnableC0064b implements Runnable, x3.b {

        /* renamed from: a  reason: collision with root package name */
        public final Handler f4589a;

        /* renamed from: b  reason: collision with root package name */
        public final Runnable f4590b;

        public RunnableC0064b(Handler handler, Runnable runnable) {
            this.f4589a = handler;
            this.f4590b = runnable;
        }

        @Override // x3.b
        public final void g() {
            this.f4589a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f4590b.run();
            } catch (Throwable th) {
                m4.a.b(th);
            }
        }
    }

    public b(Handler handler) {
        this.f4584a = handler;
    }

    @Override // v3.i
    public final i.b a() {
        return new a(this.f4584a, this.f4585b);
    }

    @Override // v3.i
    @SuppressLint({"NewApi"})
    public final x3.b c(Runnable runnable, long j6, TimeUnit timeUnit) {
        if (timeUnit != null) {
            Handler handler = this.f4584a;
            RunnableC0064b runnableC0064b = new RunnableC0064b(handler, runnable);
            Message obtain = Message.obtain(handler, runnableC0064b);
            if (this.f4585b) {
                obtain.setAsynchronous(true);
            }
            this.f4584a.sendMessageDelayed(obtain, timeUnit.toMillis(j6));
            return runnableC0064b;
        }
        throw new NullPointerException("unit == null");
    }
}
