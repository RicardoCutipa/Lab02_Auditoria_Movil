package com.bytedance.adsdk.NP.lc;
/* loaded from: classes.dex */
public class bTk {
    public final float EW;
    public final float NP;
    private final String lc;

    public bTk(String str, float f, float f2) {
        this.lc = str;
        this.NP = f2;
        this.EW = f;
    }

    public boolean EW(String str) {
        if (this.lc.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.lc.endsWith("\r")) {
            String str2 = this.lc;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
