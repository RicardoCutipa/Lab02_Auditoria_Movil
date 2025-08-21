package com.bytedance.sdk.component.adexpress.dynamic.Zd;

import java.util.Arrays;
/* loaded from: classes.dex */
public class seu {
    public float EW;
    public float NP;

    public seu(float f, float f2) {
        this.EW = f;
        this.NP = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            seu seuVar = (seu) obj;
            if (Float.compare(seuVar.EW, this.EW) == 0 && Float.compare(seuVar.NP, this.NP) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.EW), Float.valueOf(this.NP)});
    }
}
