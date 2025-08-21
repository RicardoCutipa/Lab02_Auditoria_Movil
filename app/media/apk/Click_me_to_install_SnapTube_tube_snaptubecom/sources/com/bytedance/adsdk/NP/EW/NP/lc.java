package com.bytedance.adsdk.NP.EW.NP;

import android.graphics.Color;
import android.graphics.Paint;
import com.bytedance.adsdk.NP.EW.NP.EW;
/* loaded from: classes.dex */
public class lc implements EW.InterfaceC0083EW {
    private final EW.InterfaceC0083EW EW;
    private final EW<Integer, Integer> NP;
    private final EW<Float, Float> Zd;
    private final EW<Float, Float> bTk;
    private final EW<Float, Float> lc;
    private final EW<Float, Float> oA;
    private boolean oIF = true;

    public lc(EW.InterfaceC0083EW interfaceC0083EW, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.oA.AJB ajb) {
        this.EW = interfaceC0083EW;
        EW<Integer, Integer> EW = ajb.EW().EW();
        this.NP = EW;
        EW.EW(this);
        ew.EW(EW);
        EW<Float, Float> EW2 = ajb.NP().EW();
        this.lc = EW2;
        EW2.EW(this);
        ew.EW(EW2);
        EW<Float, Float> EW3 = ajb.lc().EW();
        this.Zd = EW3;
        EW3.EW(this);
        ew.EW(EW3);
        EW<Float, Float> EW4 = ajb.Zd().EW();
        this.oA = EW4;
        EW4.EW(this);
        ew.EW(EW4);
        EW<Float, Float> EW5 = ajb.oA().EW();
        this.bTk = EW5;
        EW5.EW(this);
        ew.EW(EW5);
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        this.oIF = true;
        this.EW.EW();
    }

    public void EW(Paint paint) {
        if (this.oIF) {
            this.oIF = false;
            double floatValue = this.Zd.oIF().floatValue() * 0.017453292519943295d;
            float floatValue2 = this.oA.oIF().floatValue();
            float sin = ((float) Math.sin(floatValue)) * floatValue2;
            float cos = ((float) Math.cos(floatValue + 3.141592653589793d)) * floatValue2;
            int intValue = this.NP.oIF().intValue();
            paint.setShadowLayer(this.bTk.oIF().floatValue(), sin, cos, Color.argb(Math.round(this.lc.oIF().floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
        }
    }
}
