package com.snaptube.premium.clean;

import android.content.Context;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import androidx.work.e;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import o.a59;
import o.cr3;
import o.h31;
import o.vv7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class CleanWorkManager {
    public static final CleanWorkManager a = new CleanWorkManager();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/snaptube/premium/clean/CleanWorkManager$ChargingWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$a;", "doWork", "()Landroidx/work/ListenableWorker$a;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class ChargingWorker extends Worker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChargingWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
            super(context, workerParameters);
            cr3.f(context, "context");
            cr3.f(workerParameters, "workerParams");
        }

        @Override // androidx.work.Worker
        public ListenableWorker.a doWork() {
            ToolNotificationHelper.a.w();
            ListenableWorker.a c = ListenableWorker.a.c();
            cr3.e(c, "success()");
            return c;
        }
    }

    public final void a() {
        if (!vv7.S()) {
            return;
        }
        a59 h = a59.h(PhoenixApplication.y());
        cr3.e(h, "getInstance(context)");
        e.a e = new d.a(ChargingWorker.class, 30L, TimeUnit.MINUTES).e(new h31.a().c(true).a());
        cr3.e(e, "PeriodicWorkRequestBuild…         .build()\n      )");
        h.e("worker_clean_charging", ExistingPeriodicWorkPolicy.REPLACE, (d) ((d.a) e).b());
    }
}
