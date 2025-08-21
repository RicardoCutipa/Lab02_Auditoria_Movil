package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import o.co1;
import o.eu7;
import o.i44;
import o.iu6;
import o.j57;
import o.jc7;
import o.ou6;
import o.zb7;
/* loaded from: classes.dex */
public abstract class RxWorker extends ListenableWorker {
    public static final Executor b = new eu7();
    public a a;

    /* loaded from: classes.dex */
    public static class a implements jc7, Runnable {
        public final j57 a;
        public co1 b;

        public a() {
            j57 t = j57.t();
            this.a = t;
            t.a(this, RxWorker.b);
        }

        public void a() {
            co1 co1Var = this.b;
            if (co1Var != null) {
                co1Var.dispose();
            }
        }

        @Override // o.jc7
        public void onError(Throwable th) {
            this.a.q(th);
        }

        @Override // o.jc7
        public void onSubscribe(co1 co1Var) {
            this.b = co1Var;
        }

        @Override // o.jc7
        public void onSuccess(Object obj) {
            this.a.p(obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isCancelled()) {
                a();
            }
        }
    }

    public RxWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract zb7 a();

    public iu6 c() {
        return ou6.b(getBackgroundExecutor());
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        a aVar = this.a;
        if (aVar != null) {
            aVar.a();
            this.a = null;
        }
    }

    @Override // androidx.work.ListenableWorker
    public i44 startWork() {
        this.a = new a();
        a().d(c()).b(ou6.b(getTaskExecutor().getBackgroundExecutor())).a(this.a);
        return this.a.a;
    }
}
