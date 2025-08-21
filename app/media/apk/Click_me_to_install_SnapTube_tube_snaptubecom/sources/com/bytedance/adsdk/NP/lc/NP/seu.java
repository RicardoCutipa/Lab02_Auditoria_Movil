package com.bytedance.adsdk.NP.lc.NP;
/* loaded from: classes.dex */
public class seu implements lc {
    private final String EW;
    private final EW NP;
    private final boolean lc;

    /* loaded from: classes.dex */
    public enum EW {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static EW EW(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return MERGE;
                            }
                            return EXCLUDE_INTERSECTIONS;
                        }
                        return INTERSECT;
                    }
                    return SUBTRACT;
                }
                return ADD;
            }
            return MERGE;
        }
    }

    public seu(String str, EW ew, boolean z) {
        this.EW = str;
        this.NP = ew;
        this.lc = z;
    }

    public String EW() {
        return this.EW;
    }

    public EW NP() {
        return this.NP;
    }

    public boolean lc() {
        return this.lc;
    }

    public String toString() {
        return "MergePaths{mode=" + this.NP + '}';
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new com.bytedance.adsdk.NP.EW.EW.ypP(this);
    }
}
