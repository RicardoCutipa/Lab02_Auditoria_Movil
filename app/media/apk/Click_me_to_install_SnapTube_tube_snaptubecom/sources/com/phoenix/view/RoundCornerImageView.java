package com.phoenix.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.wandoujia.base.R$styleable;
@Deprecated
/* loaded from: classes3.dex */
public class RoundCornerImageView extends AppCompatImageView {
    public Path a;
    public int b;

    public RoundCornerImageView(Context context) {
        super(context);
        c(context, null);
    }

    private void c(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundCornerImageView);
            try {
                this.b = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.RoundCornerImageView_cornerRadius, 0);
            } catch (Exception unused) {
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.a == null) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.a);
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.b != 0) {
            Path path = this.a;
            if (path == null) {
                this.a = new Path();
            } else {
                path.reset();
            }
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            Path path2 = this.a;
            int i5 = this.b;
            path2.addRoundRect(rectF, i5, i5, Path.Direction.CCW);
        }
    }

    public void setCornerRadius(int i) {
        this.b = i;
        invalidate();
    }

    public RoundCornerImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context, attributeSet);
    }

    public RoundCornerImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(context, attributeSet);
    }
}
