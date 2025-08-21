package o;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.shape.MaterialShapeDrawable;
/* loaded from: classes2.dex */
public class ba1 extends MaterialShapeDrawable {
    public int A;
    public final Paint y;
    public final RectF z;

    public ba1() {
        this(null);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        r0(canvas);
        super.draw(canvas);
        canvas.drawRect(this.z, this.y);
        q0(canvas);
    }

    public boolean p0() {
        return !this.z.isEmpty();
    }

    public final void q0(Canvas canvas) {
        if (!x0(getCallback())) {
            canvas.restoreToCount(this.A);
        }
    }

    public final void r0(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (x0(callback)) {
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
                return;
            }
            return;
        }
        t0(canvas);
    }

    public void s0() {
        u0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void t0(Canvas canvas) {
        this.A = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
    }

    public void u0(float f, float f2, float f3, float f4) {
        RectF rectF = this.z;
        if (f != rectF.left || f2 != rectF.top || f3 != rectF.right || f4 != rectF.bottom) {
            rectF.set(f, f2, f3, f4);
            invalidateSelf();
        }
    }

    public void v0(RectF rectF) {
        u0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void w0() {
        this.y.setStyle(Paint.Style.FILL_AND_STROKE);
        this.y.setColor(-1);
        this.y.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public final boolean x0(Drawable.Callback callback) {
        return callback instanceof View;
    }

    public ba1(com.google.android.material.shape.a aVar) {
        super(aVar == null ? new com.google.android.material.shape.a() : aVar);
        this.y = new Paint(1);
        w0();
        this.z = new RectF();
    }
}
