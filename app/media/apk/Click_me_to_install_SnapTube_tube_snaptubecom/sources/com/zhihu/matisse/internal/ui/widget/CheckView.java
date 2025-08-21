package com.zhihu.matisse.internal.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.a;
import com.zhihu.matisse.R$attr;
import com.zhihu.matisse.R$color;
import com.zhihu.matisse.R$drawable;
/* loaded from: classes5.dex */
public class CheckView extends View {
    public boolean a;
    public boolean b;
    public int c;
    public Paint d;
    public Paint e;
    public TextPaint f;
    public Paint g;
    public Drawable h;
    public float i;
    public Rect j;
    public boolean k;

    public CheckView(Context context) {
        super(context);
        this.k = true;
        a(context);
    }

    private Rect getCheckRect() {
        if (this.j == null) {
            float f = this.i;
            int i = (int) (((f * 40.0f) / 2.0f) - ((f * 16.0f) / 2.0f));
            float f2 = this.i;
            float f3 = i;
            this.j = new Rect(i, i, (int) ((f2 * 40.0f) - f3), (int) ((f2 * 40.0f) - f3));
        }
        return this.j;
    }

    public final void a(Context context) {
        this.i = context.getResources().getDisplayMetrics().density;
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        this.d.setStyle(Paint.Style.STROKE);
        this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.d.setStrokeWidth(this.i * 2.0f);
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.item_checkCircle_borderColor});
        int color = obtainStyledAttributes.getColor(0, a.d(getResources(), R$color.zhihu_item_checkCircle_borderColor, getContext().getTheme()));
        obtainStyledAttributes.recycle();
        this.d.setColor(color);
        Drawable f = a.f(context.getResources(), R$drawable.ic_check_white_18dp, context.getTheme());
        this.h = f;
        if (f != null) {
            f.setColorFilter(ContextCompat.getColor(context, R$color.snaptube_lib_gray00_opacity100), PorterDuff.Mode.SRC_ATOP);
        }
    }

    public final void b() {
        if (this.e == null) {
            Paint paint = new Paint();
            this.e = paint;
            paint.setAntiAlias(true);
            this.e.setStyle(Paint.Style.FILL);
            TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.item_checkCircle_backgroundColor});
            int color = obtainStyledAttributes.getColor(0, a.d(getResources(), R$color.zhihu_item_checkCircle_backgroundColor, getContext().getTheme()));
            obtainStyledAttributes.recycle();
            this.e.setColor(color);
        }
    }

    public final void c() {
        if (this.g == null) {
            Paint paint = new Paint();
            this.g = paint;
            paint.setAntiAlias(true);
            Paint paint2 = this.g;
            float f = this.i;
            paint2.setShader(new RadialGradient((f * 40.0f) / 2.0f, (40.0f * f) / 2.0f, 17.0f * f, new int[]{Color.parseColor("#00000000"), Color.parseColor("#0D000000"), Color.parseColor("#0D000000"), Color.parseColor("#00000000")}, new float[]{0.1764706f, 0.5294118f, 0.64705884f, 1.0f}, Shader.TileMode.CLAMP));
        }
    }

    public final void d() {
        if (this.f == null) {
            TextPaint textPaint = new TextPaint();
            this.f = textPaint;
            textPaint.setAntiAlias(true);
            this.f.setColor(-1);
            this.f.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            this.f.setTextSize(this.i * 12.0f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        c();
        float f2 = this.i;
        canvas.drawCircle((f2 * 40.0f) / 2.0f, (f2 * 40.0f) / 2.0f, f2 * 17.0f, this.g);
        float f3 = this.i;
        canvas.drawCircle((f3 * 40.0f) / 2.0f, (f3 * 40.0f) / 2.0f, f3 * 10.0f, this.d);
        if (this.a) {
            if (this.c != Integer.MIN_VALUE) {
                b();
                float f4 = this.i;
                canvas.drawCircle((f4 * 40.0f) / 2.0f, (40.0f * f4) / 2.0f, f4 * 11.0f, this.e);
                d();
                String valueOf = String.valueOf(this.c);
                canvas.drawText(valueOf, ((int) (canvas.getWidth() - this.f.measureText(valueOf))) / 2, ((int) ((canvas.getHeight() - this.f.descent()) - this.f.ascent())) / 2, this.f);
            }
        } else if (this.b) {
            b();
            float f5 = this.i;
            canvas.drawCircle((f5 * 40.0f) / 2.0f, (40.0f * f5) / 2.0f, f5 * 11.0f, this.e);
            this.h.setBounds(getCheckRect());
            this.h.draw(canvas);
        }
        if (this.k) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        setAlpha(f);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (this.i * 40.0f), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void setChecked(boolean z) {
        if (!this.a) {
            this.b = z;
            invalidate();
            return;
        }
        throw new IllegalStateException("CheckView is countable, call setCheckedNum() instead.");
    }

    public void setCheckedNum(int i) {
        if (this.a) {
            if (i != Integer.MIN_VALUE && i <= 0) {
                throw new IllegalArgumentException("checked num can't be negative.");
            }
            this.c = i;
            invalidate();
            return;
        }
        throw new IllegalStateException("CheckView is not countable, call setChecked() instead.");
    }

    public void setCountable(boolean z) {
        this.a = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.k != z) {
            this.k = z;
            invalidate();
        }
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = true;
        a(context);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = true;
        a(context);
    }
}
