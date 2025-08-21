package o;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
/* loaded from: classes5.dex */
public abstract class b18 {
    public static final ExecutorCoroutineDispatcher b(final int i, final String str) {
        if (i >= 1) {
            final AtomicInteger atomicInteger = new AtomicInteger();
            return s62.b(Executors.newScheduledThreadPool(i, new ThreadFactory() { // from class: o.a18
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread c;
                    c = b18.c(i, str, atomicInteger, runnable);
                    return c;
                }
            }));
        }
        throw new IllegalArgumentException(("Expected at least one thread, but " + i + " specified").toString());
    }

    public static final Thread c(int i, String str, AtomicInteger atomicInteger, Runnable runnable) {
        if (i != 1) {
            str = str + '-' + atomicInteger.incrementAndGet();
        }
        return new Thread(runnable, str);
    }

    public static final ExecutorCoroutineDispatcher d(String str) {
        return b(1, str);
    }
}
