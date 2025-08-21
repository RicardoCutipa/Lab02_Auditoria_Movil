package o;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
/* loaded from: classes3.dex */
public final class bc0 extends ImageSpan {
    public final int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc0(Drawable drawable, int i, Context context) {
        super(drawable, 1);
        cr3.f(drawable, "drawable");
        this.a = jk1.b(context, i);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        cr3.f(canvas, "canvas");
        cr3.f(charSequence, "text");
        cr3.f(paint, "paint");
        canvas.save();
        canvas.translate(f, i5 - getDrawable().getBounds().bottom);
        getDrawable().draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        cr3.f(paint, "paint");
        if (fontMetricsInt != null) {
            fontMetricsInt.top = paint.getFontMetricsInt().top;
            fontMetricsInt.ascent = paint.getFontMetricsInt().ascent;
            fontMetricsInt.descent = paint.getFontMetricsInt().descent;
            fontMetricsInt.bottom = paint.getFontMetricsInt().bottom;
        }
        return getDrawable().getBounds().right + this.a;
    }
}
