package o;

import java.util.Map;
/* loaded from: classes2.dex */
public final class t27 {
    public static final a e = new a(null);
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public static final int j = 5;
    public final Map a;
    public final Map b;
    public final long c;
    public final int d;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final int a() {
            return t27.i;
        }

        public final int b() {
            return t27.f;
        }

        public final int c() {
            return t27.h;
        }

        public final int d() {
            return t27.j;
        }

        public final int e() {
            return t27.g;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public t27(Map map, Map map2, long j2, int i2) {
        cr3.f(map, "sizeMap");
        cr3.f(map2, "amountMap");
        this.a = map;
        this.b = map2;
        this.c = j2;
        this.d = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t27)) {
            return false;
        }
        t27 t27Var = (t27) obj;
        if (cr3.a(this.a, t27Var.a) && cr3.a(this.b, t27Var.b) && this.c == t27Var.c && this.d == t27Var.d) {
            return true;
        }
        return false;
    }

    public final Map f() {
        return this.b;
    }

    public final Map g() {
        return this.a;
    }

    public final int h() {
        return this.d;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + gq5.a(this.c)) * 31) + this.d;
    }

    public final long i() {
        return this.c;
    }

    public String toString() {
        Map map = this.a;
        Map map2 = this.b;
        long j2 = this.c;
        int i2 = this.d;
        return "SensorInfo(sizeMap=" + map + ", amountMap=" + map2 + ", totalSize=" + j2 + ", totalAmount=" + i2 + ")";
    }
}
