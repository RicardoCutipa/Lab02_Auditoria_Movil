package com.bytedance.sdk.openadsdk.Zd;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF {
    private long EW;
    private long NP;
    private long Zd;
    private long lc;
    private long oA;

    public void EW(long j) {
        if (this.EW <= 0) {
            this.EW = j;
        }
    }

    public void NP(long j) {
        if (this.NP <= 0) {
            this.NP = j;
        }
    }

    public void Zd(long j) {
        if (this.Zd <= 0) {
            this.Zd = j;
        }
    }

    public void lc(long j) {
        if (this.lc <= 0) {
            this.lc = j;
        }
    }

    public void oA(long j) {
        if (this.oA <= 0) {
            this.oA = j;
        }
    }

    public boolean EW() {
        return this.EW > 0;
    }

    public JSONObject NP() {
        return EW((JSONObject) null);
    }

    public void EW(long j, float f) {
        if (f > 0.0f) {
            EW(j);
        }
        double d = f;
        if (d >= 0.25d) {
            EW(j);
            NP(j);
        }
        if (d >= 0.5d) {
            EW(j);
            NP(j);
            lc(j);
        }
        if (d >= 0.75d) {
            EW(j);
            NP(j);
            lc(j);
            Zd(j);
        }
        if (f >= 1.0f) {
            EW(j);
            NP(j);
            lc(j);
            Zd(j);
            oA(j);
        }
    }

    public JSONObject EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        long j = this.EW;
        if (j > 0) {
            jSONObject.put("show_start", j);
            long j2 = this.NP;
            if (j2 > 0) {
                jSONObject.put("show_firstQuartile", j2);
                long j3 = this.lc;
                if (j3 > 0) {
                    jSONObject.put("show_mid", j3);
                    long j4 = this.Zd;
                    if (j4 > 0) {
                        jSONObject.put("show_thirdQuartile", j4);
                        long j5 = this.oA;
                        if (j5 > 0) {
                            jSONObject.put("show_full", j5);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }
}
