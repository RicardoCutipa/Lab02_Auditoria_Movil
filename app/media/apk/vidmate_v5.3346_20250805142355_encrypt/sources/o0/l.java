package o0;

import java.util.HashMap;
import o0.a;
import o0.c;
/* compiled from: TransportImpl.java */
/* loaded from: classes.dex */
public final class l<T> implements l0.f<T> {

    /* renamed from: a  reason: collision with root package name */
    public final j f3279a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3280b;

    /* renamed from: c  reason: collision with root package name */
    public final l0.b f3281c;

    /* renamed from: d  reason: collision with root package name */
    public final l0.e<T, byte[]> f3282d;
    public final m e;

    public l(j jVar, String str, l0.b bVar, l0.e<T, byte[]> eVar, m mVar) {
        this.f3279a = jVar;
        this.f3280b = str;
        this.f3281c = bVar;
        this.f3282d = eVar;
        this.e = mVar;
    }

    @Override // l0.f
    public final void a(l0.a aVar) {
        b(aVar, u1.a.f4470h);
    }

    @Override // l0.f
    public final void b(l0.a aVar, l0.h hVar) {
        m mVar = this.e;
        j jVar = this.f3279a;
        if (jVar != null) {
            String str = this.f3280b;
            if (str != null) {
                l0.e<T, byte[]> eVar = this.f3282d;
                if (eVar != null) {
                    l0.b bVar = this.f3281c;
                    if (bVar != null) {
                        b bVar2 = new b(jVar, str, aVar, eVar, bVar);
                        n nVar = (n) mVar;
                        q0.d dVar = nVar.f3285c;
                        j jVar2 = bVar2.f3258a;
                        l0.d c6 = bVar2.f3260c.c();
                        jVar2.getClass();
                        c.a a6 = j.a();
                        a6.b(jVar2.b());
                        a6.c(c6);
                        a6.f3266b = jVar2.c();
                        c a7 = a6.a();
                        a.C0047a c0047a = new a.C0047a();
                        c0047a.f3257f = new HashMap();
                        c0047a.f3256d = Long.valueOf(nVar.f3283a.a());
                        c0047a.e = Long.valueOf(nVar.f3284b.a());
                        String str2 = bVar2.f3259b;
                        if (str2 != null) {
                            c0047a.f3253a = str2;
                            c0047a.c(new f(bVar2.e, bVar2.f3261d.apply(bVar2.f3260c.b())));
                            c0047a.f3254b = bVar2.f3260c.a();
                            dVar.a(a7, c0047a.b(), hVar);
                            return;
                        }
                        throw new NullPointerException("Null transportName");
                    }
                    throw new NullPointerException("Null encoding");
                }
                throw new NullPointerException("Null transformer");
            }
            throw new NullPointerException("Null transportName");
        }
        throw new NullPointerException("Null transportContext");
    }
}
