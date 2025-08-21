package j5;

import g5.b0;
import g5.r;
import g5.u;
import g5.x;
import java.io.IOException;
/* compiled from: ConnectInterceptor.java */
/* loaded from: classes.dex */
public final class a implements r {

    /* renamed from: a  reason: collision with root package name */
    public final u f2099a;

    public a(u uVar) {
        this.f2099a = uVar;
    }

    @Override // g5.r
    public final b0 a(k5.f fVar) {
        x xVar = fVar.f2188f;
        f fVar2 = fVar.f2185b;
        boolean z5 = !xVar.f1759b.equals("GET");
        u uVar = this.f2099a;
        fVar2.getClass();
        try {
            k5.c h6 = fVar2.e(fVar.f2191i, fVar.f2192j, fVar.f2193k, uVar.f1718z, uVar.f1713u, z5).h(uVar, fVar, fVar2);
            synchronized (fVar2.f2130d) {
                fVar2.f2139n = h6;
            }
            return fVar.b(xVar, fVar2, h6, fVar2.b());
        } catch (IOException e) {
            throw new d(e);
        }
    }
}
