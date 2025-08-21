package o;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
/* loaded from: classes.dex */
public final class p59 {
    public static final String s = gb4.f("WorkSpec");
    public static final tv2 t = new a();
    public String a;
    public WorkInfo.State b;
    public String c;
    public String d;
    public androidx.work.b e;
    public androidx.work.b f;
    public long g;
    public long h;
    public long i;
    public h31 j;
    public int k;
    public BackoffPolicy l;
    public long m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public long f628o;
    public long p;
    public boolean q;
    public OutOfQuotaPolicy r;

    /* loaded from: classes.dex */
    public class a implements tv2 {
        @Override // o.tv2
        /* renamed from: a */
        public List apply(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((c) it2.next()).a());
            }
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public String a;
        public WorkInfo.State b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.b != bVar.b) {
                return false;
            }
            return this.a.equals(bVar.a);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public String a;
        public WorkInfo.State b;
        public androidx.work.b c;
        public int d;
        public List e;
        public List f;

        public WorkInfo a() {
            androidx.work.b bVar;
            List list = this.f;
            if (list != null && !list.isEmpty()) {
                bVar = (androidx.work.b) this.f.get(0);
            } else {
                bVar = androidx.work.b.c;
            }
            return new WorkInfo(UUID.fromString(this.a), this.b, this.c, this.e, bVar, this.d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.d != cVar.d) {
                return false;
            }
            String str = this.a;
            if (str == null ? cVar.a != null : !str.equals(cVar.a)) {
                return false;
            }
            if (this.b != cVar.b) {
                return false;
            }
            androidx.work.b bVar = this.c;
            if (bVar == null ? cVar.c != null : !bVar.equals(cVar.c)) {
                return false;
            }
            List list = this.e;
            if (list == null ? cVar.e != null : !list.equals(cVar.e)) {
                return false;
            }
            List list2 = this.f;
            List list3 = cVar.f;
            if (list2 != null) {
                return list2.equals(list3);
            }
            if (list3 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            String str = this.a;
            int i5 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i6 = i * 31;
            WorkInfo.State state = this.b;
            if (state != null) {
                i2 = state.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 31;
            androidx.work.b bVar = this.c;
            if (bVar != null) {
                i3 = bVar.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (((i7 + i3) * 31) + this.d) * 31;
            List list = this.e;
            if (list != null) {
                i4 = list.hashCode();
            } else {
                i4 = 0;
            }
            int i9 = (i8 + i4) * 31;
            List list2 = this.f;
            if (list2 != null) {
                i5 = list2.hashCode();
            }
            return i9 + i5;
        }
    }

    public p59(String str, String str2) {
        this.b = WorkInfo.State.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.c;
        this.e = bVar;
        this.f = bVar;
        this.j = h31.i;
        this.l = BackoffPolicy.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = str;
        this.c = str2;
    }

    public long a() {
        long j;
        long scalb;
        if (c()) {
            if (this.l == BackoffPolicy.LINEAR) {
                scalb = this.m * this.k;
            } else {
                scalb = Math.scalb((float) this.m, this.k - 1);
            }
            return this.n + Math.min(18000000L, scalb);
        }
        long j2 = 0;
        if (d()) {
            long currentTimeMillis = System.currentTimeMillis();
            long j3 = this.n;
            if (j3 == 0) {
                j = currentTimeMillis + this.g;
            } else {
                j = j3;
            }
            long j4 = this.i;
            long j5 = this.h;
            if (j4 != j5) {
                if (j3 == 0) {
                    j2 = j4 * (-1);
                }
                return j + j5 + j2;
            }
            if (j3 != 0) {
                j2 = j5;
            }
            return j + j2;
        }
        long j6 = this.n;
        if (j6 == 0) {
            j6 = System.currentTimeMillis();
        }
        return j6 + this.g;
    }

    public boolean b() {
        return !h31.i.equals(this.j);
    }

    public boolean c() {
        if (this.b == WorkInfo.State.ENQUEUED && this.k > 0) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.h != 0) {
            return true;
        }
        return false;
    }

    public void e(long j) {
        if (j < 900000) {
            gb4.c().h(s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            j = 900000;
        }
        f(j, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p59.class != obj.getClass()) {
            return false;
        }
        p59 p59Var = (p59) obj;
        if (this.g != p59Var.g || this.h != p59Var.h || this.i != p59Var.i || this.k != p59Var.k || this.m != p59Var.m || this.n != p59Var.n || this.f628o != p59Var.f628o || this.p != p59Var.p || this.q != p59Var.q || !this.a.equals(p59Var.a) || this.b != p59Var.b || !this.c.equals(p59Var.c)) {
            return false;
        }
        String str = this.d;
        if (str == null ? p59Var.d != null : !str.equals(p59Var.d)) {
            return false;
        }
        if (this.e.equals(p59Var.e) && this.f.equals(p59Var.f) && this.j.equals(p59Var.j) && this.l == p59Var.l && this.r == p59Var.r) {
            return true;
        }
        return false;
    }

    public void f(long j, long j2) {
        if (j < 900000) {
            gb4.c().h(s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            j = 900000;
        }
        if (j2 < 300000) {
            gb4.c().h(s, String.format("Flex duration lesser than minimum allowed value; Changed to %s", 300000L), new Throwable[0]);
            j2 = 300000;
        }
        if (j2 > j) {
            gb4.c().h(s, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j)), new Throwable[0]);
            j2 = j;
        }
        this.h = j;
        this.i = j2;
    }

    public int hashCode() {
        int i;
        int hashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        String str = this.d;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        long j = this.g;
        long j2 = this.h;
        long j3 = this.i;
        long j4 = this.m;
        long j5 = this.n;
        long j6 = this.f628o;
        long j7 = this.p;
        return ((((((((((((((((((((((((((((hashCode + i) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l.hashCode()) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.q ? 1 : 0)) * 31) + this.r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.a + "}";
    }

    public p59(p59 p59Var) {
        this.b = WorkInfo.State.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.c;
        this.e = bVar;
        this.f = bVar;
        this.j = h31.i;
        this.l = BackoffPolicy.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = p59Var.a;
        this.c = p59Var.c;
        this.b = p59Var.b;
        this.d = p59Var.d;
        this.e = new androidx.work.b(p59Var.e);
        this.f = new androidx.work.b(p59Var.f);
        this.g = p59Var.g;
        this.h = p59Var.h;
        this.i = p59Var.i;
        this.j = new h31(p59Var.j);
        this.k = p59Var.k;
        this.l = p59Var.l;
        this.m = p59Var.m;
        this.n = p59Var.n;
        this.f628o = p59Var.f628o;
        this.p = p59Var.p;
        this.q = p59Var.q;
        this.r = p59Var.r;
    }
}
