package com.bytedance.adsdk.ugeno.EW.EW;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class EW {
    protected JSONObject EW;
    protected com.bytedance.adsdk.ugeno.NP.lc NP;
    private String lc;

    /* renamed from: com.bytedance.adsdk.ugeno.EW.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0087EW {
        public static EW EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, JSONObject jSONObject) {
            if (lcVar == null || jSONObject == null) {
                return null;
            }
            String optString = jSONObject.optString("type");
            optString.hashCode();
            char c = 65535;
            switch (optString.hashCode()) {
                case -1881872635:
                    if (optString.equals("stretch")) {
                        c = 0;
                        break;
                    }
                    break;
                case -930826704:
                    if (optString.equals("ripple")) {
                        c = 1;
                        break;
                    }
                    break;
                case -920177947:
                    if (optString.equals("rub_in")) {
                        c = 2;
                        break;
                    }
                    break;
                case 109407595:
                    if (optString.equals("shine")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return new oA(lcVar, jSONObject);
                case 1:
                    return new NP(lcVar, jSONObject);
                case 2:
                    return new lc(lcVar, jSONObject);
                case 3:
                    return new Zd(lcVar, jSONObject);
                default:
                    return null;
            }
        }
    }

    public EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, JSONObject jSONObject) {
        this.EW = jSONObject;
        this.NP = lcVar;
        EW();
    }

    public void EW() {
        this.lc = this.EW.optString("type");
        NP();
    }

    public abstract void EW(int i, int i2);

    public abstract void EW(Canvas canvas);

    public abstract void NP();

    public String Zd() {
        return this.lc;
    }

    public abstract List<PropertyValuesHolder> lc();
}
