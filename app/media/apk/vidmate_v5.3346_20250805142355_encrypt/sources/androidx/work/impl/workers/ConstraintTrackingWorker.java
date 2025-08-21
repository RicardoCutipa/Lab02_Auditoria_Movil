package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import c0.c;
import java.util.ArrayList;
import java.util.List;
import k0.a;
import x.h;
/* loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {

    /* renamed from: f  reason: collision with root package name */
    public WorkerParameters f303f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f304g;

    /* renamed from: h  reason: collision with root package name */
    public volatile boolean f305h;

    /* renamed from: i  reason: collision with root package name */
    public i0.c<ListenableWorker.a> f306i;

    /* renamed from: j  reason: collision with root package name */
    public ListenableWorker f307j;

    static {
        h.b("ConstraintTrkngWrkr");
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f303f = workerParameters;
        this.f304g = new Object();
        this.f305h = false;
        this.f306i = new i0.c<>();
    }

    @Override // androidx.work.ListenableWorker
    public final boolean a() {
        ListenableWorker listenableWorker = this.f307j;
        if (listenableWorker != null && listenableWorker.a()) {
            return true;
        }
        return false;
    }

    @Override // androidx.work.ListenableWorker
    public final void b() {
        ListenableWorker listenableWorker = this.f307j;
        if (listenableWorker != null && !listenableWorker.f204c) {
            this.f307j.f();
        }
    }

    @Override // c0.c
    public final void c(ArrayList arrayList) {
        h a6 = h.a();
        String.format("Constraints changed for %s", arrayList);
        a6.getClass();
        synchronized (this.f304g) {
            this.f305h = true;
        }
    }

    @Override // androidx.work.ListenableWorker
    public final i0.c d() {
        this.f203b.f211c.execute(new a(this));
        return this.f306i;
    }

    @Override // c0.c
    public final void e(List<String> list) {
    }
}
