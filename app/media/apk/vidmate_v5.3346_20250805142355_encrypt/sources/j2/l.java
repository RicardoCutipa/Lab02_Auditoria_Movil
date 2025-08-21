package j2;

import com.google.firebase.iid.FirebaseInstanceId;
import java.util.List;
import n1.t6;
import n1.u6;
import p1.d3;
import p1.f3;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements a2.f, d3, u3.b {

    /* renamed from: a  reason: collision with root package name */
    public static final l f2038a = new l();

    /* renamed from: b  reason: collision with root package name */
    public static final l f2039b = new l();

    /* renamed from: c  reason: collision with root package name */
    public static final l f2040c = new l();

    @Override // p1.d3
    public Object a() {
        List<f3<?>> list = p1.m.f3711a;
        return Integer.valueOf((int) ((t6) u6.f3088b.a()).z());
    }

    @Override // a2.f
    public Object c(a2.t tVar) {
        u1.c cVar = (u1.c) tVar.a(u1.c.class);
        m2.c cVar2 = (m2.c) tVar.a(m2.c.class);
        cVar.a();
        return new FirebaseInstanceId(cVar, new k(cVar.f4488a), c1.a.u(), c1.a.u(), (h2.d) tVar.a(h2.d.class), (s2.g) tVar.a(s2.g.class), (i2.c) tVar.a(i2.c.class), cVar2);
    }

    @Override // p4.a
    public Object get() {
        return new u0.c();
    }
}
