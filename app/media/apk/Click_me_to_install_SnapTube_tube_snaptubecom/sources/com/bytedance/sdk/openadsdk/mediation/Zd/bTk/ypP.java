package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;

import android.text.TextUtils;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class ypP {
    private static final String EW = "PAGMediationSDK_" + ypP.class.getSimpleName();
    private Map<String, Long> NP;

    /* loaded from: classes.dex */
    public static class EW {
        private static ypP EW = new ypP();
    }

    public void Zd(String str, String str2) {
        AJB.EW().EW(str, str2);
    }

    public boolean lc(String str, String str2) {
        seu oA = oA(str, str2);
        if (oA != null && oA.dZO() && oA.Wd()) {
            long time = new Date().getTime();
            long dms = oA.dms();
            long dms2 = oA.dms() + oA.YB();
            String str3 = EW;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str3, "check adn Pacing currentTime = " + bTk.NP(time) + " showTime = " + bTk.NP(dms) + " pacingBean.getPacing() = " + oA.YB() + " pacingTime = " + bTk.NP(dms2));
            if (time > dms2) {
                return true;
            }
            Map<String, Long> map = this.NP;
            map.put(str + "_" + str2, Long.valueOf(time - dms));
            return false;
        }
        String str4 = EW;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str4, "check adn Pacing ritId = " + str + " adnSlotId = " + str2 + ", adn Pacing not activated");
        return true;
    }

    public seu oA(String str, String str2) {
        return AJB.EW().NP(str, str2);
    }

    private ypP() {
        this.NP = new ConcurrentHashMap();
    }

    public static ypP EW() {
        return EW.EW;
    }

    public void NP(final String str, final String str2) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.bTk.ypP.1
            @Override // java.lang.Runnable
            public void run() {
                String str3 = ypP.EW;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str3, "adn updateShowPacingTime ritId = " + str + " adnSlotId = " + str2);
                seu oA = ypP.this.oA(str, str2);
                if (oA != null && oA.dZO()) {
                    Date date = new Date();
                    String str4 = ypP.EW;
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str4, "adn updateShowPacingTime save time = " + bTk.NP(date.getTime()));
                    ypP.this.EW(str, str2, date.getTime());
                }
            }
        });
    }

    public long EW(String str, String str2) {
        Map<String, Long> map = this.NP;
        Long l = map.get(str + "_" + str2);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    public void NP(seu seuVar) {
        AJB.EW().EW(seuVar);
    }

    public boolean EW(seu seuVar) {
        if (seuVar == null) {
            return false;
        }
        seu oA = oA(seuVar.NP(), seuVar.lc());
        if (oA == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(EW, "adn pacing rule is empty direct storage");
            return true;
        } else if (TextUtils.isEmpty(seuVar.ypP())) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(EW, "adn pacing ruleId Empty Clear local data ");
            Zd(seuVar.NP(), seuVar.lc());
            return false;
        } else if (TextUtils.equals(oA.ypP(), seuVar.ypP())) {
            String str = EW;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str, "adn pacing ruleId unanimous ruleId = " + oA.ypP() + " No need to deal with");
            return false;
        } else {
            String str2 = EW;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str2, "adn pacing ruleId Inconsistent, cache new rules old ruleId = " + oA.ypP() + "  new ruleId = " + seuVar.ypP());
            Zd(seuVar.NP(), seuVar.lc());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str, String str2, long j) {
        AJB.EW().EW(str, str2, j);
    }
}
