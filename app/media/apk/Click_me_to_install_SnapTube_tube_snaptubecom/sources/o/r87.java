package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class r87 extends o36 {
    public short[] a;
    public int b;

    public r87(short[] sArr) {
        cr3.f(sArr, "bufferWithData");
        this.a = sArr;
        this.b = sArr.length;
        b(10);
    }

    @Override // o.o36
    public void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            short[] copyOf = Arrays.copyOf(sArr, tb6.c(i, sArr.length * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = copyOf;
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
        sArr[d] = s;
    }

    @Override // o.o36
    /* renamed from: f */
    public short[] a() {
        short[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}
