package com.bytedance.sdk.component.adexpress.bTk;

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
import android.widget.ImageView;
/* loaded from: classes.dex */
public class XiW extends ImageView {
    private Paint EW;
    private int NP;
    private Matrix Zd;
    private int lc;

    public XiW(Context context) {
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
        Drawable drawable = getDrawable();
        if (drawable != null) {
            Bitmap EW = EW(drawable);
            if (EW != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(EW, tileMode, tileMode);
                float f = 1.0f;
                if (EW.getWidth() != getWidth() || EW.getHeight() != getHeight()) {
                    f = Math.max((getWidth() * 1.0f) / EW.getWidth(), (getHeight() * 1.0f) / EW.getHeight());
                }
                this.Zd.setScale(f, f);
                bitmapShader.setLocalMatrix(this.Zd);
                this.EW.setShader(bitmapShader);
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.NP, this.lc, this.EW);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    public void setXRound(int i) {
        this.NP = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.lc = i;
        postInvalidate();
    }

    public XiW(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public XiW(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.NP = 25;
        this.lc = 25;
        Paint paint = new Paint();
        this.EW = paint;
        paint.setAntiAlias(true);
        this.EW.setFilterBitmap(true);
        this.Zd = new Matrix();
    }
}
