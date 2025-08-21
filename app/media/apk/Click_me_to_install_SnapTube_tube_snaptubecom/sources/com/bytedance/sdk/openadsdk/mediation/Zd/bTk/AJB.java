package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class AJB {
    private static final String EW = "PAGMediationSDK_" + AJB.class.getSimpleName();
    private Map<String, seu> NP;
    private com.bytedance.sdk.openadsdk.mediation.dZO.EW.Zd<seu> lc;

    /* loaded from: classes.dex */
    public static class EW {
        private static AJB EW = new AJB();
    }

    public static AJB EW() {
        return EW.EW;
    }

    public seu NP(String str) {
        if (this.lc != null) {
            Map<String, seu> map = this.NP;
            seu seuVar = map != null ? map.get(str) : null;
            if (seuVar != null) {
                return seuVar;
            }
            seu lc = this.lc.lc(str);
            if (lc != null) {
                this.NP.put(lc.NP(), lc);
            }
            return lc;
        }
        return null;
    }

    private AJB() {
        this.lc = new com.bytedance.sdk.openadsdk.mediation.dZO.EW.oA(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
        this.NP = new ConcurrentHashMap();
    }

    public void EW(String str, long j) {
        if (this.lc != null) {
            Map<String, seu> map = this.NP;
            seu seuVar = map != null ? map.get(str) : null;
            if (seuVar != null) {
                seuVar.EW(j);
            }
            this.lc.EW(str, j);
        }
    }

    public seu NP(String str, String str2) {
        seu seuVar = null;
        if (this.lc != null) {
            Map<String, seu> map = this.NP;
            if (map != null) {
                seuVar = map.get(str + "_" + str2);
            }
            if (seuVar != null) {
                return seuVar;
            }
            seu lc = this.lc.lc(str, str2);
            if (lc != null) {
                this.NP.put(lc.Zd(), lc);
            }
            return lc;
        }
        return null;
    }

    public void EW(String str, String str2, long j) {
        seu seuVar;
        if (this.lc != null) {
            Map<String, seu> map = this.NP;
            if (map != null) {
                seuVar = map.get(str + "_" + str2);
            } else {
                seuVar = null;
            }
            if (seuVar != null) {
                seuVar.EW(j);
            }
            this.lc.EW(str, str2, j);
        }
    }

    public void EW(String str) {
        if (this.lc != null) {
            Map<String, seu> map = this.NP;
            if (map != null) {
                map.remove(str);
            }
            this.lc.NP(str);
        }
    }

    public void EW(String str, String str2) {
        if (this.lc != null) {
            Map<String, seu> map = this.NP;
            if (map != null) {
                map.remove(str + "_" + str2);
            }
            this.lc.NP(str, str2);
        }
    }

    public void EW(seu seuVar) {
        if (this.lc == null || TextUtils.isEmpty(seuVar.ypP())) {
            return;
        }
        Map<String, seu> map = this.NP;
        if (map != null) {
            map.put(seuVar.Zd(), seuVar);
        }
        this.lc.NP((com.bytedance.sdk.openadsdk.mediation.dZO.EW.Zd<seu>) seuVar);
    }
}
