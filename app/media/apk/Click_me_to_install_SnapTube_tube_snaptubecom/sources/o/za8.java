package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class za8 extends o36 {
    public byte[] a;
    public int b;

    public /* synthetic */ za8(byte[] bArr, nf1 nf1Var) {
        this(bArr);
    }

    @Override // o.o36
    public /* bridge */ /* synthetic */ Object a() {
        return ya8.a(f());
    }

    @Override // o.o36
    public void b(int i) {
        if (ya8.k(this.a) < i) {
            byte[] bArr = this.a;
            byte[] copyOf = Arrays.copyOf(bArr, tb6.c(i, ya8.k(bArr) * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = ya8.d(copyOf);
        }
    }

    @Override // o.o36
    public int d() {
        return this.b;
    }

    public final void e(byte b) {
        o36.c(this, 0, 1, null);
        byte[] bArr = this.a;
        int d = d();
        this.b = d + 1;
        ya8.o(bArr, d, b);
    }

    public byte[] f() {
        byte[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return ya8.d(copyOf);
    }

    public za8(byte[] bArr) {
        this.a = bArr;
        this.b = ya8.k(bArr);
        b(10);
    }
}
