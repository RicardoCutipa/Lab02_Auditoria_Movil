package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.work.ListenableWorker;
/* loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {

    /* renamed from: f  reason: collision with root package name */
    public i0.c<ListenableWorker.a> f208f;

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.ListenableWorker
    public final i0.c d() {
        this.f208f = new i0.c<>();
        this.f203b.f211c.execute(new c(this));
        return this.f208f;
    }

    public abstract ListenableWorker.a.c g();
}
