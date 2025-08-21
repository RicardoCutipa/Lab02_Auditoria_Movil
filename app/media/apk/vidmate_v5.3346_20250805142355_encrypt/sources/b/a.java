package b;

import android.os.Looper;
import java.util.concurrent.Executor;
/* compiled from: ArchTaskExecutor.java */
/* loaded from: classes.dex */
public final class a extends a2.a {

    /* renamed from: b  reason: collision with root package name */
    public static volatile a f308b;

    /* renamed from: c  reason: collision with root package name */
    public static final ExecutorC0007a f309c = new ExecutorC0007a();

    /* renamed from: a  reason: collision with root package name */
    public b f310a = new b();

    /* compiled from: ArchTaskExecutor.java */
    /* renamed from: b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class ExecutorC0007a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            a.w().f310a.f312b.execute(runnable);
        }
    }

    public static a w() {
        if (f308b != null) {
            return f308b;
        }
        synchronized (a.class) {
            if (f308b == null) {
                f308b = new a();
            }
        }
        return f308b;
    }

    public final void x(Runnable runnable) {
        b bVar = this.f310a;
        if (bVar.f313c == null) {
            synchronized (bVar.f311a) {
                if (bVar.f313c == null) {
                    bVar.f313c = b.w(Looper.getMainLooper());
                }
            }
        }
        bVar.f313c.post(runnable);
    }
}
