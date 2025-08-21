package o;
/* loaded from: classes2.dex */
public interface h17 {

    /* loaded from: classes2.dex */
    public static final class a {
        public final j17 a;
        public final j17 b;

        public a(j17 j17Var) {
            this(j17Var, j17Var);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.a.equals(aVar.a) && this.b.equals(aVar.b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.a);
            if (this.a.equals(this.b)) {
                str = "";
            } else {
                str = ", " + this.b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(j17 j17Var, j17 j17Var2) {
            this.a = (j17) ju.e(j17Var);
            this.b = (j17) ju.e(j17Var2);
        }
    }

    /* loaded from: classes2.dex */
    public static class b implements h17 {
        public final long a;
        public final a b;

        public b(long j) {
            this(j, 0L);
        }

        @Override // o.h17
        public long getDurationUs() {
            return this.a;
        }

        @Override // o.h17
        public a getSeekPoints(long j) {
            return this.b;
        }

        @Override // o.h17
        public boolean isSeekable() {
            return false;
        }

        public b(long j, long j2) {
            this.a = j;
            this.b = new a(j2 == 0 ? j17.c : new j17(0L, j2));
        }
    }

    long getDurationUs();

    a getSeekPoints(long j);

    boolean isSeekable();
}
