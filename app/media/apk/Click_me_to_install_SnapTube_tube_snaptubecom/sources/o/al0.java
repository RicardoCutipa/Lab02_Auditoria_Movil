package o;
/* loaded from: classes5.dex */
public abstract class al0 implements Iterable, ix3 {
    public static final a d = new a(null);
    public final char a;
    public final char b;
    public final int c;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public al0(char c, char c2, int i) {
        if (i != 0) {
            if (i != Integer.MIN_VALUE) {
                this.a = c;
                this.b = (char) x56.c(c, c2, i);
                this.c = i;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final char d() {
        return this.a;
    }

    public final char e() {
        return this.b;
    }

    @Override // java.lang.Iterable
    /* renamed from: f */
    public yk0 iterator() {
        return new bl0(this.a, this.b, this.c);
    }
}
