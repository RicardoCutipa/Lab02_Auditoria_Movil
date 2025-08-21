package f0;

import androidx.work.impl.WorkDatabase;
import g0.o;
import g0.q;
/* compiled from: SystemForegroundDispatcher.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WorkDatabase f1292a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f1293b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.foreground.a f1294c;

    public b(androidx.work.impl.foreground.a aVar, WorkDatabase workDatabase, String str) {
        this.f1294c = aVar;
        this.f1292a = workDatabase;
        this.f1293b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o h6 = ((q) this.f1292a.n()).h(this.f1293b);
        if (h6 != null && h6.b()) {
            synchronized (this.f1294c.f293d) {
                this.f1294c.f295g.put(this.f1293b, h6);
                this.f1294c.f296h.add(h6);
                androidx.work.impl.foreground.a aVar = this.f1294c;
                aVar.f297i.b(aVar.f296h);
            }
        }
    }
}
