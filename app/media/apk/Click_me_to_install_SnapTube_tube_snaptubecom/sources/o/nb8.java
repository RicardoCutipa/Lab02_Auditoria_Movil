package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class nb8 extends o36 {
    public int[] a;
    public int b;

    public /* synthetic */ nb8(int[] iArr, nf1 nf1Var) {
        this(iArr);
    }

    @Override // o.o36
    public /* bridge */ /* synthetic */ Object a() {
        return mb8.a(f());
    }

    @Override // o.o36
    public void b(int i) {
        if (mb8.k(this.a) < i) {
            int[] iArr = this.a;
            int[] copyOf = Arrays.copyOf(iArr, tb6.c(i, mb8.k(iArr) * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = mb8.d(copyOf);
        }
    }

    @Override // o.o36
    public int d() {
        return this.b;
    }

    public final void e(int i) {
        o36.c(this, 0, 1, null);
        int[] iArr = this.a;
        int d = d();
        this.b = d + 1;
        mb8.o(iArr, d, i);
    }

    public int[] f() {
        int[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return mb8.d(copyOf);
    }

    public nb8(int[] iArr) {
        this.a = iArr;
        this.b = mb8.k(iArr);
        b(10);
    }
}
