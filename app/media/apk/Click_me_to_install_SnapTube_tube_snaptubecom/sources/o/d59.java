package o;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class d59 implements rx7 {
    public final m37 a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final Executor c = new a();

    /* loaded from: classes.dex */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            d59.this.c(runnable);
        }
    }

    public d59(Executor executor) {
        this.a = new m37(executor);
    }

    @Override // o.rx7
    public Executor a() {
        return this.c;
    }

    @Override // o.rx7
    public void b(Runnable runnable) {
        this.a.execute(runnable);
    }

    public void c(Runnable runnable) {
        this.b.post(runnable);
    }

    @Override // o.rx7
    public m37 getBackgroundExecutor() {
        return this.a;
    }
}
