package o;

import o.q27;
/* loaded from: classes2.dex */
public final class bz extends q27 {
    public final p88 a;
    public final String b;
    public final o42 c;
    public final a88 d;
    public final k32 e;

    /* loaded from: classes2.dex */
    public static final class b extends q27.a {
        public p88 a;
        public String b;
        public o42 c;
        public a88 d;
        public k32 e;

        @Override // o.q27.a
        public q27 a() {
            String str = "";
            if (this.a == null) {
                str = " transportContext";
            }
            if (this.b == null) {
                str = str + " transportName";
            }
            if (this.c == null) {
                str = str + " event";
            }
            if (this.d == null) {
                str = str + " transformer";
            }
            if (this.e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new bz(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o.q27.a
        public q27.a b(k32 k32Var) {
            if (k32Var != null) {
                this.e = k32Var;
                return this;
            }
            throw new NullPointerException("Null encoding");
        }

        @Override // o.q27.a
        public q27.a c(o42 o42Var) {
            if (o42Var != null) {
                this.c = o42Var;
                return this;
            }
            throw new NullPointerException("Null event");
        }

        @Override // o.q27.a
        public q27.a d(a88 a88Var) {
            if (a88Var != null) {
                this.d = a88Var;
                return this;
            }
            throw new NullPointerException("Null transformer");
        }

        @Override // o.q27.a
        public q27.a e(p88 p88Var) {
            if (p88Var != null) {
                this.a = p88Var;
                return this;
            }
            throw new NullPointerException("Null transportContext");
        }

        @Override // o.q27.a
        public q27.a f(String str) {
            if (str != null) {
                this.b = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }
    }

    @Override // o.q27
    public k32 b() {
        return this.e;
    }

    @Override // o.q27
    public o42 c() {
        return this.c;
    }

    @Override // o.q27
    public a88 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q27)) {
            return false;
        }
        q27 q27Var = (q27) obj;
        if (this.a.equals(q27Var.f()) && this.b.equals(q27Var.g()) && this.c.equals(q27Var.c()) && this.d.equals(q27Var.e()) && this.e.equals(q27Var.b())) {
            return true;
        }
        return false;
    }

    @Override // o.q27
    public p88 f() {
        return this.a;
    }

    @Override // o.q27
    public String g() {
        return this.b;
    }

    public int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }

    public bz(p88 p88Var, String str, o42 o42Var, a88 a88Var, k32 k32Var) {
        this.a = p88Var;
        this.b = str;
        this.c = o42Var;
        this.d = a88Var;
        this.e = k32Var;
    }
}
