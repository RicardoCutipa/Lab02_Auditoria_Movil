package p1;

import java.util.List;
import java.util.Set;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements d3, a2.f, u3.b {

    /* renamed from: a  reason: collision with root package name */
    public static final o f3839a = new o();

    /* renamed from: b  reason: collision with root package name */
    public static final o f3840b = new o();

    /* renamed from: c  reason: collision with root package name */
    public static final o f3841c = new o();

    @Override // p1.d3
    public Object a() {
        List<f3<?>> list = m.f3711a;
        return Integer.valueOf((int) ((n1.t6) n1.u6.f3088b.a()).E());
    }

    @Override // a2.f
    public Object c(a2.t tVar) {
        Set e = tVar.e();
        s2.c cVar = s2.c.f4403b;
        if (cVar == null) {
            synchronized (s2.c.class) {
                cVar = s2.c.f4403b;
                if (cVar == null) {
                    cVar = new s2.c();
                    s2.c.f4403b = cVar;
                }
            }
        }
        return new s2.b(e, cVar);
    }

    @Override // p4.a
    public Object get() {
        return new u0.b();
    }
}
