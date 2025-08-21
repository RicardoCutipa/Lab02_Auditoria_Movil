package com.bytedance.adsdk.NP.bTk;

import android.view.Choreographer;
import com.bytedance.adsdk.NP.oIF;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;
/* loaded from: classes.dex */
public class lc extends EW implements Choreographer.FrameCallback {
    private oIF AJB;
    private float NP = 1.0f;
    private boolean lc = false;
    private long Zd = 0;
    private float oA = 0.0f;
    private float bTk = 0.0f;
    private int oIF = 0;
    private float dZO = -2.14748365E9f;
    private float seu = 2.14748365E9f;
    protected boolean EW = false;
    private boolean YB = false;

    private float du() {
        oIF oif = this.AJB;
        if (oif == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / oif.ypP()) / Math.abs(this.NP);
    }

    private boolean fg() {
        if (AJB() < 0.0f) {
            return true;
        }
        return false;
    }

    private void phC() {
        if (this.AJB == null) {
            return;
        }
        float f = this.bTk;
        if (f >= this.dZO && f <= this.seu) {
            return;
        }
        throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.dZO), Float.valueOf(this.seu), Float.valueOf(this.bTk)));
    }

    public float AJB() {
        return this.NP;
    }

    public void EW(oIF oif) {
        boolean z = this.AJB == null;
        this.AJB = oif;
        if (z) {
            EW(Math.max(this.dZO, oif.bTk()), Math.min(this.seu, oif.oIF()));
        } else {
            EW((int) oif.bTk(), (int) oif.oIF());
        }
        float f = this.bTk;
        this.bTk = 0.0f;
        this.oA = 0.0f;
        EW((int) f);
        lc();
    }

    public float Jjt() {
        oIF oif = this.AJB;
        if (oif == null) {
            return 0.0f;
        }
        float f = this.dZO;
        if (f == -2.14748365E9f) {
            return oif.bTk();
        }
        return f;
    }

    public float Mw() {
        oIF oif = this.AJB;
        if (oif == null) {
            return 0.0f;
        }
        float f = this.seu;
        if (f == 2.14748365E9f) {
            return oif.oIF();
        }
        return f;
    }

    public void NP(float f) {
        EW(this.dZO, f);
    }

    public void PS() {
        if (isRunning()) {
            Zd(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    public void UtC() {
        Zd(true);
    }

    @MainThread
    public void Wd() {
        this.EW = true;
        PS();
        this.Zd = 0L;
        if (fg() && oIF() == Jjt()) {
            EW(Mw());
        } else if (!fg() && oIF() == Mw()) {
            EW(Jjt());
        }
        oA();
    }

    @MainThread
    public void YB() {
        float Jjt;
        this.EW = true;
        EW(fg());
        if (fg()) {
            Jjt = Mw();
        } else {
            Jjt = Jjt();
        }
        EW((int) Jjt);
        this.Zd = 0L;
        this.oIF = 0;
        PS();
    }

    @MainThread
    public void Zd(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.EW = false;
        }
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float bTk() {
        oIF oif = this.AJB;
        if (oif == null) {
            return 0.0f;
        }
        return (this.bTk - oif.bTk()) / (this.AJB.oIF() - this.AJB.bTk());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        NP();
        UtC();
    }

    public void dZO() {
        this.AJB = null;
        this.dZO = -2.14748365E9f;
        this.seu = 2.14748365E9f;
    }

    @MainThread
    public void dms() {
        UtC();
        Zd();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        float Jjt;
        float Mw;
        PS();
        if (this.AJB != null && isRunning()) {
            com.bytedance.adsdk.NP.oA.EW("LottieValueAnimator#doFrame");
            long j2 = this.Zd;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            float du = ((float) j3) / du();
            float f = this.oA;
            if (fg()) {
                du = -du;
            }
            float f2 = f + du;
            boolean z = !oA.lc(f2, Jjt(), Mw());
            float f3 = this.oA;
            float NP = oA.NP(f2, Jjt(), Mw());
            this.oA = NP;
            if (this.YB) {
                NP = (float) Math.floor(NP);
            }
            this.bTk = NP;
            this.Zd = j;
            if (!this.YB || this.oA != f3) {
                lc();
            }
            if (z) {
                if (getRepeatCount() != -1 && this.oIF >= getRepeatCount()) {
                    if (this.NP < 0.0f) {
                        Mw = Jjt();
                    } else {
                        Mw = Mw();
                    }
                    this.oA = Mw;
                    this.bTk = Mw;
                    UtC();
                    NP(fg());
                } else {
                    EW();
                    this.oIF++;
                    if (getRepeatMode() == 2) {
                        this.lc = !this.lc;
                        seu();
                    } else {
                        if (fg()) {
                            Jjt = Mw();
                        } else {
                            Jjt = Jjt();
                        }
                        this.oA = Jjt;
                        this.bTk = Jjt;
                    }
                    this.Zd = j;
                }
            }
            phC();
            com.bytedance.adsdk.NP.oA.NP("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = 1.0d)
    public float getAnimatedFraction() {
        float Jjt;
        float Mw;
        float Jjt2;
        if (this.AJB == null) {
            return 0.0f;
        }
        if (fg()) {
            Jjt = Mw() - this.bTk;
            Mw = Mw();
            Jjt2 = Jjt();
        } else {
            Jjt = this.bTk - Jjt();
            Mw = Mw();
            Jjt2 = Jjt();
        }
        return Jjt / (Mw - Jjt2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(bTk());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        oIF oif = this.AJB;
        if (oif == null) {
            return 0L;
        }
        return oif.oA();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.EW;
    }

    public void lc(boolean z) {
        this.YB = z;
    }

    public float oIF() {
        return this.bTk;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.lc) {
            this.lc = false;
            seu();
        }
    }

    public void seu() {
        lc(-AJB());
    }

    @MainThread
    public void ypP() {
        UtC();
        NP(fg());
    }

    @Override // com.bytedance.adsdk.NP.bTk.EW
    public void NP() {
        super.NP();
        NP(fg());
    }

    public void lc(float f) {
        this.NP = f;
    }

    public void EW(float f) {
        if (this.oA == f) {
            return;
        }
        float NP = oA.NP(f, Jjt(), Mw());
        this.oA = NP;
        if (this.YB) {
            NP = (float) Math.floor(NP);
        }
        this.bTk = NP;
        this.Zd = 0L;
        lc();
    }

    public void EW(int i) {
        EW(i, (int) this.seu);
    }

    public void EW(float f, float f2) {
        if (f <= f2) {
            oIF oif = this.AJB;
            float bTk = oif == null ? -3.4028235E38f : oif.bTk();
            oIF oif2 = this.AJB;
            float oIF = oif2 == null ? Float.MAX_VALUE : oif2.oIF();
            float NP = oA.NP(f, bTk, oIF);
            float NP2 = oA.NP(f2, bTk, oIF);
            if (NP == this.dZO && NP2 == this.seu) {
                return;
            }
            this.dZO = NP;
            this.seu = NP2;
            EW((int) oA.NP(this.bTk, NP, NP2));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }
}
