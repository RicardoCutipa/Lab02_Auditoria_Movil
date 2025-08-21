package com.wandoujia.base.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Metadata;
import o.cr3;
import o.la0;
import o.nf1;
import o.sa0;
import o.yx3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b!\u0010 R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b#\u0010 R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/wandoujia/base/utils/RoundCorner;", "Lo/sa0;", "", "leftTop", "rightTop", "rightBottom", "leftBottom", "<init>", "(FFFF)V", "Lo/la0;", "pool", "Landroid/graphics/Bitmap;", "toTransform", "", "outWidth", "outHeight", "transform", "(Lo/la0;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/security/MessageDigest;", "messageDigest", "Lo/dd8;", "updateDiskCacheKey", "(Ljava/security/MessageDigest;)V", "F", "getLeftTop", "()F", "getRightTop", "getRightBottom", "getLeftBottom", "", "ID", "Ljava/lang/String;", "", "ID_BYTES", "[B", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class RoundCorner extends sa0 {
    @NotNull
    private final String ID;
    @NotNull
    private final byte[] ID_BYTES;
    private final float leftBottom;
    private final float leftTop;
    private final float rightBottom;
    private final float rightTop;

    public RoundCorner() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    @Override // o.yx3
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof RoundCorner)) {
            return false;
        }
        RoundCorner roundCorner = (RoundCorner) obj;
        if (this.leftTop != roundCorner.leftTop || this.rightTop != roundCorner.rightTop || this.leftBottom != roundCorner.leftBottom || this.rightBottom != roundCorner.rightBottom) {
            return false;
        }
        return true;
    }

    public final float getLeftBottom() {
        return this.leftBottom;
    }

    public final float getLeftTop() {
        return this.leftTop;
    }

    public final float getRightBottom() {
        return this.rightBottom;
    }

    public final float getRightTop() {
        return this.rightTop;
    }

    @Override // o.yx3
    public int hashCode() {
        return this.ID.hashCode() + Float.floatToIntBits(this.leftTop) + Float.floatToIntBits(this.rightTop) + Float.floatToIntBits(this.leftBottom) + Float.floatToIntBits(this.rightBottom);
    }

    @Override // o.sa0
    @NotNull
    public Bitmap transform(@NotNull la0 la0Var, @NotNull Bitmap bitmap, int i, int i2) {
        cr3.f(la0Var, "pool");
        cr3.f(bitmap, "toTransform");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmap2 = la0Var.get(width, height, Bitmap.Config.ARGB_8888);
        cr3.e(bitmap2, "pool.get(width, height, Bitmap.Config.ARGB_8888)");
        bitmap2.setHasAlpha(true);
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        RectF rectF = new RectF(0.0f, 0.0f, width, height);
        float f = this.leftTop;
        float f2 = this.rightTop;
        float f3 = this.rightBottom;
        float f4 = this.leftBottom;
        float[] fArr = {f, f, f2, f2, f3, f3, f4, f4};
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return bitmap2;
    }

    @Override // o.yx3
    public void updateDiskCacheKey(@NotNull MessageDigest messageDigest) {
        cr3.f(messageDigest, "messageDigest");
        messageDigest.update(this.ID_BYTES);
    }

    public /* synthetic */ RoundCorner(float f, float f2, float f3, float f4, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4);
    }

    public RoundCorner(float f, float f2, float f3, float f4) {
        this.leftTop = f;
        this.rightTop = f2;
        this.rightBottom = f3;
        this.leftBottom = f4;
        String str = "com.wandoujia.base.utils.RoundCorner" + f + f2 + f4 + f3;
        this.ID = str;
        Charset charset = yx3.a;
        cr3.e(charset, "CHARSET");
        byte[] bytes = str.getBytes(charset);
        cr3.e(bytes, "this as java.lang.String).getBytes(charset)");
        this.ID_BYTES = bytes;
    }
}
