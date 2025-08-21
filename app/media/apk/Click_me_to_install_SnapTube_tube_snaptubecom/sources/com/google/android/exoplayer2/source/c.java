package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.h;
import java.io.IOException;
import java.util.HashMap;
import o.ju;
import o.ni8;
import o.r78;
/* loaded from: classes2.dex */
public abstract class c extends com.google.android.exoplayer2.source.a {
    public final HashMap f = new HashMap();
    public Handler g;
    public r78 h;

    /* loaded from: classes2.dex */
    public final class a implements h {
        public final Object a;
        public h.a b;

        public a(Object obj) {
            this.b = c.this.o(null);
            this.a = obj;
        }

        public final boolean a(int i, g.a aVar) {
            g.a aVar2;
            if (aVar != null) {
                aVar2 = c.this.x(this.a, aVar);
                if (aVar2 == null) {
                    return false;
                }
            } else {
                aVar2 = null;
            }
            int z = c.this.z(this.a, i);
            h.a aVar3 = this.b;
            if (aVar3.a != z || !ni8.e(aVar3.b, aVar2)) {
                this.b = c.this.n(z, aVar2, 0L);
                return true;
            }
            return true;
        }

        public final h.c b(h.c cVar) {
            long y = c.this.y(this.a, cVar.f);
            long y2 = c.this.y(this.a, cVar.g);
            if (y == cVar.f && y2 == cVar.g) {
                return cVar;
            }
            return new h.c(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, y, y2);
        }

        @Override // com.google.android.exoplayer2.source.h
        public void d(int i, g.a aVar, h.c cVar) {
            if (a(i, aVar)) {
                this.b.O(b(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.h
        public void h(int i, g.a aVar, h.b bVar, h.c cVar) {
            if (a(i, aVar)) {
                this.b.F(bVar, b(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.h
        public void j(int i, g.a aVar) {
            if (a(i, aVar) && c.this.E((g.a) ju.e(this.b.b))) {
                this.b.I();
            }
        }

        @Override // com.google.android.exoplayer2.source.h
        public void m(int i, g.a aVar, h.c cVar) {
            if (a(i, aVar)) {
                this.b.m(b(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.h
        public void o(int i, g.a aVar, h.b bVar, h.c cVar) {
            if (a(i, aVar)) {
                this.b.z(bVar, b(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.h
        public void q(int i, g.a aVar) {
            if (a(i, aVar)) {
                this.b.L();
            }
        }

        @Override // com.google.android.exoplayer2.source.h
        public void r(int i, g.a aVar, h.b bVar, h.c cVar) {
            if (a(i, aVar)) {
                this.b.w(bVar, b(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.h
        public void t(int i, g.a aVar, h.b bVar, h.c cVar, IOException iOException, boolean z) {
            if (a(i, aVar)) {
                this.b.C(bVar, b(cVar), iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.source.h
        public void w(int i, g.a aVar) {
            if (a(i, aVar) && c.this.E((g.a) ju.e(this.b.b))) {
                this.b.J();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final g a;
        public final g.b b;
        public final h c;

        public b(g gVar, g.b bVar, h hVar) {
            this.a = gVar;
            this.b = bVar;
            this.c = hVar;
        }
    }

    /* renamed from: B */
    public abstract void A(Object obj, g gVar, com.google.android.exoplayer2.k kVar);

    public final void C(final Object obj, g gVar) {
        ju.a(!this.f.containsKey(obj));
        g.b bVar = new g.b() { // from class: o.tz0
            @Override // com.google.android.exoplayer2.source.g.b
            public final void b(com.google.android.exoplayer2.source.g gVar2, com.google.android.exoplayer2.k kVar) {
                com.google.android.exoplayer2.source.c.this.A(obj, gVar2, kVar);
            }
        };
        a aVar = new a(obj);
        this.f.put(obj, new b(gVar, bVar, aVar));
        gVar.d((Handler) ju.e(this.g), aVar);
        gVar.m(bVar, this.h);
        if (!s()) {
            gVar.j(bVar);
        }
    }

    public final void D(Object obj) {
        b bVar = (b) ju.e((b) this.f.remove(obj));
        bVar.a.a(bVar.b);
        bVar.a.f(bVar.c);
    }

    public boolean E(g.a aVar) {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.g
    public void maybeThrowSourceInfoRefreshError() {
        for (b bVar : this.f.values()) {
            bVar.a.maybeThrowSourceInfoRefreshError();
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    public void q() {
        for (b bVar : this.f.values()) {
            bVar.a.j(bVar.b);
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    public void r() {
        for (b bVar : this.f.values()) {
            bVar.a.h(bVar.b);
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    public void t(r78 r78Var) {
        this.h = r78Var;
        this.g = new Handler();
    }

    @Override // com.google.android.exoplayer2.source.a
    public void v() {
        for (b bVar : this.f.values()) {
            bVar.a.a(bVar.b);
            bVar.a.f(bVar.c);
        }
        this.f.clear();
    }

    public g.a x(Object obj, g.a aVar) {
        return aVar;
    }

    public long y(Object obj, long j) {
        return j;
    }

    public int z(Object obj, int i) {
        return i;
    }
}
