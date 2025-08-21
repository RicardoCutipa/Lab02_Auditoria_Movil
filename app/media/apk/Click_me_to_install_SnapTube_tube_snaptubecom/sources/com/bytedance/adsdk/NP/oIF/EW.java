package com.bytedance.adsdk.NP.oIF;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.adsdk.NP.oIF;
import com.bytedance.component.sdk.annotation.FloatRange;
/* loaded from: classes.dex */
public class EW<T> {
    private final oIF AJB;
    public final T EW;
    private float Jjt;
    private float Mw;
    public T NP;
    private int Wd;
    private float YB;
    public final Interpolator Zd;
    public final float bTk;
    public PointF dZO;
    private int dms;
    public final Interpolator lc;
    public final Interpolator oA;
    public Float oIF;
    public PointF seu;
    private float ypP;

    public EW(oIF oif, T t, T t2, Interpolator interpolator, float f, Float f2) {
        this.YB = -3987645.8f;
        this.ypP = -3987645.8f;
        this.dms = 784923401;
        this.Wd = 784923401;
        this.Jjt = Float.MIN_VALUE;
        this.Mw = Float.MIN_VALUE;
        this.dZO = null;
        this.seu = null;
        this.AJB = oif;
        this.EW = t;
        this.NP = t2;
        this.lc = interpolator;
        this.Zd = null;
        this.oA = null;
        this.bTk = f;
        this.oIF = f2;
    }

    public EW<T> EW(T t, T t2) {
        return new EW<>(t, t2);
    }

    public float Zd() {
        if (this.AJB == null) {
            return 1.0f;
        }
        if (this.Mw == Float.MIN_VALUE) {
            if (this.oIF == null) {
                this.Mw = 1.0f;
            } else {
                this.Mw = lc() + ((this.oIF.floatValue() - this.bTk) / this.AJB.PS());
            }
        }
        return this.Mw;
    }

    public float bTk() {
        if (this.YB == -3987645.8f) {
            this.YB = ((Float) this.EW).floatValue();
        }
        return this.YB;
    }

    public int dZO() {
        if (this.dms == 784923401) {
            this.dms = ((Integer) this.EW).intValue();
        }
        return this.dms;
    }

    public float lc() {
        oIF oif = this.AJB;
        if (oif == null) {
            return 0.0f;
        }
        if (this.Jjt == Float.MIN_VALUE) {
            this.Jjt = (this.bTk - oif.bTk()) / this.AJB.PS();
        }
        return this.Jjt;
    }

    public boolean oA() {
        if (this.lc == null && this.Zd == null && this.oA == null) {
            return true;
        }
        return false;
    }

    public float oIF() {
        if (this.ypP == -3987645.8f) {
            this.ypP = ((Float) this.NP).floatValue();
        }
        return this.ypP;
    }

    public int seu() {
        if (this.Wd == 784923401) {
            this.Wd = ((Integer) this.NP).intValue();
        }
        return this.Wd;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.EW + ", endValue=" + this.NP + ", startFrame=" + this.bTk + ", endFrame=" + this.oIF + ", interpolator=" + this.lc + '}';
    }

    public boolean EW(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        return f >= lc() && f < Zd();
    }

    public EW(oIF oif, T t, T t2, Interpolator interpolator, Interpolator interpolator2, float f, Float f2) {
        this.YB = -3987645.8f;
        this.ypP = -3987645.8f;
        this.dms = 784923401;
        this.Wd = 784923401;
        this.Jjt = Float.MIN_VALUE;
        this.Mw = Float.MIN_VALUE;
        this.dZO = null;
        this.seu = null;
        this.AJB = oif;
        this.EW = t;
        this.NP = t2;
        this.lc = null;
        this.Zd = interpolator;
        this.oA = interpolator2;
        this.bTk = f;
        this.oIF = f2;
    }

    public EW(oIF oif, T t, T t2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.YB = -3987645.8f;
        this.ypP = -3987645.8f;
        this.dms = 784923401;
        this.Wd = 784923401;
        this.Jjt = Float.MIN_VALUE;
        this.Mw = Float.MIN_VALUE;
        this.dZO = null;
        this.seu = null;
        this.AJB = oif;
        this.EW = t;
        this.NP = t2;
        this.lc = interpolator;
        this.Zd = interpolator2;
        this.oA = interpolator3;
        this.bTk = f;
        this.oIF = f2;
    }

    public EW(T t) {
        this.YB = -3987645.8f;
        this.ypP = -3987645.8f;
        this.dms = 784923401;
        this.Wd = 784923401;
        this.Jjt = Float.MIN_VALUE;
        this.Mw = Float.MIN_VALUE;
        this.dZO = null;
        this.seu = null;
        this.AJB = null;
        this.EW = t;
        this.NP = t;
        this.lc = null;
        this.Zd = null;
        this.oA = null;
        this.bTk = Float.MIN_VALUE;
        this.oIF = Float.valueOf(Float.MAX_VALUE);
    }

    private EW(T t, T t2) {
        this.YB = -3987645.8f;
        this.ypP = -3987645.8f;
        this.dms = 784923401;
        this.Wd = 784923401;
        this.Jjt = Float.MIN_VALUE;
        this.Mw = Float.MIN_VALUE;
        this.dZO = null;
        this.seu = null;
        this.AJB = null;
        this.EW = t;
        this.NP = t2;
        this.lc = null;
        this.Zd = null;
        this.oA = null;
        this.bTk = Float.MIN_VALUE;
        this.oIF = Float.valueOf(Float.MAX_VALUE);
    }
}
