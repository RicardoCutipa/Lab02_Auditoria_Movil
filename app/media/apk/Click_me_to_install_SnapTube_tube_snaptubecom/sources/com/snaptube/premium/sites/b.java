package com.snaptube.premium.sites;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import o.cg8;
import o.fy8;
import o.gn6;
import o.m51;
import o.pu6;
import o.sg2;
import o.w3;
import o.x30;
import o.yh;
import rx.Emitter;
/* loaded from: classes4.dex */
public class b {
    public static volatile b g;
    public com.snaptube.premium.sites.a a;
    public final fy8 b = new fy8();
    public cg8 c;
    public sg2 d;
    public cg8 e;
    public sg2 f;

    /* loaded from: classes4.dex */
    public class a implements x30.d {
        public a() {
        }

        @Override // o.x30.d
        public void a(int i, ExecutionException executionException) {
        }

        @Override // o.x30.d
        public void b(int i, int i2, x30.e eVar) {
            List b;
            if (eVar != null && (b = m51.b(eVar.a, 1)) != null && !b.isEmpty()) {
                b.this.A(b);
            }
        }
    }

    /* renamed from: com.snaptube.premium.sites.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0440b implements x30.d {
        public C0440b() {
        }

        @Override // o.x30.d
        public void a(int i, ExecutionException executionException) {
        }

        @Override // o.x30.d
        public void b(int i, int i2, x30.e eVar) {
            List c;
            if (eVar != null && (c = m51.c(eVar.a, 1)) != null && !c.isEmpty()) {
                b.this.D(c);
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void S1();
    }

    public b(Context context) {
        this.a = new com.snaptube.premium.sites.a(context);
        n();
    }

    public static b h(Context context) {
        if (g == null) {
            synchronized (b.class) {
                try {
                    if (g == null) {
                        g = new b(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public void A(List list) {
        this.a.L0(list);
        v();
    }

    public void B(List list, String str) {
        this.a.O0(list, str);
        v();
    }

    public void C(List list) {
        this.a.Q0(list);
        v();
    }

    public void D(List list) {
        this.a.P0(list);
        v();
    }

    public long b(SiteInfo siteInfo, boolean z) {
        com.snaptube.premium.sites.a aVar = this.a;
        long f = aVar.f(aVar.getWritableDatabase(), siteInfo);
        if (f != -1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(siteInfo);
            this.c.r(m51.a(arrayList));
            this.d.c();
            if (z) {
                v();
            }
        }
        return f;
    }

    public void c(c cVar) {
        synchronized (this.b) {
            this.b.c(cVar);
        }
    }

    public long d(SpeeddialInfo speeddialInfo) {
        com.snaptube.premium.sites.a aVar = this.a;
        long g2 = aVar.g(aVar.getWritableDatabase(), speeddialInfo);
        if (g2 != -1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(speeddialInfo);
            this.e.r(m51.a(arrayList));
            this.f.c();
            v();
        }
        return g2;
    }

    public void e(List list) {
        com.snaptube.premium.sites.a aVar = this.a;
        aVar.k(aVar.getWritableDatabase(), list);
        v();
    }

    public long f(SpeeddialInfo speeddialInfo) {
        return d(speeddialInfo);
    }

    public void g() {
        List D0 = this.a.D0();
        if (D0 != null && !D0.isEmpty()) {
            this.c.r(m51.a(D0));
            this.d.c();
            v();
        }
    }

    public int i() {
        return this.a.U();
    }

    public void j(SiteInfo siteInfo, boolean z) {
        this.a.Y(siteInfo);
        if (z) {
            v();
        }
    }

    public int k(long j) {
        int d0 = this.a.d0(j);
        v();
        return d0;
    }

    public int l(String str, boolean z) {
        int e0 = this.a.e0(str);
        if (z) {
            v();
        }
        return e0;
    }

    public void m(SpeeddialInfo speeddialInfo) {
        this.a.g0(speeddialInfo);
        v();
    }

    public final void n() {
        this.c = new cg8();
        this.d = new sg2(this.c, new a(), 20, 20, true);
        this.e = new cg8();
        this.f = new sg2(this.e, new C0440b(), 20, 20, true);
    }

    public boolean o(String str) {
        return this.a.r0(str);
    }

    public boolean p(String str) {
        return this.a.y0(str);
    }

    public final /* synthetic */ void q(Emitter emitter) {
        gn6.g("site");
        emitter.onNext(r());
    }

    public List r() {
        return this.a.C0("type IN (?,?)", new String[]{String.valueOf(2), String.valueOf(1)});
    }

    public List s() {
        return this.a.B0();
    }

    public rx.c t() {
        return rx.c.l(new w3() { // from class: o.pd7
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.premium.sites.b.this.q((Emitter) obj);
            }
        }, Emitter.BackpressureMode.DROP).x0(pu6.d()).W(yh.c());
    }

    public List u() {
        return this.a.D0();
    }

    public final void v() {
        synchronized (this.b) {
            try {
                fy8.b b = this.b.b();
                while (true) {
                    c cVar = (c) b.next();
                    if (cVar != null) {
                        cVar.S1();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int w(long j, boolean z) {
        int F0 = this.a.F0(j);
        if (z) {
            v();
        }
        return F0;
    }

    public int x(String str) {
        int G0 = this.a.G0(str);
        v();
        return G0;
    }

    public void y(c cVar) {
        synchronized (this.b) {
            this.b.d(cVar);
        }
    }

    public int z(String str, boolean z) {
        int H0 = this.a.H0(str);
        if (z) {
            v();
        }
        return H0;
    }
}
