package k0;

import androidx.work.ListenableWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
/* compiled from: ConstraintTrackingWorker.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t1.a f2143a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f2144b;

    public b(ConstraintTrackingWorker constraintTrackingWorker, t1.a aVar) {
        this.f2144b = constraintTrackingWorker;
        this.f2143a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2144b.f304g) {
            if (this.f2144b.f305h) {
                this.f2144b.f306i.i(new ListenableWorker.a.b());
            } else {
                this.f2144b.f306i.k(this.f2143a);
            }
        }
    }
}
