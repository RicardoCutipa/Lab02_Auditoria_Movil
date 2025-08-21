package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import java.security.MessageDigest;
import o.la0;
import o.ra0;
import o.yx3;
/* loaded from: classes5.dex */
public class RoundedCornersTransformation extends ra0 {
    public int b;
    public int c;
    public int d;
    public CornerType e;

    /* loaded from: classes5.dex */
    public enum CornerType {
        ALL,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        OTHER_TOP_LEFT,
        OTHER_TOP_RIGHT,
        OTHER_BOTTOM_LEFT,
        OTHER_BOTTOM_RIGHT,
        DIAGONAL_FROM_TOP_LEFT,
        DIAGONAL_FROM_TOP_RIGHT
    }

    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CornerType.values().length];
            a = iArr;
            try {
                iArr[CornerType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CornerType.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CornerType.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[CornerType.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[CornerType.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[CornerType.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[CornerType.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[CornerType.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[CornerType.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[CornerType.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[CornerType.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[CornerType.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[CornerType.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[CornerType.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[CornerType.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public RoundedCornersTransformation(int i, int i2) {
        this(i, i2, CornerType.ALL);
    }

    @Override // o.ra0
    public Bitmap a(Context context, la0 la0Var, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmap2 = la0Var.get(width, height, Bitmap.Config.ARGB_8888);
        bitmap2.setHasAlpha(true);
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        m(canvas, paint, width, height);
        return bitmap2;
    }

    public final void b(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.d;
        int i2 = this.c;
        RectF rectF = new RectF(i, f2 - i2, i + i2, f2);
        int i3 = this.b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.d;
        canvas.drawRect(new RectF(i4, i4, i4 + this.c, f2 - this.b), paint);
        int i5 = this.d;
        canvas.drawRect(new RectF(this.b + i5, i5, f, f2), paint);
    }

    public final void c(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.c;
        RectF rectF = new RectF(f - i, f2 - i, f, f2);
        int i2 = this.b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.d;
        canvas.drawRect(new RectF(i3, i3, f - this.b, f2), paint);
        int i4 = this.b;
        canvas.drawRect(new RectF(f - i4, this.d, f, f2 - i4), paint);
    }

    public final void d(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.d, f2 - this.c, f, f2);
        int i = this.b;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.d;
        canvas.drawRect(new RectF(i2, i2, f, f2 - this.b), paint);
    }

    public final void e(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.d;
        int i2 = this.c;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.c;
        RectF rectF2 = new RectF(f - i4, f2 - i4, f, f2);
        int i5 = this.b;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.d;
        canvas.drawRect(new RectF(i6, i6 + this.b, f - this.c, f2), paint);
        int i7 = this.d;
        canvas.drawRect(new RectF(this.c + i7, i7, f, f2 - this.b), paint);
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (obj instanceof RoundedCornersTransformation) {
            RoundedCornersTransformation roundedCornersTransformation = (RoundedCornersTransformation) obj;
            if (roundedCornersTransformation.b == this.b && roundedCornersTransformation.c == this.c && roundedCornersTransformation.d == this.d && roundedCornersTransformation.e == this.e) {
                return true;
            }
        }
        return false;
    }

    public final void f(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.c;
        int i2 = this.d;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.d;
        int i5 = this.c;
        RectF rectF2 = new RectF(i4, f2 - i5, i4 + i5, f2);
        int i6 = this.b;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.d;
        int i8 = this.b;
        canvas.drawRect(new RectF(i7, i7, f - i8, f2 - i8), paint);
        int i9 = this.d;
        int i10 = this.b;
        canvas.drawRect(new RectF(i9 + i10, i9 + i10, f, f2), paint);
    }

    public final void g(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.d;
        RectF rectF = new RectF(i, i, i + this.c, f2);
        int i2 = this.b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.d;
        canvas.drawRect(new RectF(this.b + i3, i3, f, f2), paint);
    }

    public final void h(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.d;
        RectF rectF = new RectF(i, i, f, i + this.c);
        int i2 = this.b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(f - this.c, this.d, f, f2);
        int i3 = this.b;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.d;
        int i5 = this.b;
        canvas.drawRect(new RectF(i4, i4 + i5, f - i5, f2), paint);
    }

    @Override // o.yx3
    public int hashCode() {
        return 425235636 + (this.b * 10000) + (this.c * 1000) + (this.d * 100) + (this.e.ordinal() * 10);
    }

    public final void i(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.d;
        RectF rectF = new RectF(i, i, f, i + this.c);
        int i2 = this.b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.d;
        RectF rectF2 = new RectF(i3, i3, i3 + this.c, f2);
        int i4 = this.b;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.d;
        int i6 = this.b;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, f, f2), paint);
    }

    public final void j(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(this.d, f2 - this.c, f, f2);
        int i = this.b;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(f - this.c, this.d, f, f2);
        int i2 = this.b;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.d;
        int i4 = this.b;
        canvas.drawRect(new RectF(i3, i3, f - i4, f2 - i4), paint);
    }

    public final void k(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.d;
        RectF rectF = new RectF(i, i, i + this.c, f2);
        int i2 = this.b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.d, f2 - this.c, f, f2);
        int i3 = this.b;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.d;
        int i5 = this.b;
        canvas.drawRect(new RectF(i4 + i5, i4, f, f2 - i5), paint);
    }

    public final void l(Canvas canvas, Paint paint, float f, float f2) {
        RectF rectF = new RectF(f - this.c, this.d, f, f2);
        int i = this.b;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.d;
        canvas.drawRect(new RectF(i2, i2, f - this.b, f2), paint);
    }

    public final void m(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.d;
        float f3 = f - i;
        float f4 = f2 - i;
        switch (a.a[this.e.ordinal()]) {
            case 1:
                int i2 = this.d;
                RectF rectF = new RectF(i2, i2, f3, f4);
                int i3 = this.b;
                canvas.drawRoundRect(rectF, i3, i3, paint);
                return;
            case 2:
                n(canvas, paint, f3, f4);
                return;
            case 3:
                o(canvas, paint, f3, f4);
                return;
            case 4:
                b(canvas, paint, f3, f4);
                return;
            case 5:
                c(canvas, paint, f3, f4);
                return;
            case 6:
                p(canvas, paint, f3, f4);
                return;
            case 7:
                d(canvas, paint, f3, f4);
                return;
            case 8:
                g(canvas, paint, f3, f4);
                return;
            case 9:
                l(canvas, paint, f3, f4);
                return;
            case 10:
                j(canvas, paint, f3, f4);
                return;
            case 11:
                k(canvas, paint, f3, f4);
                return;
            case 12:
                h(canvas, paint, f3, f4);
                return;
            case 13:
                i(canvas, paint, f3, f4);
                return;
            case 14:
                e(canvas, paint, f3, f4);
                return;
            case 15:
                f(canvas, paint, f3, f4);
                return;
            default:
                int i4 = this.d;
                RectF rectF2 = new RectF(i4, i4, f3, f4);
                int i5 = this.b;
                canvas.drawRoundRect(rectF2, i5, i5, paint);
                return;
        }
    }

    public final void n(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.d;
        int i2 = this.c;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.d;
        int i5 = this.b;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, f2), paint);
        int i6 = this.d;
        canvas.drawRect(new RectF(this.b + i6, i6, f, f2), paint);
    }

    public final void o(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.c;
        int i2 = this.d;
        RectF rectF = new RectF(f - i, i2, f, i2 + i);
        int i3 = this.b;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.d;
        canvas.drawRect(new RectF(i4, i4, f - this.b, f2), paint);
        int i5 = this.b;
        canvas.drawRect(new RectF(f - i5, this.d + i5, f, f2), paint);
    }

    public final void p(Canvas canvas, Paint paint, float f, float f2) {
        int i = this.d;
        RectF rectF = new RectF(i, i, f, i + this.c);
        int i2 = this.b;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.d;
        canvas.drawRect(new RectF(i3, i3 + this.b, f, f2), paint);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.b + ", margin=" + this.d + ", diameter=" + this.c + ", cornerType=" + this.e.name() + ")";
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.RoundedCornersTransformation.1" + this.b + this.c + this.d + this.e).getBytes(yx3.a));
    }

    public RoundedCornersTransformation(int i, int i2, CornerType cornerType) {
        this.b = i;
        this.c = i * 2;
        this.d = i2;
        this.e = cornerType;
    }
}
