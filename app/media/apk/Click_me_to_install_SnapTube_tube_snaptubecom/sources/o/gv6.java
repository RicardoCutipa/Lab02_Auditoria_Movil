package o;
/* loaded from: classes3.dex */
public final class gv6 {
    public static final a e = new a(null);
    public final int a;
    public final Integer b;
    public final Integer c;
    public final Object d;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public gv6(int i, Integer num, Integer num2, Object obj) {
        this.a = i;
        this.b = num;
        this.c = num2;
        this.d = obj;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gv6)) {
            return false;
        }
        gv6 gv6Var = (gv6) obj;
        if (this.a == gv6Var.a && cr3.a(this.b, gv6Var.b) && cr3.a(this.c, gv6Var.c) && cr3.a(this.d, gv6Var.d)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int i = this.a * 31;
        Integer num = this.b;
        int i2 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i3 = (i + hashCode) * 31;
        Integer num2 = this.c;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        Object obj = this.d;
        if (obj != null) {
            i2 = obj.hashCode();
        }
        return i4 + i2;
    }

    public String toString() {
        int i = this.a;
        Integer num = this.b;
        Integer num2 = this.c;
        Object obj = this.d;
        return "ScopeEvent(what=" + i + ", args1=" + num + ", args2=" + num2 + ", obj1=" + obj + ")";
    }

    public /* synthetic */ gv6(int i, Integer num, Integer num2, Object obj, int i2, nf1 nf1Var) {
        this(i, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2, (i2 & 8) != 0 ? null : obj);
    }
}
