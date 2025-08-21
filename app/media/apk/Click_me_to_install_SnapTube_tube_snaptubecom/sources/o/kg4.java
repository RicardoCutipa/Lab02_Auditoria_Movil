package o;

import android.content.Context;
import com.twmacinta.util.MD5;
import java.io.FilterInputStream;
import java.io.InputStream;
/* loaded from: classes4.dex */
public class kg4 extends FilterInputStream {
    public MD5 a;

    public kg4(Context context, InputStream inputStream) {
        super(inputStream);
        this.a = new MD5(context);
    }

    public byte[] a() {
        return this.a.c();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int read = ((FilterInputStream) this).in.read();
        if (read == -1) {
            return -1;
        }
        if ((read & (-256)) != 0) {
            System.out.println("MD5InputStream.read() got character with (c & ~0xff) != 0)!");
        } else {
            this.a.g(read);
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int read = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (read == -1) {
            return read;
        }
        this.a.k(bArr, i, read);
        return read;
    }
}
