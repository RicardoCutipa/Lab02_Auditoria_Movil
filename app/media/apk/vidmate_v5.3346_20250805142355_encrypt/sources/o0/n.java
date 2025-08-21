package o0;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import o0.c;
/* compiled from: TransportRuntime.java */
/* loaded from: classes.dex */
public final class n implements m {
    public static volatile d e;

    /* renamed from: a  reason: collision with root package name */
    public final u0.a f3283a;

    /* renamed from: b  reason: collision with root package name */
    public final u0.a f3284b;

    /* renamed from: c  reason: collision with root package name */
    public final q0.d f3285c;

    /* renamed from: d  reason: collision with root package name */
    public final r0.j f3286d;

    public n(u0.a aVar, u0.a aVar2, q0.d dVar, r0.j jVar, r0.m mVar) {
        this.f3283a = aVar;
        this.f3284b = aVar2;
        this.f3285c = dVar;
        this.f3286d = jVar;
        mVar.f4252a.execute(new r0.l(0, mVar));
    }

    public static n a() {
        d dVar = e;
        if (dVar != null) {
            return dVar.e.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (n.class) {
                if (e == null) {
                    context.getClass();
                    e = new d(context);
                }
            }
        }
    }

    public final k c(m0.a aVar) {
        Set singleton;
        if (aVar instanceof e) {
            aVar.getClass();
            singleton = Collections.unmodifiableSet(m0.a.f2455d);
        } else {
            singleton = Collections.singleton(new l0.b("proto"));
        }
        c.a a6 = j.a();
        aVar.getClass();
        a6.b("cct");
        a6.f3266b = aVar.b();
        return new k(singleton, a6.a(), this);
    }
}
