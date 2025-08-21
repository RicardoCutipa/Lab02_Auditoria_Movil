package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class ar {
    public final cf a;
    private boolean b;

    public ar(cf cfVar) {
        this.a = cfVar;
    }

    public final void a() {
        this.b = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ar.class == obj.getClass()) {
            return this.a.equals(((ar) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void a(as asVar) {
        if (this.b) {
            return;
        }
        asVar.a(this.a);
    }
}
