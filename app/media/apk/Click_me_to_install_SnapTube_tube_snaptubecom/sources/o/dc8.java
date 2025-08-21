package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class dc8 extends o36 {
    public short[] a;
    public int b;

    public /* synthetic */ dc8(short[] sArr, nf1 nf1Var) {
        this(sArr);
    }

    @Override // o.o36
    public /* bridge */ /* synthetic */ Object a() {
        return cc8.a(f());
    }

    @Override // o.o36
    public void b(int i) {
        if (cc8.k(this.a) < i) {
            short[] sArr = this.a;
            short[] copyOf = Arrays.copyOf(sArr, tb6.c(i, cc8.k(sArr) * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = cc8.d(copyOf);
        }
    }

    @Override // o.o36
    public int d() {
        return this.b;
    }

    public final void e(short s) {
        o36.c(this, 0, 1, null);
        short[] sArr = this.a;
        int d = d();
        this.b = d + 1;
        cc8.o(sArr, d, s);
    }

    public short[] f() {
        short[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return cc8.d(copyOf);
    }

    public dc8(short[] sArr) {
        this.a = sArr;
        this.b = cc8.k(sArr);
        b(10);
    }
}
