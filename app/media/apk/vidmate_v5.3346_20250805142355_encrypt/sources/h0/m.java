package h0;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.ListenableWorker;
import java.util.UUID;
/* compiled from: WorkForegroundRunnable.java */
/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f1801g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final i0.c<Void> f1802a = new i0.c<>();

    /* renamed from: b  reason: collision with root package name */
    public final Context f1803b;

    /* renamed from: c  reason: collision with root package name */
    public final g0.o f1804c;

    /* renamed from: d  reason: collision with root package name */
    public final ListenableWorker f1805d;
    public final x.e e;

    /* renamed from: f  reason: collision with root package name */
    public final j0.a f1806f;

    /* compiled from: WorkForegroundRunnable.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ i0.c f1807a;

        public a(i0.c cVar) {
            this.f1807a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i0.c cVar = this.f1807a;
            m.this.f1805d.getClass();
            i0.c cVar2 = new i0.c();
            cVar2.j(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
            cVar.k(cVar2);
        }
    }

    /* compiled from: WorkForegroundRunnable.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ i0.c f1809a;

        public b(i0.c cVar) {
            this.f1809a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                x.d dVar = (x.d) this.f1809a.get();
                if (dVar != null) {
                    x.h a6 = x.h.a();
                    int i6 = m.f1801g;
                    String.format("Updating notification for %s", m.this.f1804c.f1453c);
                    a6.getClass();
                    m mVar = m.this;
                    ListenableWorker listenableWorker = mVar.f1805d;
                    listenableWorker.e = true;
                    i0.c<Void> cVar = mVar.f1802a;
                    x.e eVar = mVar.e;
                    Context context = mVar.f1803b;
                    UUID uuid = listenableWorker.f203b.f209a;
                    o oVar = (o) eVar;
                    oVar.getClass();
                    i0.c cVar2 = new i0.c();
                    ((j0.b) oVar.f1815a).a(new n(oVar, cVar2, uuid, dVar, context));
                    cVar.k(cVar2);
                    return;
                }
                throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", m.this.f1804c.f1453c));
            } catch (Throwable th) {
                m.this.f1802a.j(th);
            }
        }
    }

    static {
        x.h.b("WorkForegroundRunnable");
    }

    @SuppressLint({"LambdaLast"})
    public m(Context context, g0.o oVar, ListenableWorker listenableWorker, x.e eVar, j0.a aVar) {
        this.f1803b = context;
        this.f1804c = oVar;
        this.f1805d = listenableWorker;
        this.e = eVar;
        this.f1806f = aVar;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public final void run() {
        if (this.f1804c.f1466q && !j.a.a()) {
            i0.c cVar = new i0.c();
            ((j0.b) this.f1806f).f1988c.execute(new a(cVar));
            cVar.b(new b(cVar), ((j0.b) this.f1806f).f1988c);
            return;
        }
        this.f1802a.i(null);
    }
}
