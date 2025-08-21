package o;

import java.util.Arrays;
/* loaded from: classes5.dex */
public final class he0 extends o36 {
    public byte[] a;
    public int b;

    public he0(byte[] bArr) {
        cr3.f(bArr, "bufferWithData");
        this.a = bArr;
        this.b = bArr.length;
        b(10);
    }

    @Override // o.o36
    public void b(int i) {
        byte[] bArr = this.a;
        if (bArr.length < i) {
            byte[] copyOf = Arrays.copyOf(bArr, tb6.c(i, bArr.length * 2));
            cr3.e(copyOf, "copyOf(this, newSize)");
            this.a = copyOf;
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
        bArr[d] = b;
    }

    @Override // o.o36
    /* renamed from: f */
    public byte[] a() {
        byte[] copyOf = Arrays.copyOf(this.a, d());
        cr3.e(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}
