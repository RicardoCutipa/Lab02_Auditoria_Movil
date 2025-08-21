package com.bytedance.sdk.component.adexpress.bTk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class ypP extends View {
    private Bitmap AJB;
    Rect EW;
    private final List<EW> Jjt;
    Rect NP;
    private LinearGradient Wd;
    private Paint YB;
    private int Zd;
    private int bTk;
    private int dZO;
    private PorterDuff.Mode dms;
    private int lc;
    private int oA;
    private int oIF;
    private int[] seu;
    private Xfermode ypP;

    /* loaded from: classes.dex */
    public static class EW {
        private final int EW;
        private int NP = 0;

        public EW(int i) {
            this.EW = i;
        }

        public void EW() {
            this.NP += this.EW;
        }
    }

    public ypP(Context context) {
        super(context);
        this.dms = PorterDuff.Mode.DST_IN;
        this.Jjt = new ArrayList();
        EW();
    }

    private void EW() {
        this.lc = com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_splash_unlock_image_arrow");
        this.Zd = Color.parseColor("#00ffffff");
        this.oA = Color.parseColor("#ffffffff");
        int parseColor = Color.parseColor("#00ffffff");
        this.bTk = parseColor;
        this.oIF = 10;
        this.dZO = 40;
        this.seu = new int[]{this.Zd, this.oA, parseColor};
        setLayerType(1, null);
        this.YB = new Paint(1);
        this.AJB = BitmapFactory.decodeResource(getResources(), this.lc);
        this.ypP = new PorterDuffXfermode(this.dms);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.AJB, this.EW, this.NP, this.YB);
        canvas.save();
        Iterator<EW> it2 = this.Jjt.iterator();
        while (it2.hasNext()) {
            EW next = it2.next();
            this.Wd = new LinearGradient(next.NP, 0.0f, next.NP + this.dZO, this.oIF, this.seu, (float[]) null, Shader.TileMode.CLAMP);
            this.YB.setColor(-1);
            this.YB.setShader(this.Wd);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.YB);
            this.YB.setShader(null);
            next.EW();
            if (next.NP > getWidth()) {
                it2.remove();
            }
        }
        this.YB.setXfermode(this.ypP);
        canvas.drawBitmap(this.AJB, this.EW, this.NP, this.YB);
        this.YB.setXfermode(null);
        canvas.restore();
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.AJB == null) {
            return;
        }
        this.EW = new Rect(0, 0, this.AJB.getWidth(), this.AJB.getHeight());
        this.NP = new Rect(0, 0, getWidth(), getHeight());
    }

    public void EW(int i) {
        this.Jjt.add(new EW(i));
        postInvalidate();
    }
}
