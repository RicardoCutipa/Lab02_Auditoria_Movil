package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
/* loaded from: classes.dex */
public class qe0 implements oj6 {
    public static final a f = new a();
    public static final b g = new b();
    public final Context a;
    public final List b;
    public final b c;
    public final a d;
    public final gx2 e;

    /* loaded from: classes.dex */
    public static class a {
        public GifDecoder a(GifDecoder.a aVar, qx2 qx2Var, ByteBuffer byteBuffer, int i) {
            return new com.bumptech.glide.gifdecoder.a(aVar, qx2Var, byteBuffer, i);
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public final Queue a = oi8.f(0);

        public synchronized rx2 a(ByteBuffer byteBuffer) {
            rx2 rx2Var;
            try {
                rx2Var = (rx2) this.a.poll();
                if (rx2Var == null) {
                    rx2Var = new rx2();
                }
            } catch (Throwable th) {
                throw th;
            }
            return rx2Var.p(byteBuffer);
        }

        public synchronized void b(rx2 rx2Var) {
            rx2Var.a();
            this.a.offer(rx2Var);
        }
    }

    public qe0(Context context, List list, la0 la0Var, nt ntVar) {
        this(context, list, la0Var, ntVar, g, f);
    }

    public static int e(qx2 qx2Var, int i, int i2) {
        int highestOneBit;
        int min = Math.min(qx2Var.a() / i2, qx2Var.d() / i);
        if (min == 0) {
            highestOneBit = 0;
        } else {
            highestOneBit = Integer.highestOneBit(min);
        }
        int max = Math.max(1, highestOneBit);
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + SnapAdConstants.KEY_X + i2 + "], actual dimens: [" + qx2Var.d() + SnapAdConstants.KEY_X + qx2Var.a() + "]");
        }
        return max;
    }

    public final lx2 c(ByteBuffer byteBuffer, int i, int i2, rx2 rx2Var, pj5 pj5Var) {
        Bitmap.Config config;
        long b2 = xa4.b();
        try {
            qx2 c = rx2Var.c();
            if (c.b() > 0 && c.c() == 0) {
                if (pj5Var.a(sx2.a) == DecodeFormat.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                GifDecoder a2 = this.d.a(this.e, c, byteBuffer, e(c, i, i2));
                a2.d(config);
                a2.b();
                Bitmap a3 = a2.a();
                if (a3 == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        Log.v("BufferGifDecoder", "Decoded GIF from stream in " + xa4.a(b2));
                    }
                    return null;
                }
                lx2 lx2Var = new lx2(new ix2(this.a, a2, jd8.a(), i, i2, a3));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + xa4.a(b2));
                }
                return lx2Var;
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + xa4.a(b2));
            }
        }
    }

    @Override // o.oj6
    /* renamed from: d */
    public lx2 a(ByteBuffer byteBuffer, int i, int i2, pj5 pj5Var) {
        rx2 a2 = this.c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, a2, pj5Var);
        } finally {
            this.c.b(a2);
        }
    }

    @Override // o.oj6
    /* renamed from: f */
    public boolean b(ByteBuffer byteBuffer, pj5 pj5Var) {
        if (!((Boolean) pj5Var.a(sx2.b)).booleanValue() && com.bumptech.glide.load.a.g(this.b, byteBuffer) == ImageHeaderParser.ImageType.GIF) {
            return true;
        }
        return false;
    }

    public qe0(Context context, List list, la0 la0Var, nt ntVar, b bVar, a aVar) {
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = aVar;
        this.e = new gx2(la0Var, ntVar);
        this.c = bVar;
    }
}
