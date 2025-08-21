package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import coil.size.PixelSize;
import coil.size.Size;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
/* loaded from: classes.dex */
public final class fa0 implements me1 {
    public static final a c = new a(null);
    public static final String[] d = {"image/jpeg", "image/webp", "image/heic", "image/heif"};
    public final Context a;
    public final Paint b;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends fq2 {
        public Exception a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(bi7 bi7Var) {
            super(bi7Var);
            cr3.f(bi7Var, "delegate");
        }

        public final Exception a() {
            return this.a;
        }

        @Override // o.fq2, o.bi7
        public long read(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "sink");
            try {
                return super.read(qd0Var, j);
            } catch (Exception e) {
                this.a = e;
                throw e;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends InputStream {
        public final InputStream a;
        public volatile int b;

        public c(InputStream inputStream) {
            cr3.f(inputStream, "delegate");
            this.a = inputStream;
            this.b = 1073741824;
        }

        public final int a(int i) {
            if (i == -1) {
                this.b = 0;
            }
            return i;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.b;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }

        @Override // java.io.InputStream
        public int read() {
            return a(this.a.read());
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            return this.a.skip(j);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) {
            cr3.f(bArr, "b");
            return a(this.a.read(bArr));
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            cr3.f(bArr, "b");
            return a(this.a.read(bArr, i, i2));
        }
    }

    public fa0(Context context) {
        cr3.f(context, "context");
        this.a = context;
        this.b = new Paint(3);
    }

    @Override // o.me1
    public boolean a(ud0 ud0Var, String str) {
        cr3.f(ud0Var, "source");
        return true;
    }

    @Override // o.me1
    public Object b(ma0 ma0Var, ud0 ud0Var, Size size, rj5 rj5Var, Continuation continuation) {
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        try {
            zq3 zq3Var = new zq3(kh0Var, ud0Var);
            kh0Var.resumeWith(Result.m508constructorimpl(f(ma0Var, zq3Var, size, rj5Var)));
            zq3Var.a();
            Object u = kh0Var.u();
            if (u == dr3.f()) {
                be1.c(continuation);
            }
            return u;
        } catch (Exception e) {
            if (!(e instanceof InterruptedException) && !(e instanceof InterruptedIOException)) {
                throw e;
            }
            Throwable initCause = new CancellationException("Blocking call was interrupted due to parent cancellation.").initCause(e);
            cr3.e(initCause, "CancellationException(\"Blocking call was interrupted due to parent cancellation.\").initCause(exception)");
            throw initCause;
        }
    }

    public final Bitmap d(ma0 ma0Var, Bitmap bitmap, Bitmap.Config config, boolean z, int i) {
        boolean z2;
        Bitmap bitmap2;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width = bitmap.getWidth() / 2.0f;
        float height = bitmap.getHeight() / 2.0f;
        if (z) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        if (z2) {
            matrix.postRotate(i, width, height);
        }
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        float f = rectF.left;
        if (f != 0.0f || rectF.top != 0.0f) {
            matrix.postTranslate(-f, -rectF.top);
        }
        if (i != 90 && i != 270) {
            bitmap2 = ma0Var.get(bitmap.getWidth(), bitmap.getHeight(), config);
        } else {
            bitmap2 = ma0Var.get(bitmap.getHeight(), bitmap.getWidth(), config);
        }
        new Canvas(bitmap2).drawBitmap(bitmap, matrix, this.b);
        ma0Var.b(bitmap);
        return bitmap2;
    }

    public final Bitmap.Config e(BitmapFactory.Options options, rj5 rj5Var, boolean z, int i) {
        Bitmap.Config config;
        Bitmap.Config config2;
        Bitmap.Config config3;
        Bitmap.Config config4;
        Bitmap.Config d2 = rj5Var.d();
        if (z || i > 0) {
            d2 = o.b.e(d2);
        }
        if (rj5Var.b() && d2 == Bitmap.Config.ARGB_8888 && cr3.a(options.outMimeType, "image/jpeg")) {
            d2 = Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            config = options.outConfig;
            config2 = Bitmap.Config.RGBA_F16;
            if (config == config2) {
                config3 = Bitmap.Config.HARDWARE;
                if (d2 != config3) {
                    config4 = Bitmap.Config.RGBA_F16;
                    return config4;
                }
                return d2;
            }
            return d2;
        }
        return d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Throwable, android.graphics.Rect] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v29 */
    public final ie1 f(ma0 ma0Var, bi7 bi7Var, Size size, rj5 rj5Var) {
        boolean z;
        int i;
        boolean z2;
        int i2;
        int i3;
        boolean z3;
        String str;
        int i4;
        Bitmap bitmap;
        boolean z4;
        int i5;
        boolean z5;
        Bitmap d2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        b bVar = new b(bi7Var);
        ud0 d3 = se5.d(bVar);
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(d3.peek().inputStream(), null, options);
        Exception a2 = bVar.a();
        if (a2 == null) {
            options.inJustDecodeBounds = false;
            if (g(options.outMimeType)) {
                ExifInterface exifInterface = new ExifInterface(new c(d3.peek().inputStream()));
                Exception a3 = bVar.a();
                if (a3 == null) {
                    z = exifInterface.s();
                    i = exifInterface.l();
                } else {
                    throw a3;
                }
            } else {
                z = false;
                i = 0;
            }
            if (i != 90 && i != 270) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                i2 = options.outHeight;
            } else {
                i2 = options.outWidth;
            }
            if (z2) {
                i3 = options.outWidth;
            } else {
                i3 = options.outHeight;
            }
            options.inPreferredConfig = e(options, rj5Var, z, i);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 26 && rj5Var.c() != null) {
                options.inPreferredColorSpace = rj5Var.c();
            }
            options.inPremultiplied = rj5Var.j();
            if (i6 < 24) {
                z3 = true;
            } else {
                z3 = false;
            }
            options.inMutable = z3;
            options.inScaled = false;
            int i7 = options.outWidth;
            if (i7 <= 0 || (i5 = options.outHeight) <= 0) {
                str = "inPreferredConfig";
                i4 = i;
                options.inSampleSize = 1;
                options.inScaled = false;
                bitmap = 0;
                options.inBitmap = null;
            } else {
                if (!(size instanceof PixelSize)) {
                    options.inSampleSize = 1;
                    options.inScaled = false;
                    if (z3) {
                        Bitmap.Config config = options.inPreferredConfig;
                        cr3.e(config, "inPreferredConfig");
                        options.inBitmap = ma0Var.d(i7, i5, config);
                    }
                } else {
                    PixelSize pixelSize = (PixelSize) size;
                    int a4 = pixelSize.a();
                    int b2 = pixelSize.b();
                    int a5 = je1.a(i2, i3, a4, b2, rj5Var.k());
                    options.inSampleSize = a5;
                    double c2 = je1.c(i2 / a5, i3 / a5, a4, b2, rj5Var.k());
                    if (rj5Var.a()) {
                        c2 = tb6.e(c2, 1.0d);
                    }
                    if (c2 == 1.0d) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z6 = !z5;
                    options.inScaled = z6;
                    if (z6) {
                        if (c2 > 1.0d) {
                            options.inDensity = bj4.a(Integer.MAX_VALUE / c2);
                            options.inTargetDensity = Integer.MAX_VALUE;
                        } else {
                            options.inDensity = Integer.MAX_VALUE;
                            options.inTargetDensity = bj4.a(Integer.MAX_VALUE * c2);
                        }
                    }
                    if (options.inMutable) {
                        int i8 = options.inSampleSize;
                        if (i8 == 1 && !options.inScaled) {
                            int i9 = options.outWidth;
                            int i10 = options.outHeight;
                            Bitmap.Config config2 = options.inPreferredConfig;
                            cr3.e(config2, "inPreferredConfig");
                            d2 = ma0Var.d(i9, i10, config2);
                            str = "inPreferredConfig";
                            i4 = i;
                        } else {
                            i4 = i;
                            Bitmap.Config config3 = options.inPreferredConfig;
                            str = "inPreferredConfig";
                            cr3.e(config3, str);
                            d2 = ma0Var.d((int) Math.ceil(((options.outWidth / i8) * c2) + 0.5d), (int) Math.ceil((c2 * (options.outHeight / i8)) + 0.5d), config3);
                        }
                        options.inBitmap = d2;
                        bitmap = 0;
                    }
                }
                str = "inPreferredConfig";
                i4 = i;
                bitmap = 0;
            }
            Bitmap bitmap2 = options.inBitmap;
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(d3.inputStream(), bitmap, options);
                bu0.a(d3, bitmap);
                try {
                    Exception a6 = bVar.a();
                    if (a6 == null) {
                        if (decodeStream != null) {
                            decodeStream.setDensity(rj5Var.e().getResources().getDisplayMetrics().densityDpi);
                            Bitmap.Config config4 = options.inPreferredConfig;
                            cr3.e(config4, str);
                            Bitmap d4 = d(ma0Var, decodeStream, config4, z, i4);
                            Resources resources = this.a.getResources();
                            cr3.e(resources, "context.resources");
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, d4);
                            if (options.inSampleSize <= 1 && !options.inScaled) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            return new ie1(bitmapDrawable, z4);
                        }
                        throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.".toString());
                    }
                    throw a6;
                } catch (Throwable th) {
                    th = th;
                    bitmap = decodeStream;
                    if (bitmap2 != null) {
                        ma0Var.b(bitmap2);
                    }
                    if (bitmap != bitmap2 && bitmap != 0) {
                        ma0Var.b(bitmap);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            throw a2;
        }
    }

    public final boolean g(String str) {
        if (str != null && ArraysKt___ArraysKt.s(d, str)) {
            return true;
        }
        return false;
    }
}
