package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class au implements um {
    private final vb a;
    private final av b;
    private ci c;
    private um d;

    public au(av avVar, ua uaVar) {
        this.b = avVar;
        this.a = new vb(uaVar);
    }

    private final void f() {
        this.a.a(this.d.d());
        cc e = this.d.e();
        if (!e.equals(this.a.e())) {
            this.a.a(e);
            this.b.a(e);
        }
    }

    private final boolean g() {
        ci ciVar = this.c;
        if (ciVar != null && !ciVar.o()) {
            if (this.c.n() || !this.c.i()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a() {
        this.a.a();
    }

    public final void b() {
        this.a.b();
    }

    public final long c() {
        if (g()) {
            f();
            return this.d.d();
        }
        return this.a.d();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.um
    public final long d() {
        if (g()) {
            return this.d.d();
        }
        return this.a.d();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.um
    public final cc e() {
        um umVar = this.d;
        if (umVar != null) {
            return umVar.e();
        }
        return this.a.e();
    }

    public final void a(long j) {
        this.a.a(j);
    }

    public final void b(ci ciVar) {
        if (ciVar == this.c) {
            this.d = null;
            this.c = null;
        }
    }

    public final void a(ci ciVar) throws aw {
        um umVar;
        um c = ciVar.c();
        if (c == null || c == (umVar = this.d)) {
            return;
        }
        if (umVar == null) {
            this.d = c;
            this.c = ciVar;
            c.a(this.a.e());
            f();
            return;
        }
        throw aw.a(new IllegalStateException("Multiple renderer media clocks enabled."));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.um
    public final cc a(cc ccVar) {
        um umVar = this.d;
        if (umVar != null) {
            ccVar = umVar.a(ccVar);
        }
        this.a.a(ccVar);
        this.b.a(ccVar);
        return ccVar;
    }
}
