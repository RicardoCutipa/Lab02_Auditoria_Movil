package o;

import android.os.Bundle;
/* loaded from: classes.dex */
public final class q15 {
    public final a25 a;
    public final boolean b;
    public final boolean c;
    public final Object d;

    /* loaded from: classes.dex */
    public static final class a {
        public a25 a;
        public boolean b;
        public Object c;
        public boolean d;

        public final q15 a() {
            a25 a25Var = this.a;
            if (a25Var == null) {
                a25Var = a25.c.c(this.c);
            }
            return new q15(a25Var, this.b, this.c, this.d);
        }

        public final a b(Object obj) {
            this.c = obj;
            this.d = true;
            return this;
        }

        public final a c(boolean z) {
            this.b = z;
            return this;
        }

        public final a d(a25 a25Var) {
            cr3.f(a25Var, "type");
            this.a = a25Var;
            return this;
        }
    }

    public q15(a25 a25Var, boolean z, Object obj, boolean z2) {
        cr3.f(a25Var, "type");
        if (!a25Var.c() && z) {
            throw new IllegalArgumentException(cr3.o(a25Var.b(), " does not allow nullable values").toString());
        }
        if (!z && z2 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + a25Var.b() + " has null value but is not nullable.").toString());
        }
        this.a = a25Var;
        this.b = z;
        this.d = obj;
        this.c = z2;
    }

    public final a25 a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }

    public final void d(String str, Bundle bundle) {
        cr3.f(str, "name");
        cr3.f(bundle, "bundle");
        if (this.c) {
            this.a.f(bundle, str, this.d);
        }
    }

    public final boolean e(String str, Bundle bundle) {
        cr3.f(str, "name");
        cr3.f(bundle, "bundle");
        if (!this.b && bundle.containsKey(str) && bundle.get(str) == null) {
            return false;
        }
        try {
            this.a.a(bundle, str);
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !cr3.a(q15.class, obj.getClass())) {
            return false;
        }
        q15 q15Var = (q15) obj;
        if (this.b != q15Var.b || this.c != q15Var.c || !cr3.a(this.a, q15Var.a)) {
            return false;
        }
        Object obj2 = this.d;
        if (obj2 != null) {
            return cr3.a(obj2, q15Var.d);
        }
        if (q15Var.d == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31;
        Object obj = this.d;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return hashCode2 + hashCode;
    }
}
