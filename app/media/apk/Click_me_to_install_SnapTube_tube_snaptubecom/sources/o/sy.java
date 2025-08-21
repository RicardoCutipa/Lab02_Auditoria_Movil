package o;

import java.util.Map;
import o.x42;
/* loaded from: classes2.dex */
public final class sy extends x42 {
    public final String a;
    public final Integer b;
    public final e32 c;
    public final long d;
    public final long e;
    public final Map f;

    /* loaded from: classes2.dex */
    public static final class b extends x42.a {
        public String a;
        public Integer b;
        public e32 c;
        public Long d;
        public Long e;
        public Map f;

        @Override // o.x42.a
        public x42 d() {
            String str = "";
            if (this.a == null) {
                str = " transportName";
            }
            if (this.c == null) {
                str = str + " encodedPayload";
            }
            if (this.d == null) {
                str = str + " eventMillis";
            }
            if (this.e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new sy(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o.x42.a
        public Map e() {
            Map map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // o.x42.a
        public x42.a f(Map map) {
            if (map != null) {
                this.f = map;
                return this;
            }
            throw new NullPointerException("Null autoMetadata");
        }

        @Override // o.x42.a
        public x42.a g(Integer num) {
            this.b = num;
            return this;
        }

        @Override // o.x42.a
        public x42.a h(e32 e32Var) {
            if (e32Var != null) {
                this.c = e32Var;
                return this;
            }
            throw new NullPointerException("Null encodedPayload");
        }

        @Override // o.x42.a
        public x42.a i(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // o.x42.a
        public x42.a j(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }

        @Override // o.x42.a
        public x42.a k(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    @Override // o.x42
    public Map c() {
        return this.f;
    }

    @Override // o.x42
    public Integer d() {
        return this.b;
    }

    @Override // o.x42
    public e32 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x42)) {
            return false;
        }
        x42 x42Var = (x42) obj;
        if (this.a.equals(x42Var.j()) && ((num = this.b) != null ? num.equals(x42Var.d()) : x42Var.d() == null) && this.c.equals(x42Var.e()) && this.d == x42Var.f() && this.e == x42Var.k() && this.f.equals(x42Var.c())) {
            return true;
        }
        return false;
    }

    @Override // o.x42
    public long f() {
        return this.d;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        long j = this.d;
        long j2 = this.e;
        return ((((((((hashCode2 ^ hashCode) * 1000003) ^ this.c.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    @Override // o.x42
    public String j() {
        return this.a;
    }

    @Override // o.x42
    public long k() {
        return this.e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }

    public sy(String str, Integer num, e32 e32Var, long j, long j2, Map map) {
        this.a = str;
        this.b = num;
        this.c = e32Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }
}
