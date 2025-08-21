package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class vb implements um {
    private final ua a;
    private boolean b;
    private long c;
    private long d;
    private cc e = cc.a;

    public vb(ua uaVar) {
        this.a = uaVar;
    }

    public final void a() {
        if (this.b) {
            return;
        }
        this.d = this.a.a();
        this.b = true;
    }

    public final void b() {
        if (this.b) {
            a(d());
            this.b = false;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.um
    public final long d() {
        long a;
        long j = this.c;
        if (this.b) {
            long a2 = this.a.a() - this.d;
            cc ccVar = this.e;
            if (ccVar.b == 1.0f) {
                a = at.b(a2);
            } else {
                a = ccVar.a(a2);
            }
            return j + a;
        }
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.um
    public final cc e() {
        return this.e;
    }

    public final void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = this.a.a();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.um
    public final cc a(cc ccVar) {
        if (this.b) {
            a(d());
        }
        this.e = ccVar;
        return ccVar;
    }
}
