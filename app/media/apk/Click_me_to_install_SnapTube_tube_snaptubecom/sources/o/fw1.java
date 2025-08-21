package o;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
/* loaded from: classes4.dex */
public final class fw1 extends DynamicDrawableSpan {
    public final Context a;
    public final int b;
    public int c;
    public int d;

    public fw1(Context context, int i) {
        cr3.f(context, "context");
        this.a = context;
        this.b = i;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        CharSequence charSequence2;
        cr3.f(canvas, "canvas");
        cr3.f(paint, "paint");
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        if (charSequence != null) {
            charSequence2 = charSequence.subSequence(i, i2);
        } else {
            charSequence2 = null;
        }
        canvas.drawText(String.valueOf(charSequence2), f, i4, paint);
    }

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        Drawable b = ln.b(this.a, this.b);
        if (b != null) {
            b.setBounds(0, 0, this.c, this.d);
        }
        cr3.c(b);
        return b;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        cr3.f(paint, "paint");
        this.c = (int) paint.measureText(charSequence, i, i2);
        this.d = (int) (Math.abs(paint.getFontMetrics().ascent) - Math.abs(paint.getFontMetrics().descent));
        return this.c;
    }
}
