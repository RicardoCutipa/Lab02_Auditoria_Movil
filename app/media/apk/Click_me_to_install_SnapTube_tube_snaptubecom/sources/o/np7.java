package o;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
/* loaded from: classes.dex */
public class np7 implements oj6 {
    public final List a;
    public final oj6 b;
    public final nt c;

    public np7(List list, oj6 oj6Var, nt ntVar) {
        this.a = list;
        this.b = oj6Var;
        this.c = ntVar;
    }

    public static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e);
                return null;
            }
            return null;
        }
    }

    @Override // o.oj6
    /* renamed from: c */
    public jj6 a(InputStream inputStream, int i, int i2, pj5 pj5Var) {
        byte[] e = e(inputStream);
        if (e == null) {
            return null;
        }
        return this.b.a(ByteBuffer.wrap(e), i, i2, pj5Var);
    }

    @Override // o.oj6
    /* renamed from: d */
    public boolean b(InputStream inputStream, pj5 pj5Var) {
        if (!((Boolean) pj5Var.a(sx2.b)).booleanValue() && com.bumptech.glide.load.a.f(this.a, inputStream, this.c) == ImageHeaderParser.ImageType.GIF) {
            return true;
        }
        return false;
    }
}
