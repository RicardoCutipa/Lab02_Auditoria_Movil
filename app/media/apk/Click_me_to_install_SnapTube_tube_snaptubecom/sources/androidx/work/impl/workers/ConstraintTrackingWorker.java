package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.Collections;
import java.util.List;
import o.c59;
import o.gb4;
import o.i44;
import o.j57;
import o.p49;
import o.p59;
import o.q49;
import o.rx7;
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements p49 {
    public static final String f = gb4.f("ConstraintTrkngWrkr");
    public WorkerParameters a;
    public final Object b;
    public volatile boolean c;
    public j57 d;
    public ListenableWorker e;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.e();
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public final /* synthetic */ i44 a;

        public b(i44 i44Var) {
            this.a = i44Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.b) {
                try {
                    if (ConstraintTrackingWorker.this.c) {
                        ConstraintTrackingWorker.this.d();
                    } else {
                        ConstraintTrackingWorker.this.d.r(this.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = workerParameters;
        this.b = new Object();
        this.c = false;
        this.d = j57.t();
    }

    public WorkDatabase a() {
        return c59.q(getApplicationContext()).u();
    }

    @Override // o.p49
    public void b(List list) {
        gb4.c().a(f, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.b) {
            this.c = true;
        }
    }

    public void c() {
        this.d.p(ListenableWorker.a.a());
    }

    public void d() {
        this.d.p(ListenableWorker.a.b());
    }

    public void e() {
        String i = getInputData().i("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(i)) {
            gb4.c().b(f, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        ListenableWorker b2 = getWorkerFactory().b(getApplicationContext(), i, this.a);
        this.e = b2;
        if (b2 == null) {
            gb4.c().a(f, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        p59 g = a().r().g(getId().toString());
        if (g == null) {
            c();
            return;
        }
        q49 q49Var = new q49(getApplicationContext(), getTaskExecutor(), this);
        q49Var.d(Collections.singletonList(g));
        if (q49Var.c(getId().toString())) {
            gb4.c().a(f, String.format("Constraints met for delegate %s", i), new Throwable[0]);
            try {
                i44 startWork = this.e.startWork();
                startWork.a(new b(startWork), getBackgroundExecutor());
                return;
            } catch (Throwable th) {
                gb4 c = gb4.c();
                String str = f;
                c.a(str, String.format("Delegated worker %s threw exception in startWork.", i), th);
                synchronized (this.b) {
                    try {
                        if (this.c) {
                            gb4.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                            d();
                        } else {
                            c();
                        }
                        return;
                    } finally {
                    }
                }
            }
        }
        gb4.c().a(f, String.format("Constraints not met for delegate %s. Requesting retry.", i), new Throwable[0]);
        d();
    }

    @Override // o.p49
    public void f(List list) {
    }

    @Override // androidx.work.ListenableWorker
    public rx7 getTaskExecutor() {
        return c59.q(getApplicationContext()).v();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.e;
        if (listenableWorker != null && listenableWorker.isRunInForeground()) {
            return true;
        }
        return false;
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.e;
        if (listenableWorker != null && !listenableWorker.isStopped()) {
            this.e.stop();
        }
    }

    @Override // androidx.work.ListenableWorker
    public i44 startWork() {
        getBackgroundExecutor().execute(new a());
        return this.d;
    }
}
