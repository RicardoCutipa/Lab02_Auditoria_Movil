package o;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import com.snaptube.ui.library.R$color;
import com.wandoujia.base.R$id;
import com.wandoujia.base.config.GlobalConfig;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes4.dex */
public class gk3 {
    public static Bitmap a(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float max = Math.max(i / width, i2 / height);
        int round = Math.round(width * max);
        int round2 = Math.round(height * max);
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, round, round2, true);
        int max2 = Math.max(0, (round - i) / 2);
        int max3 = Math.max(0, (round2 - i2) / 2);
        Bitmap createBitmap = Bitmap.createBitmap(createScaledBitmap, max2, max3, Math.min(i, round - max2), Math.min(i2, round2 - max3));
        createScaledBitmap.recycle();
        return createBitmap;
    }

    public static Bitmap b(int i, int i2, Bitmap.Config config) {
        try {
            return Bitmap.createBitmap(i, i2, config);
        } catch (Throwable unused) {
            if (config == Bitmap.Config.ARGB_8888) {
                return b(i, i2, Bitmap.Config.RGB_565);
            }
            return null;
        }
    }

    public static Bitmap c(Context context, Uri uri, int i, int i2, Bitmap.Config config) {
        InputStream openInputStream;
        if (uri == null) {
            return null;
        }
        BitmapFactory.Options g = g();
        if (i == 0 && i2 == 0) {
            return null;
        }
        if (config != null) {
            g.inPreferredConfig = config;
        }
        try {
            InputStream openInputStream2 = context.getContentResolver().openInputStream(uri);
            if (openInputStream2 != null) {
                g.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(openInputStream2, null, g);
            }
            if (openInputStream2 != null) {
                openInputStream2.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            openInputStream = context.getContentResolver().openInputStream(uri);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (openInputStream != null) {
            int i3 = g.outWidth;
            int i4 = g.outHeight;
            int j = j(i, i2, i3, i4);
            int j2 = j(i2, i, i4, i3);
            g.inJustDecodeBounds = false;
            g.inSampleSize = f(i3, i4, j, j2);
            Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, g);
            openInputStream.close();
            return decodeStream;
        }
        if (openInputStream != null) {
            openInputStream.close();
        }
        return null;
    }

    public static Bitmap d(Drawable drawable, Bitmap.Config... configArr) {
        Bitmap.Config config;
        if (drawable == null || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return null;
        }
        if (configArr != null && configArr.length > 0) {
            config = configArr[0];
        } else if (drawable.getOpacity() != -1) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap b = b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), config);
        if (b == null) {
            return null;
        }
        Canvas canvas = new Canvas(b);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return b;
    }

    public static Bitmap e(Drawable drawable, Bitmap.Config... configArr) {
        Bitmap bitmap;
        if (drawable != null && drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0) {
            if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && !bitmap.isRecycled()) {
                return bitmap;
            }
            return d(drawable, configArr);
        }
        return null;
    }

    public static int f(int i, int i2, int i3, int i4) {
        double min = Math.min(i / i3, i2 / i4);
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 <= min) {
                f = f2;
            } else {
                return (int) f;
            }
        }
    }

    public static BitmapFactory.Options g() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        Context appContext = GlobalConfig.getAppContext();
        if (appContext != null) {
            if (((ActivityManager) appContext.getSystemService("activity")).getMemoryClass() >= 64) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            } else {
                options.inPreferredConfig = Bitmap.Config.RGB_565;
            }
        } else {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        if (vv7.a(11)) {
            options.inPurgeable = false;
        } else {
            options.inPurgeable = true;
        }
        options.inInputShareable = true;
        return options;
    }

    public static LayerDrawable h(Context context, int i, int i2) {
        Drawable b = ln.b(context, i);
        Drawable b2 = ln.b(context, i2);
        if (b2 == null) {
            return null;
        }
        zw1.a(context, b2, R$color.content_weak);
        if (!(b instanceof LayerDrawable)) {
            return null;
        }
        LayerDrawable layerDrawable = (LayerDrawable) b;
        layerDrawable.setDrawableByLayerId(R$id.layer_icon, b2);
        return layerDrawable;
    }

    public static LayerDrawable i(Context context, int i, int i2) {
        Drawable b = ln.b(context, i);
        Drawable b2 = ln.b(context, i2);
        if (b2 == null) {
            return null;
        }
        zw1.a(context, b2, com.snaptube.premium.base.ui.R$color.files_default_icon_color);
        if (!(b instanceof LayerDrawable)) {
            return null;
        }
        LayerDrawable layerDrawable = (LayerDrawable) b;
        if (layerDrawable.getNumberOfLayers() > 1) {
            Drawable drawable = layerDrawable.getDrawable(1);
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setAlpha(128);
            }
        }
        layerDrawable.setDrawableByLayerId(R$id.layer_icon, b2);
        return layerDrawable;
    }

    public static int j(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            return (int) (i3 * (i2 / i4));
        } else if (i2 == 0) {
            return i;
        } else {
            double d = i4 / i3;
            double d2 = i2;
            if (i * d > d2) {
                return (int) (d2 / d);
            }
            return i;
        }
    }

    public static Bitmap k(Bitmap bitmap, int i, int i2) {
        return l(bitmap, i, i2, true);
    }

    public static Bitmap l(Bitmap bitmap, int i, int i2, boolean z) {
        float f;
        int height;
        if (bitmap == null) {
            return null;
        }
        if (bitmap.getWidth() < bitmap.getHeight()) {
            f = i;
            height = bitmap.getWidth();
        } else {
            f = i2;
            height = bitmap.getHeight();
        }
        float f2 = f / height;
        Matrix matrix = new Matrix();
        matrix.setScale(f2, f2);
        return o(matrix, bitmap, i, i2, false);
    }

    public static Bitmap m(Bitmap bitmap) {
        float f;
        float f2;
        float f3;
        float f4;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= height) {
            f4 = width / 2;
            f3 = width;
            f2 = f3;
            f = 0.0f;
        } else {
            f = (width - height) / 2;
            f2 = height;
            f3 = width - f;
            width = height;
            f4 = height / 2;
        }
        Bitmap b = b(width, width, Bitmap.Config.ARGB_8888);
        if (b == null) {
            return bitmap;
        }
        Canvas canvas = new Canvas(b);
        Paint paint = new Paint();
        Rect rect = new Rect((int) f, (int) 0.0f, (int) f3, (int) f2);
        Rect rect2 = new Rect((int) 0.0f, (int) 0.0f, (int) f2, (int) f2);
        RectF rectF = new RectF(rect2);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f4, f4, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect2, paint);
        return b;
    }

    public static Bitmap n(Bitmap bitmap, int i) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float f = i;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap o(android.graphics.Matrix r14, android.graphics.Bitmap r15, int r16, int r17, boolean r18) {
        /*
            r0 = r14
            r1 = r15
            r7 = r16
            r8 = r17
            int r2 = r15.getWidth()
            int r2 = r2 - r7
            int r3 = r15.getHeight()
            int r3 = r3 - r8
            r4 = 0
            r9 = 0
            if (r18 != 0) goto L64
            if (r2 < 0) goto L18
            if (r3 >= 0) goto L64
        L18:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = b(r7, r8, r0)
            if (r0 != 0) goto L21
            return r1
        L21:
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r0)
            int r2 = r2 / 2
            int r2 = java.lang.Math.max(r9, r2)
            int r3 = r3 / 2
            int r3 = java.lang.Math.max(r9, r3)
            android.graphics.Rect r6 = new android.graphics.Rect
            int r9 = r15.getWidth()
            int r9 = java.lang.Math.min(r7, r9)
            int r9 = r9 + r2
            int r10 = r15.getHeight()
            int r10 = java.lang.Math.min(r8, r10)
            int r10 = r10 + r3
            r6.<init>(r2, r3, r9, r10)
            int r2 = r6.width()
            int r2 = r7 - r2
            int r2 = r2 / 2
            int r3 = r6.height()
            int r3 = r8 - r3
            int r3 = r3 / 2
            android.graphics.Rect r9 = new android.graphics.Rect
            int r7 = r7 - r2
            int r8 = r8 - r3
            r9.<init>(r2, r3, r7, r8)
            r5.drawBitmap(r15, r6, r9, r4)
            return r0
        L64:
            int r2 = r15.getWidth()
            float r2 = (float) r2
            int r3 = r15.getHeight()
            float r3 = (float) r3
            float r5 = r2 / r3
            float r6 = (float) r7
            float r10 = (float) r8
            float r11 = r6 / r10
            r12 = 1065353216(0x3f800000, float:1.0)
            r13 = 1063675494(0x3f666666, float:0.9)
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 <= 0) goto L8e
            float r10 = r10 / r3
            int r2 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r2 < 0) goto L89
            int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r2 <= 0) goto L87
            goto L89
        L87:
            r0 = r4
            goto L8c
        L89:
            r14.setScale(r10, r10)
        L8c:
            r5 = r0
            goto L9e
        L8e:
            float r6 = r6 / r2
            int r2 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r2 < 0) goto L9a
            int r2 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r2 <= 0) goto L98
            goto L9a
        L98:
            r5 = r4
            goto L9e
        L9a:
            r14.setScale(r6, r6)
            goto L8c
        L9e:
            if (r5 == 0) goto Lb3
            int r3 = r15.getWidth()
            int r4 = r15.getHeight()
            r6 = 1
            r2 = 0
            r10 = 0
            r0 = r15
            r1 = r2
            r2 = r10
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r3, r4, r5, r6)
            goto Lb4
        Lb3:
            r0 = r1
        Lb4:
            int r1 = r0.getWidth()
            int r1 = r1 - r7
            int r1 = java.lang.Math.max(r9, r1)
            int r2 = r0.getHeight()
            int r2 = r2 - r8
            int r2 = java.lang.Math.max(r9, r2)
            int r1 = r1 / 2
            int r2 = r2 / 2
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.gk3.o(android.graphics.Matrix, android.graphics.Bitmap, int, int, boolean):android.graphics.Bitmap");
    }
}
