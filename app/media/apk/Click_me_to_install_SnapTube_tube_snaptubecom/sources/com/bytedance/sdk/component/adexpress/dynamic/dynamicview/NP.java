package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class NP extends GradientDrawable {
    protected Path EW;
    private final Paint NP;

    public NP() {
        this.EW = new Path();
        Paint paint = new Paint(1);
        this.NP = paint;
        paint.setColor(-1);
    }

    public void EW(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Path path = this.EW;
        if (path != null && !path.isEmpty()) {
            int saveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.NP, 31);
            EW(canvas);
            this.NP.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            canvas.drawPath(this.EW, this.NP);
            this.NP.setXfermode(null);
            canvas.restoreToCount(saveLayer);
            return;
        }
        EW(canvas);
    }

    public void EW(int i, int i2, int i3, int i4) {
        this.EW.addRect(i, i2, i3, i4, Path.Direction.CW);
        invalidateSelf();
    }

    public NP(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        super(orientation, iArr);
        this.EW = new Path();
        Paint paint = new Paint(1);
        this.NP = paint;
        paint.setColor(-1);
    }
}
