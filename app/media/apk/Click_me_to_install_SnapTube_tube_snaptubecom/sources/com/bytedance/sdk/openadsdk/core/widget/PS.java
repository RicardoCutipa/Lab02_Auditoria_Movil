package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
/* loaded from: classes.dex */
public class PS extends com.bytedance.sdk.openadsdk.core.oA.Zd {
    private final Paint EW;
    private int NP;
    private final Matrix Zd;
    private BitmapShader bTk;
    private int lc;
    private final RectF oA;

    public PS(Context context) {
        this(context, null);
    }

    private Bitmap EW(Drawable drawable) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable.getIntrinsicWidth() <= 0) {
            intrinsicWidth = getWidth();
        } else {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() <= 0) {
            intrinsicHeight = getHeight();
        } else {
            intrinsicHeight = drawable.getIntrinsicHeight();
        }
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return createBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap EW;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (this.bTk == null && (EW = EW(drawable)) != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.bTk = new BitmapShader(EW, tileMode, tileMode);
            float f = 1.0f;
            if (EW.getWidth() != getWidth() || EW.getHeight() != getHeight()) {
                f = Math.max((getWidth() * 1.0f) / EW.getWidth(), (getHeight() * 1.0f) / EW.getHeight());
            }
            this.Zd.setScale(f, f);
            this.bTk.setLocalMatrix(this.Zd);
        }
        BitmapShader bitmapShader = this.bTk;
        if (bitmapShader != null) {
            this.EW.setShader(bitmapShader);
            canvas.drawRoundRect(this.oA, this.NP, this.lc, this.EW);
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.oA.set(0.0f, 0.0f, i, i2);
    }

    public void setXRound(int i) {
        this.NP = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.lc = i;
        postInvalidate();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.bTk = null;
    }

    public PS(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PS(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.NP = 25;
        this.lc = 25;
        this.oA = new RectF();
        Paint paint = new Paint();
        this.EW = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.Zd = new Matrix();
    }
}
