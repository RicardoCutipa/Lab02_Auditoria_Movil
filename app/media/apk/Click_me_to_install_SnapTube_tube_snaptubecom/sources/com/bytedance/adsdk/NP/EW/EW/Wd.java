package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.NP.EW.NP.EW;
import com.bytedance.adsdk.NP.lc.NP.AJB;
import com.bytedance.adsdk.NP.lc.NP.du;
import java.util.List;
/* loaded from: classes.dex */
public class Wd implements YB, dms, EW.InterfaceC0083EW {
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> AJB;
    private boolean Jjt;
    private final String NP;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> YB;
    private final AJB.EW Zd;
    private final boolean bTk;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, PointF> dZO;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> dms;
    private final com.bytedance.adsdk.NP.seu lc;
    private final boolean oA;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> oIF;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> seu;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> ypP;
    private final Path EW = new Path();
    private final NP Wd = new NP();

    /* renamed from: com.bytedance.adsdk.NP.EW.EW.Wd$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[AJB.EW.values().length];
            EW = iArr;
            try {
                iArr[AJB.EW.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[AJB.EW.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public Wd(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.AJB ajb) {
        this.lc = seuVar;
        this.NP = ajb.EW();
        AJB.EW NP = ajb.NP();
        this.Zd = NP;
        this.oA = ajb.AJB();
        this.bTk = ajb.YB();
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW = ajb.lc().EW();
        this.oIF = EW;
        com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW2 = ajb.Zd().EW();
        this.dZO = EW2;
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW3 = ajb.oA().EW();
        this.seu = EW3;
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW4 = ajb.oIF().EW();
        this.YB = EW4;
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW5 = ajb.seu().EW();
        this.dms = EW5;
        AJB.EW ew2 = AJB.EW.STAR;
        if (NP == ew2) {
            this.AJB = ajb.bTk().EW();
            this.ypP = ajb.dZO().EW();
        } else {
            this.AJB = null;
            this.ypP = null;
        }
        ew.EW(EW);
        ew.EW(EW2);
        ew.EW(EW3);
        ew.EW(EW4);
        ew.EW(EW5);
        if (NP == ew2) {
            ew.EW(this.AJB);
            ew.EW(this.ypP);
        }
        EW.EW(this);
        EW2.EW(this);
        EW3.EW(this);
        EW4.EW(this);
        EW5.EW(this);
        if (NP == ew2) {
            this.AJB.EW(this);
            this.ypP.EW(this);
        }
    }

    private void NP() {
        this.Jjt = false;
        this.lc.invalidateSelf();
    }

    private void lc() {
        double floatValue;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        double d;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        double d2;
        float f10;
        float f11;
        float f12;
        double d3;
        float f13;
        float f14;
        float f15;
        float f16;
        float floatValue2 = this.oIF.oIF().floatValue();
        com.bytedance.adsdk.NP.EW.NP.EW<?, Float> ew = this.seu;
        if (ew == null) {
            floatValue = 0.0d;
        } else {
            floatValue = ew.oIF().floatValue();
        }
        double radians = Math.toRadians(floatValue - 90.0d);
        double d4 = floatValue2;
        float f17 = (float) (6.283185307179586d / d4);
        if (this.bTk) {
            f17 *= -1.0f;
        }
        float f18 = f17 / 2.0f;
        float f19 = floatValue2 - ((int) floatValue2);
        int i2 = (f19 > 0.0f ? 1 : (f19 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (1.0f - f19) * f18;
        }
        float floatValue3 = this.YB.oIF().floatValue();
        float floatValue4 = this.AJB.oIF().floatValue();
        com.bytedance.adsdk.NP.EW.NP.EW<?, Float> ew2 = this.ypP;
        if (ew2 != null) {
            f = ew2.oIF().floatValue() / 100.0f;
        } else {
            f = 0.0f;
        }
        com.bytedance.adsdk.NP.EW.NP.EW<?, Float> ew3 = this.dms;
        if (ew3 != null) {
            f2 = ew3.oIF().floatValue() / 100.0f;
        } else {
            f2 = 0.0f;
        }
        if (i2 != 0) {
            f6 = ((floatValue3 - floatValue4) * f19) + floatValue4;
            i = i2;
            double d5 = f6;
            float cos = (float) (d5 * Math.cos(radians));
            f5 = (float) (d5 * Math.sin(radians));
            this.EW.moveTo(cos, f5);
            d = radians + ((f17 * f19) / 2.0f);
            f3 = cos;
            f4 = f18;
        } else {
            i = i2;
            double d6 = floatValue3;
            float cos2 = (float) (Math.cos(radians) * d6);
            float sin = (float) (d6 * Math.sin(radians));
            this.EW.moveTo(cos2, sin);
            f3 = cos2;
            f4 = f18;
            d = radians + f4;
            f5 = sin;
            f6 = 0.0f;
        }
        double ceil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f20 = f4;
        float f21 = f3;
        boolean z = false;
        while (true) {
            double d7 = i3;
            if (d7 < ceil) {
                if (z) {
                    f7 = floatValue3;
                } else {
                    f7 = floatValue4;
                }
                int i4 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
                if (i4 != 0 && d7 == ceil - 2.0d) {
                    f8 = f17;
                    f9 = (f17 * f19) / 2.0f;
                } else {
                    f8 = f17;
                    f9 = f20;
                }
                if (i4 != 0 && d7 == ceil - 1.0d) {
                    d2 = d7;
                    f10 = f6;
                } else {
                    d2 = d7;
                    f10 = f6;
                    f6 = f7;
                }
                double d8 = f6;
                double d9 = ceil;
                float cos3 = (float) (d8 * Math.cos(d));
                float sin2 = (float) (d8 * Math.sin(d));
                if (f == 0.0f && f2 == 0.0f) {
                    this.EW.lineTo(cos3, sin2);
                    d3 = d;
                    f11 = f;
                    f12 = f2;
                } else {
                    f11 = f;
                    double atan2 = (float) (Math.atan2(f5, f21) - 1.5707963267948966d);
                    float cos4 = (float) Math.cos(atan2);
                    float sin3 = (float) Math.sin(atan2);
                    f12 = f2;
                    d3 = d;
                    double atan22 = (float) (Math.atan2(sin2, cos3) - 1.5707963267948966d);
                    float cos5 = (float) Math.cos(atan22);
                    float sin4 = (float) Math.sin(atan22);
                    if (z) {
                        f13 = f11;
                    } else {
                        f13 = f12;
                    }
                    if (z) {
                        f14 = f12;
                    } else {
                        f14 = f11;
                    }
                    if (z) {
                        f15 = floatValue4;
                    } else {
                        f15 = floatValue3;
                    }
                    if (z) {
                        f16 = floatValue3;
                    } else {
                        f16 = floatValue4;
                    }
                    float f22 = f15 * f13 * 0.47829f;
                    float f23 = cos4 * f22;
                    float f24 = f22 * sin3;
                    float f25 = f16 * f14 * 0.47829f;
                    float f26 = cos5 * f25;
                    float f27 = f25 * sin4;
                    if (i != 0) {
                        if (i3 == 0) {
                            f23 *= f19;
                            f24 *= f19;
                        } else if (d2 == d9 - 1.0d) {
                            f26 *= f19;
                            f27 *= f19;
                        }
                    }
                    this.EW.cubicTo(f21 - f23, f5 - f24, cos3 + f26, sin2 + f27, cos3, sin2);
                }
                d = d3 + f9;
                z = !z;
                i3++;
                f21 = cos3;
                f5 = sin2;
                f2 = f12;
                f = f11;
                f6 = f10;
                f17 = f8;
                ceil = d9;
            } else {
                PointF oIF = this.dZO.oIF();
                this.EW.offset(oIF.x, oIF.y);
                this.EW.close();
                return;
            }
        }
    }

    private void oA() {
        double floatValue;
        int i;
        double d;
        double d2;
        double d3;
        int floor = (int) Math.floor(this.oIF.oIF().floatValue());
        com.bytedance.adsdk.NP.EW.NP.EW<?, Float> ew = this.seu;
        if (ew == null) {
            floatValue = 0.0d;
        } else {
            floatValue = ew.oIF().floatValue();
        }
        double radians = Math.toRadians(floatValue - 90.0d);
        double d4 = floor;
        float floatValue2 = this.dms.oIF().floatValue() / 100.0f;
        float floatValue3 = this.YB.oIF().floatValue();
        double d5 = floatValue3;
        float cos = (float) (Math.cos(radians) * d5);
        float sin = (float) (Math.sin(radians) * d5);
        this.EW.moveTo(cos, sin);
        double d6 = (float) (6.283185307179586d / d4);
        double d7 = radians + d6;
        double ceil = Math.ceil(d4);
        int i2 = 0;
        while (i2 < ceil) {
            float cos2 = (float) (Math.cos(d7) * d5);
            double d8 = ceil;
            float sin2 = (float) (d5 * Math.sin(d7));
            if (floatValue2 != 0.0f) {
                d2 = d5;
                i = i2;
                d = d7;
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                d3 = d6;
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float f = floatValue3 * floatValue2 * 0.25f;
                this.EW.cubicTo(cos - (cos3 * f), sin - (((float) Math.sin(atan2)) * f), cos2 + (((float) Math.cos(atan22)) * f), sin2 + (f * ((float) Math.sin(atan22))), cos2, sin2);
            } else {
                i = i2;
                d = d7;
                d2 = d5;
                d3 = d6;
                this.EW.lineTo(cos2, sin2);
            }
            d7 = d + d3;
            i2 = i + 1;
            sin = sin2;
            cos = cos2;
            ceil = d8;
            d5 = d2;
            d6 = d3;
        }
        PointF oIF = this.dZO.oIF();
        this.EW.offset(oIF.x, oIF.y);
        this.EW.close();
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        NP();
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.dms
    public Path Zd() {
        if (this.Jjt) {
            return this.EW;
        }
        this.EW.reset();
        if (this.oA) {
            this.Jjt = true;
            return this.EW;
        }
        int i = AnonymousClass1.EW[this.Zd.ordinal()];
        if (i != 1) {
            if (i == 2) {
                oA();
            }
        } else {
            lc();
        }
        this.EW.close();
        this.Wd.EW(this.EW);
        this.Jjt = true;
        return this.EW;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        for (int i = 0; i < list.size(); i++) {
            lc lcVar = list.get(i);
            if (lcVar instanceof phC) {
                phC phc = (phC) lcVar;
                if (phc.NP() == du.EW.SIMULTANEOUSLY) {
                    this.Wd.EW(phc);
                    phc.EW(this);
                }
            }
        }
    }
}
