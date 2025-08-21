package com.bytedance.sdk.openadsdk.mediation.YB;

import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class YB {
    public static com.bytedance.sdk.openadsdk.mediation.NP.Zd EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, boolean z) {
        if (lcVar == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.NP.Zd zd = new com.bytedance.sdk.openadsdk.mediation.NP.Zd();
        zd.EW(lcVar.fH());
        zd.EW(lcVar.du());
        zd.NP(lcVar.fg());
        zd.lc(lcVar.rkJ());
        zd.oA(lcVar.Wd());
        if (z) {
            if (!EW() && (lcVar.Uo() || lcVar.qcH() || lcVar.kso())) {
                zd.Zd("-3");
            } else {
                zd.Zd(lcVar.WDI());
            }
        } else if (!NP() && lcVar.Uo()) {
            zd.Zd("-3");
        } else {
            zd.Zd(lcVar.jio());
        }
        zd.oIF(lcVar.OfG());
        zd.NP(lcVar.Yx());
        zd.bTk(lcVar.dms());
        return zd;
    }

    private static boolean NP() {
        return com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().KW();
    }

    private static boolean EW() {
        return com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().PVN();
    }

    public static String EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        Map<String, Object> PS;
        if (lcVar != null && (PS = lcVar.PS()) != null) {
            Object obj = PS.get("waterfall_abtest");
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    public static boolean EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, boolean z, AtomicBoolean atomicBoolean, String str, int i, List<com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt> list4, String str2) {
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(list, list2, list3, lcVar, str2);
        if (!z && !atomicBoolean.get()) {
            if (list.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : list) {
                    if (lcVar2 != null) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(str, lcVar2.rkJ()) + "isReady-》advertisement type：" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar2.fH()) + ",are you ready？isReady()：" + lcVar2.Mw(str));
                        if (lcVar2.Mw(str) && !lcVar2.Jjt()) {
                            return true;
                        }
                    }
                }
            }
            if (list3 != null && list3.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : list3) {
                    if (lcVar3 != null) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(str, lcVar3.rkJ()) + "isReady-》advertisement type：" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar3.fH()) + ",are you ready？isReady()：" + lcVar3.Mw(str));
                        if (lcVar3.Mw(str) && !lcVar3.Jjt()) {
                            return true;
                        }
                    }
                }
            }
            if (list2 != null && list2.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar4 : list2) {
                    if (lcVar4 != null) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.NP(str, lcVar4.rkJ()) + "isReady--->biding-->advertisement type：" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar4.fH()) + ",are you ready？isReady()：" + lcVar4.Mw(str));
                        if (lcVar4.Mw(str) && !lcVar4.Jjt()) {
                            return true;
                        }
                    }
                }
            }
            if (list4 != null && list4.size() > 0) {
                for (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt jjt : list4) {
                    String Mw = jjt.Mw();
                    if (jjt.UtC() && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(str, Mw, i) && com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(Mw, lcVar, false) == 3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
