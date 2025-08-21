package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;

import android.text.TextUtils;
import android.util.Pair;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class YB {
    private static final String EW = "PAGMediationSDK_" + YB.class.getSimpleName();
    private Map<String, Pair<String, String>> NP;

    /* loaded from: classes.dex */
    public static class EW {
        private static YB EW = new YB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public oIF oA(String str, String str2) {
        return dZO.EW().NP(str, str2);
    }

    public void Zd(String str, String str2) {
        dZO.EW().EW(str, str2);
    }

    public boolean lc(String str, String str2) {
        oIF oA = oA(str, str2);
        if (oA != null && oA.dZO()) {
            for (oA oAVar : oA.dms()) {
                Date date = new Date();
                String str3 = EW;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str3, "check adn FreqControl ritId = " + str + " adnSlotId = " + str2 + "  date = " + date.getTime() + " item.getEffectiveTime() = " + oAVar.Zd());
                if (date.getTime() <= oAVar.Zd()) {
                    if (oAVar.oA() < oAVar.EW()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str3, "check adn FreqControl can display showCount<limitCount ,ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + oAVar.lc() + " count = " + oAVar.oA() + " showFreCount = " + oAVar.EW());
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str3, "check adn FreqControl can't display showCount>=limitCount ,ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + oAVar.lc() + " count = " + oAVar.oA() + " showFreCount = " + oAVar.EW());
                        Map<String, Pair<String, String>> map = this.NP;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append("_");
                        sb.append(str2);
                        String sb2 = sb.toString();
                        String lc = oAVar.lc();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(oAVar.oA());
                        map.put(sb2, new Pair<>(lc, sb3.toString()));
                        return false;
                    }
                } else {
                    EW(oA, oAVar.lc(), 0);
                    EW(oA, oAVar.lc(), bTk.EW(oAVar.NP()));
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str3, "check adn FreqControl expired count needs to be cleared to 0, expiration time needs to be updated = " + oAVar.lc());
                }
            }
            return true;
        }
        String str4 = EW;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str4, "check adn FreqControl ritId = " + str + " adnSlotId = " + str2 + ", adn FreqControl not activated");
        return true;
    }

    private YB() {
        this.NP = new ConcurrentHashMap();
    }

    public void NP(final String str, final String str2) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.bTk.YB.1
            @Override // java.lang.Runnable
            public void run() {
                String str3 = YB.EW;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str3, "adn addShowFreqctlCount ritId = " + str + " adnSlotId = " + str2);
                oIF oA = YB.this.oA(str, str2);
                if (oA != null && oA.dZO()) {
                    for (oA oAVar : oA.dms()) {
                        if (oAVar.oA() < oAVar.EW()) {
                            YB.this.EW(oA, oAVar.lc(), oAVar.oA() + 1);
                        }
                    }
                }
            }
        });
    }

    public static YB EW() {
        return EW.EW;
    }

    public void NP(oIF oif) {
        dms.EW().NP(oif);
    }

    public Pair<String, String> EW(String str, String str2) {
        Map<String, Pair<String, String>> map = this.NP;
        return map.get(str + "_" + str2);
    }

    public boolean EW(oIF oif) {
        if (oif == null) {
            return false;
        }
        oIF oA = oA(oif.NP(), oif.lc());
        if (oA == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(EW, "adn freqctl rule is empty direct storage");
            return true;
        } else if (TextUtils.isEmpty(oif.bTk())) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(EW, "adn freqctl version Empty Clear local data ");
            Zd(oA.NP(), oA.lc());
            return false;
        } else if (TextUtils.equals(oA.bTk(), oif.bTk())) {
            String str = EW;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str, "adn freqctl version unanimous version = " + oA.bTk() + " No need to deal with");
            return false;
        } else {
            String str2 = EW;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str2, "adn freqctl version Inconsistent, cache new rules old version = " + oA.bTk() + "  new version " + oif.bTk());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(oIF oif, String str, int i) {
        dZO.EW().EW(oif, str, i);
    }

    private void EW(oIF oif, String str, long j) {
        dZO.EW().EW(oif, str, j);
    }
}
