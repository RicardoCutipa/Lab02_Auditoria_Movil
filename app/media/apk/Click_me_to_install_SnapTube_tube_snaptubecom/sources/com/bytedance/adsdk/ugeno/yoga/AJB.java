package com.bytedance.adsdk.ugeno.yoga;
/* loaded from: classes.dex */
public enum AJB {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);
    
    private final int Zd;

    AJB(int i) {
        this.Zd = i;
    }

    public static AJB EW(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return AT_MOST;
                }
                throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
            }
            return EXACTLY;
        }
        return UNDEFINED;
    }
}
