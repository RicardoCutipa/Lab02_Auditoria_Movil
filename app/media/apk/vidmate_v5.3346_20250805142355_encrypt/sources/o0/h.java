package o0;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
/* compiled from: SafeLoggingExecutor.java */
/* loaded from: classes.dex */
public final class h implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f3274a;

    /* compiled from: SafeLoggingExecutor.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final Runnable f3275a;

        public a(Runnable runnable) {
            this.f3275a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f3275a.run();
            } catch (Exception unused) {
            }
        }
    }

    public h(ExecutorService executorService) {
        this.f3274a = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f3274a.execute(new a(runnable));
    }
}
