package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class seu extends View {
    private static final int[] EW = {Color.parseColor("#1AFFFFFF"), Color.parseColor("#4DFFFFFF"), Color.parseColor("#99FFFFFF")};
    private final RectF NP;
    private final ArrayList<EW> Zd;
    private final Paint bTk;
    private int dZO;
    private final RectF lc;
    private final Paint oA;
    private int oIF;
    private int seu;

    /* loaded from: classes.dex */
    public static final class EW {
        public Paint EW;
        public float NP;
        float Zd;
        float lc;

        public EW(Paint paint, float f, float f2, float f3) {
            this.EW = paint;
            this.NP = f;
            this.lc = f2;
            this.Zd = f3;
        }
    }

    public seu(Context context) {
        super(context);
        this.NP = new RectF();
        this.lc = new RectF();
        this.Zd = new ArrayList<>();
        this.bTk = new Paint();
        Paint paint = new Paint();
        this.oA = paint;
        paint.setColor(Color.parseColor("#D9D9D9"));
    }

    private void EW() {
        if (this.oIF <= 0) {
            return;
        }
        int width = (int) (((this.dZO * 1.0f) / 100.0f) * getWidth());
        this.lc.right = Math.max(this.seu, width);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.NP;
        int i = this.oIF;
        canvas.drawRoundRect(rectF, i, i, this.oA);
        RectF rectF2 = this.lc;
        int i2 = this.oIF;
        canvas.drawRoundRect(rectF2, i2, i2, this.bTk);
        int save = canvas.save();
        canvas.translate(this.lc.right - this.seu, 0.0f);
        Iterator<EW> it2 = this.Zd.iterator();
        while (it2.hasNext()) {
            EW next = it2.next();
            canvas.drawCircle(next.lc, next.Zd, next.NP, next.EW);
        }
        canvas.restoreToCount(save);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int[] iArr;
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i2 / 2;
        this.oIF = i5;
        this.seu = i5 * 5;
        float f = i;
        float f2 = i2;
        this.NP.set(0.0f, 0.0f, f, f2);
        this.lc.set(0.0f, 0.0f, 0.0f, f2);
        this.bTk.setShader(new LinearGradient(0.0f, 0.0f, f, f2, new int[]{Color.parseColor("#90C0FF"), Color.parseColor("#196BE4")}, (float[]) null, Shader.TileMode.CLAMP));
        this.Zd.clear();
        float f3 = this.oIF / 4.0f;
        for (int i6 : EW) {
            Paint paint = new Paint();
            paint.setColor(i6);
            this.Zd.add(new EW(paint, this.oIF / 2.0f, f3, f2 / 2.0f));
            f3 += (this.oIF / 2.0f) * 3.0f;
        }
        EW();
    }

    public void setProgress(int i) {
        int i2 = this.dZO;
        if (i2 == i) {
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        if (i2 == i) {
            return;
        }
        this.dZO = i;
        EW();
    }
}
