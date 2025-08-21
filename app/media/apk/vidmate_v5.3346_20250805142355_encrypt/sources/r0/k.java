package r0;

import android.content.Context;
import java.util.concurrent.Executor;
/* compiled from: Uploader_Factory.java */
/* loaded from: classes.dex */
public final class k implements u3.b<j> {

    /* renamed from: a  reason: collision with root package name */
    public final p4.a<Context> f4244a;

    /* renamed from: b  reason: collision with root package name */
    public final p4.a<p0.e> f4245b;

    /* renamed from: c  reason: collision with root package name */
    public final p4.a<s0.c> f4246c;

    /* renamed from: d  reason: collision with root package name */
    public final p4.a<n> f4247d;
    public final p4.a<Executor> e;

    /* renamed from: f  reason: collision with root package name */
    public final p4.a<t0.b> f4248f;

    /* renamed from: g  reason: collision with root package name */
    public final p4.a<u0.a> f4249g;

    public k(p4.a aVar, p4.a aVar2, p4.a aVar3, q0.e eVar, p4.a aVar4, p4.a aVar5) {
        j2.l lVar = j2.l.f2040c;
        this.f4244a = aVar;
        this.f4245b = aVar2;
        this.f4246c = aVar3;
        this.f4247d = eVar;
        this.e = aVar4;
        this.f4248f = aVar5;
        this.f4249g = lVar;
    }

    @Override // p4.a
    public final Object get() {
        return new j(this.f4244a.get(), this.f4245b.get(), this.f4246c.get(), this.f4247d.get(), this.e.get(), this.f4248f.get(), this.f4249g.get());
    }
}
