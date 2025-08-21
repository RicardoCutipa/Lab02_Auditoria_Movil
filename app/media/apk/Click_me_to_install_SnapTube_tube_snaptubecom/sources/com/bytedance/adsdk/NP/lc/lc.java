package com.bytedance.adsdk.NP.lc;

import android.graphics.Typeface;
import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class lc {
    private final String EW;
    private final String NP;
    private final float Zd;
    private final String lc;
    private Typeface oA;

    public lc(String str, String str2, String str3, float f) {
        this.EW = str;
        this.NP = str2;
        this.lc = str3;
        this.Zd = f;
    }

    public String EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    public Typeface Zd() {
        return this.oA;
    }

    public String lc() {
        return this.lc;
    }

    public void EW(Typeface typeface) {
        this.oA = typeface;
    }
}
