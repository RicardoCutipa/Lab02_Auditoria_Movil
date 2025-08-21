package o;

import android.content.SharedPreferences;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public abstract class n38 {
    public static final a c = new a(null);
    public final SharedPreferences a;
    public final jp7 b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public int a;
        public final long b;
        public long c;

        public b(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        public final long a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }

        public final long c() {
            return this.c;
        }

        public final void d(int i) {
            this.a = i;
        }

        public final void e(long j) {
            this.c = j;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.a == bVar.a && this.b == bVar.b && this.c == bVar.c) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((this.a * 31) + gq5.a(this.b)) * 31) + gq5.a(this.c);
        }

        public String toString() {
            int i = this.a;
            long j = this.b;
            long j2 = this.c;
            return i + ":" + j + ":" + j2;
        }
    }

    public n38(SharedPreferences sharedPreferences, jp7 jp7Var) {
        cr3.f(sharedPreferences, "sp");
        cr3.f(jp7Var, "strategy");
        this.a = sharedPreferences;
        this.b = jp7Var;
    }

    public final int a(String str) {
        cr3.f(str, "key");
        b d = d(this.a.getString(str, ""));
        if (d != null && !this.b.a(d.a())) {
            return d.b();
        }
        this.a.edit().remove(str).apply();
        return 0;
    }

    public final long b(String str) {
        cr3.f(str, "key");
        b d = d(this.a.getString(str, ""));
        if (d != null) {
            return d.c();
        }
        return -1L;
    }

    public final void c(String str) {
        cr3.f(str, "key");
        b d = d(this.a.getString(str, ""));
        if (d != null && !this.b.a(d.a())) {
            if (d.b() < Integer.MAX_VALUE) {
                d.d(d.b() + 1);
            }
            d.e(System.currentTimeMillis());
            this.a.edit().putString(str, d.toString()).apply();
            return;
        }
        this.a.edit().putString(str, new b(1, System.currentTimeMillis(), System.currentTimeMillis()).toString()).apply();
    }

    public final b d(String str) {
        List C0;
        if (str == null || (C0 = StringsKt__StringsKt.C0(str, new String[]{":"}, false, 0, 6, null)) == null || C0.isEmpty() || C0.size() != 3 || vq7.m((String) C0.get(0)) == null || vq7.o((String) C0.get(1)) == null || vq7.o((String) C0.get(2)) == null) {
            return null;
        }
        return new b(Integer.parseInt((String) C0.get(0)), Long.parseLong((String) C0.get(1)), Long.parseLong((String) C0.get(2)));
    }
}
