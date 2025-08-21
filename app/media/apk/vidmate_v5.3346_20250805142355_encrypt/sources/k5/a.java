package k5;

import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import g5.a0;
import g5.b0;
import g5.j;
import g5.p;
import g5.r;
import g5.s;
import g5.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import q5.k;
/* compiled from: BridgeInterceptor.java */
/* loaded from: classes.dex */
public final class a implements r {

    /* renamed from: a  reason: collision with root package name */
    public final j f2179a;

    public a(j jVar) {
        this.f2179a = jVar;
    }

    @Override // g5.r
    public final b0 a(f fVar) {
        boolean z5;
        x xVar = fVar.f2188f;
        xVar.getClass();
        x.a aVar = new x.a(xVar);
        a0 a0Var = xVar.f1761d;
        if (a0Var != null) {
            s b6 = a0Var.b();
            if (b6 != null) {
                aVar.f1765c.c("Content-Type", b6.f1678a);
            }
            long a6 = a0Var.a();
            if (a6 != -1) {
                aVar.f1765c.c("Content-Length", Long.toString(a6));
                aVar.c("Transfer-Encoding");
            } else {
                aVar.f1765c.c("Transfer-Encoding", "chunked");
                aVar.c("Content-Length");
            }
        }
        if (xVar.a("Host") == null) {
            aVar.f1765c.c("Host", h5.c.l(xVar.f1758a, false));
        }
        if (xVar.a("Connection") == null) {
            aVar.f1765c.c("Connection", "Keep-Alive");
        }
        if (xVar.a("Accept-Encoding") == null && xVar.a("Range") == null) {
            aVar.f1765c.c("Accept-Encoding", "gzip");
            z5 = true;
        } else {
            z5 = false;
        }
        ((j.a) this.f2179a).getClass();
        List emptyList = Collections.emptyList();
        if (!emptyList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = emptyList.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (i6 > 0) {
                    sb.append("; ");
                }
                g5.i iVar = (g5.i) emptyList.get(i6);
                sb.append(iVar.f1638a);
                sb.append('=');
                sb.append(iVar.f1639b);
            }
            aVar.f1765c.c("Cookie", sb.toString());
        }
        if (xVar.a(AbstractSpiCall.HEADER_USER_AGENT) == null) {
            aVar.f1765c.c(AbstractSpiCall.HEADER_USER_AGENT, "okhttp/3.12.1");
        }
        b0 a7 = fVar.a(aVar.a());
        e.d(this.f2179a, xVar.f1758a, a7.f1549f);
        b0.a aVar2 = new b0.a(a7);
        aVar2.f1557a = xVar;
        if (z5 && "gzip".equalsIgnoreCase(a7.m("Content-Encoding")) && e.b(a7)) {
            k kVar = new k(a7.f1550g.u());
            p.a e = a7.f1549f.e();
            e.b("Content-Encoding");
            e.b("Content-Length");
            ArrayList arrayList = e.f1660a;
            p.a aVar3 = new p.a();
            Collections.addAll(aVar3.f1660a, (String[]) arrayList.toArray(new String[arrayList.size()]));
            aVar2.f1561f = aVar3;
            String m6 = a7.m("Content-Type");
            Logger logger = q5.p.f4160a;
            aVar2.f1562g = new g(m6, -1L, new q5.r(kVar));
        }
        return aVar2.a();
    }
}
