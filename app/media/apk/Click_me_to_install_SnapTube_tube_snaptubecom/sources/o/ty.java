package o;

import o.o52;
/* loaded from: classes2.dex */
public final class ty extends o52 {
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    /* loaded from: classes2.dex */
    public static final class b extends o52.a {
        public Long a;
        public Integer b;
        public Integer c;
        public Long d;
        public Integer e;

        @Override // o.o52.a
        public o52 a() {
            String str = "";
            if (this.a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.b == null) {
                str = str + " loadBatchSize";
            }
            if (this.c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new ty(this.a.longValue(), this.b.intValue(), this.c.intValue(), this.d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o.o52.a
        public o52.a b(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // o.o52.a
        public o52.a c(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // o.o52.a
        public o52.a d(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // o.o52.a
        public o52.a e(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // o.o52.a
        public o52.a f(long j) {
            this.a = Long.valueOf(j);
            return this;
        }
    }

    @Override // o.o52
    public int b() {
        return this.d;
    }

    @Override // o.o52
    public long c() {
        return this.e;
    }

    @Override // o.o52
    public int d() {
        return this.c;
    }

    @Override // o.o52
    public int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o52)) {
            return false;
        }
        o52 o52Var = (o52) obj;
        if (this.b == o52Var.f() && this.c == o52Var.d() && this.d == o52Var.b() && this.e == o52Var.c() && this.f == o52Var.e()) {
            return true;
        }
        return false;
    }

    @Override // o.o52
    public long f() {
        return this.b;
    }

    public int hashCode() {
        long j = this.b;
        long j2 = this.e;
        return this.f ^ ((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.b + ", loadBatchSize=" + this.c + ", criticalSectionEnterTimeoutMs=" + this.d + ", eventCleanUpAge=" + this.e + ", maxBlobByteSizePerRow=" + this.f + "}";
    }

    public ty(long j, int i, int i2, long j2, int i3) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }
}
