package o0;

import android.content.Context;
import j2.g0;
import java.util.concurrent.Executor;
/* compiled from: DaggerTransportRuntimeComponent.java */
/* loaded from: classes.dex */
public final class d extends o {

    /* renamed from: a  reason: collision with root package name */
    public p4.a<Executor> f3268a = u3.a.a(u1.a.f4469g);

    /* renamed from: b  reason: collision with root package name */
    public u3.c f3269b;

    /* renamed from: c  reason: collision with root package name */
    public p4.a f3270c;

    /* renamed from: d  reason: collision with root package name */
    public p4.a<s0.i> f3271d;
    public p4.a<n> e;

    public d(Context context) {
        if (context != null) {
            u3.c cVar = new u3.c(context);
            this.f3269b = cVar;
            j2.l lVar = j2.l.f2040c;
            p1.o oVar = p1.o.f3841c;
            this.f3270c = u3.a.a(new p.f(1, cVar, new p0.j(cVar, lVar, oVar)));
            p4.a<s0.i> a6 = u3.a.a(new q0.e(lVar, oVar, g0.f2025d, new q0.b(this.f3269b, c1.a.f373v, i2.a.f1894c, 3), 2));
            this.f3271d = a6;
            a2.b bVar = new a2.b(4, lVar);
            u3.c cVar2 = this.f3269b;
            q0.e eVar = new q0.e(cVar2, a6, bVar, oVar, 0);
            p4.a<Executor> aVar = this.f3268a;
            p4.a aVar2 = this.f3270c;
            this.e = u3.a.a(new p(lVar, oVar, new p(aVar, aVar2, eVar, a6, a6, 1), new r0.k(cVar2, aVar2, a6, eVar, aVar, a6), new q0.e(aVar, a6, eVar, a6, 1), 0));
            return;
        }
        throw new NullPointerException("instance cannot be null");
    }
}
