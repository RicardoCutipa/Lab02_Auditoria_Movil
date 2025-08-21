package o;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class c18 {
    @NotNull
    private volatile /* synthetic */ int _size = 0;
    public d18[] a;

    public final void a(d18 d18Var) {
        d18Var.b(this);
        d18[] f = f();
        int c = c();
        j(c + 1);
        f[c] = d18Var;
        d18Var.setIndex(c);
        l(c);
    }

    public final d18 b() {
        d18[] d18VarArr = this.a;
        if (d18VarArr != null) {
            return d18VarArr[0];
        }
        return null;
    }

    public final int c() {
        return this._size;
    }

    public final boolean d() {
        if (c() == 0) {
            return true;
        }
        return false;
    }

    public final d18 e() {
        d18 b;
        synchronized (this) {
            b = b();
        }
        return b;
    }

    public final d18[] f() {
        d18[] d18VarArr = this.a;
        if (d18VarArr == null) {
            d18[] d18VarArr2 = new d18[4];
            this.a = d18VarArr2;
            return d18VarArr2;
        } else if (c() >= d18VarArr.length) {
            Object[] copyOf = Arrays.copyOf(d18VarArr, c() * 2);
            cr3.e(copyOf, "copyOf(this, newSize)");
            d18[] d18VarArr3 = (d18[]) copyOf;
            this.a = d18VarArr3;
            return d18VarArr3;
        } else {
            return d18VarArr;
        }
    }

    public final boolean g(d18 d18Var) {
        boolean z;
        synchronized (this) {
            if (d18Var.a() == null) {
                z = false;
            } else {
                h(d18Var.d());
                z = true;
            }
        }
        return z;
    }

    public final d18 h(int i) {
        d18[] d18VarArr = this.a;
        cr3.c(d18VarArr);
        j(c() - 1);
        if (i < c()) {
            m(i, c());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                d18 d18Var = d18VarArr[i];
                cr3.c(d18Var);
                d18 d18Var2 = d18VarArr[i2];
                cr3.c(d18Var2);
                if (((Comparable) d18Var).compareTo(d18Var2) < 0) {
                    m(i, i2);
                    l(i2);
                }
            }
            k(i);
        }
        d18 d18Var3 = d18VarArr[c()];
        cr3.c(d18Var3);
        d18Var3.b(null);
        d18Var3.setIndex(-1);
        d18VarArr[c()] = null;
        return d18Var3;
    }

    public final d18 i() {
        d18 d18Var;
        synchronized (this) {
            if (c() > 0) {
                d18Var = h(0);
            } else {
                d18Var = null;
            }
        }
        return d18Var;
    }

    public final void j(int i) {
        this._size = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
        if (((java.lang.Comparable) r3).compareTo(r4) < 0) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.c()
            if (r1 < r2) goto Lb
            return
        Lb:
            o.d18[] r2 = r5.a
            o.cr3.c(r2)
            int r0 = r0 + 2
            int r3 = r5.c()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            o.cr3.c(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            o.cr3.c(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            o.cr3.c(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            o.cr3.c(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
            return
        L3f:
            r5.m(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.c18.k(int):void");
    }

    public final void l(int i) {
        while (i > 0) {
            d18[] d18VarArr = this.a;
            cr3.c(d18VarArr);
            int i2 = (i - 1) / 2;
            d18 d18Var = d18VarArr[i2];
            cr3.c(d18Var);
            d18 d18Var2 = d18VarArr[i];
            cr3.c(d18Var2);
            if (((Comparable) d18Var).compareTo(d18Var2) <= 0) {
                return;
            }
            m(i, i2);
            i = i2;
        }
    }

    public final void m(int i, int i2) {
        d18[] d18VarArr = this.a;
        cr3.c(d18VarArr);
        d18 d18Var = d18VarArr[i2];
        cr3.c(d18Var);
        d18 d18Var2 = d18VarArr[i];
        cr3.c(d18Var2);
        d18VarArr[i] = d18Var;
        d18VarArr[i2] = d18Var2;
        d18Var.setIndex(i);
        d18Var2.setIndex(i2);
    }
}
