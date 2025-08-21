package o;
/* loaded from: classes2.dex */
public final class cp7 {
    public static final cp7 c = new a().a();
    public final long a;
    public final long b;

    /* loaded from: classes2.dex */
    public static final class a {
        public long a = 0;
        public long b = 0;

        public cp7 a() {
            return new cp7(this.a, this.b);
        }

        public a b(long j) {
            this.a = j;
            return this;
        }

        public a c(long j) {
            this.b = j;
            return this;
        }
    }

    public cp7(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }
}
