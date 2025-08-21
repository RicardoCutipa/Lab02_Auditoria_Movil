package o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
/* loaded from: classes4.dex */
public class l65 {
    public static void a(Bitmap bitmap, RectF rectF, float f, float f2) {
        if (bitmap != null && !bitmap.isRecycled()) {
            float f3 = f2 / f;
            float height = bitmap.getHeight() / bitmap.getWidth();
            if (height == f3) {
                return;
            }
            if (f3 < height) {
                float height2 = bitmap.getHeight() * (1.0f - f3);
                rectF.set(rectF.left, rectF.top + height2, rectF.right, rectF.bottom - height2);
                return;
            }
            float width = bitmap.getWidth() * (1.0f - f3);
            rectF.set(rectF.left + width, rectF.top, rectF.right - width, rectF.bottom);
        }
    }

    public static void b(Canvas canvas, RectF rectF, Paint paint) {
        if (canvas != null && rectF != null && paint != null) {
            float f = rectF.left;
            float f2 = rectF.top;
            float f3 = rectF.right;
            float f4 = rectF.bottom;
            canvas.drawLines(new float[]{f, f2, f3, f2, f3, f2, f3, f4, f3, f4, f, f4, f, f4, f, f2}, paint);
        }
    }

    public static Bitmap c(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, float f, float f2, int i) {
        return d(bitmap, bitmap2, bitmap3, f, f2, true, 0.8f, 2.0f, i);
    }

    public static Bitmap d(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, float f, float f2, boolean z, float f3, float f4, int i) {
        boolean z2;
        float f5;
        if (bitmap == null) {
            return null;
        }
        if (bitmap2 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (bitmap3 == null) {
            return bitmap;
        }
        if (f4 < 1.0f) {
            f5 = 1.0f;
        } else {
            f5 = f4;
        }
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        RectF rectF2 = new RectF(0.0f, 0.0f, f, f2);
        RectF rectF3 = new RectF(0.0f, 0.0f, f, f2);
        if (z) {
            a(bitmap, rectF, f, f2);
            if (z2) {
                a(bitmap2, rectF2, f, f2);
            }
            a(bitmap3, rectF3, f, f2);
        }
        Matrix matrix = new Matrix();
        Matrix matrix2 = new Matrix();
        Matrix matrix3 = new Matrix();
        float f6 = 1.0f - f3;
        float f7 = f * f6;
        float f8 = f6 * f2;
        float f9 = f7 * 0.5f;
        float f10 = 0.5f * f8;
        RectF rectF4 = new RectF(rectF.left + f7, rectF.top + f8, rectF.right, rectF.bottom);
        matrix.setRectToRect(rectF, rectF4, Matrix.ScaleToFit.END);
        if (z2) {
            RectF rectF5 = new RectF(rectF2.left + f9, rectF2.top + f10, rectF2.right - f9, rectF2.bottom - f10);
            matrix2.setRectToRect(rectF2, rectF5, Matrix.ScaleToFit.CENTER);
            rectF2 = rectF5;
        }
        RectF rectF6 = new RectF(rectF3.left, rectF3.top, rectF3.right - f7, rectF3.bottom - f8);
        matrix3.setRectToRect(rectF3, rectF6, Matrix.ScaleToFit.START);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStrokeWidth(f5);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Bitmap createBitmap = Bitmap.createBitmap((int) f, (int) f2, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(i);
        canvas.drawBitmap(bitmap3, matrix3, null);
        b(canvas, rectF6, paint);
        if (z2) {
            canvas.drawBitmap(bitmap2, matrix2, null);
            b(canvas, rectF2, paint);
        }
        canvas.drawBitmap(bitmap, matrix, null);
        b(canvas, rectF4, paint);
        return createBitmap;
    }
}
