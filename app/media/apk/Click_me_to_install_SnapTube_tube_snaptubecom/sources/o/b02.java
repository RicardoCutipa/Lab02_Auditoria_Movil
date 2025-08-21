package o;

import o.aj9;
/* loaded from: classes.dex */
public abstract class b02 implements aj9 {
    public aj9.f a;
    public aj9.b b;
    public aj9.a c;
    public aj9.d d;
    public aj9.g e;
    public aj9.e f;
    public aj9.c g;
    public boolean h = false;

    @Override // o.aj9
    public void EW(boolean z) {
        this.h = z;
    }

    @Override // o.aj9
    public final void a(aj9.g gVar) {
        this.e = gVar;
    }

    @Override // o.aj9
    public final void c(aj9.e eVar) {
        this.f = eVar;
    }

    @Override // o.aj9
    public final void d(aj9.c cVar) {
        this.g = cVar;
    }

    @Override // o.aj9
    public final void e(aj9.d dVar) {
        this.d = dVar;
    }

    @Override // o.aj9
    public final void f(aj9.a aVar) {
        this.c = aVar;
    }

    @Override // o.aj9
    public final void g(aj9.b bVar) {
        this.b = bVar;
    }

    @Override // o.aj9
    public final void j(aj9.f fVar) {
        this.a = fVar;
    }

    public void k() {
        this.a = null;
        this.c = null;
        this.b = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
    }

    public final void l(int i) {
        try {
            aj9.a aVar = this.c;
            if (aVar != null) {
                aVar.EW(this, i);
            }
        } catch (Throwable unused) {
        }
    }

    public final void m(int i, int i2, int i3, int i4) {
        try {
            aj9.g gVar = this.e;
            if (gVar != null) {
                gVar.EW(this, i, i2, i3, i4);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean n(int i, int i2) {
        try {
            aj9.e eVar = this.f;
            if (eVar != null) {
                if (eVar.EW(this, i, i2)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final void o() {
        try {
            aj9.f fVar = this.a;
            if (fVar != null) {
                fVar.NP(this);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean p(int i, int i2) {
        try {
            aj9.c cVar = this.g;
            if (cVar != null) {
                if (cVar.NP(this, i, i2)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final void q() {
        try {
            aj9.d dVar = this.d;
            if (dVar != null) {
                dVar.lc(this);
            }
        } catch (Throwable unused) {
        }
    }

    public final void r() {
        try {
            aj9.b bVar = this.b;
            if (bVar != null) {
                bVar.EW(this);
            }
        } catch (Throwable unused) {
        }
    }
}
