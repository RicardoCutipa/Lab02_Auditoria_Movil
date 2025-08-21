package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.oA.Zd;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class NiceImageView extends Zd {
    private int AJB;
    private final Context EW;
    private int Jjt;
    private int Mw;
    private boolean NP;
    private float PS;
    private final Paint Ps;
    private final float[] UtC;
    private final Xfermode Wd;
    private int YB;
    private int Zd;
    private int bTk;
    private int dZO;
    private int dms;
    private final float[] du;
    private Path fH;
    private RectF fg;
    private boolean lc;
    private int oA;
    private int oIF;
    private final RectF phC;
    private final Path rHn;
    private int seu;
    private int ypP;

    public NiceImageView(Context context) {
        this(context, null);
    }

    private void EW(Canvas canvas) {
        if (this.NP) {
            int i = this.Zd;
            if (i > 0) {
                EW(canvas, i, this.oA, this.PS - (i / 2.0f));
            }
            int i2 = this.bTk;
            if (i2 > 0) {
                EW(canvas, i2, this.oIF, (this.PS - this.Zd) - (i2 / 2.0f));
                return;
            }
            return;
        }
        int i3 = this.Zd;
        if (i3 > 0) {
            EW(canvas, i3, this.oA, this.phC, this.UtC);
        }
    }

    private void NP() {
        if (this.NP) {
            float min = Math.min(this.Jjt, this.Mw) / 2.0f;
            this.PS = min;
            RectF rectF = this.fg;
            int i = this.Jjt;
            int i2 = this.Mw;
            rectF.set((i / 2.0f) - min, (i2 / 2.0f) - min, (i / 2.0f) + min, (i2 / 2.0f) + min);
            return;
        }
        this.fg.set(0.0f, 0.0f, this.Jjt, this.Mw);
        if (this.lc) {
            this.fg = this.phC;
        }
    }

    private void Zd() {
        if (!this.NP) {
            this.bTk = 0;
        }
    }

    private void lc() {
        if (this.NP) {
            return;
        }
        int i = 0;
        if (this.dZO <= 0) {
            float[] fArr = this.UtC;
            int i2 = this.seu;
            float f = i2;
            fArr[1] = f;
            fArr[0] = f;
            int i3 = this.AJB;
            float f2 = i3;
            fArr[3] = f2;
            fArr[2] = f2;
            int i4 = this.ypP;
            float f3 = i4;
            fArr[5] = f3;
            fArr[4] = f3;
            int i5 = this.YB;
            float f4 = i5;
            fArr[7] = f4;
            fArr[6] = f4;
            float[] fArr2 = this.du;
            int i6 = this.Zd;
            float f5 = i2 - (i6 / 2.0f);
            fArr2[1] = f5;
            fArr2[0] = f5;
            float f6 = i3 - (i6 / 2.0f);
            fArr2[3] = f6;
            fArr2[2] = f6;
            float f7 = i4 - (i6 / 2.0f);
            fArr2[5] = f7;
            fArr2[4] = f7;
            float f8 = i5 - (i6 / 2.0f);
            fArr2[7] = f8;
            fArr2[6] = f8;
            return;
        }
        while (true) {
            float[] fArr3 = this.UtC;
            if (i < fArr3.length) {
                int i7 = this.dZO;
                fArr3[i] = i7;
                this.du[i] = i7 - (this.Zd / 2.0f);
                i++;
            } else {
                return;
            }
        }
    }

    public void isCircle(boolean z) {
        this.NP = z;
        Zd();
        NP();
        invalidate();
    }

    public void isCoverSrc(boolean z) {
        this.lc = z;
        NP();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.saveLayer(this.fg, null, 31);
        if (!this.lc) {
            int i = this.Jjt;
            int i2 = this.Zd;
            int i3 = this.bTk;
            int i4 = this.Mw;
            canvas.scale((((i - (i2 * 2)) - (i3 * 2)) * 1.0f) / i, (((i4 - (i2 * 2)) - (i3 * 2)) * 1.0f) / i4, i / 2.0f, i4 / 2.0f);
        }
        super.onDraw(canvas);
        this.Ps.reset();
        this.rHn.reset();
        if (this.NP) {
            this.rHn.addCircle(this.Jjt / 2.0f, this.Mw / 2.0f, this.PS, Path.Direction.CCW);
        } else {
            this.rHn.addRoundRect(this.fg, this.du, Path.Direction.CCW);
        }
        this.Ps.setAntiAlias(true);
        this.Ps.setStyle(Paint.Style.FILL);
        this.Ps.setXfermode(this.Wd);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.rHn, this.Ps);
        } else {
            this.fH.addRect(this.fg, Path.Direction.CCW);
            this.fH.op(this.rHn, Path.Op.DIFFERENCE);
            canvas.drawPath(this.fH, this.Ps);
        }
        this.Ps.setXfermode(null);
        int i5 = this.dms;
        if (i5 != 0) {
            this.Ps.setColor(i5);
            canvas.drawPath(this.rHn, this.Ps);
        }
        canvas.restore();
        EW(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Jjt = i;
        this.Mw = i2;
        EW();
        NP();
    }

    public void setBorderColor(@ColorInt int i) {
        this.oA = i;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.Zd = jio.lc(this.EW, i);
        EW(false);
    }

    public void setCornerBottomLeftRadius(int i) {
        this.YB = jio.lc(this.EW, i);
        EW(true);
    }

    public void setCornerBottomRightRadius(int i) {
        this.ypP = jio.lc(this.EW, i);
        EW(true);
    }

    public void setCornerRadius(int i) {
        this.dZO = jio.lc(this.EW, i);
        EW(false);
    }

    public void setCornerTopLeftRadius(int i) {
        this.seu = jio.lc(this.EW, i);
        EW(true);
    }

    public void setCornerTopRightRadius(int i) {
        this.AJB = jio.lc(this.EW, i);
        EW(true);
    }

    public void setInnerBorderColor(@ColorInt int i) {
        this.oIF = i;
        invalidate();
    }

    public void setInnerBorderWidth(int i) {
        this.bTk = jio.lc(this.EW, i);
        Zd();
        invalidate();
    }

    public void setMaskColor(@ColorInt int i) {
        this.dms = i;
        invalidate();
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.oA = -1;
        this.oIF = -1;
        this.EW = context;
        this.dZO = jio.lc(context, 10.0f);
        this.UtC = new float[8];
        this.du = new float[8];
        this.phC = new RectF();
        this.fg = new RectF();
        this.Ps = new Paint();
        this.rHn = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.Wd = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.Wd = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.fH = new Path();
        }
        lc();
        Zd();
    }

    private void EW(Canvas canvas, int i, int i2, float f) {
        EW(i, i2);
        this.rHn.addCircle(this.Jjt / 2.0f, this.Mw / 2.0f, f, Path.Direction.CCW);
        canvas.drawPath(this.rHn, this.Ps);
    }

    private void EW(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        EW(i, i2);
        this.rHn.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.rHn, this.Ps);
    }

    private void EW(int i, int i2) {
        this.rHn.reset();
        this.Ps.setStrokeWidth(i);
        this.Ps.setColor(i2);
        this.Ps.setStyle(Paint.Style.STROKE);
    }

    private void EW() {
        if (this.NP) {
            return;
        }
        RectF rectF = this.phC;
        int i = this.Zd;
        rectF.set(i / 2.0f, i / 2.0f, this.Jjt - (i / 2.0f), this.Mw - (i / 2.0f));
    }

    private void EW(boolean z) {
        if (z) {
            this.dZO = 0;
        }
        lc();
        EW();
        invalidate();
    }
}
