package com.bytedance.adsdk.NP;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.Map;
/* loaded from: classes.dex */
public class fg {
    private final Map<String, String> EW;
    private boolean NP;

    public String EW(String str) {
        return str;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final String NP(String str, String str2) {
        if (this.NP && this.EW.containsKey(str2)) {
            return this.EW.get(str2);
        }
        String EW = EW(str, str2);
        if (this.NP) {
            this.EW.put(str2, EW);
        }
        return EW;
    }

    public String EW(String str, String str2) {
        return EW(str2);
    }
}
