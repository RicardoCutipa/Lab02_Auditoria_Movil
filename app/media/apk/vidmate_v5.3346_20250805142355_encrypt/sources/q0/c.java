package q0;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import l0.h;
import o0.g;
import o0.j;
import o0.n;
import p0.l;
/* compiled from: DefaultScheduler.java */
/* loaded from: classes.dex */
public final class c implements d {

    /* renamed from: f  reason: collision with root package name */
    public static final Logger f4104f = Logger.getLogger(n.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final r0.n f4105a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f4106b;

    /* renamed from: c  reason: collision with root package name */
    public final p0.e f4107c;

    /* renamed from: d  reason: collision with root package name */
    public final s0.c f4108d;
    public final t0.b e;

    public c(Executor executor, p0.e eVar, r0.n nVar, s0.c cVar, t0.b bVar) {
        this.f4106b = executor;
        this.f4107c = eVar;
        this.f4105a = nVar;
        this.f4108d = cVar;
        this.e = bVar;
    }

    @Override // q0.d
    public final void a(final o0.c cVar, final o0.a aVar, final h hVar) {
        this.f4106b.execute(new Runnable(this, cVar, hVar, aVar) { // from class: q0.a

            /* renamed from: a  reason: collision with root package name */
            public final c f4096a;

            /* renamed from: b  reason: collision with root package name */
            public final j f4097b;

            /* renamed from: c  reason: collision with root package name */
            public final h f4098c;

            /* renamed from: d  reason: collision with root package name */
            public final g f4099d;

            {
                this.f4096a = this;
                this.f4097b = cVar;
                this.f4098c = hVar;
                this.f4099d = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c cVar2 = this.f4096a;
                j jVar = this.f4097b;
                h hVar2 = this.f4098c;
                g gVar = this.f4099d;
                Logger logger = c.f4104f;
                try {
                    l a6 = cVar2.f4107c.a(jVar.b());
                    if (a6 == null) {
                        String format = String.format("Transport backend '%s' is not registered", jVar.b());
                        c.f4104f.warning(format);
                        hVar2.onSchedule(new IllegalArgumentException(format));
                    } else {
                        cVar2.e.a(new b(cVar2, jVar, a6.a(gVar), 0));
                        hVar2.onSchedule(null);
                    }
                } catch (Exception e) {
                    Logger logger2 = c.f4104f;
                    StringBuilder c6 = c.b.c("Error scheduling event ");
                    c6.append(e.getMessage());
                    logger2.warning(c6.toString());
                    hVar2.onSchedule(e);
                }
            }
        });
    }
}
