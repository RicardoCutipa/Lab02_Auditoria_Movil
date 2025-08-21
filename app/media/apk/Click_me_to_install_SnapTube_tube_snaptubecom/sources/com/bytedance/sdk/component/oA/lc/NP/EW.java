package com.bytedance.sdk.component.oA.lc.NP;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class EW {
    public static final ImageView.ScaleType EW = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config NP = Bitmap.Config.ARGB_4444;
    private int Zd;
    private final int bTk;
    private final ImageView.ScaleType dZO;
    private final Bitmap.Config lc;
    private int oA;
    private final int oIF;
    private final int seu = 3840;
    private final int AJB = 104857600;

    public EW(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.lc = config;
        this.Zd = i;
        this.oA = i2;
        this.dZO = scaleType;
        this.bTk = i3;
        this.oIF = i4;
        EW(i, i2);
    }

    public static int EW(int i, int i2, int i3, int i4, int i5, int i6) {
        double min = Math.min(i / i3, i2 / i4);
        if (i5 > 0 && i6 > 0) {
            min = Math.max(min, Math.min(Math.max(i, i2) / Math.max(i5, i6), Math.min(i, i2) / Math.min(i5, i6)));
        }
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > min) {
                return (int) f;
            }
            f = f2;
        }
    }

    private static int EW(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i == 0 ? i3 : i;
        } else if (i == 0) {
            return (int) (i3 * (i2 / i4));
        } else if (i2 == 0) {
            return i;
        } else {
            double d = i4 / i3;
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                double d2 = i2;
                return ((double) i) * d < d2 ? (int) (d2 / d) : i;
            }
            double d3 = i2;
            return ((double) i) * d > d3 ? (int) (d3 / d) : i;
        }
    }

    public Bitmap EW(byte[] bArr) {
        Bitmap decodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.Zd == 0 && this.oA == 0) {
            options.inPreferredConfig = this.lc;
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int EW2 = EW(this.Zd, this.oA, i, i2, this.dZO);
            int EW3 = EW(this.oA, this.Zd, i2, i, this.dZO);
            options.inJustDecodeBounds = false;
            options.inSampleSize = EW(i, i2, EW2, EW3, this.bTk, this.oIF);
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (decodeByteArray != null && (decodeByteArray.getWidth() > EW2 || decodeByteArray.getHeight() > EW3)) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, EW2, EW3, true);
                if (createScaledBitmap != decodeByteArray) {
                    decodeByteArray.recycle();
                }
                decodeByteArray = createScaledBitmap;
            }
        }
        if (decodeByteArray != null && decodeByteArray.getByteCount() > 104857600) {
            int width = decodeByteArray.getWidth() / 2;
            int height = decodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(decodeByteArray, width, height, true);
                if (createScaledBitmap2 != decodeByteArray) {
                    decodeByteArray.recycle();
                }
                return createScaledBitmap2;
            }
        }
        return decodeByteArray;
    }

    private void EW(int i, int i2) {
        if (i > 3840 && i2 > 3840) {
            if (i > i2) {
                this.Zd = 3840;
                this.oA = (i2 * 3840) / i;
                return;
            }
            this.Zd = (i * 3840) / i2;
            this.oA = 3840;
        } else if (i > 3840) {
            this.Zd = 3840;
            this.oA = (i2 * 3840) / i;
        } else if (i2 > 3840) {
            this.Zd = (i * 3840) / i2;
            this.oA = 3840;
        }
    }
}
