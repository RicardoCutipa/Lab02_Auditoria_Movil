package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;

import android.text.TextUtils;
import android.util.Pair;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class dms {
    private Map<String, Long> EW;
    private Map<String, Pair<String, String>> NP;

    /* loaded from: classes.dex */
    public static class EW {
        private static dms EW = new dms();
    }

    public oIF AJB(String str) {
        return dZO.EW().NP(str);
    }

    public void NP() {
        this.NP = new ConcurrentHashMap();
        this.EW = new ConcurrentHashMap();
    }

    public void Zd(String str) {
        AJB.EW().EW(str);
    }

    public Pair<String, String> bTk(String str) {
        return this.NP.get(str);
    }

    public boolean dZO(String str) {
        oIF AJB = AJB(str);
        if (AJB != null && AJB.dZO()) {
            for (oA oAVar : AJB.dms()) {
                Date date = new Date();
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "checkFreqctl date = " + date.getTime() + " item.getEffectiveTime() = " + oAVar.Zd());
                if (oAVar.EW() == 0) {
                    return true;
                }
                if (!AJB.AJB() && date.getTime() > oAVar.Zd()) {
                    EW(AJB, oAVar.lc(), 0);
                    EW(AJB, oAVar.lc(), bTk.EW(oAVar.NP()));
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "checkFreqctl The count outside the validity period needs to be cleared to 0, and the expiration time needs to be updated = " + oAVar.lc());
                } else if (oAVar.oA() < oAVar.EW()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "checkFreqctl Can be displayed before it is online ruleId = " + oAVar.lc() + " count = " + oAVar.oA());
                } else {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "checkFreqctl It cannot be displayed when it is online ruleId = " + oAVar.lc() + " count = " + oAVar.oA());
                    Map<String, Pair<String, String>> map = this.NP;
                    String lc = oAVar.lc();
                    StringBuilder sb = new StringBuilder();
                    sb.append(oAVar.oA());
                    map.put(str, new Pair<>(lc, sb.toString()));
                    return false;
                }
            }
        }
        return true;
    }

    public boolean lc(String str) {
        seu oA = oA(str);
        if (oA != null && oA.dZO() && oA.Wd()) {
            long time = new Date().getTime();
            long dms = oA.dms();
            long dms2 = oA.dms() + oA.YB();
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "checkPacing currentTime = " + bTk.NP(time) + " showTime = " + bTk.NP(dms) + " pacingBean.getPacing() = " + oA.YB() + " pacingTime = " + bTk.NP(dms2));
            if (time <= dms2) {
                this.EW.put(str, Long.valueOf(time - dms));
                return false;
            }
        }
        return true;
    }

    public seu oA(String str) {
        return AJB.EW().NP(str);
    }

    public void oIF(final String str) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "addShowFreqctlCount ritId = " + str);
                oIF AJB = dms.this.AJB(str);
                if (AJB != null && AJB.dZO()) {
                    for (oA oAVar : AJB.dms()) {
                        if (oAVar.oA() < oAVar.EW()) {
                            dms.this.EW(AJB, oAVar.lc(), oAVar.oA() + 1);
                        }
                    }
                }
            }
        });
    }

    public void seu(String str) {
        dZO.EW().EW(str);
    }

    private dms() {
        NP();
    }

    public static dms EW() {
        return EW.EW;
    }

    public long EW(String str) {
        Long l = this.EW.get(str);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    public void NP(final String str) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "updateShowPacingTime ritId = " + str);
                seu oA = dms.this.oA(str);
                if (oA != null && oA.dZO()) {
                    Date date = new Date();
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "updateShowPacingTime save time = " + bTk.NP(date.getTime()));
                    dms.this.EW(str, date.getTime());
                }
            }
        });
    }

    public void NP(seu seuVar) {
        AJB.EW().EW(seuVar);
    }

    public boolean EW(seu seuVar) {
        if (seuVar == null) {
            return false;
        }
        seu oA = oA(seuVar.NP());
        if (oA == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "pacing rule is empty direct storage");
            return true;
        } else if (TextUtils.isEmpty(seuVar.ypP())) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "pacing ruleId Empty Clear local data ");
            Zd(seuVar.Zd());
            return false;
        } else if (TextUtils.equals(oA.ypP(), seuVar.ypP())) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "pacing ruleId unanimous ruleId = " + oA.ypP() + " No need to deal with");
            return false;
        } else {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "pacing ruleId Inconsistent, cache new rules old ruleId = " + oA.ypP() + "  new ruleId = " + seuVar.ypP());
            StringBuilder sb = new StringBuilder("pacing delete ritId = ");
            sb.append(seuVar.Zd());
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", sb.toString());
            Zd(seuVar.Zd());
            return true;
        }
    }

    public void NP(oIF oif) {
        dZO.EW().EW(oif);
    }

    public void EW(String str, long j) {
        AJB.EW().EW(str, j);
    }

    public boolean EW(oIF oif) {
        if (oif == null) {
            return false;
        }
        oIF AJB = AJB(oif.NP());
        if (AJB == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "freqctl rule is empty direct storage");
            return true;
        } else if (TextUtils.isEmpty(oif.oA())) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "freqctl version Empty Clear local data ");
            seu(AJB.NP());
            return false;
        } else if (TextUtils.equals(AJB.oA(), oif.oA())) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "freqctl version unanimous version = " + AJB.oA() + "No need to deal with");
            return false;
        } else {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_IntervalShowControl", "freqctl version Inconsistent, cache new rules old version = " + AJB.oA() + "  new version " + oif.oA());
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
