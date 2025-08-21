package io.intercom.android.sdk.utilities.coil;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import coil.transform.PixelOpacity;
import kotlin.Metadata;
import o.cr3;
import o.yi;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/intercom/android/sdk/utilities/coil/RoundedCornersAnimatedTransformation;", "Lo/yi;", "", "radius", "<init>", "(F)V", "Landroid/graphics/Canvas;", "canvas", "Lcoil/transform/PixelOpacity;", "transform", "(Landroid/graphics/Canvas;)Lcoil/transform/PixelOpacity;", "F", "getRadius", "()F", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class RoundedCornersAnimatedTransformation implements yi {
    private final float radius;

    public RoundedCornersAnimatedTransformation(float f) {
        this.radius = f;
    }

    public final float getRadius() {
        return this.radius;
    }

    @Override // o.yi
    @NotNull
    public PixelOpacity transform(@NotNull Canvas canvas) {
        cr3.f(canvas, "canvas");
        Paint paint = new Paint(3);
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        Path path = new Path();
        path.setFillType(Path.FillType.INVERSE_EVEN_ODD);
        float f = this.radius;
        path.addRoundRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), f, f, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return PixelOpacity.TRANSLUCENT;
    }
}
