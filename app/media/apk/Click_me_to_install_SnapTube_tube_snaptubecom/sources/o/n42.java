package o;

import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public interface n42 {

    /* loaded from: classes4.dex */
    public static abstract class a implements n42 {
        public int a;
        public String b;
        public long c;

        @Override // o.n42
        public long a() {
            return this.c;
        }

        @Override // o.n42
        public void b(int i) {
            this.a = i;
        }

        @Override // o.n42
        public String c() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            String str = this.b;
            String c = ((n42) obj).c();
            if (str != null) {
                return str.equals(c);
            }
            if (c == null) {
                return true;
            }
            return false;
        }

        @Override // o.n42
        public int getOrder() {
            return this.a;
        }

        public int hashCode() {
            String str = this.b;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Event{order=" + this.a + ", msg='" + this.b + "', cost=" + this.c + '}';
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends a {
        public long d;
        public boolean e;

        public c(String str) {
            this.a = -1;
            this.b = str;
            this.d = System.currentTimeMillis();
        }

        public void d() {
            if (this.e) {
                ProductionEnv.throwExceptForDebugging(new IllegalStateException("illegal end for " + this.b));
            }
            this.c = System.currentTimeMillis() - this.d;
            this.e = true;
        }

        public boolean e() {
            return this.e;
        }
    }

    long a();

    void b(int i);

    String c();

    int getOrder();

    /* loaded from: classes4.dex */
    public static class b extends a {
        public b(String str) {
            this.b = str;
        }

        @Override // o.n42.a, o.n42
        public long a() {
            return -1L;
        }

        @Override // o.n42.a, o.n42
        public int getOrder() {
            return -1;
        }

        @Override // o.n42.a
        public String toString() {
            return "Event{order=" + this.a + ", msg='" + this.b + '}';
        }

        @Override // o.n42.a, o.n42
        public void b(int i) {
        }
    }
}
