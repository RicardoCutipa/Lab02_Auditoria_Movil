package o;

import android.os.AsyncTask;
import java.util.concurrent.Executor;
/* loaded from: classes3.dex */
public class zu {
    public static Executor a;

    static {
        a();
    }

    public static void a() {
        a = AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public static void b(AsyncTask asyncTask, Object... objArr) {
        b26.c(asyncTask, "Unable to execute null AsyncTask.");
        b26.e("AsyncTask must be executed on the main thread");
        asyncTask.executeOnExecutor(a, objArr);
    }
}
