package com.bytedance.adsdk.NP.EW.NP;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.bytedance.adsdk.NP.EW.NP.EW;
/* loaded from: classes.dex */
public class Mw {
    private EW<Integer, Integer> AJB;
    private final Matrix EW = new Matrix();
    private final Matrix NP;
    private EW<?, Float> Wd;
    private Zd YB;
    private final Matrix Zd;
    private EW<PointF, PointF> bTk;
    private EW<com.bytedance.adsdk.NP.oIF.lc, com.bytedance.adsdk.NP.oIF.lc> dZO;
    private EW<?, Float> dms;
    private final Matrix lc;
    private final float[] oA;
    private EW<?, PointF> oIF;
    private EW<Float, Float> seu;
    private Zd ypP;

    public Mw(com.bytedance.adsdk.NP.lc.EW.ypP ypp) {
        EW<PointF, PointF> EW;
        EW<PointF, PointF> EW2;
        EW<com.bytedance.adsdk.NP.oIF.lc, com.bytedance.adsdk.NP.oIF.lc> EW3;
        EW<Float, Float> EW4;
        Zd zd;
        Zd zd2;
        if (ypp.EW() == null) {
            EW = null;
        } else {
            EW = ypp.EW().EW();
        }
        this.bTk = EW;
        if (ypp.NP() == null) {
            EW2 = null;
        } else {
            EW2 = ypp.NP().EW();
        }
        this.oIF = EW2;
        if (ypp.lc() == null) {
            EW3 = null;
        } else {
            EW3 = ypp.lc().EW();
        }
        this.dZO = EW3;
        if (ypp.Zd() == null) {
            EW4 = null;
        } else {
            EW4 = ypp.Zd().EW();
        }
        this.seu = EW4;
        if (ypp.dZO() == null) {
            zd = null;
        } else {
            zd = (Zd) ypp.dZO().EW();
        }
        this.YB = zd;
        if (zd != null) {
            this.NP = new Matrix();
            this.lc = new Matrix();
            this.Zd = new Matrix();
            this.oA = new float[9];
        } else {
            this.NP = null;
            this.lc = null;
            this.Zd = null;
            this.oA = null;
        }
        if (ypp.seu() == null) {
            zd2 = null;
        } else {
            zd2 = (Zd) ypp.seu().EW();
        }
        this.ypP = zd2;
        if (ypp.oA() != null) {
            this.AJB = ypp.oA().EW();
        }
        if (ypp.bTk() != null) {
            this.dms = ypp.bTk().EW();
        } else {
            this.dms = null;
        }
        if (ypp.oIF() != null) {
            this.Wd = ypp.oIF().EW();
        } else {
            this.Wd = null;
        }
    }

    private void oA() {
        for (int i = 0; i < 9; i++) {
            this.oA[i] = 0.0f;
        }
    }

    public void EW(com.bytedance.adsdk.NP.lc.lc.EW ew) {
        ew.EW(this.AJB);
        ew.EW(this.dms);
        ew.EW(this.Wd);
        ew.EW(this.bTk);
        ew.EW(this.oIF);
        ew.EW(this.dZO);
        ew.EW(this.seu);
        ew.EW(this.YB);
        ew.EW(this.ypP);
    }

    public EW<?, Float> NP() {
        return this.dms;
    }

    public Matrix Zd() {
        PointF oIF;
        float cos;
        float sin;
        float seu;
        PointF oIF2;
        this.EW.reset();
        EW<?, PointF> ew = this.oIF;
        if (ew != null && (oIF2 = ew.oIF()) != null) {
            float f = oIF2.x;
            if (f != 0.0f || oIF2.y != 0.0f) {
                this.EW.preTranslate(f, oIF2.y);
            }
        }
        EW<Float, Float> ew2 = this.seu;
        if (ew2 != null) {
            if (ew2 instanceof PS) {
                seu = ew2.oIF().floatValue();
            } else {
                seu = ((Zd) ew2).seu();
            }
            if (seu != 0.0f) {
                this.EW.preRotate(seu);
            }
        }
        Zd zd = this.YB;
        if (zd != null) {
            Zd zd2 = this.ypP;
            if (zd2 == null) {
                cos = 0.0f;
            } else {
                cos = (float) Math.cos(Math.toRadians((-zd2.seu()) + 90.0f));
            }
            Zd zd3 = this.ypP;
            if (zd3 == null) {
                sin = 1.0f;
            } else {
                sin = (float) Math.sin(Math.toRadians((-zd3.seu()) + 90.0f));
            }
            float tan = (float) Math.tan(Math.toRadians(zd.seu()));
            oA();
            float[] fArr = this.oA;
            fArr[0] = cos;
            fArr[1] = sin;
            float f2 = -sin;
            fArr[3] = f2;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.NP.setValues(fArr);
            oA();
            float[] fArr2 = this.oA;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.lc.setValues(fArr2);
            oA();
            float[] fArr3 = this.oA;
            fArr3[0] = cos;
            fArr3[1] = f2;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.Zd.setValues(fArr3);
            this.lc.preConcat(this.NP);
            this.Zd.preConcat(this.lc);
            this.EW.preConcat(this.Zd);
        }
        EW<com.bytedance.adsdk.NP.oIF.lc, com.bytedance.adsdk.NP.oIF.lc> ew3 = this.dZO;
        if (ew3 != null) {
            com.bytedance.adsdk.NP.oIF.lc oIF3 = ew3.oIF();
            if (oIF3.EW() != 1.0f || oIF3.NP() != 1.0f) {
                this.EW.preScale(oIF3.EW(), oIF3.NP());
            }
        }
        EW<PointF, PointF> ew4 = this.bTk;
        if (ew4 != null && (((oIF = ew4.oIF()) != null && oIF.x != 0.0f) || oIF.y != 0.0f)) {
            this.EW.preTranslate(-oIF.x, -oIF.y);
        }
        return this.EW;
    }

    public EW<?, Float> lc() {
        return this.Wd;
    }

    public Matrix NP(float f) {
        EW<?, PointF> ew = this.oIF;
        PointF oIF = ew == null ? null : ew.oIF();
        EW<com.bytedance.adsdk.NP.oIF.lc, com.bytedance.adsdk.NP.oIF.lc> ew2 = this.dZO;
        com.bytedance.adsdk.NP.oIF.lc oIF2 = ew2 == null ? null : ew2.oIF();
        this.EW.reset();
        if (oIF != null) {
            this.EW.preTranslate(oIF.x * f, oIF.y * f);
        }
        if (oIF2 != null) {
            double d = f;
            this.EW.preScale((float) Math.pow(oIF2.EW(), d), (float) Math.pow(oIF2.NP(), d));
        }
        EW<Float, Float> ew3 = this.seu;
        if (ew3 != null) {
            float floatValue = ew3.oIF().floatValue();
            EW<PointF, PointF> ew4 = this.bTk;
            PointF oIF3 = ew4 != null ? ew4.oIF() : null;
            this.EW.preRotate(floatValue * f, oIF3 == null ? 0.0f : oIF3.x, oIF3 != null ? oIF3.y : 0.0f);
        }
        return this.EW;
    }

    public void EW(EW.InterfaceC0083EW interfaceC0083EW) {
        EW<Integer, Integer> ew = this.AJB;
        if (ew != null) {
            ew.EW(interfaceC0083EW);
        }
        EW<?, Float> ew2 = this.dms;
        if (ew2 != null) {
            ew2.EW(interfaceC0083EW);
        }
        EW<?, Float> ew3 = this.Wd;
        if (ew3 != null) {
            ew3.EW(interfaceC0083EW);
        }
        EW<PointF, PointF> ew4 = this.bTk;
        if (ew4 != null) {
            ew4.EW(interfaceC0083EW);
        }
        EW<?, PointF> ew5 = this.oIF;
        if (ew5 != null) {
            ew5.EW(interfaceC0083EW);
        }
        EW<com.bytedance.adsdk.NP.oIF.lc, com.bytedance.adsdk.NP.oIF.lc> ew6 = this.dZO;
        if (ew6 != null) {
            ew6.EW(interfaceC0083EW);
        }
        EW<Float, Float> ew7 = this.seu;
        if (ew7 != null) {
            ew7.EW(interfaceC0083EW);
        }
        Zd zd = this.YB;
        if (zd != null) {
            zd.EW(interfaceC0083EW);
        }
        Zd zd2 = this.ypP;
        if (zd2 != null) {
            zd2.EW(interfaceC0083EW);
        }
    }

    public void EW(float f) {
        EW<Integer, Integer> ew = this.AJB;
        if (ew != null) {
            ew.EW(f);
        }
        EW<?, Float> ew2 = this.dms;
        if (ew2 != null) {
            ew2.EW(f);
        }
        EW<?, Float> ew3 = this.Wd;
        if (ew3 != null) {
            ew3.EW(f);
        }
        EW<PointF, PointF> ew4 = this.bTk;
        if (ew4 != null) {
            ew4.EW(f);
        }
        EW<?, PointF> ew5 = this.oIF;
        if (ew5 != null) {
            ew5.EW(f);
        }
        EW<com.bytedance.adsdk.NP.oIF.lc, com.bytedance.adsdk.NP.oIF.lc> ew6 = this.dZO;
        if (ew6 != null) {
            ew6.EW(f);
        }
        EW<Float, Float> ew7 = this.seu;
        if (ew7 != null) {
            ew7.EW(f);
        }
        Zd zd = this.YB;
        if (zd != null) {
            zd.EW(f);
        }
        Zd zd2 = this.ypP;
        if (zd2 != null) {
            zd2.EW(f);
        }
    }

    public EW<?, Integer> EW() {
        return this.AJB;
    }
}
