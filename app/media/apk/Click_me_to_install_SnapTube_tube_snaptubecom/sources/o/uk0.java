package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class uk0 extends o36 {
    public char[] a;
    public int b;

    public uk0(char[] cArr) {
        cr3.f(cArr, "bufferWithData");
        this.a = cArr;
        this.b = cArr.length;
        b(10);
    }

    @Override // o.o36
    public void b(int i) {
        char[] cArr = this.a;
        if (cArr.length < i) {
            char[] copyOf = Arrays.copyOf(cArr, tb6.c(i, cArr.length * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = copyOf;
        }
    }

    @Override // o.o36
    public int d() {
        return this.b;
    }

    public final void e(char c) {
        o36.c(this, 0, 1, null);
        char[] cArr = this.a;
        int d = d();
        this.b = d + 1;
        cArr[d] = c;
    }

    @Override // o.o36
    /* renamed from: f */
    public char[] a() {
        char[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}
