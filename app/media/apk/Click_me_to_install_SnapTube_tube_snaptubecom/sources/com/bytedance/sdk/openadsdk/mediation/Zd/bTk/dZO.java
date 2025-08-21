package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class dZO {
    private static final String EW = "PAGMediationSDK_" + dZO.class.getSimpleName();
    private Map<String, oIF> NP;
    private com.bytedance.sdk.openadsdk.mediation.dZO.EW.NP<oIF> lc;

    /* loaded from: classes.dex */
    public static class EW {
        private static dZO EW = new dZO();
    }

    public static dZO EW() {
        return EW.EW;
    }

    public oIF NP(String str) {
        if (this.lc != null) {
            Map<String, oIF> map = this.NP;
            oIF oif = map != null ? map.get(str) : null;
            if (oif != null) {
                return oif;
            }
            oIF lc = this.lc.lc(str);
            if (lc != null) {
                Map<String, oIF> map2 = this.NP;
                if (map2 != null) {
                    map2.put(lc.Zd(), lc);
                }
                return lc;
            }
        }
        return null;
    }

    private dZO() {
        this.lc = new com.bytedance.sdk.openadsdk.mediation.dZO.EW.lc(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
        this.NP = new ConcurrentHashMap();
    }

    public void EW(String str) {
        if (this.lc != null) {
            Map<String, oIF> map = this.NP;
            if (map != null) {
                map.remove(str);
            }
            this.lc.NP(str);
        }
    }

    public void EW(String str, String str2) {
        if (this.lc != null) {
            Map<String, oIF> map = this.NP;
            if (map != null) {
                map.remove(str + "_" + str2);
            }
            this.lc.NP(str, str2);
        }
    }

    public oIF NP(String str, String str2) {
        oIF oif;
        if (this.lc != null) {
            Map<String, oIF> map = this.NP;
            if (map != null) {
                oif = map.get(str + "_" + str2);
            } else {
                oif = null;
            }
            if (oif != null) {
                return oif;
            }
            oIF lc = this.lc.lc(str, str2);
            if (lc != null) {
                Map<String, oIF> map2 = this.NP;
                if (map2 != null) {
                    map2.put(lc.Zd(), lc);
                }
                return lc;
            }
        }
        return null;
    }

    public void EW(oIF oif) {
        oIF NP;
        oA oAVar;
        if (oif.EW()) {
            NP = NP(oif.NP(), oif.lc());
        } else {
            NP = NP(oif.NP());
        }
        if (NP == null) {
            if (this.lc != null) {
                Map<String, oIF> map = this.NP;
                if (map != null) {
                    map.put(oif.Zd(), oif);
                }
                this.lc.NP((com.bytedance.sdk.openadsdk.mediation.dZO.EW.NP<oIF>) oif);
                return;
            }
            return;
        }
        HashMap hashMap = new HashMap();
        for (oA oAVar2 : NP.dms()) {
            hashMap.put(oAVar2.lc(), oAVar2);
        }
        for (oA oAVar3 : oif.dms()) {
            if (hashMap.containsKey(oAVar3.lc()) && (oAVar = (oA) hashMap.get(oAVar3.lc())) != null) {
                oAVar3.EW(oAVar);
            }
        }
        Map<String, oIF> map2 = this.NP;
        if (map2 != null) {
            map2.put(oif.Zd(), oif);
        }
        NP(oif);
    }

    public void NP(oIF oif) {
        if (this.lc != null) {
            Map<String, oIF> map = this.NP;
            if (map != null) {
                map.put(oif.Zd(), oif);
            }
            this.lc.EW(oif);
        }
    }

    public void EW(oIF oif, String str, int i) {
        if (this.lc != null) {
            oif.EW(str, i);
            Map<String, oIF> map = this.NP;
            if (map != null) {
                map.put(oif.Zd(), oif);
            }
            this.lc.EW(oif);
        }
    }

    public void EW(oIF oif, String str, long j) {
        if (this.lc != null) {
            oif.EW(str, j);
            Map<String, oIF> map = this.NP;
            if (map != null) {
                map.put(oif.Zd(), oif);
            }
            this.lc.EW(oif);
        }
    }
}
