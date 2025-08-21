package j0;

import android.os.Handler;
import android.os.Looper;
import h0.i;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
/* compiled from: WorkManagerTaskExecutor.java */
/* loaded from: classes.dex */
public final class b implements j0.a {

    /* renamed from: a  reason: collision with root package name */
    public final i f1986a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f1987b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    public final a f1988c = new a();

    /* compiled from: WorkManagerTaskExecutor.java */
    /* loaded from: classes.dex */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            b.this.f1987b.post(runnable);
        }
    }

    public b(ExecutorService executorService) {
        this.f1986a = new i(executorService);
    }

    public final void a(Runnable runnable) {
        this.f1986a.execute(runnable);
    }
}
