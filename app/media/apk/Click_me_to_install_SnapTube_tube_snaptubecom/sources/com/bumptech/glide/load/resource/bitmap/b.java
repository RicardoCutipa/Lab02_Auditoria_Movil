package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.c;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import o.ej5;
import o.jj6;
import o.la0;
import o.m13;
import o.nt;
import o.oi8;
import o.pj5;
import o.qa0;
import o.w16;
import o.xa4;
import o.z78;
/* loaded from: classes.dex */
public final class b {
    public static final ej5 f = ej5.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);
    public static final ej5 g = ej5.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    public static final ej5 h = DownsampleStrategy.h;
    public static final ej5 i;
    public static final ej5 j;
    public static final Set k;
    public static final InterfaceC0069b l;
    public static final Set m;
    public static final Queue n;
    public final la0 a;
    public final DisplayMetrics b;
    public final nt c;
    public final List d;
    public final m13 e = m13.b();

    /* renamed from: com.bumptech.glide.load.resource.bitmap.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0069b {
        void a();

        void b(la0 la0Var, Bitmap bitmap);
    }

    static {
        Boolean bool = Boolean.FALSE;
        i = ej5.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        j = ej5.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        l = new a();
        m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        n = oi8.f(0);
    }

    public b(List list, DisplayMetrics displayMetrics, la0 la0Var, nt ntVar) {
        this.d = list;
        this.b = (DisplayMetrics) w16.d(displayMetrics);
        this.a = (la0) w16.d(la0Var);
        this.c = (nt) w16.d(ntVar);
    }

    public static int a(double d) {
        int l2 = l(d);
        int x = x(l2 * d);
        return x((d / (x / l2)) * x);
    }

    public static void c(ImageHeaderParser.ImageType imageType, c cVar, InterfaceC0069b interfaceC0069b, la0 la0Var, DownsampleStrategy downsampleStrategy, int i2, int i3, int i4, int i5, int i6, BitmapFactory.Options options) {
        int i7;
        int i8;
        int min;
        int i9;
        int floor;
        double floor2;
        int i10;
        if (i3 > 0 && i4 > 0) {
            if (r(i2)) {
                i8 = i3;
                i7 = i4;
            } else {
                i7 = i3;
                i8 = i4;
            }
            float b = downsampleStrategy.b(i7, i8, i5, i6);
            if (b <= 0.0f) {
                throw new IllegalArgumentException("Cannot scale with factor: " + b + " from: " + downsampleStrategy + ", source: [" + i3 + SnapAdConstants.KEY_X + i4 + "], target: [" + i5 + SnapAdConstants.KEY_X + i6 + "]");
            }
            DownsampleStrategy.SampleSizeRounding a2 = downsampleStrategy.a(i7, i8, i5, i6);
            if (a2 != null) {
                float f2 = i7;
                float f3 = i8;
                int x = i7 / x(b * f2);
                int x2 = i8 / x(b * f3);
                DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
                if (a2 == sampleSizeRounding) {
                    min = Math.max(x, x2);
                } else {
                    min = Math.min(x, x2);
                }
                int i11 = Build.VERSION.SDK_INT;
                if (i11 > 23 || !k.contains(options.outMimeType)) {
                    int max = Math.max(1, Integer.highestOneBit(min));
                    if (a2 == sampleSizeRounding && max < 1.0f / b) {
                        max <<= 1;
                    }
                    i9 = max;
                } else {
                    i9 = 1;
                }
                options.inSampleSize = i9;
                if (imageType == ImageHeaderParser.ImageType.JPEG) {
                    float min2 = Math.min(i9, 8);
                    floor = (int) Math.ceil(f2 / min2);
                    i10 = (int) Math.ceil(f3 / min2);
                    int i12 = i9 / 8;
                    if (i12 > 0) {
                        floor /= i12;
                        i10 /= i12;
                    }
                } else {
                    if (imageType != ImageHeaderParser.ImageType.PNG && imageType != ImageHeaderParser.ImageType.PNG_A) {
                        if (imageType.isWebp()) {
                            if (i11 >= 24) {
                                float f4 = i9;
                                floor = Math.round(f2 / f4);
                                i10 = Math.round(f3 / f4);
                            } else {
                                float f5 = i9;
                                floor = (int) Math.floor(f2 / f5);
                                floor2 = Math.floor(f3 / f5);
                            }
                        } else if (i7 % i9 == 0 && i8 % i9 == 0) {
                            floor = i7 / i9;
                            i10 = i8 / i9;
                        } else {
                            int[] m2 = m(cVar, options, interfaceC0069b, la0Var);
                            floor = m2[0];
                            i10 = m2[1];
                        }
                    } else {
                        float f6 = i9;
                        floor = (int) Math.floor(f2 / f6);
                        floor2 = Math.floor(f3 / f6);
                    }
                    i10 = (int) floor2;
                }
                double b2 = downsampleStrategy.b(floor, i10, i5, i6);
                options.inTargetDensity = a(b2);
                options.inDensity = l(b2);
                if (s(options)) {
                    options.inScaled = true;
                } else {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                }
                if (Log.isLoggable("DownsamplerX", 2)) {
                    Log.v("DownsamplerX", "Calculate scaling, source: [" + i3 + SnapAdConstants.KEY_X + i4 + "], degreesToRotate: " + i2 + ", target: [" + i5 + SnapAdConstants.KEY_X + i6 + "], power of two scaled: [" + floor + SnapAdConstants.KEY_X + i10 + "], exact scale factor: " + b + ", power of 2 sample size: " + i9 + ", adjusted scale factor: " + b2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Cannot round with null rounding");
        } else if (Log.isLoggable("DownsamplerX", 3)) {
            Log.d("DownsamplerX", "Unable to determine dimensions for: " + imageType + " with target [" + i5 + SnapAdConstants.KEY_X + i6 + "]");
        }
    }

    public static Bitmap i(c cVar, BitmapFactory.Options options, InterfaceC0069b interfaceC0069b, la0 la0Var) {
        if (!options.inJustDecodeBounds) {
            interfaceC0069b.a();
            cVar.b();
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        String str = options.outMimeType;
        z78.i().lock();
        try {
            try {
                Bitmap a2 = cVar.a(options);
                z78.i().unlock();
                return a2;
            } catch (IllegalArgumentException e) {
                IOException u = u(e, i2, i3, str, options);
                if (Log.isLoggable("DownsamplerX", 3)) {
                    Log.d("DownsamplerX", "Failed to decode with inBitmap, trying again without Bitmap re-use", u);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap != null) {
                    try {
                        la0Var.b(bitmap);
                        options.inBitmap = null;
                        Bitmap i4 = i(cVar, options, interfaceC0069b, la0Var);
                        z78.i().unlock();
                        return i4;
                    } catch (IOException unused) {
                        throw u;
                    }
                }
                throw u;
            }
        } catch (Throwable th) {
            z78.i().unlock();
            throw th;
        }
    }

    public static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + SnapAdConstants.KEY_X + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options options;
        synchronized (b.class) {
            Queue queue = n;
            synchronized (queue) {
                options = (BitmapFactory.Options) queue.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                w(options);
            }
        }
        return options;
    }

    public static int l(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    public static int[] m(c cVar, BitmapFactory.Options options, InterfaceC0069b interfaceC0069b, la0 la0Var) {
        options.inJustDecodeBounds = true;
        i(cVar, options, interfaceC0069b, la0Var);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    public static boolean r(int i2) {
        return i2 == 90 || i2 == 270;
    }

    public static boolean s(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        if (i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2) {
            return true;
        }
        return false;
    }

    public static void t(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        Log.v("DownsamplerX", "Decoded " + j(bitmap) + " from [" + i2 + SnapAdConstants.KEY_X + i3 + "] " + str + " with inBitmap " + n(options) + " for [" + i4 + SnapAdConstants.KEY_X + i5 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + xa4.a(j2));
    }

    public static IOException u(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    public static void v(BitmapFactory.Options options) {
        w(options);
        Queue queue = n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static int x(double d) {
        return (int) (d + 0.5d);
    }

    public static void y(BitmapFactory.Options options, la0 la0Var, int i2, int i3) {
        Bitmap.Config config;
        Bitmap.Config config2;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            Bitmap.Config config3 = options.inPreferredConfig;
            config2 = Bitmap.Config.HARDWARE;
            if (config3 == config2) {
                return;
            }
            config = options.inPreferredConfig;
        } else {
            config = null;
        }
        if (i4 >= 26 && config == null) {
            config = options.outConfig;
        }
        options.inBitmap = la0Var.d(i2, i3, config);
    }

    public final void b(c cVar, DecodeFormat decodeFormat, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        boolean z3;
        Bitmap.Config config;
        if (this.e.i(i2, i3, options, z, z2)) {
            return;
        }
        if (decodeFormat != DecodeFormat.PREFER_ARGB_8888) {
            try {
                z3 = cVar.d().hasAlpha();
            } catch (IOException e) {
                if (Log.isLoggable("DownsamplerX", 3)) {
                    Log.d("DownsamplerX", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e);
                }
                z3 = false;
            }
            if (z3) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            options.inPreferredConfig = config;
            if (config == Bitmap.Config.RGB_565) {
                options.inDither = true;
                return;
            }
            return;
        }
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
    }

    public jj6 d(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, pj5 pj5Var) {
        return e(new c.C0070c(parcelFileDescriptor, this.d, this.c), i2, i3, pj5Var, l);
    }

    public final jj6 e(c cVar, int i2, int i3, pj5 pj5Var, InterfaceC0069b interfaceC0069b) {
        boolean z;
        byte[] bArr = (byte[]) this.c.d(65536, byte[].class);
        BitmapFactory.Options k2 = k();
        k2.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) pj5Var.a(f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) pj5Var.a(g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) pj5Var.a(DownsampleStrategy.h);
        boolean booleanValue = ((Boolean) pj5Var.a(i)).booleanValue();
        ej5 ej5Var = j;
        if (pj5Var.a(ej5Var) != null && ((Boolean) pj5Var.a(ej5Var)).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        try {
            return qa0.f(h(cVar, k2, downsampleStrategy, decodeFormat, preferredColorSpace, z, i2, i3, booleanValue, interfaceC0069b), this.a);
        } finally {
            v(k2);
            this.c.put(bArr);
        }
    }

    public jj6 f(InputStream inputStream, int i2, int i3, pj5 pj5Var, InterfaceC0069b interfaceC0069b) {
        return e(new c.b(inputStream, this.d, this.c), i2, i3, pj5Var, interfaceC0069b);
    }

    public jj6 g(ByteBuffer byteBuffer, int i2, int i3, pj5 pj5Var) {
        return e(new c.a(byteBuffer, this.d, this.c), i2, i3, pj5Var, l);
    }

    public final Bitmap h(c cVar, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i2, int i3, boolean z2, InterfaceC0069b interfaceC0069b) {
        boolean z3;
        int i4;
        int i5;
        int i6;
        String str;
        int i7;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        ColorSpace.Named named2;
        ColorSpace colorSpace2;
        ColorSpace colorSpace3;
        ColorSpace colorSpace4;
        boolean isWideGamut;
        float f2;
        int round;
        int i8;
        int i9;
        long b = xa4.b();
        int[] m2 = m(cVar, options, interfaceC0069b, this.a);
        int i10 = m2[0];
        int i11 = m2[1];
        String str2 = options.outMimeType;
        if (i10 != -1 && i11 != -1) {
            z3 = z;
        } else {
            z3 = false;
        }
        int c = cVar.c();
        int j2 = z78.j(c);
        boolean m3 = z78.m(c);
        if (i2 == Integer.MIN_VALUE) {
            i4 = i3;
            if (r(j2)) {
                i5 = i11;
            } else {
                i5 = i10;
            }
        } else {
            i4 = i3;
            i5 = i2;
        }
        if (i4 == Integer.MIN_VALUE) {
            if (r(j2)) {
                i6 = i10;
            } else {
                i6 = i11;
            }
        } else {
            i6 = i4;
        }
        ImageHeaderParser.ImageType d = cVar.d();
        c(d, cVar, interfaceC0069b, this.a, downsampleStrategy, j2, i10, i11, i5, i6, options);
        b(cVar, decodeFormat, z3, m3, options, i5, i6);
        int i12 = Build.VERSION.SDK_INT;
        if (!z(d)) {
            str = "DownsamplerX";
        } else {
            if (i10 >= 0 && i11 >= 0 && z2) {
                str = "DownsamplerX";
                i9 = i5;
                round = i6;
            } else {
                if (s(options)) {
                    f2 = options.inTargetDensity / options.inDensity;
                } else {
                    f2 = 1.0f;
                }
                int i13 = options.inSampleSize;
                float f3 = i13;
                int round2 = Math.round(((int) Math.ceil(i10 / f3)) * f2);
                round = Math.round(((int) Math.ceil(i11 / f3)) * f2);
                str = "DownsamplerX";
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(round2);
                    sb.append(SnapAdConstants.KEY_X);
                    sb.append(round);
                    i8 = round2;
                    sb.append("] for source [");
                    sb.append(i10);
                    sb.append(SnapAdConstants.KEY_X);
                    sb.append(i11);
                    sb.append("], sampleSize: ");
                    sb.append(i13);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f2);
                    Log.v(str, sb.toString());
                } else {
                    i8 = round2;
                }
                i9 = i8;
            }
            if (i9 > 0 && round > 0) {
                y(options, this.a, i9, round);
            }
        }
        if (preferredColorSpace != null) {
            if (i12 >= 28) {
                if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3) {
                    colorSpace3 = options.outColorSpace;
                    if (colorSpace3 != null) {
                        colorSpace4 = options.outColorSpace;
                        isWideGamut = colorSpace4.isWideGamut();
                        if (isWideGamut) {
                            named2 = ColorSpace.Named.DISPLAY_P3;
                            colorSpace2 = ColorSpace.get(named2);
                            options.inPreferredColorSpace = colorSpace2;
                        }
                    }
                }
                named2 = ColorSpace.Named.SRGB;
                colorSpace2 = ColorSpace.get(named2);
                options.inPreferredColorSpace = colorSpace2;
            } else if (i12 >= 26) {
                named = ColorSpace.Named.SRGB;
                colorSpace = ColorSpace.get(named);
                options.inPreferredColorSpace = colorSpace;
            }
        }
        Bitmap i14 = i(cVar, options, interfaceC0069b, this.a);
        interfaceC0069b.b(this.a, i14);
        if (Log.isLoggable(str, 2)) {
            i7 = c;
            t(i10, i11, str2, options, i14, i2, i3, b);
        } else {
            i7 = c;
        }
        if (i14 != null) {
            i14.setDensity(this.b.densityDpi);
            Bitmap n2 = z78.n(this.a, i14, i7);
            if (!i14.equals(n2)) {
                this.a.b(i14);
                return n2;
            }
            return n2;
        }
        return null;
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.a();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    public final boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    /* loaded from: classes.dex */
    public class a implements InterfaceC0069b {
        @Override // com.bumptech.glide.load.resource.bitmap.b.InterfaceC0069b
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.b.InterfaceC0069b
        public void b(la0 la0Var, Bitmap bitmap) {
        }
    }
}
