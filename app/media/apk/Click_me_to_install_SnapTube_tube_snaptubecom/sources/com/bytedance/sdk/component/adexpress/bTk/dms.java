package com.bytedance.sdk.component.adexpress.bTk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import o.qi3;
import o.ri3;
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class dms extends ImageView {
    private int AJB;
    private Movie EW;
    private long NP;
    private boolean Wd;
    private int YB;
    private AnimatedImageDrawable Zd;
    private boolean bTk;
    private float dZO;
    private boolean dms;
    private int lc;
    private boolean oA;
    private float oIF;
    private float seu;
    private volatile boolean ypP;

    public dms(Context context) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 28) {
            z = true;
        } else {
            z = false;
        }
        this.oA = z;
        this.bTk = false;
        this.dms = true;
        this.Wd = true;
        EW();
    }

    private void NP() {
        if (this.EW != null && !this.oA && this.dms) {
            postInvalidateOnAnimation();
        }
    }

    private void lc() {
        if (this.EW == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.NP == 0) {
            this.NP = uptimeMillis;
        }
        int duration = this.EW.duration();
        if (duration == 0) {
            duration = 1000;
        }
        if (!this.Wd && Math.abs(duration - this.lc) < 60) {
            this.lc = duration;
            this.ypP = true;
            return;
        }
        this.lc = (int) ((uptimeMillis - this.NP) % duration);
    }

    private void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && qi3.a(drawable)) {
            AnimatedImageDrawable a = ri3.a(drawable);
            this.Zd = a;
            if (!this.ypP) {
                a.start();
            }
            if (!this.Wd) {
                a.setRepeatCount(0);
            }
        }
        NP();
    }

    public void EW() {
        if (this.oA) {
            return;
        }
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.EW != null && !this.oA) {
            try {
                if (!this.ypP) {
                    lc();
                    EW(canvas);
                    NP();
                    return;
                }
                EW(canvas);
                return;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("GifView", "onDraw->Throwable->", th);
                return;
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.EW != null && !this.oA) {
            this.oIF = (getWidth() - this.AJB) / 2.0f;
            this.dZO = (getHeight() - this.YB) / 2.0f;
        }
        if (getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.dms = z2;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        Movie movie;
        float f;
        float f2;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (!this.oA && (movie = this.EW) != null) {
            int width = movie.width();
            int height = this.EW.height();
            if (View.MeasureSpec.getMode(i) != 0 && width > (size2 = View.MeasureSpec.getSize(i))) {
                f = width / size2;
            } else {
                f = 1.0f;
            }
            if (View.MeasureSpec.getMode(i2) != 0 && height > (size = View.MeasureSpec.getSize(i2))) {
                f2 = height / size;
            } else {
                f2 = 1.0f;
            }
            float max = 1.0f / Math.max(f, f2);
            this.seu = max;
            int i3 = (int) (width * max);
            this.AJB = i3;
            int i4 = (int) (height * max);
            this.YB = i4;
            setMeasuredDimension(i3, i4);
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.EW != null) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            this.dms = z;
            NP();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onVisibilityChanged(View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        if (this.EW != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            this.dms = z;
            NP();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (this.EW != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            this.dms = z;
            NP();
        }
    }

    public void setRepeatConfig(boolean z) {
        AnimatedImageDrawable animatedImageDrawable;
        this.Wd = z;
        if (!z) {
            try {
                if (Build.VERSION.SDK_INT >= 28 && (animatedImageDrawable = this.Zd) != null) {
                    animatedImageDrawable.setRepeatCount(0);
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("GifView", "setRepeatConfig error", e);
            }
        }
    }

    private void EW(Canvas canvas) {
        Movie movie = this.EW;
        if (movie == null) {
            return;
        }
        movie.setTime(this.lc);
        float f = this.seu;
        if (f == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.EW.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f, f);
            Movie movie2 = this.EW;
            float f2 = this.oIF;
            float f3 = this.seu;
            movie2.draw(canvas, f2 / f3, this.dZO / f3);
        }
        canvas.restore();
    }
}
