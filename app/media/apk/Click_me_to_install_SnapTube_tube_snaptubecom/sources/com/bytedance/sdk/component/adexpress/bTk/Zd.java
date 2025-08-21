package com.bytedance.sdk.component.adexpress.bTk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Zd extends View {
    private Paint AJB;
    private int EW;
    private int NP;
    private int Wd;
    private Paint YB;
    private int Zd;
    private int bTk;
    private List<Integer> dZO;
    private float dms;
    private float lc;
    private float oA;
    private boolean oIF;
    private List<Integer> seu;
    private float ypP;

    public Zd(Context context) {
        this(context, null);
    }

    private void lc() {
        Paint paint = new Paint();
        this.AJB = paint;
        paint.setAntiAlias(true);
        this.AJB.setStrokeWidth(this.Wd);
        this.dZO.add(255);
        this.seu.add(0);
        Paint paint2 = new Paint();
        this.YB = paint2;
        paint2.setAntiAlias(true);
        this.YB.setColor(Color.parseColor("#0FFFFFFF"));
        this.YB.setStyle(Paint.Style.FILL);
    }

    public void EW() {
        this.oIF = true;
        invalidate();
    }

    public void NP() {
        this.oIF = false;
        this.seu.clear();
        this.dZO.clear();
        this.dZO.add(255);
        this.seu.add(0);
        invalidate();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.AJB.setShader(new LinearGradient(this.ypP, 0.0f, this.dms, getMeasuredHeight(), -1, (int) ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
        int i = 0;
        while (true) {
            int i2 = 1;
            if (i >= this.dZO.size()) {
                break;
            }
            Integer num = this.dZO.get(i);
            this.AJB.setAlpha(num.intValue());
            Integer num2 = this.seu.get(i);
            if (this.lc + num2.intValue() < this.oA) {
                canvas.drawCircle(this.ypP, this.dms, this.lc + num2.intValue(), this.AJB);
            }
            if (num.intValue() > 0 && num2.intValue() < this.oA) {
                List<Integer> list = this.dZO;
                if (num.intValue() - this.bTk > 0) {
                    i2 = num.intValue() - (this.bTk * 3);
                }
                list.set(i, Integer.valueOf(i2));
                this.seu.set(i, Integer.valueOf(num2.intValue() + this.bTk));
            }
            i++;
        }
        List<Integer> list2 = this.seu;
        if (list2.get(list2.size() - 1).intValue() >= this.oA / this.Zd) {
            this.dZO.add(255);
            this.seu.add(0);
        }
        if (this.seu.size() >= 3) {
            this.seu.remove(0);
            this.dZO.remove(0);
        }
        this.AJB.setAlpha(255);
        this.AJB.setColor(this.NP);
        canvas.drawCircle(this.ypP, this.dms, this.lc, this.YB);
        if (this.oIF) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i / 2.0f;
        this.ypP = f;
        this.dms = i2 / 2.0f;
        float f2 = f - (this.Wd / 2.0f);
        this.oA = f2;
        this.lc = f2 / 4.0f;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            invalidate();
        }
    }

    public void setColor(int i) {
        this.EW = i;
    }

    public void setCoreColor(int i) {
        this.NP = i;
    }

    public void setCoreRadius(int i) {
        this.lc = i;
    }

    public void setDiffuseSpeed(int i) {
        this.bTk = i;
    }

    public void setDiffuseWidth(int i) {
        this.Zd = i;
    }

    public void setMaxWidth(int i) {
        this.oA = i;
    }

    public Zd(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public Zd(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.EW = -1;
        this.NP = -65536;
        this.lc = 18.0f;
        this.Zd = 3;
        this.oA = 50.0f;
        this.bTk = 2;
        this.oIF = false;
        this.dZO = new ArrayList();
        this.seu = new ArrayList();
        this.Wd = 24;
        lc();
    }
}
