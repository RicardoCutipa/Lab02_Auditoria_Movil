package r0;

import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import t0.b;
/* compiled from: Uploader.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4238a;

    /* renamed from: b  reason: collision with root package name */
    public final p0.e f4239b;

    /* renamed from: c  reason: collision with root package name */
    public final s0.c f4240c;

    /* renamed from: d  reason: collision with root package name */
    public final n f4241d;
    public final Executor e;

    /* renamed from: f  reason: collision with root package name */
    public final t0.b f4242f;

    /* renamed from: g  reason: collision with root package name */
    public final u0.a f4243g;

    public j(Context context, p0.e eVar, s0.c cVar, n nVar, Executor executor, t0.b bVar, u0.a aVar) {
        this.f4238a = context;
        this.f4239b = eVar;
        this.f4240c = cVar;
        this.f4241d = nVar;
        this.e = executor;
        this.f4242f = bVar;
        this.f4243g = aVar;
    }

    public final void a(final o0.j jVar, final int i6) {
        p0.b b6;
        p0.l a6 = this.f4239b.a(jVar.b());
        final Iterable<s0.e> iterable = (Iterable) this.f4242f.a(new p.f(2, this, jVar));
        if (!iterable.iterator().hasNext()) {
            return;
        }
        if (a6 == null) {
            b6 = new p0.b(3, -1L);
        } else {
            ArrayList arrayList = new ArrayList();
            for (s0.e eVar : iterable) {
                arrayList.add(eVar.a());
            }
            b6 = a6.b(new p0.a(arrayList, jVar.c()));
        }
        final p0.b bVar = b6;
        this.f4242f.a(new b.a(this, bVar, iterable, jVar, i6) { // from class: r0.h

            /* renamed from: a  reason: collision with root package name */
            public final j f4230a;

            /* renamed from: b  reason: collision with root package name */
            public final p0.g f4231b;

            /* renamed from: c  reason: collision with root package name */
            public final Iterable f4232c;

            /* renamed from: d  reason: collision with root package name */
            public final o0.j f4233d;
            public final int e;

            {
                this.f4230a = this;
                this.f4231b = bVar;
                this.f4232c = iterable;
                this.f4233d = jVar;
                this.e = i6;
            }

            @Override // t0.b.a
            public final Object b() {
                j jVar2 = this.f4230a;
                p0.g gVar = this.f4231b;
                Iterable<s0.e> iterable2 = this.f4232c;
                o0.j jVar3 = this.f4233d;
                int i7 = this.e;
                if (gVar.b() == 2) {
                    jVar2.f4240c.x(iterable2);
                    jVar2.f4241d.a(jVar3, i7 + 1);
                    return null;
                }
                jVar2.f4240c.h(iterable2);
                if (gVar.b() == 1) {
                    jVar2.f4240c.t(gVar.a() + jVar2.f4243g.a(), jVar3);
                }
                if (jVar2.f4240c.i(jVar3)) {
                    jVar2.f4241d.a(jVar3, 1);
                    return null;
                }
                return null;
            }
        });
    }
}
