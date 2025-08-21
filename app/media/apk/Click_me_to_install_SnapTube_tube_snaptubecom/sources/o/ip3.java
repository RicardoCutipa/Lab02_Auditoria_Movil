package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class ip3 extends o36 {
    public int[] a;
    public int b;

    public ip3(int[] iArr) {
        cr3.f(iArr, "bufferWithData");
        this.a = iArr;
        this.b = iArr.length;
        b(10);
    }

    @Override // o.o36
    public void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int[] copyOf = Arrays.copyOf(iArr, tb6.c(i, iArr.length * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = copyOf;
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
        iArr[d] = i;
    }

    @Override // o.o36
    /* renamed from: f */
    public int[] a() {
        int[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}
