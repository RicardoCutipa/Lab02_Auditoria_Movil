package o;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
/* loaded from: classes5.dex */
public abstract class s62 {
    public static final CoroutineDispatcher a(Executor executor) {
        return new n62(executor);
    }

    public static final ExecutorCoroutineDispatcher b(ExecutorService executorService) {
        return new n62(executorService);
    }
}
