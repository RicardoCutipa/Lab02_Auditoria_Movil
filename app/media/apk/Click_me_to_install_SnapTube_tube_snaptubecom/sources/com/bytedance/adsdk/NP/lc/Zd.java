package com.bytedance.adsdk.NP.lc;

import com.bytedance.adsdk.NP.lc.NP.Mw;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class Zd {
    private final List<Mw> EW;
    private final char NP;
    private final double Zd;
    private final String bTk;
    private final double lc;
    private final String oA;

    public Zd(List<Mw> list, char c, double d, double d2, String str, String str2) {
        this.EW = list;
        this.NP = c;
        this.lc = d;
        this.Zd = d2;
        this.oA = str;
        this.bTk = str2;
    }

    public static int EW(char c, String str, String str2) {
        return (((c * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public double NP() {
        return this.Zd;
    }

    public int hashCode() {
        return EW(this.NP, this.bTk, this.oA);
    }

    public List<Mw> EW() {
        return this.EW;
    }
}
