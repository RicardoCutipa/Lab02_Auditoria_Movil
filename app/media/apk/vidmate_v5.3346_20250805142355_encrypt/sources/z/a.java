package z;

import g0.o;
import x.h;
/* compiled from: DelayedWorkTracker.java */
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f4805a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f4806b;

    public a(b bVar, o oVar) {
        this.f4806b = bVar;
        this.f4805a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h a6 = h.a();
        int i6 = b.f4807d;
        String.format("Scheduling work %s", this.f4805a.f1451a);
        a6.getClass();
        this.f4806b.f4808a.d(this.f4805a);
    }
}
