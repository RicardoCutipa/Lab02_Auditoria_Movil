package com.bytedance.sdk.component.adexpress.Zd;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
/* loaded from: classes.dex */
public class bTk {
    private static final byte[] EW = EW("VP8X");

    private static byte[] EW(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    public static void NP(ImageView imageView, byte[] bArr, int i, int i2) {
        if (TextUtils.equals("png", com.bytedance.sdk.component.utils.dZO.EW(Arrays.copyOfRange(bArr, 0, com.bytedance.sdk.component.utils.dZO.EW())))) {
            lc(imageView, bArr, i, i2);
        } else {
            EW(imageView, bArr, i, i2);
        }
    }

    private static void Zd(ImageView imageView, byte[] bArr, int i, int i2) {
        Bitmap EW2 = new com.bytedance.sdk.component.oA.lc.NP.EW(i, i2, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i, i2).EW(bArr);
        if (EW2 != null) {
            imageView.setImageBitmap(EW2);
        }
    }

    private static void lc(ImageView imageView, byte[] bArr, int i, int i2) {
        Zd(imageView, bArr, i, i2);
    }

    public static void EW(ImageView imageView, byte[] bArr, int i, int i2) {
        ImageDecoder.Source createSource;
        Drawable decodeDrawable;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            createSource = ImageDecoder.createSource(wrap);
            try {
                decodeDrawable = ImageDecoder.decodeDrawable(createSource);
                imageView.setImageDrawable(decodeDrawable);
                return;
            } catch (IOException unused) {
                return;
            }
        }
        Zd(imageView, bArr, i, i2);
    }

    public static boolean EW(byte[] bArr, int i) {
        boolean EW2;
        int i2;
        try {
            EW2 = EW(bArr, i + 12, EW);
            i2 = i + 20;
        } catch (Throwable unused) {
        }
        if (bArr.length <= i2) {
            return false;
        }
        return EW2 && ((bArr[i2] & 2) == 2);
    }

    private static boolean EW(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
