package com.bytedance.adsdk.NP.lc;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class NP {
    public float AJB;
    public String EW;
    public String NP;
    public boolean YB;
    public EW Zd;
    public float bTk;
    @ColorInt
    public int dZO;
    public PointF dms;
    public float lc;
    public int oA;
    public float oIF;
    @ColorInt
    public int seu;
    public PointF ypP;

    /* loaded from: classes.dex */
    public enum EW {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public NP(String str, String str2, float f, EW ew, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        EW(str, str2, f, ew, i, f2, f3, i2, i3, f4, z, pointF, pointF2);
    }

    public void EW(String str, String str2, float f, EW ew, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        this.EW = str;
        this.NP = str2;
        this.lc = f;
        this.Zd = ew;
        this.oA = i;
        this.bTk = f2;
        this.oIF = f3;
        this.dZO = i2;
        this.seu = i3;
        this.AJB = f4;
        this.YB = z;
        this.ypP = pointF;
        this.dms = pointF2;
    }

    public int hashCode() {
        int hashCode = (((((int) ((((this.EW.hashCode() * 31) + this.NP.hashCode()) * 31) + this.lc)) * 31) + this.Zd.ordinal()) * 31) + this.oA;
        long floatToRawIntBits = Float.floatToRawIntBits(this.bTk);
        return (((hashCode * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.dZO;
    }

    public NP() {
    }
}
