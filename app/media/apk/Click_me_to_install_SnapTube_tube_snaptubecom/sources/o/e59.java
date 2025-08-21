package o;

import com.snaptube.util.ProductionEnv;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes4.dex */
public final class e59 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: o.e59$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class ThreadFactoryC0510a implements ThreadFactory {
            public final AtomicInteger a = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                cr3.f(runnable, "runnable");
                b bVar = new b(runnable);
                int incrementAndGet = this.a.incrementAndGet();
                return new Thread(bVar, "androidx.work-" + incrementAndGet);
            }
        }

        public a() {
        }

        public final Executor a() {
            ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b());
            cr3.e(newFixedThreadPool, "newFixedThreadPool(\n    …ltThreadFactory()\n      )");
            return newFixedThreadPool;
        }

        public final ThreadFactory b() {
            return new ThreadFactoryC0510a();
        }

        public final Executor c() {
            return a();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements Runnable {
        public final Runnable a;

        public b(Runnable runnable) {
            cr3.f(runnable, "origin");
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("WorkManagerException", e);
            }
        }
    }

    public static final Executor a() {
        return a.c();
    }
}
