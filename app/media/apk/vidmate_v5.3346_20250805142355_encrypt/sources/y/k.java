package y;
/* compiled from: WorkerWrapper.java */
/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t1.a f4722a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i0.c f4723b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ m f4724c;

    public k(m mVar, i0.c cVar, i0.c cVar2) {
        this.f4724c = mVar;
        this.f4722a = cVar;
        this.f4723b = cVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ((i0.a) this.f4722a).get();
            x.h a6 = x.h.a();
            int i6 = m.f4728s;
            String.format("Starting work for %s", this.f4724c.f4732d.f1453c);
            a6.getClass();
            m mVar = this.f4724c;
            mVar.f4744q = mVar.e.d();
            this.f4723b.k(this.f4724c.f4744q);
        } catch (Throwable th) {
            this.f4723b.j(th);
        }
    }
}
