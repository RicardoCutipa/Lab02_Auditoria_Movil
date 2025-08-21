package o;

import java.io.DataOutput;
/* loaded from: classes5.dex */
public final class f34 {
    public final byte[] a;
    public final int b;
    public int c;
    public f34 d;

    public f34(int i) {
        this(new byte[i], 0, 0);
    }

    public static f34 a(int i) {
        if (i >= 256) {
            return new f34(i);
        }
        throw new IllegalArgumentException("256 is the minimum buffer size.");
    }

    public static int c(DataOutput dataOutput, f34 f34Var) {
        int i = 0;
        do {
            int i2 = f34Var.c;
            int i3 = f34Var.b;
            int i4 = i2 - i3;
            if (i4 > 0) {
                dataOutput.write(f34Var.a, i3, i4);
                i += i4;
            }
            f34Var = f34Var.d;
        } while (f34Var != null);
        return i;
    }

    public f34 b() {
        this.d = null;
        this.c = this.b;
        return this;
    }

    public f34(int i, f34 f34Var) {
        this(new byte[i], 0, 0, f34Var);
    }

    public f34(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
    }

    public f34(byte[] bArr, int i, f34 f34Var) {
        this(bArr, i, i);
        f34Var.d = this;
    }

    public f34(byte[] bArr, int i, int i2, f34 f34Var) {
        this(bArr, i, i2);
        f34Var.d = this;
    }

    public f34(f34 f34Var, f34 f34Var2) {
        this.a = f34Var.a;
        int i = f34Var.c;
        this.b = i;
        this.c = i;
        f34Var2.d = this;
    }
}
