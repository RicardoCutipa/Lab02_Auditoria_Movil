package o;

import com.google.android.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class m17 {
    public final rb6 a;
    public final long b;
    public final long c;

    /* loaded from: classes2.dex */
    public static abstract class a extends m17 {
        public final long d;
        public final long e;
        public final List f;

        public a(rb6 rb6Var, long j, long j2, long j3, long j4, List list) {
            super(rb6Var, j, j2);
            this.d = j3;
            this.e = j4;
            this.f = list;
        }

        public long c() {
            return this.d;
        }

        public abstract int d(long j);

        public final long e(long j, long j2) {
            List list = this.f;
            if (list != null) {
                return (((d) list.get((int) (j - this.d))).b * 1000000) / this.b;
            }
            int d = d(j2);
            if (d != -1 && j == (c() + d) - 1) {
                return j2 - g(j);
            }
            return (this.e * 1000000) / this.b;
        }

        public long f(long j, long j2) {
            long c = c();
            long d = d(j2);
            if (d == 0) {
                return c;
            }
            if (this.f == null) {
                long j3 = this.d + (j / ((this.e * 1000000) / this.b));
                if (j3 >= c) {
                    if (d == -1) {
                        return j3;
                    }
                    return Math.min(j3, (c + d) - 1);
                }
                return c;
            }
            long j4 = (d + c) - 1;
            long j5 = c;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                int i = (g(j6) > j ? 1 : (g(j6) == j ? 0 : -1));
                if (i < 0) {
                    j5 = j6 + 1;
                } else if (i > 0) {
                    j4 = j6 - 1;
                } else {
                    return j6;
                }
            }
            if (j5 == c) {
                return j5;
            }
            return j4;
        }

        public final long g(long j) {
            long j2;
            List list = this.f;
            if (list != null) {
                j2 = ((d) list.get((int) (j - this.d))).a - this.c;
            } else {
                j2 = (j - this.d) * this.e;
            }
            return ni8.E0(j2, 1000000L, this.b);
        }

        public abstract rb6 h(bi6 bi6Var, long j);

        public boolean i() {
            if (this.f != null) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends a {
        public final List g;

        public b(rb6 rb6Var, long j, long j2, long j3, long j4, List list, List list2) {
            super(rb6Var, j, j2, j3, j4, list);
            this.g = list2;
        }

        @Override // o.m17.a
        public int d(long j) {
            return this.g.size();
        }

        @Override // o.m17.a
        public rb6 h(bi6 bi6Var, long j) {
            return (rb6) this.g.get((int) (j - this.d));
        }

        @Override // o.m17.a
        public boolean i() {
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static class c extends a {
        public final mg8 g;
        public final mg8 h;
        public final long i;

        public c(rb6 rb6Var, long j, long j2, long j3, long j4, long j5, List list, mg8 mg8Var, mg8 mg8Var2) {
            super(rb6Var, j, j2, j3, j5, list);
            this.g = mg8Var;
            this.h = mg8Var2;
            this.i = j4;
        }

        @Override // o.m17
        public rb6 a(bi6 bi6Var) {
            mg8 mg8Var = this.g;
            if (mg8Var != null) {
                Format format = bi6Var.b;
                return new rb6(mg8Var.a(format.a, 0L, format.e, 0L), 0L, -1L);
            }
            return super.a(bi6Var);
        }

        @Override // o.m17.a
        public int d(long j) {
            List list = this.f;
            if (list != null) {
                return list.size();
            }
            long j2 = this.i;
            if (j2 != -1) {
                return (int) ((j2 - this.d) + 1);
            }
            if (j != C.TIME_UNSET) {
                return (int) ni8.m(j, (this.e * 1000000) / this.b);
            }
            return -1;
        }

        @Override // o.m17.a
        public rb6 h(bi6 bi6Var, long j) {
            long j2;
            List list = this.f;
            if (list != null) {
                j2 = ((d) list.get((int) (j - this.d))).a;
            } else {
                j2 = (j - this.d) * this.e;
            }
            long j3 = j2;
            mg8 mg8Var = this.h;
            Format format = bi6Var.b;
            return new rb6(mg8Var.a(format.a, j, format.e, j3), 0L, -1L);
        }
    }

    /* loaded from: classes2.dex */
    public static class d {
        public final long a;
        public final long b;

        public d(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.a == dVar.a && this.b == dVar.b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.b);
        }
    }

    public m17(rb6 rb6Var, long j, long j2) {
        this.a = rb6Var;
        this.b = j;
        this.c = j2;
    }

    public rb6 a(bi6 bi6Var) {
        return this.a;
    }

    public long b() {
        return ni8.E0(this.c, 1000000L, this.b);
    }

    /* loaded from: classes2.dex */
    public static class e extends m17 {
        public final long d;
        public final long e;

        public e(rb6 rb6Var, long j, long j2, long j3, long j4) {
            super(rb6Var, j, j2);
            this.d = j3;
            this.e = j4;
        }

        public rb6 c() {
            long j = this.e;
            if (j <= 0) {
                return null;
            }
            return new rb6(null, this.d, j);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}
