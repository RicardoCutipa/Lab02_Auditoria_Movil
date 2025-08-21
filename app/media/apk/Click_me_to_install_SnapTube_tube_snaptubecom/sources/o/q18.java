package o;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import rx.internal.util.RxThreadFactory;
/* loaded from: classes3.dex */
public class q18 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final rx.d b = cn6.d(new RxThreadFactory("RxDB-"));
    public static final rx.d c = cn6.d(new RxThreadFactory("RxNet-"));
    public static final Executor d;
    public static final rx.d e;
    public static final ExecutorService f;

    static {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        d = newSingleThreadExecutor;
        e = pu6.b(newSingleThreadExecutor);
        f = Executors.newCachedThreadPool();
    }

    public static rx.d a() {
        return rd2.b;
    }

    public static boolean b() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }

    public static void c(Runnable runnable) {
        if (!b()) {
            a.post(runnable);
        } else {
            runnable.run();
        }
    }
}
