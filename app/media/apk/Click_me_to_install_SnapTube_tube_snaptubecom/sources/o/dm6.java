package o;

import android.os.Bundle;
/* loaded from: classes4.dex */
public final class dm6 {
    public final Class a;
    public final Class b;
    public final Class c;
    public final Bundle d;
    public final e88 e;
    public final e88 f;

    public dm6(Class cls, Class cls2, Class cls3, Bundle bundle, e88 e88Var, e88 e88Var2) {
        cr3.f(cls, "activityType");
        this.a = cls;
        this.b = cls2;
        this.c = cls3;
        this.d = bundle;
        this.e = e88Var;
        this.f = e88Var2;
    }

    public final e88 a() {
        return this.e;
    }

    public final Class b() {
        return this.a;
    }

    public final Bundle c() {
        return this.d;
    }

    public final e88 d() {
        return this.f;
    }

    public final Class e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dm6)) {
            return false;
        }
        dm6 dm6Var = (dm6) obj;
        if (cr3.a(this.a, dm6Var.a) && cr3.a(this.b, dm6Var.b) && cr3.a(this.c, dm6Var.c) && cr3.a(this.d, dm6Var.d) && cr3.a(this.e, dm6Var.e) && cr3.a(this.f, dm6Var.f)) {
            return true;
        }
        return false;
    }

    public final Class f() {
        return this.b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = this.a.hashCode() * 31;
        Class cls = this.b;
        int i = 0;
        if (cls == null) {
            hashCode = 0;
        } else {
            hashCode = cls.hashCode();
        }
        int i2 = (hashCode5 + hashCode) * 31;
        Class cls2 = this.c;
        if (cls2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = cls2.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        Bundle bundle = this.d;
        if (bundle == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bundle.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        e88 e88Var = this.e;
        if (e88Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = e88Var.hashCode();
        }
        int i5 = (i4 + hashCode4) * 31;
        e88 e88Var2 = this.f;
        if (e88Var2 != null) {
            i = e88Var2.hashCode();
        }
        return i5 + i;
    }

    public String toString() {
        Class cls = this.a;
        Class cls2 = this.b;
        Class cls3 = this.c;
        Bundle bundle = this.d;
        e88 e88Var = this.e;
        e88 e88Var2 = this.f;
        return "Route(activityType=" + cls + ", hostFragmentType=" + cls2 + ", fragmentType=" + cls3 + ", extras=" + bundle + ", activityTransition=" + e88Var + ", fragmentTransition=" + e88Var2 + ")";
    }

    public /* synthetic */ dm6(Class cls, Class cls2, Class cls3, Bundle bundle, e88 e88Var, e88 e88Var2, int i, nf1 nf1Var) {
        this(cls, (i & 2) != 0 ? null : cls2, (i & 4) != 0 ? null : cls3, (i & 8) != 0 ? null : bundle, (i & 16) != 0 ? null : e88Var, (i & 32) == 0 ? e88Var2 : null);
    }
}
