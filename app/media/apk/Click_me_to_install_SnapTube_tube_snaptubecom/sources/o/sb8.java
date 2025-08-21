package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class sb8 extends o36 {
    public long[] a;
    public int b;

    public /* synthetic */ sb8(long[] jArr, nf1 nf1Var) {
        this(jArr);
    }

    @Override // o.o36
    public /* bridge */ /* synthetic */ Object a() {
        return rb8.a(f());
    }

    @Override // o.o36
    public void b(int i) {
        if (rb8.k(this.a) < i) {
            long[] jArr = this.a;
            long[] copyOf = Arrays.copyOf(jArr, tb6.c(i, rb8.k(jArr) * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = rb8.d(copyOf);
        }
    }

    @Override // o.o36
    public int d() {
        return this.b;
    }

    public final void e(long j) {
        o36.c(this, 0, 1, null);
        long[] jArr = this.a;
        int d = d();
        this.b = d + 1;
        rb8.o(jArr, d, j);
    }

    public long[] f() {
        long[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return rb8.d(copyOf);
    }

    public sb8(long[] jArr) {
        this.a = jArr;
        this.b = rb8.k(jArr);
        b(10);
    }
}
