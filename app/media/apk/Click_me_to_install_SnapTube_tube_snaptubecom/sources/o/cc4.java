package o;
/* loaded from: classes5.dex */
public abstract class cc4 implements Iterable, ix3 {
    public static final a d = new a(null);
    public final long a;
    public final long b;
    public final long c;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public cc4(long j, long j2, long j3) {
        if (j3 != 0) {
            if (j3 != Long.MIN_VALUE) {
                this.a = j;
                this.b = x56.d(j, j2, j3);
                this.c = j3;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.b;
    }

    @Override // java.lang.Iterable
    /* renamed from: f */
    public ac4 iterator() {
        return new dc4(this.a, this.b, this.c);
    }
}
