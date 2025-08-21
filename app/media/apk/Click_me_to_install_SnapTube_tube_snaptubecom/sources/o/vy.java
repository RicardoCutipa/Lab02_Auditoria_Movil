package o;

import o.lo3;
/* loaded from: classes2.dex */
public final class vy extends lo3 {
    public final String a;
    public final long b;
    public final long c;

    /* loaded from: classes2.dex */
    public static final class b extends lo3.a {
        public String a;
        public Long b;
        public Long c;

        @Override // o.lo3.a
        public lo3 a() {
            String str = "";
            if (this.a == null) {
                str = " token";
            }
            if (this.b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new vy(this.a, this.b.longValue(), this.c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o.lo3.a
        public lo3.a b(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            throw new NullPointerException("Null token");
        }

        @Override // o.lo3.a
        public lo3.a c(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // o.lo3.a
        public lo3.a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // o.lo3
    public String b() {
        return this.a;
    }

    @Override // o.lo3
    public long c() {
        return this.c;
    }

    @Override // o.lo3
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lo3)) {
            return false;
        }
        lo3 lo3Var = (lo3) obj;
        if (this.a.equals(lo3Var.b()) && this.b == lo3Var.d() && this.c == lo3Var.c()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j = this.b;
        long j2 = this.c;
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.b + ", tokenCreationTimestamp=" + this.c + "}";
    }

    public vy(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }
}
