package h0;

import android.content.Context;
import i0.a;
import java.util.UUID;
/* compiled from: WorkForegroundUpdater.java */
/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i0.c f1811a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UUID f1812b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ x.d f1813c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f1814d;
    public final /* synthetic */ o e;

    public n(o oVar, i0.c cVar, UUID uuid, x.d dVar, Context context) {
        this.e = oVar;
        this.f1811a = cVar;
        this.f1812b = uuid;
        this.f1813c = dVar;
        this.f1814d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!(this.f1811a.f1868a instanceof a.b)) {
                String uuid = this.f1812b.toString();
                x.m f6 = ((g0.q) this.e.f1817c).f(uuid);
                if (f6 != null && !f6.f()) {
                    ((y.c) this.e.f1816b).e(uuid, this.f1813c);
                    this.f1814d.startService(androidx.work.impl.foreground.a.b(this.f1814d, uuid, this.f1813c));
                } else {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
            }
            this.f1811a.i(null);
        } catch (Throwable th) {
            this.f1811a.j(th);
        }
    }
}
