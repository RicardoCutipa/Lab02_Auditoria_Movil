package o;

import io.protostuff.WriteSink;
import java.io.OutputStream;
/* loaded from: classes5.dex */
public abstract class h69 {
    public final f34 a;
    public f34 b;
    public int c;
    public final int d;
    public final OutputStream e;
    public final WriteSink f;

    public h69(f34 f34Var) {
        this(f34Var, 512);
    }

    public int i(f34 f34Var, byte[] bArr, int i, int i2) {
        this.e.write(bArr, i, i2);
        return f34Var.b;
    }

    public int j(byte[] bArr, int i, int i2) {
        this.e.write(bArr, i, i2);
        return i;
    }

    public int k(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        this.e.write(bArr, i, i2);
        this.e.write(bArr2, i3, i4);
        return i;
    }

    public h69(f34 f34Var, int i) {
        this.c = 0;
        this.b = f34Var;
        this.a = f34Var;
        this.d = i;
        this.e = null;
        this.f = WriteSink.BUFFERED;
    }
}
