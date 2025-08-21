package com.bytedance.adsdk.NP;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.NP.oA.rHn;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.IntRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public class seu extends Drawable implements Animatable, Drawable.Callback {
    private final ArrayList<EW> AJB;
    private RectF DF;
    String EW;
    private com.bytedance.adsdk.NP.NP.EW Jjt;
    private Canvas KW;
    private Paint MP;
    private Bitmap MsH;
    private Map<String, Typeface> Mw;
    lc NP;
    private boolean PS;
    private final Matrix PVN;
    private boolean Ps;
    private RectF Uo;
    private boolean UtC;
    private Rect WDI;
    private Zd Wd;
    private boolean XiW;
    private final ValueAnimator.AnimatorUpdateListener YB;
    private oIF Zd;
    private boolean bTk;
    private boolean dZO;
    private String dms;
    private boolean du;
    private boolean fH;
    private com.bytedance.adsdk.NP.lc.lc.NP fg;
    private RectF jio;
    fg lc;
    private Rect nY;
    private final com.bytedance.adsdk.NP.bTk.lc oA;
    private boolean oIF;
    private int phC;
    private boolean qcH;
    private boolean rHn;
    private du rkJ;
    private NP seu;
    private Matrix uZU;
    private Matrix vWG;
    private Rect xW;
    private com.bytedance.adsdk.NP.NP.NP ypP;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(oIF oif);
    }

    /* loaded from: classes.dex */
    public enum NP {
        NONE,
        PLAY,
        RESUME
    }

    public seu() {
        com.bytedance.adsdk.NP.bTk.lc lcVar = new com.bytedance.adsdk.NP.bTk.lc();
        this.oA = lcVar;
        this.bTk = true;
        this.oIF = false;
        this.dZO = false;
        this.seu = NP.NONE;
        this.AJB = new ArrayList<>();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.NP.seu.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (seu.this.fg != null) {
                    seu.this.fg.EW(seu.this.oA.bTk());
                }
            }
        };
        this.YB = animatorUpdateListener;
        this.UtC = false;
        this.du = true;
        this.phC = 255;
        this.rkJ = du.AUTOMATIC;
        this.XiW = false;
        this.PVN = new Matrix();
        this.qcH = false;
        lcVar.addUpdateListener(animatorUpdateListener);
    }

    private com.bytedance.adsdk.NP.NP.EW DF() {
        if (getCallback() == null) {
            return null;
        }
        if (this.Jjt == null) {
            com.bytedance.adsdk.NP.NP.EW ew = new com.bytedance.adsdk.NP.NP.EW(getCallback(), this.NP);
            this.Jjt = ew;
            String str = this.EW;
            if (str != null) {
                ew.EW(str);
            }
        }
        return this.Jjt;
    }

    private boolean KW() {
        if (!this.bTk && !this.oIF) {
            return false;
        }
        return true;
    }

    private Context MP() {
        Drawable.Callback callback = getCallback();
        if (callback == null || !(callback instanceof View)) {
            return null;
        }
        return ((View) callback).getContext();
    }

    private void MsH() {
        oIF oif = this.Zd;
        if (oif == null) {
            return;
        }
        this.XiW = this.rkJ.EW(Build.VERSION.SDK_INT, oif.EW(), oif.NP());
    }

    private boolean WDI() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getClipChildren()) {
            return false;
        }
        return true;
    }

    private com.bytedance.adsdk.NP.NP.NP nY() {
        com.bytedance.adsdk.NP.NP.NP np = this.ypP;
        if (np != null && !np.EW(MP())) {
            this.ypP = null;
        }
        if (this.ypP == null) {
            this.ypP = new com.bytedance.adsdk.NP.NP.NP(getCallback(), this.dms, this.Wd, this.Zd.Mw());
        }
        return this.ypP;
    }

    private void xW() {
        if (this.KW != null) {
            return;
        }
        this.KW = new Canvas();
        this.Uo = new RectF();
        this.vWG = new Matrix();
        this.uZU = new Matrix();
        this.nY = new Rect();
        this.DF = new RectF();
        this.MP = new com.bytedance.adsdk.NP.EW.EW();
        this.xW = new Rect();
        this.WDI = new Rect();
        this.jio = new RectF();
    }

    @MainThread
    public void AJB() {
        this.AJB.clear();
        this.oA.ypP();
        if (!isVisible()) {
            this.seu = NP.NONE;
        }
    }

    public void Jjt() {
        this.oA.removeAllUpdateListeners();
        this.oA.addUpdateListener(this.YB);
    }

    public void Mw() {
        this.oA.removeAllListeners();
    }

    public int PS() {
        return (int) this.oA.oIF();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float PVN() {
        return this.oA.bTk();
    }

    public fg Ps() {
        return this.lc;
    }

    @SuppressLint({"WrongConstant"})
    public int UtC() {
        return this.oA.getRepeatMode();
    }

    public float Wd() {
        return this.oA.AJB();
    }

    public void XiW() {
        this.AJB.clear();
        this.oA.dms();
        if (!isVisible()) {
            this.seu = NP.NONE;
        }
    }

    @MainThread
    public void YB() {
        float dms;
        if (this.fg == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.7
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif) {
                    seu.this.YB();
                }
            });
            return;
        }
        MsH();
        if (KW() || du() == 0) {
            if (isVisible()) {
                this.oA.Wd();
                this.seu = NP.NONE;
            } else {
                this.seu = NP.RESUME;
            }
        }
        if (!KW()) {
            if (Wd() < 0.0f) {
                dms = ypP();
            } else {
                dms = dms();
            }
            lc((int) dms);
            this.oA.ypP();
            if (!isVisible()) {
                this.seu = NP.NONE;
            }
        }
    }

    public boolean Zd() {
        return this.UtC;
    }

    public UtC bTk() {
        oIF oif = this.Zd;
        if (oif != null) {
            return oif.lc();
        }
        return null;
    }

    public void dZO() {
        if (this.oA.isRunning()) {
            this.oA.cancel();
            if (!isVisible()) {
                this.seu = NP.NONE;
            }
        }
        this.Zd = null;
        this.fg = null;
        this.ypP = null;
        this.oA.dZO();
        invalidateSelf();
    }

    public float dms() {
        return this.oA.Mw();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        oA.EW("Drawable#draw");
        try {
            if (this.XiW) {
                EW(canvas, this.fg);
            } else {
                EW(canvas);
            }
        } catch (Throwable unused) {
        }
        this.qcH = false;
        oA.NP("Drawable#draw");
    }

    public int du() {
        return this.oA.getRepeatCount();
    }

    public oIF fH() {
        return this.Zd;
    }

    public boolean fg() {
        com.bytedance.adsdk.NP.bTk.lc lcVar = this.oA;
        if (lcVar == null) {
            return false;
        }
        return lcVar.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.phC;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        oIF oif = this.Zd;
        if (oif == null) {
            return -1;
        }
        return oif.Zd().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        oIF oif = this.Zd;
        if (oif == null) {
            return -1;
        }
        return oif.Zd().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.qcH) {
            return;
        }
        this.qcH = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return fg();
    }

    public String lc() {
        return this.dms;
    }

    public du oA() {
        return this.XiW ? du.SOFTWARE : du.HARDWARE;
    }

    public boolean oIF() {
        return this.fH;
    }

    public boolean phC() {
        if (isVisible()) {
            return this.oA.isRunning();
        }
        NP np = this.seu;
        if (np != NP.PLAY && np != NP.RESUME) {
            return false;
        }
        return true;
    }

    public boolean rHn() {
        if (this.Mw == null && this.lc == null && this.Zd.Wd().size() > 0) {
            return true;
        }
        return false;
    }

    public void rkJ() {
        this.AJB.clear();
        this.oA.cancel();
        if (!isVisible()) {
            this.seu = NP.NONE;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i) {
        this.phC = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            NP np = this.seu;
            if (np == NP.PLAY) {
                seu();
            } else if (np == NP.RESUME) {
                YB();
            }
        } else if (this.oA.isRunning()) {
            XiW();
            this.seu = NP.RESUME;
        } else if (!z3) {
            this.seu = NP.NONE;
        }
        return visible;
    }

    @MainThread
    public void seu() {
        float dms;
        if (this.fg == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.6
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif) {
                    seu.this.seu();
                }
            });
            return;
        }
        MsH();
        if (KW() || du() == 0) {
            if (isVisible()) {
                this.oA.YB();
                this.seu = NP.NONE;
            } else {
                this.seu = NP.PLAY;
            }
        }
        if (!KW()) {
            if (Wd() < 0.0f) {
                dms = ypP();
            } else {
                dms = dms();
            }
            lc((int) dms);
            this.oA.ypP();
            if (!isVisible()) {
                this.seu = NP.NONE;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        seu();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        AJB();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public float ypP() {
        return this.oA.Jjt();
    }

    public void EW(boolean z, Context context) {
        if (this.PS == z) {
            return;
        }
        this.PS = z;
        if (this.Zd != null) {
            EW(context);
        }
    }

    public boolean NP() {
        return this.du;
    }

    public void Zd(boolean z) {
        if (this.rHn == z) {
            return;
        }
        this.rHn = z;
        com.bytedance.adsdk.NP.lc.lc.NP np = this.fg;
        if (np != null) {
            np.EW(z);
        }
    }

    public void lc(boolean z) {
        this.Ps = z;
        oIF oif = this.Zd;
        if (oif != null) {
            oif.NP(z);
        }
    }

    public void oA(boolean z) {
        this.fH = z;
    }

    public void oIF(boolean z) {
        this.oIF = z;
    }

    public void NP(boolean z) {
        this.UtC = z;
    }

    public void bTk(boolean z) {
        this.dZO = z;
    }

    public void oA(int i) {
        this.oA.setRepeatCount(i);
    }

    public void oIF(String str) {
        this.EW = str;
        com.bytedance.adsdk.NP.NP.EW DF = DF();
        if (DF != null) {
            DF.EW(str);
        }
    }

    public void NP(final int i) {
        if (this.Zd == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.10
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif) {
                    seu.this.NP(i);
                }
            });
        } else {
            this.oA.NP(i + 0.99f);
        }
    }

    public AJB bTk(String str) {
        oIF oif = this.Zd;
        if (oif == null) {
            return null;
        }
        return oif.Mw().get(str);
    }

    public Bitmap oA(String str) {
        com.bytedance.adsdk.NP.NP.NP nY = nY();
        if (nY != null) {
            return nY.EW(str);
        }
        return null;
    }

    public void lc(final String str) {
        oIF oif = this.Zd;
        if (oif == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.13
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif2) {
                    seu.this.lc(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.NP.lc.bTk lc = oif.lc(str);
        if (lc != null) {
            NP((int) (lc.EW + lc.NP));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void EW(boolean z) {
        if (z != this.du) {
            this.du = z;
            com.bytedance.adsdk.NP.lc.lc.NP np = this.fg;
            if (np != null) {
                np.NP(z);
            }
            invalidateSelf();
        }
    }

    public void Zd(final String str) {
        oIF oif = this.Zd;
        if (oif == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.2
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif2) {
                    seu.this.Zd(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.NP.lc.bTk lc = oif.lc(str);
        if (lc != null) {
            int i = (int) lc.EW;
            EW(i, ((int) lc.NP) + i);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void NP(@FloatRange(from = 0.0d, to = 1.0d) final float f) {
        oIF oif = this.Zd;
        if (oif == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.11
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif2) {
                    seu.this.NP(f);
                }
            });
        } else {
            this.oA.NP(com.bytedance.adsdk.NP.bTk.oA.EW(oif.bTk(), this.Zd.oIF(), f));
        }
    }

    public void NP(final String str) {
        oIF oif = this.Zd;
        if (oif == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.12
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif2) {
                    seu.this.NP(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.NP.lc.bTk lc = oif.lc(str);
        if (lc != null) {
            EW((int) lc.EW);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void dZO(boolean z) {
        this.oA.lc(z);
    }

    public void lc(float f) {
        this.oA.lc(f);
    }

    public com.bytedance.adsdk.NP.lc.lc.NP EW() {
        return this.fg;
    }

    public void lc(final int i) {
        if (this.Zd == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.4
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif) {
                    seu.this.lc(i);
                }
            });
        } else {
            this.oA.EW(i);
        }
    }

    public void EW(String str) {
        this.dms = str;
    }

    public void Zd(@FloatRange(from = 0.0d, to = 1.0d) final float f) {
        if (this.Zd == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.5
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif) {
                    seu.this.Zd(f);
                }
            });
            return;
        }
        oA.EW("Drawable#setProgress");
        this.oA.EW(this.Zd.EW(f));
        oA.NP("Drawable#setProgress");
    }

    public boolean EW(oIF oif, Context context) {
        if (this.Zd == oif) {
            return false;
        }
        this.qcH = true;
        dZO();
        this.Zd = oif;
        EW(context);
        this.oA.EW(oif);
        Zd(this.oA.getAnimatedFraction());
        Iterator it2 = new ArrayList(this.AJB).iterator();
        while (it2.hasNext()) {
            EW ew = (EW) it2.next();
            if (ew != null) {
                ew.EW(oif);
            }
            it2.remove();
        }
        this.AJB.clear();
        oif.NP(this.Ps);
        MsH();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void NP(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.oA.removeUpdateListener(animatorUpdateListener);
    }

    public void NP(Animator.AnimatorListener animatorListener) {
        this.oA.removeListener(animatorListener);
    }

    private void NP(int i, int i2) {
        Bitmap bitmap = this.MsH;
        if (bitmap != null && bitmap.getWidth() >= i && this.MsH.getHeight() >= i2) {
            if (this.MsH.getWidth() > i || this.MsH.getHeight() > i2) {
                Bitmap createBitmap = Bitmap.createBitmap(this.MsH, 0, 0, i, i2);
                this.MsH = createBitmap;
                this.KW.setBitmap(createBitmap);
                this.qcH = true;
                return;
            }
            return;
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.MsH = createBitmap2;
        this.KW.setBitmap(createBitmap2);
        this.qcH = true;
    }

    public void Zd(int i) {
        this.oA.setRepeatMode(i);
    }

    public void EW(du duVar) {
        this.rkJ = duVar;
        MsH();
    }

    private void EW(Context context) {
        oIF oif = this.Zd;
        if (oif == null) {
            return;
        }
        com.bytedance.adsdk.NP.lc.lc.NP np = new com.bytedance.adsdk.NP.lc.lc.NP(this, rHn.EW(oif), oif.dms(), oif, context);
        this.fg = np;
        if (this.rHn) {
            np.EW(true);
        }
        this.fg.NP(this.du);
    }

    public void EW(final int i) {
        if (this.Zd == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.8
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif) {
                    seu.this.EW(i);
                }
            });
        } else {
            this.oA.EW(i);
        }
    }

    public void EW(final float f) {
        oIF oif = this.Zd;
        if (oif == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.9
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif2) {
                    seu.this.EW(f);
                }
            });
        } else {
            EW((int) com.bytedance.adsdk.NP.bTk.oA.EW(oif.bTk(), this.Zd.oIF(), f));
        }
    }

    public void EW(final int i, final int i2) {
        if (this.Zd == null) {
            this.AJB.add(new EW() { // from class: com.bytedance.adsdk.NP.seu.3
                @Override // com.bytedance.adsdk.NP.seu.EW
                public void EW(oIF oif) {
                    seu.this.EW(i, i2);
                }
            });
        } else {
            this.oA.EW(i, i2 + 0.99f);
        }
    }

    public void EW(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.oA.addUpdateListener(animatorUpdateListener);
    }

    public void EW(Animator.AnimatorListener animatorListener) {
        this.oA.addListener(animatorListener);
    }

    public void EW(Boolean bool) {
        this.bTk = bool.booleanValue();
    }

    public void EW(Zd zd) {
        this.Wd = zd;
        com.bytedance.adsdk.NP.NP.NP np = this.ypP;
        if (np != null) {
            np.EW(zd);
        }
    }

    public void EW(lc lcVar) {
        this.NP = lcVar;
        com.bytedance.adsdk.NP.NP.EW ew = this.Jjt;
        if (ew != null) {
            ew.EW(lcVar);
        }
    }

    public void EW(Map<String, Typeface> map) {
        if (map == this.Mw) {
            return;
        }
        this.Mw = map;
        invalidateSelf();
    }

    public void EW(fg fgVar) {
        this.lc = fgVar;
    }

    public Bitmap EW(String str, Bitmap bitmap) {
        com.bytedance.adsdk.NP.NP.NP nY = nY();
        if (nY == null) {
            return null;
        }
        Bitmap EW2 = nY.EW(str, bitmap);
        invalidateSelf();
        return EW2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Typeface EW(com.bytedance.adsdk.NP.lc.lc lcVar) {
        Map<String, Typeface> map = this.Mw;
        if (map != null) {
            String EW2 = lcVar.EW();
            if (map.containsKey(EW2)) {
                return map.get(EW2);
            }
            String NP2 = lcVar.NP();
            if (map.containsKey(NP2)) {
                return map.get(NP2);
            }
            String str = lcVar.EW() + "-" + lcVar.lc();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.bytedance.adsdk.NP.NP.EW DF = DF();
        if (DF != null) {
            return DF.EW(lcVar);
        }
        return null;
    }

    private void EW(Canvas canvas) {
        com.bytedance.adsdk.NP.lc.lc.NP np = this.fg;
        oIF oif = this.Zd;
        if (np == null || oif == null) {
            return;
        }
        this.PVN.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.PVN.preScale(bounds.width() / oif.Zd().width(), bounds.height() / oif.Zd().height());
            this.PVN.preTranslate(bounds.left, bounds.top);
        }
        np.EW(canvas, this.PVN, this.phC);
    }

    private void EW(Canvas canvas, com.bytedance.adsdk.NP.lc.lc.NP np) {
        if (this.Zd == null || np == null) {
            return;
        }
        xW();
        canvas.getMatrix(this.vWG);
        canvas.getClipBounds(this.nY);
        EW(this.nY, this.DF);
        this.vWG.mapRect(this.DF);
        EW(this.DF, this.nY);
        if (this.du) {
            this.Uo.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            np.EW(this.Uo, (Matrix) null, false);
        }
        this.vWG.mapRect(this.Uo);
        Rect bounds = getBounds();
        float width = bounds.width() / getIntrinsicWidth();
        float height = bounds.height() / getIntrinsicHeight();
        EW(this.Uo, width, height);
        if (!WDI()) {
            RectF rectF = this.Uo;
            Rect rect = this.nY;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int ceil = (int) Math.ceil(this.Uo.width());
        int ceil2 = (int) Math.ceil(this.Uo.height());
        if (ceil == 0 || ceil2 == 0) {
            return;
        }
        NP(ceil, ceil2);
        if (this.qcH) {
            this.PVN.set(this.vWG);
            this.PVN.preScale(width, height);
            Matrix matrix = this.PVN;
            RectF rectF2 = this.Uo;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.MsH.eraseColor(0);
            np.EW(this.KW, this.PVN, this.phC);
            this.vWG.invert(this.uZU);
            this.uZU.mapRect(this.jio, this.Uo);
            EW(this.jio, this.WDI);
        }
        this.xW.set(0, 0, ceil, ceil2);
        canvas.drawBitmap(this.MsH, this.xW, this.WDI, this.MP);
    }

    private void EW(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void EW(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void EW(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }
}
