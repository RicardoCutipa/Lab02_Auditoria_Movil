package o0;

import java.util.concurrent.Executor;
/* compiled from: TransportRuntime_Factory.java */
/* loaded from: classes.dex */
public final class p implements u3.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3287a;

    /* renamed from: b  reason: collision with root package name */
    public final p4.a f3288b;

    /* renamed from: c  reason: collision with root package name */
    public final p4.a f3289c;

    /* renamed from: d  reason: collision with root package name */
    public final p4.a f3290d;
    public final p4.a e;

    /* renamed from: f  reason: collision with root package name */
    public final p4.a f3291f;

    public /* synthetic */ p(p4.a aVar, p4.a aVar2, u3.b bVar, p4.a aVar3, p4.a aVar4, int i6) {
        this.f3287a = i6;
        this.f3288b = aVar;
        this.f3289c = aVar2;
        this.f3290d = bVar;
        this.e = aVar3;
        this.f3291f = aVar4;
    }

    @Override // p4.a
    public final Object get() {
        switch (this.f3287a) {
            case 0:
                return new n((u0.a) this.f3288b.get(), (u0.a) this.f3289c.get(), (q0.d) this.f3290d.get(), (r0.j) this.e.get(), (r0.m) this.f3291f.get());
            default:
                return new q0.c((Executor) this.f3288b.get(), (p0.e) this.f3289c.get(), (r0.n) this.f3290d.get(), (s0.c) this.e.get(), (t0.b) this.f3291f.get());
        }
    }
}
