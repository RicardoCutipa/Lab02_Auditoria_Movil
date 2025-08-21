package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class rb0 extends o36 {
    public boolean[] a;
    public int b;

    public rb0(boolean[] zArr) {
        cr3.f(zArr, "bufferWithData");
        this.a = zArr;
        this.b = zArr.length;
        b(10);
    }

    @Override // o.o36
    public void b(int i) {
        boolean[] zArr = this.a;
        if (zArr.length < i) {
            boolean[] copyOf = Arrays.copyOf(zArr, tb6.c(i, zArr.length * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = copyOf;
        }
    }

    @Override // o.o36
    public int d() {
        return this.b;
    }

    public final void e(boolean z) {
        o36.c(this, 0, 1, null);
        boolean[] zArr = this.a;
        int d = d();
        this.b = d + 1;
        zArr[d] = z;
    }

    @Override // o.o36
    /* renamed from: f */
    public boolean[] a() {
        boolean[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}
