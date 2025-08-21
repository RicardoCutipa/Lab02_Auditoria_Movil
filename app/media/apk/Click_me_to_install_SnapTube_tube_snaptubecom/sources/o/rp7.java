package o;

import java.io.InputStream;
/* loaded from: classes4.dex */
public class rp7 implements rc8 {
    public final InputStream a;

    public rp7(InputStream inputStream) {
        this.a = inputStream;
    }

    @Override // o.rc8
    public int read(byte[] bArr, int i, int i2) {
        return this.a.read(bArr, i, i2);
    }
}
