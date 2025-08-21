package o;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public final class t34 {
    public static final a f = new a(null);
    public static final t34 g = new t34("", "", new ArrayList(), 0, null);
    public final String a;
    public final String b;
    public List c;
    public int d;
    public String e;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public t34(String str, String str2, List list, int i, String str3) {
        cr3.f(str, "key");
        cr3.f(str2, "url");
        cr3.f(list, "cachedList");
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = i;
        this.e = str3;
    }

    public final List a() {
        return this.c;
    }

    public final int b() {
        return this.d;
    }

    public final String c() {
        return this.e;
    }

    public final boolean d() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t34)) {
            return false;
        }
        t34 t34Var = (t34) obj;
        if (cr3.a(this.a, t34Var.a) && cr3.a(this.b, t34Var.b) && cr3.a(this.c, t34Var.c) && this.d == t34Var.d && cr3.a(this.e, t34Var.e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31;
        String str = this.e;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        int size = this.c.size();
        int i = this.d;
        String str3 = this.e;
        return "ListInfo(key=" + str + ", url=" + str2 + ", cachedList=" + size + ", currentIndex=" + i + ", nextOffset=" + str3 + ")";
    }
}
