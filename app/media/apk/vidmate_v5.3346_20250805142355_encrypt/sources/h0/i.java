package h0;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
/* compiled from: SerialExecutor.java */
/* loaded from: classes.dex */
public final class i implements Executor {

    /* renamed from: b  reason: collision with root package name */
    public final Executor f1788b;

    /* renamed from: d  reason: collision with root package name */
    public volatile Runnable f1790d;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayDeque<a> f1787a = new ArrayDeque<>();

    /* renamed from: c  reason: collision with root package name */
    public final Object f1789c = new Object();

    /* compiled from: SerialExecutor.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final i f1791a;

        /* renamed from: b  reason: collision with root package name */
        public final Runnable f1792b;

        public a(i iVar, Runnable runnable) {
            this.f1791a = iVar;
            this.f1792b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f1792b.run();
            } finally {
                this.f1791a.a();
            }
        }
    }

    public i(ExecutorService executorService) {
        this.f1788b = executorService;
    }

    public final void a() {
        synchronized (this.f1789c) {
            a poll = this.f1787a.poll();
            this.f1790d = poll;
            if (poll != null) {
                this.f1788b.execute(this.f1790d);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f1789c) {
            this.f1787a.add(new a(this, runnable));
            if (this.f1790d == null) {
                a();
            }
        }
    }
}
