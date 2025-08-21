package com.dayuwuxian.clean.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.clean.R$color;
import o.jk1;
/* loaded from: classes2.dex */
public class DynamicWave extends View {
    public static float r = 35.0f;
    public float a;
    public int b;
    public int c;
    public float[] d;
    public float[] e;
    public float[] f;
    public int g;
    public int h;
    public int i;
    public int j;
    public Paint k;
    public int l;
    public float m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public float f108o;
    public int p;
    public float q;

    public DynamicWave(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = jk1.b(context, 10);
        this.h = jk1.b(context, 7);
        Paint paint = new Paint();
        this.k = paint;
        paint.setAntiAlias(true);
        this.k.setStyle(Paint.Style.FILL);
        this.k.setColor(ContextCompat.getColor(getContext(), R$color.clean_white_tran_50));
    }

    public final void a() {
        float[] fArr = this.d;
        int length = fArr.length;
        int i = this.i;
        int i2 = length - i;
        System.arraycopy(fArr, i, this.e, 0, i2);
        System.arraycopy(this.d, 0, this.e, i2, this.i);
        float[] fArr2 = this.d;
        int length2 = fArr2.length;
        int i3 = this.j;
        int i4 = length2 - i3;
        if (i4 >= 0) {
            System.arraycopy(fArr2, i3, this.f, 0, i4);
            System.arraycopy(this.d, 0, this.f, i4, this.j);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (!this.n) {
            a();
        }
        int i2 = 0;
        while (true) {
            i = this.b;
            if (i2 >= i) {
                break;
            }
            float f = i2;
            int i3 = this.c;
            canvas.drawLine(f, (i3 - this.e[i2]) - this.p, f, i3, this.k);
            int i4 = this.c;
            canvas.drawLine(f, (i4 - this.f[i2]) - this.p, f, i4, this.k);
            i2++;
        }
        int i5 = this.i + this.g;
        this.i = i5;
        int i6 = this.j + this.h;
        this.j = i6;
        if (i5 >= i) {
            this.i = 0;
        }
        if (i6 > i) {
            this.j = 0;
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b = i;
        this.c = i2;
        float f = (i2 - this.l) - r;
        this.q = f;
        this.m = f / 100.0f;
        this.d = new float[i];
        this.e = new float[i];
        this.f = new float[i];
        this.a = (float) (6.283185307179586d / i);
        for (int i5 = 0; i5 < this.b; i5++) {
            this.d[i5] = (float) ((r * Math.sin(this.a * i5)) + this.l);
        }
    }

    public void setProgress(float f) {
        if (f > 100.0f) {
            f = 100.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        this.f108o = f;
        this.p = (int) (this.m * f);
    }
}
