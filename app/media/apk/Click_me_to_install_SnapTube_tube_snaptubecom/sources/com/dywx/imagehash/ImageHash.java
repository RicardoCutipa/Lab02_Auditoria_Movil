package com.dywx.imagehash;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import o.cr3;
import o.wq7;
import o.zb6;
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\b\u0004*\u00012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\n\u0010\u0003J0\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082 ¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0003J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u0019J!\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010+R\u0017\u00101\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b$\u0010.\u001a\u0004\b/\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00103¨\u00065"}, d2 = {"Lcom/dywx/imagehash/ImageHash;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "calcPHash", "(Landroid/graphics/Bitmap;)[I", "Lo/dd8;", "init", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "ow", "oh", "", "useDefaultScale", "createBitmap", "(Ljava/lang/String;IIZ)Landroid/graphics/Bitmap;", "e", "()Z", "a", "filePath", "d", "(Ljava/lang/String;)[I", c.a, "value1", "value2", "", "b", "([I[I)D", "width", "height", "g", "(Ljava/lang/String;II)Landroid/graphics/Bitmap;", f.c, "(Ljava/lang/String;)Z", "", "[J", "inputFeatureShape", "inputSimilarShape", "", "[F", "inputMean", "inputStd", "I", "getMaxMemory", "()I", "maxMemory", "com/dywx/imagehash/ImageHash$a", "Lcom/dywx/imagehash/ImageHash$a;", "mBitmapCache", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class ImageHash {
    public static final ImageHash a = new ImageHash();
    public static final long[] b;
    public static final long[] c;
    public static final float[] d;
    public static final float[] e;
    public static final int f;
    public static final a g;

    /* loaded from: classes2.dex */
    public static final class a extends LruCache {
        public a(int i) {
            super(i);
        }

        @Override // android.util.LruCache
        /* renamed from: a */
        public void entryRemoved(boolean z, String str, Bitmap bitmap, Bitmap bitmap2) {
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    bitmap.recycle();
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.util.LruCache
        /* renamed from: b */
        public int sizeOf(String str, Bitmap bitmap) {
            int i;
            if (bitmap != null) {
                i = bitmap.getByteCount();
            } else {
                i = 0;
            }
            return i / 1024;
        }
    }

    static {
        zb6.a(GlobalConfig.getAppContext(), "imagehash");
        b = new long[]{1, 3, 224, 224};
        c = new long[]{1, 512};
        d = new float[]{125.307f, 122.961f, 113.8575f};
        e = new float[]{0.01938f, 0.01967f, 0.01951f};
        int maxMemory = (int) (Runtime.getRuntime().maxMemory() / 1024);
        f = maxMemory;
        g = new a(maxMemory / 8);
    }

    private final native int[] calcPHash(Bitmap bitmap);

    private final native Bitmap createBitmap(String str, int i, int i2, boolean z) throws Exception;

    private final native void init();

    public final void a() {
        g.evictAll();
    }

    public final double b(int[] iArr, int[] iArr2) {
        double d2 = 0.0d;
        if (iArr == null || iArr2 == null || iArr.length != iArr2.length) {
            return 0.0d;
        }
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            int i3 = iArr2[i];
            if (i2 != i3) {
                d2 += Integer.bitCount(i2 ^ i3);
            }
        }
        return (64.0d - d2) / 64.0d;
    }

    public final int[] c(String str) {
        Bitmap bitmap;
        cr3.f(str, "filePath");
        if (!f(str)) {
            return d(str);
        }
        try {
            bitmap = createBitmap(str, 32, 32, true);
        } catch (Exception e2) {
            e2.printStackTrace();
            bitmap = null;
        }
        if (bitmap == null) {
            return d(str);
        }
        int[] iArr = new int[0];
        try {
            return calcPHash(bitmap);
        } catch (Exception e3) {
            e3.printStackTrace();
            return iArr;
        }
    }

    public final int[] d(String str) {
        cr3.f(str, "filePath");
        Bitmap g2 = g(str, 32, 32);
        int[] iArr = new int[0];
        if (g2 == null) {
            return iArr;
        }
        try {
            return calcPHash(g2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return iArr;
        }
    }

    public final boolean e() {
        init();
        return true;
    }

    public final boolean f(String str) {
        if (!wq7.w(str, ".jpg", false, 2, null) && !wq7.w(str, "jpeg", false, 2, null)) {
            return false;
        }
        return true;
    }

    public final Bitmap g(String str, int i, int i2) {
        int i3;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i4 = options.outWidth;
        if (i4 <= i && options.outHeight <= i2) {
            i3 = 1;
        } else {
            int i5 = i4 / 2;
            int i6 = options.outHeight / 2;
            i3 = 1;
            while (i5 / i3 >= i && i6 / i3 >= i2) {
                i3 *= 2;
            }
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i3;
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
        if (decodeFile == null) {
            return null;
        }
        return Bitmap.createScaledBitmap(decodeFile, i, i2, true);
    }
}
