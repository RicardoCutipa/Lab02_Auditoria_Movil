package o;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;
/* loaded from: classes.dex */
public final class gx2 implements GifDecoder.a {
    public final la0 a;
    public final nt b;

    public gx2(la0 la0Var, nt ntVar) {
        this.a = la0Var;
        this.b = ntVar;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    public void a(Bitmap bitmap) {
        this.a.b(bitmap);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    public byte[] b(int i) {
        nt ntVar = this.b;
        if (ntVar == null) {
            return new byte[i];
        }
        return (byte[]) ntVar.d(i, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    public Bitmap c(int i, int i2, Bitmap.Config config) {
        return this.a.d(i, i2, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    public int[] d(int i) {
        nt ntVar = this.b;
        if (ntVar == null) {
            return new int[i];
        }
        return (int[]) ntVar.d(i, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    public void e(byte[] bArr) {
        nt ntVar = this.b;
        if (ntVar == null) {
            return;
        }
        ntVar.put(bArr);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.a
    public void f(int[] iArr) {
        nt ntVar = this.b;
        if (ntVar == null) {
            return;
        }
        ntVar.put(iArr);
    }
}
