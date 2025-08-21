package k5;

import g5.b0;
import g5.r;
import g5.x;
import java.net.ProtocolException;
import java.util.logging.Logger;
import q5.p;
import q5.q;
import q5.v;
/* compiled from: CallServerInterceptor.java */
/* loaded from: classes.dex */
public final class b implements r {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2180a;

    /* compiled from: CallServerInterceptor.java */
    /* loaded from: classes.dex */
    public static final class a extends q5.h {
        public a(v vVar) {
            super(vVar);
        }

        @Override // q5.v
        public final void d(q5.d dVar, long j6) {
            this.f4145a.d(dVar, j6);
        }
    }

    public b(boolean z5) {
        this.f2180a = z5;
    }

    @Override // g5.r
    public final b0 a(f fVar) {
        b0 a6;
        c cVar = fVar.f2186c;
        j5.f fVar2 = fVar.f2185b;
        j5.c cVar2 = fVar.f2187d;
        x xVar = fVar.f2188f;
        long currentTimeMillis = System.currentTimeMillis();
        fVar.f2190h.getClass();
        cVar.e(xVar);
        fVar.f2190h.getClass();
        b0.a aVar = null;
        if (u1.a.v(xVar.f1759b) && xVar.f1761d != null) {
            boolean z5 = true;
            if ("100-continue".equalsIgnoreCase(xVar.a("Expect"))) {
                cVar.d();
                fVar.f2190h.getClass();
                aVar = cVar.f(true);
            }
            if (aVar == null) {
                fVar.f2190h.getClass();
                a aVar2 = new a(cVar.a(xVar, xVar.f1761d.a()));
                Logger logger = p.f4160a;
                q qVar = new q(aVar2);
                xVar.f1761d.c(qVar);
                qVar.close();
                fVar.f2190h.getClass();
            } else {
                if (cVar2.f2109h == null) {
                    z5 = false;
                }
                if (!z5) {
                    fVar2.f();
                }
            }
        }
        cVar.c();
        if (aVar == null) {
            fVar.f2190h.getClass();
            aVar = cVar.f(false);
        }
        aVar.f1557a = xVar;
        aVar.e = fVar2.b().f2107f;
        aVar.f1566k = currentTimeMillis;
        aVar.f1567l = System.currentTimeMillis();
        b0 a7 = aVar.a();
        int i6 = a7.f1547c;
        if (i6 == 100) {
            b0.a f6 = cVar.f(false);
            f6.f1557a = xVar;
            f6.e = fVar2.b().f2107f;
            f6.f1566k = currentTimeMillis;
            f6.f1567l = System.currentTimeMillis();
            a7 = f6.a();
            i6 = a7.f1547c;
        }
        fVar.f2190h.getClass();
        if (this.f2180a && i6 == 101) {
            b0.a aVar3 = new b0.a(a7);
            aVar3.f1562g = h5.c.f1849c;
            a6 = aVar3.a();
        } else {
            b0.a aVar4 = new b0.a(a7);
            aVar4.f1562g = cVar.b(a7);
            a6 = aVar4.a();
        }
        if ("close".equalsIgnoreCase(a6.f1545a.a("Connection")) || "close".equalsIgnoreCase(a6.m("Connection"))) {
            fVar2.f();
        }
        if ((i6 != 204 && i6 != 205) || a6.f1550g.a() <= 0) {
            return a6;
        }
        throw new ProtocolException("HTTP " + i6 + " had non-zero Content-Length: " + a6.f1550g.a());
    }
}
