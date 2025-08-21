package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import java.io.File;
import o.qi3;
import o.ri3;
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class oA extends ImageView {
    private float AJB;
    private int EW;
    private boolean Jjt;
    private Movie NP;
    private boolean Wd;
    private int YB;
    private int Zd;
    private boolean bTk;
    private float dZO;
    private volatile boolean dms;
    private long lc;
    private AnimatedImageDrawable oA;
    private boolean oIF;
    private float seu;
    private int ypP;

    public oA(Context context) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 28) {
            z = true;
        } else {
            z = false;
        }
        this.bTk = z;
        this.oIF = false;
        this.Wd = true;
        this.Jjt = true;
        EW();
    }

    private AnimatedImageDrawable NP(int i) {
        ImageDecoder.Source createSource;
        if (i != -1 && Build.VERSION.SDK_INT >= 28) {
            createSource = ImageDecoder.createSource(getResources(), i);
            return EW(createSource);
        }
        return null;
    }

    private void Zd() {
        if (this.NP == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.lc == 0) {
            this.lc = uptimeMillis;
        }
        int duration = this.NP.duration();
        if (duration == 0) {
            duration = 1000;
        }
        if (!this.Jjt && Math.abs(duration - this.Zd) < 60) {
            this.Zd = duration;
            this.dms = true;
            return;
        }
        this.Zd = (int) ((uptimeMillis - this.lc) % duration);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
        if (r2 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.ImageDecoder.Source lc(byte[] r6) {
        /*
            r5 = this;
            r0 = 0
            android.content.Context r1 = r5.getContext()     // Catch: java.lang.Throwable -> Le
            boolean r2 = com.bytedance.sdk.openadsdk.multipro.NP.lc()     // Catch: java.lang.Throwable -> Le
            if (r2 == 0) goto L11
            java.lang.String r2 = "GIF_AD_CACHE/"
            goto L13
        Le:
            r6 = move-exception
            r2 = r0
            goto L37
        L11:
            java.lang.String r2 = "/GIF_CACHE/"
        L13:
            java.lang.String r3 = "TT_GIF_FILE"
            java.io.File r1 = EW(r1, r2, r3)     // Catch: java.lang.Throwable -> Le
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Le
            r2.<init>(r1)     // Catch: java.lang.Throwable -> Le
            int r3 = r6.length     // Catch: java.lang.Throwable -> L31
            r4 = 0
            r2.write(r6, r4, r3)     // Catch: java.lang.Throwable -> L31
            int r6 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L31
            r3 = 28
            if (r6 < r3) goto L33
            android.graphics.ImageDecoder$Source r6 = o.ni3.a(r1)     // Catch: java.lang.Throwable -> L31
            r2.close()     // Catch: java.lang.Throwable -> L30
        L30:
            return r6
        L31:
            r6 = move-exception
            goto L37
        L33:
            r2.close()     // Catch: java.lang.Throwable -> L41
            goto L41
        L37:
            java.lang.String r1 = "GifView"
            java.lang.String r3 = "GifView  getSourceByFile fail : "
            com.bytedance.sdk.component.utils.ypP.EW(r1, r3, r6)     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L41
            goto L33
        L41:
            return r0
        L42:
            r6 = move-exception
            if (r2 == 0) goto L48
            r2.close()     // Catch: java.lang.Throwable -> L48
        L48:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.widget.oA.lc(byte[]):android.graphics.ImageDecoder$Source");
    }

    public void EW() {
        if (this.bTk) {
            return;
        }
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.NP != null && !this.bTk) {
            try {
                if (!this.dms) {
                    Zd();
                    EW(canvas);
                    lc();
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
        if (this.NP != null && !this.bTk) {
            this.dZO = (getWidth() - this.YB) / 2.0f;
            this.seu = (getHeight() - this.ypP) / 2.0f;
        }
        if (getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Wd = z2;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        Movie movie;
        float f;
        float f2;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (!this.bTk && (movie = this.NP) != null) {
            int width = movie.width();
            int height = this.NP.height();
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
            this.AJB = max;
            int i3 = (int) (width * max);
            this.YB = i3;
            int i4 = (int) (height * max);
            this.ypP = i4;
            setMeasuredDimension(i3, i4);
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.NP != null) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            this.Wd = z;
            lc();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onVisibilityChanged(View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        if (this.NP != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            this.Wd = z;
            lc();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (this.NP != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            this.Wd = z;
            lc();
        }
    }

    public void setRepeatConfig(boolean z) {
        AnimatedImageDrawable animatedImageDrawable;
        this.Jjt = z;
        if (!z) {
            try {
                if (Build.VERSION.SDK_INT >= 28 && (animatedImageDrawable = this.oA) != null) {
                    animatedImageDrawable.setRepeatCount(0);
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("GifView", "setRepeatConfig error", e);
            }
        }
    }

    public void EW(int i, boolean z) {
        this.dms = z;
        this.EW = i;
        if (i != -1) {
            if (!this.bTk) {
                this.NP = EW(i);
            } else {
                this.oA = NP(i);
            }
        }
    }

    private AnimatedImageDrawable NP(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return EW(lc(bArr));
    }

    public void NP() {
        boolean isRunning;
        if (this.NP == null || !this.dms) {
            return;
        }
        this.dms = false;
        if (!this.bTk) {
            this.lc = SystemClock.uptimeMillis() - this.Zd;
            invalidate();
            return;
        }
        AnimatedImageDrawable animatedImageDrawable = this.oA;
        if (animatedImageDrawable != null) {
            isRunning = animatedImageDrawable.isRunning();
            if (isRunning) {
                return;
            }
            this.oA.start();
        }
    }

    public void EW(byte[] bArr, boolean z) {
        this.dms = z;
        if (bArr != null) {
            if (!this.bTk) {
                this.NP = EW(bArr);
            } else {
                this.oA = NP(bArr);
            }
            lc();
        }
    }

    private void lc() {
        if (this.NP == null || this.bTk || !this.Wd) {
            return;
        }
        postInvalidateOnAnimation();
    }

    private Movie EW(int i) {
        try {
            return Movie.decodeStream(getResources().openRawResource(i));
        } catch (Throwable unused) {
            return null;
        }
    }

    private Movie EW(byte[] bArr) {
        try {
            return Movie.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            return null;
        }
    }

    private AnimatedImageDrawable EW(ImageDecoder.Source source) {
        Drawable decodeDrawable;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        decodeDrawable = ImageDecoder.decodeDrawable(source);
        setImageDrawable(decodeDrawable);
        if (qi3.a(decodeDrawable)) {
            AnimatedImageDrawable a = ri3.a(decodeDrawable);
            if (!this.dms) {
                a.start();
            }
            return a;
        }
        return null;
    }

    public static File EW(Context context, String str, String str2) {
        return com.bytedance.sdk.component.utils.bTk.EW(context, com.bytedance.sdk.openadsdk.multipro.NP.lc(), str, str2);
    }

    private void EW(Canvas canvas) {
        Movie movie = this.NP;
        if (movie == null) {
            return;
        }
        movie.setTime(this.Zd);
        float f = this.AJB;
        if (f == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.NP.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f, f);
            Movie movie2 = this.NP;
            float f2 = this.dZO;
            float f3 = this.AJB;
            movie2.draw(canvas, f2 / f3, this.seu / f3);
        }
        canvas.restore();
    }
}
