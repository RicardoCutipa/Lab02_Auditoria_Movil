package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;

import android.text.TextUtils;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class lc {
    private Map<String, NP> EW;
    private Map<String, ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.Zd.bTk.EW>> NP;

    /* loaded from: classes.dex */
    public static class EW {
        private static lc EW = new lc();
    }

    public static lc EW() {
        return EW.EW;
    }

    private lc() {
        this.NP = new ConcurrentHashMap();
    }

    public void EW(ConcurrentHashMap<String, NP> concurrentHashMap) {
        this.EW = concurrentHashMap;
        if (concurrentHashMap != null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "mAdnControlMap = ".concat(String.valueOf(concurrentHashMap)));
        } else {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "mAdnControlMap is null ");
        }
    }

    public void EW(String str, String str2, String str3) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "setAdnError adnName = " + str + " slotId = " + str2 + " error = " + str3);
        Map<String, NP> map = this.EW;
        NP np = map != null ? map.get(str) : null;
        if (np != null) {
            for (String str4 : np.NP()) {
                if (TextUtils.equals(str4, str3)) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "setadnerror hit errorCode =".concat(String.valueOf(str4)));
                    long time = new Date().getTime() + np.EW();
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "setadnerror update time =" + bTk.NP(time));
                    com.bytedance.sdk.openadsdk.mediation.Zd.bTk.EW ew = new com.bytedance.sdk.openadsdk.mediation.Zd.bTk.EW(str, str2, time);
                    if (this.NP != null) {
                        ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.Zd.bTk.EW> concurrentHashMap = new ConcurrentHashMap<>();
                        concurrentHashMap.put(str2, ew);
                        this.NP.put(str, concurrentHashMap);
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "setAdnError mAdnControlMap = " + this.NP);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public boolean EW(String str, String str2) {
        com.bytedance.sdk.openadsdk.mediation.Zd.bTk.EW ew;
        ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.Zd.bTk.EW> concurrentHashMap;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "check adn Load adnName = " + str + " slotId = " + str2);
        Map<String, ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.Zd.bTk.EW>> map = this.NP;
        if (map == null || (concurrentHashMap = map.get(str)) == null) {
            ew = null;
        } else {
            ew = concurrentHashMap.get(str2);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "check adn Load taken from showbean =".concat(String.valueOf(ew)));
        }
        if (ew == null || ew.EW() == 0) {
            return true;
        }
        long time = new Date().getTime();
        if (time <= ew.EW()) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "check adn load current time =" + bTk.NP(time));
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_AdnShowControl", "check adn load rules Valid time =" + bTk.NP(ew.EW()));
            return false;
        }
        return true;
    }
}
