package o;

import java.io.File;
import java.util.TreeSet;
/* loaded from: classes2.dex */
public final class vf0 {
    public final int a;
    public final String b;
    public final TreeSet c;
    public of1 d;
    public boolean e;

    public vf0(int i, String str) {
        this(i, str, of1.c);
    }

    public void a(za7 za7Var) {
        this.c.add(za7Var);
    }

    public boolean b(h41 h41Var) {
        of1 of1Var = this.d;
        of1 c = of1Var.c(h41Var);
        this.d = c;
        return !c.equals(of1Var);
    }

    public long c(long j, long j2) {
        boolean z;
        boolean z2 = true;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        if (j2 < 0) {
            z2 = false;
        }
        ju.a(z2);
        za7 e = e(j);
        long j3 = Long.MAX_VALUE;
        if (e.b()) {
            if (!e.c()) {
                j3 = e.c;
            }
            return -Math.min(j3, j2);
        }
        long j4 = j + j2;
        if (j4 >= 0) {
            j3 = j4;
        }
        long j5 = e.b + e.c;
        if (j5 < j3) {
            for (za7 za7Var : this.c.tailSet(e, false)) {
                long j6 = za7Var.b;
                if (j6 > j5) {
                    break;
                }
                j5 = Math.max(j5, j6 + za7Var.c);
                if (j5 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j5 - j, j2);
    }

    public of1 d() {
        return this.d;
    }

    public za7 e(long j) {
        za7 i = za7.i(this.b, j);
        za7 za7Var = (za7) this.c.floor(i);
        if (za7Var != null && za7Var.b + za7Var.c > j) {
            return za7Var;
        }
        za7 za7Var2 = (za7) this.c.ceiling(i);
        if (za7Var2 == null) {
            return za7.j(this.b, j);
        }
        return za7.h(this.b, j, za7Var2.b - j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vf0.class != obj.getClass()) {
            return false;
        }
        vf0 vf0Var = (vf0) obj;
        if (this.a == vf0Var.a && this.b.equals(vf0Var.b) && this.c.equals(vf0Var.c) && this.d.equals(vf0Var.d)) {
            return true;
        }
        return false;
    }

    public TreeSet f() {
        return this.c;
    }

    public boolean g() {
        return this.c.isEmpty();
    }

    public boolean h() {
        return this.e;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.d.hashCode();
    }

    public boolean i(rf0 rf0Var) {
        if (this.c.remove(rf0Var)) {
            rf0Var.e.delete();
            return true;
        }
        return false;
    }

    public za7 j(za7 za7Var, long j, boolean z) {
        ju.g(this.c.remove(za7Var));
        File file = za7Var.e;
        if (z) {
            File k = za7.k(file.getParentFile(), this.a, za7Var.b, j);
            if (file.renameTo(k)) {
                file = k;
            } else {
                ga4.i("CachedContent", "Failed to rename " + file + " to " + k);
            }
        }
        za7 d = za7Var.d(file, j);
        this.c.add(d);
        return d;
    }

    public void k(boolean z) {
        this.e = z;
    }

    public vf0(int i, String str, of1 of1Var) {
        this.a = i;
        this.b = str;
        this.d = of1Var;
        this.c = new TreeSet();
    }
}
