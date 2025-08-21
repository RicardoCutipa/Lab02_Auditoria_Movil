package com.snaptube.premium.base.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
/* loaded from: classes4.dex */
public class AutoMirroredImageView extends AppCompatImageView {
    public boolean a;
    public Drawable b;

    public AutoMirroredImageView(Context context) {
        super(context);
        this.a = false;
    }

    private Matrix getMirroredMatrix() {
        int width = getWidth();
        Matrix matrix = new Matrix();
        matrix.set(getImageMatrix());
        matrix.postScale(-1.0f, 1.0f);
        matrix.postTranslate(width, 0.0f);
        return matrix;
    }

    private Matrix getScaledMatrix() {
        Matrix matrix = new Matrix();
        matrix.set(getImageMatrix());
        c(matrix);
        return matrix;
    }

    public final void c(Matrix matrix) {
        Drawable drawable = this.b;
        if (drawable != null && drawable.getIntrinsicHeight() != 0 && this.b.getIntrinsicWidth() != 0) {
            matrix.setScale(getWidth() / this.b.getIntrinsicWidth(), getHeight() / this.b.getIntrinsicHeight());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable != this.b) {
            this.b = drawable;
            if (!drawable.isAutoMirrored()) {
                this.b.setAutoMirrored(true);
            }
            setImageMatrix(getScaledMatrix());
        }
        super.onDraw(canvas);
    }

    public AutoMirroredImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = false;
    }

    public AutoMirroredImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = false;
    }
}
