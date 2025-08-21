package o;
/* loaded from: classes5.dex */
public final class xx0 {
    public final Object a;
    public final ah0 b;
    public final vu2 c;
    public final Object d;
    public final Throwable e;

    public xx0(Object obj, ah0 ah0Var, vu2 vu2Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ah0Var;
        this.c = vu2Var;
        this.d = obj2;
        this.e = th;
    }

    public static /* synthetic */ xx0 b(xx0 xx0Var, Object obj, ah0 ah0Var, vu2 vu2Var, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = xx0Var.a;
        }
        if ((i & 2) != 0) {
            ah0Var = xx0Var.b;
        }
        ah0 ah0Var2 = ah0Var;
        if ((i & 4) != 0) {
            vu2Var = xx0Var.c;
        }
        vu2 vu2Var2 = vu2Var;
        if ((i & 8) != 0) {
            obj2 = xx0Var.d;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = xx0Var.e;
        }
        return xx0Var.a(obj, ah0Var2, vu2Var2, obj4, th);
    }

    public final xx0 a(Object obj, ah0 ah0Var, vu2 vu2Var, Object obj2, Throwable th) {
        return new xx0(obj, ah0Var, vu2Var, obj2, th);
    }

    public final boolean c() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public final void d(kh0 kh0Var, Throwable th) {
        ah0 ah0Var = this.b;
        if (ah0Var != null) {
            kh0Var.l(ah0Var, th);
        }
        vu2 vu2Var = this.c;
        if (vu2Var != null) {
            kh0Var.o(vu2Var, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xx0)) {
            return false;
        }
        xx0 xx0Var = (xx0) obj;
        if (cr3.a(this.a, xx0Var.a) && cr3.a(this.b, xx0Var.b) && cr3.a(this.c, xx0Var.c) && cr3.a(this.d, xx0Var.d) && cr3.a(this.e, xx0Var.e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        Object obj = this.a;
        int i = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i2 = hashCode * 31;
        ah0 ah0Var = this.b;
        if (ah0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ah0Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        vu2 vu2Var = this.c;
        if (vu2Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = vu2Var.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        Object obj2 = this.d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i5 = (i4 + hashCode4) * 31;
        Throwable th = this.e;
        if (th != null) {
            i = th.hashCode();
        }
        return i5 + i;
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ xx0(Object obj, ah0 ah0Var, vu2 vu2Var, Object obj2, Throwable th, int i, nf1 nf1Var) {
        this(obj, (i & 2) != 0 ? null : ah0Var, (i & 4) != 0 ? null : vu2Var, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
