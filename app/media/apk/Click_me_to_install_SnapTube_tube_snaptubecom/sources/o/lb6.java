package o;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
/* loaded from: classes4.dex */
public class lb6 extends ReplacementSpan {
    public int a;
    public int b;

    public lb6(Context context, int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final float a(Paint paint, CharSequence charSequence, int i, int i2) {
        return paint.measureText(charSequence, i, i2);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int color = paint.getColor();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        RectF rectF = new RectF(f, i3, a(paint, charSequence, i, i2) + f, fontMetrics.bottom - fontMetrics.top);
        paint.setColor(this.a);
        int i6 = this.b;
        canvas.drawRoundRect(rectF, i6, i6, paint);
        paint.setColor(color);
        canvas.drawText(charSequence, i, i2, f, i4, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return Math.round(paint.measureText(charSequence, i, i2));
    }
}
