package com.bytedance.sdk.openadsdk.mediation.dZO;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.seu;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
@JProtect
/* loaded from: classes.dex */
public class bTk {
    private static int EW;
    private static int NP;
    private static int lc;

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, int i, String str, int i2, int i3, String str2) {
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd lc2;
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA EW2;
        lc NP2 = lc.NP();
        NP2.EW("media_reward_verify").EW("adn_preload", Integer.valueOf((lcVar == null || !lcVar.AJB()) ? 0 : 1)).EW("reason", Integer.valueOf(i2)).EW("play_again", Integer.valueOf(i));
        if (i3 != 0 && i3 != 20000) {
            NP2.NP(i3).AJB(str2);
        }
        HashMap hashMap = new HashMap();
        if (lcVar2 != null && (lc2 = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc()) != null && (EW2 = lc2.EW(lcVar2.Jjt())) != null) {
            hashMap.put("reward_callback_type", Integer.valueOf(EW2.xW()));
            hashMap.put("reward_start_time", Integer.valueOf(EW2.MP()));
        }
        if (str != null) {
            NP2.EW("sub_adn_name", str);
        }
        EW(NP2, lcVar2, (Jjt) null, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void NP(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, int i, String str, boolean z) {
        NP(lcVar, lcVar2, i, str, null, z);
    }

    public static void NP(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, int i, String str, String str2, boolean z) {
        lc NP2 = lc.NP();
        NP2.EW("media_click_listen").EW("adn_preload", Integer.valueOf((lcVar == null || !lcVar.AJB()) ? 0 : 1)).EW("play_again", Integer.valueOf(i)).EW("is_repeat", Integer.valueOf(z ? 1 : 0));
        EW(lcVar2, NP2);
        if (str != null) {
            NP2.EW("sub_adn_name", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            NP2.EW("callstack_message", str2);
        }
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar2, (Jjt) null, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    private static void NP(lc lcVar) {
        lcVar.EW("block_pacing", "-1");
        lcVar.EW("waterfall_show_rule_id", "-1");
        lcVar.EW("block_show_count", "-1");
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, int i, String str, boolean z) {
        EW(lcVar, lcVar2, i, str, (String) null, z);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, int i, String str, String str2, boolean z) {
        lc NP2 = lc.NP();
        NP2.EW("media_show_listen").EW("adn_preload", Integer.valueOf((lcVar == null || !lcVar.AJB()) ? 0 : 1)).EW("play_again", Integer.valueOf(i)).EW("is_repeat", Integer.valueOf(z ? 1 : 0));
        EW(lcVar2, NP2);
        if (lcVar != null) {
            NP2.EW("sub_adn_name", lcVar.KW());
        }
        if (!TextUtils.isEmpty(str2)) {
            NP2.EW("callstack_message", str2);
        }
        HashMap hashMap = new HashMap();
        if (lcVar != null && lcVar.nY() != null) {
            hashMap.put("media_more_info", lcVar.nY());
        }
        if (lcVar2 != null && lcVar2.rkJ() != null) {
            Map<String, String> rkJ = lcVar2.rkJ();
            JSONObject jSONObject = new JSONObject();
            if (rkJ != null) {
                try {
                    for (Map.Entry<String, String> entry : rkJ.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                } catch (JSONException unused) {
                }
            }
            hashMap.put("custom_info", jSONObject);
        }
        EW(NP2, lcVar2, (Jjt) null, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
        com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().Zd().EW();
    }

    public static void NP(Jjt jjt, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, int i, int i2) {
        lc NP2 = lc.NP();
        NP2.EW("adapter_request_fail").EW(0L).bTk((String) null).NP(-99999).AJB("adapter create fail !").EW("mediationrit_req_type", Integer.valueOf(i)).EW("mediationrit_req_type_src", Integer.valueOf(i2));
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, jjt, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void NP(long j) {
        lc NP2 = lc.NP();
        NP2.EW("sdk_backstage").EW(j);
        HashMap hashMap = new HashMap();
        com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().lc(hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void NP(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, String str) {
        lc NP2 = lc.NP();
        NP2.EW("media_will_show").EW("waterfall_abtest", str);
        EW(lcVar, NP2);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().EW(lcVar, lcVar2);
        lc NP2 = lc.NP();
        NP2.EW("media_show").EW("adn_preload", Integer.valueOf((lcVar == null || !lcVar.AJB()) ? 0 : 1)).EW("is_repeat", Integer.valueOf(z ? 1 : 0));
        EW(lcVar2, NP2);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar2, (Jjt) null, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, String str) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            arrayList.addAll(list);
        }
        if (list2 != null && list2.size() > 0) {
            arrayList.addAll(list2);
        }
        if (list3 != null && list3.size() > 0) {
            arrayList.addAll(list3);
        }
        int i = 0;
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = arrayList.size() > 0 ? (com.bytedance.sdk.openadsdk.mediation.lc.lc) arrayList.get(0) : null;
        lc NP2 = lc.NP();
        NP2.EW("media_show_is_ready").EW("waterfall_abtest", str);
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = arrayList.iterator();
            loop0: while (true) {
                z = false;
                while (it2.hasNext()) {
                    com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 = (com.bytedance.sdk.openadsdk.mediation.lc.lc) it2.next();
                    if (lcVar3 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("adn", lcVar3.du());
                        jSONObject.put("type", com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar3.eZ(), lcVar3.YB()));
                        jSONObject.put("adnSlotId", lcVar3.rkJ());
                        jSONObject.put("loadSort", lcVar3.XDO());
                        jSONObject.put("showSort", lcVar3.oKp());
                        if (lcVar != null) {
                            jSONObject.put("isReady", lcVar3.Mw(lcVar.Jjt()) ? 1 : 0);
                        }
                        jSONObject.put("hasShown", lcVar3.Jjt() ? 1 : 0);
                        if (lcVar3.AVU()) {
                            jSONObject.put("is_video_cache_success", lcVar3.sq() ? 1 : 0);
                        }
                        jSONObject.put("mediationrit_req_type", lcVar3.bTk(lcVar != null ? lcVar.qcH() : null));
                        jSONObject.put("mediationrit_req_type_src", lcVar3.oIF(lcVar != null ? lcVar.qcH() : null));
                        jSONArray.put(jSONObject);
                        if (!z && lcVar != null) {
                            if (lcVar.MsH() == 5) {
                                z = lcVar3.Mw(lcVar.Jjt());
                            } else if (lcVar3.Mw(lcVar.Jjt()) && !lcVar3.Jjt()) {
                                z = true;
                            }
                        }
                    }
                }
                break loop0;
            }
            if (!z) {
                i = -1;
            }
            NP2.NP(i);
            NP2.AJB(jSONArray.toString());
        } catch (JSONException unused) {
        }
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, lcVar2, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = (list == null || list.size() <= 0) ? null : list.get(0);
        lc NP2 = lc.NP();
        NP2.EW("media_show_fail");
        NP2.NP(40052);
        EW(lcVar, NP2);
        if (lcVar2 != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 : list) {
                    if (lcVar3 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("adn", lcVar3.du());
                        jSONObject.put("type", com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(lcVar3.eZ(), lcVar3.YB()));
                        jSONObject.put("adnSlotId", lcVar3.rkJ());
                        jSONObject.put("loadSort", lcVar3.XDO());
                        jSONObject.put("showSort", lcVar3.oKp());
                        if (lcVar != null) {
                            jSONObject.put("isReady", lcVar3.Mw(lcVar.Jjt()) ? 1 : 0);
                        }
                        jSONObject.put("hasShown", lcVar3.Jjt() ? 1 : 0);
                        jSONArray.put(jSONObject);
                    }
                }
                NP2.AJB(jSONArray.toString());
            } catch (JSONException unused) {
            }
        }
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, lcVar2, hashMap);
        NP2.EW("is_video_cache_success", 0);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, long j, boolean z, boolean z2, boolean z3) {
        if (lcVar == null) {
            return;
        }
        lc NP2 = lc.NP();
        NP2.EW("media_trigger_show_method").EW("is_real_show", Boolean.valueOf(z)).EW("interval_time", Long.valueOf(j)).EW("is_ready", Boolean.valueOf(z2)).EW("has_show", Boolean.valueOf(z3));
        EW(lcVar2, NP2);
        EW(NP2, lcVar2, (Jjt) null, lcVar);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, null);
    }

    public static void EW(Jjt jjt, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, String str, boolean z, int i, int i2, int i3, int i4, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, long j) {
        lc NP2 = lc.NP();
        if ((ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.lc) || (ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.NP) || (ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.EW)) {
            NP2.NP(ew.EW).AJB(ew.NP);
        }
        NP2.EW("media_request").bTk(str).EW("ad_count", Integer.valueOf(lcVar != null ? lcVar.phC() : 0)).EW("adn_count", Integer.valueOf(i2)).EW("mediationrit_req_type", Integer.valueOf(i3)).EW("mediationrit_req_type_src", Integer.valueOf(i4)).EW(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!z ? 1 : 0)).EW("media_req_type", Integer.valueOf(i));
        EW(lcVar, NP2);
        HashMap hashMap = new HashMap();
        if (lcVar.MsH() == 1) {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", lcVar.UtC());
                jSONObject.put("height", lcVar.du());
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject);
            NP2.EW("publisher_accepted_size", jSONArray.toString());
            NP2.EW("adn_accepted_size", com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().EW(lcVar, com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), jjt).toString());
        }
        if (j != -1) {
            hashMap.put("start_time", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        EW(NP2, lcVar, jjt, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(Jjt jjt, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2, int i, String str) {
        lc NP2 = lc.NP();
        lc EW2 = NP2.EW("bidding_info_invalid").NP(i).AJB(str).EW("ad_count", Integer.valueOf(lcVar != null ? lcVar.phC() : 0));
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc());
        EW2.EW("grouping_params", com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.lc()).EW("log_source", 2);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, jjt, lcVar2, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, int i, String str, long j, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, int i2, int i3, int i4, String str2, long j2, String str3) {
        int i5 = (lcVar == null || !lcVar.AJB()) ? 0 : 1;
        lc NP2 = lc.NP();
        NP2.EW("media_fill").EW(j).NP(i).AJB(str).EW("adn_count", Integer.valueOf(i2)).EW("adn_preload", Integer.valueOf(i5)).EW("ad_count", Integer.valueOf(i3));
        NP2.EW("fill_type", Integer.valueOf(i4));
        EW(lcVar2, NP2);
        if (lcVar != null) {
            NP2.EW("sub_adn_name", lcVar.KW());
        }
        HashMap hashMap = new HashMap();
        if (j2 != -1) {
            hashMap.put("end_time", Long.valueOf(j2));
        }
        if (lcVar != null && lcVar.nY() != null) {
            hashMap.put("media_more_info", lcVar.nY());
        }
        hashMap.put("source_link_id", str3);
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().pi() && lcVar != null && 5 == lcVar.eZ()) {
            NP2.EW("ex_info", oIF.EW().EW(lcVar));
        }
        EW(NP2, lcVar2, (Jjt) null, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, Jjt jjt, int i, int i2, int i3, String str, long j, String str2, String str3, String str4) {
        lc NP2 = lc.NP();
        if (ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.lc) {
            com.bytedance.sdk.openadsdk.mediation.NP.NP.lc lcVar2 = (com.bytedance.sdk.openadsdk.mediation.NP.NP.lc) ew;
            NP2.NP(ew.EW).AJB(ew.NP);
            NP2.EW("block_pacing", lcVar2.EW());
            NP2.EW("adn_rit_show_rule_id", lcVar2.NP());
        } else if (ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.NP) {
            com.bytedance.sdk.openadsdk.mediation.NP.NP.NP np = (com.bytedance.sdk.openadsdk.mediation.NP.NP.NP) ew;
            NP2.NP(ew.EW).AJB(ew.NP);
            NP2.EW("block_show_count", np.EW());
            NP2.EW("adn_rit_show_rule_id", np.NP());
        } else if (ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.EW) {
            NP2.Wd = ew.EW;
            NP2.YB = ew.NP;
            EW(NP2);
        } else {
            NP2.NP(ew != null ? ew.lc : -1).AJB(ew != null ? ew.Zd : MBridgeError.ERROR_MESSAGE_UN_KNOWN);
            EW(NP2);
        }
        NP2.EW("media_fill_fail").EW(j).bTk(str).EW("adn_count", Integer.valueOf(i)).EW("adn_preload", 0).EW("mediationrit_req_type", Integer.valueOf(i2)).EW("mediationrit_req_type_src", Integer.valueOf(i3));
        EW(lcVar, NP2);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, jjt, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        if (!TextUtils.isEmpty(str2)) {
            NP2.seu(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            NP2.EW("level_tag", str3);
        }
        if (str4 != null) {
            NP2.EW("sub_adn_name", str4);
        }
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    private static void EW(lc lcVar) {
        lcVar.EW("block_pacing", "-1");
        lcVar.EW("rit_adn_show_rule_id", "-1");
        lcVar.EW("block_show_count", "-1");
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, Jjt jjt, int i, int i2, int i3, String str, long j) {
        lc NP2 = lc.NP();
        NP2.EW("bidding_adm_load_fail").EW(j).bTk(str).NP(ew != null ? ew.lc : -1).AJB(ew != null ? ew.Zd : MBridgeError.ERROR_MESSAGE_UN_KNOWN).EW("adn_count", Integer.valueOf(i)).EW("adn_preload", 0).EW("mediationrit_req_type", Integer.valueOf(i2)).EW("mediationrit_req_type_src", Integer.valueOf(i3));
        if (ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.EW) {
            NP2.Wd = ew.EW;
            NP2.YB = ew.NP;
        }
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, jjt, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(@Nullable com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, String str, String str2, long j, boolean z) {
        int i = ew.EW > 0 ? z ? 2 : 3 : !z ? 1 : 0;
        lc NP2 = lc.NP();
        NP2.EW("total_load_fail").EW(j).EW("waterfall_abtest", str).EW(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(i)).EW("server_bidding_extra", str2);
        EW(lcVar, NP2);
        int i2 = ew.EW;
        if (i2 == 10003) {
            NP2.NP(10010).AJB("Ad load timeout!");
            NP(NP2);
        } else if (ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.lc) {
            com.bytedance.sdk.openadsdk.mediation.NP.NP.lc lcVar2 = (com.bytedance.sdk.openadsdk.mediation.NP.NP.lc) ew;
            NP2.NP(i2).AJB(ew.NP);
            NP2.EW("block_pacing", lcVar2.EW());
            NP2.EW("waterfall_show_rule_id", lcVar2.NP());
        } else if (ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.NP) {
            com.bytedance.sdk.openadsdk.mediation.NP.NP.NP np = (com.bytedance.sdk.openadsdk.mediation.NP.NP.NP) ew;
            NP2.NP(i2).AJB(ew.NP);
            NP2.EW("block_show_count", np.EW());
            NP2.EW("waterfall_show_rule_id", np.NP());
        } else if (ew instanceof com.bytedance.sdk.openadsdk.mediation.NP.NP.EW) {
            NP2.NP(i2).AJB(ew.NP);
            NP(NP2);
        } else {
            NP2.NP(10086).AJB("Ad load fail all loadsorts! ");
            NP(NP2);
        }
        HashMap hashMap = new HashMap();
        NP2.EW("ad_count", Integer.valueOf(lcVar != null ? lcVar.phC() : 0));
        EW(NP2, lcVar, (Jjt) null, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(Jjt jjt, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, int i, int i2) {
        lc NP2 = lc.NP();
        NP2.EW("adapter_request").EW("mediationrit_req_type", Integer.valueOf(i)).EW("mediationrit_req_type_src", Integer.valueOf(i2));
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, jjt, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, String str, boolean z, String str2, int i) {
        String str3;
        if (i > 0) {
            str3 = com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(i);
        } else {
            str3 = "";
            i = 0;
        }
        int i2 = i != 0 ? z ? 2 : 3 : !z ? 1 : 0;
        lc NP2 = lc.NP();
        NP2.EW("mediation_request").EW("waterfall_abtest", str).EW("server_bidding_extra", str2).EW(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(i2)).EW("ad_count", Integer.valueOf(lcVar != null ? lcVar.phC() : 0)).NP(i).AJB(str3);
        EW(lcVar, NP2);
        HashMap hashMap = new HashMap();
        if (lcVar.MsH() == 1) {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", lcVar.UtC());
                jSONObject.put("height", lcVar.du());
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject);
            NP2.EW("publisher_accepted_size", jSONArray.toString());
        }
        if (lcVar.kso() == 5) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("parallel_num", com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().lc());
                jSONObject2.put("interval", com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().Zd());
                jSONObject2.put("primerit_list", com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().NP());
                hashMap.put("preload_info", jSONObject2);
            } catch (JSONException unused2) {
            }
        }
        if (lcVar.MsH() == 3) {
            com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().EW(hashMap);
        }
        EW(NP2, lcVar, (Jjt) null, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    private static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, @NonNull lc lcVar2) {
        if (lcVar != null) {
            lcVar2.EW(lcVar.ktR());
            lcVar2.dms(String.valueOf(lcVar.Yx()));
            lcVar2.Wd(String.valueOf(lcVar.oKp()));
            lcVar2.Jjt(lcVar.XDO());
        }
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2, long j, int i, int i2, int i3, String str, int i4, boolean z) {
        lc NP2 = lc.NP();
        NP2.EW("mediation_request_end").EW(j).EW("waterfall_abtest", str).EW("ad_count", Integer.valueOf(i4)).EW(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!z ? 1 : 0)).NP(i3);
        EW(lcVar, NP2);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, lcVar2, hashMap);
        hashMap.put("requested_adn_count", Integer.valueOf(i));
        hashMap.put("requested_level_count", Integer.valueOf(i2));
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2, long j, String str) {
        lc NP2 = lc.NP();
        NP2.EW("mediation_video_cached").EW(j).EW("waterfall_abtest", str);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, lcVar2, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2, Jjt jjt) {
        lc NP2 = lc.NP();
        NP2.EW("media_cache_success");
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, jjt, lcVar2, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar, long j, String str, boolean z, int i) {
        lc NP2 = lc.NP();
        NP2.EW("mediation_fill").EW(j).EW("waterfall_abtest", oAVar != null ? oAVar.jio() : null).EW("server_bidding_extra", str).EW(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!z ? 1 : 0)).EW("ad_count", Integer.valueOf(i)).NP(0).AJB("");
        EW(lcVar2, NP2);
        HashMap hashMap = new HashMap();
        if (lcVar2 != null && lcVar2.MsH() == 3) {
            com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().NP(hashMap);
        }
        EW(NP2, lcVar2, (Jjt) null, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, int i) {
        lc NP2 = lc.NP();
        NP2.EW("get_config_error").NP(i);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(boolean z) {
        lc NP2 = lc.NP();
        NP2.EW("get_config_start").EW("reason", Integer.valueOf(z ? com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd.lc().oA("is_config_from_assert") ? 2 : 1 : 0));
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, null);
    }

    public static void EW(long j) {
        String str;
        lc NP2 = lc.NP();
        NP2.EW("sdk_init").lc(j);
        try {
            Class.forName("com.unity3d.player.UnityPlayer");
            try {
                Class.forName("com.bytedance.ad.sdk.mediation.AdManager");
                str = "unity";
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = null;
        }
        if (str != null) {
            NP2.EW("develop_type", str);
        }
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, null);
    }

    public static void EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        lc NP2 = lc.NP();
        NP2.EW("callstack_dynamic");
        NP2.EW("callstack_message", str);
        NP2.EW("callstack_report_time", 1);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, null);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        lc NP2 = lc.NP();
        NP2.EW("callstack_static").EW("callstack_message", str).EW("callstack_report_time", Integer.valueOf(i));
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar2, (Jjt) null, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(long j, int i, int i2, long j2, long j3, long j4, long j5) {
        lc NP2 = lc.NP();
        NP2.EW("sdk_init_end");
        NP2.EW(j);
        NP2.lc(j2);
        NP2.EW("adn_count", Integer.valueOf(i));
        HashMap hashMap = new HashMap();
        hashMap.put("is_from_local_config", Integer.valueOf(i2));
        hashMap.put("adapter_version_list", com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().Zd());
        JSONArray jSONArray = new JSONArray();
        Map<String, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW> AJB = com.bytedance.sdk.openadsdk.mediation.AJB.lc.EW.EW().AJB();
        if (AJB != null) {
            for (String str : AJB.keySet()) {
                com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW ew = AJB.get(str);
                if (ew != null && ew.oA()) {
                    jSONArray.put(str);
                }
            }
        }
        hashMap.put("no_initialize_list", jSONArray);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msdk_init_duration", j3);
            jSONObject.put("config_load_duration", j4);
            jSONObject.put("adn_init_duration", j5);
        } catch (JSONException unused) {
        }
        hashMap.put("init_time", jSONObject);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(int i, int i2, long j, boolean z, boolean z2, JSONObject jSONObject, long j2, int i3, boolean z3) {
        lc NP2 = lc.NP();
        NP2.bTk(i3).EW(j).EW("get_config_final").oIF(i2).EW("reason", Integer.valueOf(z2 ? z ? z3 ? 2 : 1 : 0 : z ? z3 ? 5 : 4 : 3));
        HashMap hashMap = new HashMap();
        hashMap.put("old_result", Integer.valueOf(i));
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.NP.EW().EW(z2, NP2, jSONObject, hashMap);
        hashMap.put("config_size", Long.valueOf(j2));
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, Jjt jjt, long j, int i, int i2, String str, String str2) {
        lc NP2 = lc.NP();
        NP2.EW("get_adn_token").EW(j).bTk(i).NP(i2).AJB(str).bTk(str2);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, jjt, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, String str) {
        lc NP2 = lc.NP();
        NP2.EW("start_bidding_request").EW(2).EW("waterfall_abtest", str).EW("ad_count", Integer.valueOf(lcVar != null ? lcVar.phC() : 0));
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, long j, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, boolean z, boolean z2, long j2) {
        lc NP2 = lc.NP();
        NP2.EW("bidding_response_timeout_result").NP(ew == null ? 0 : ew.EW).AJB(ew == null ? "" : ew.NP).EW(2);
        HashMap hashMap = new HashMap();
        hashMap.put("success", Integer.valueOf(z ? 1 : 0));
        hashMap.put("is_timeout", Integer.valueOf(z2 ? 1 : 0));
        hashMap.put("sb_fetch_timeout", Long.valueOf(j2));
        hashMap.put("ex_duration", Long.valueOf(j));
        EW(NP2, lcVar, (Jjt) null, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, int i, long j, String str, String str2, int i2, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, int i3, List<YB> list, seu seuVar) {
        lc NP2 = lc.NP();
        NP2.EW("return_bidding_result").EW(j).bTk(i).NP(ew == null ? 0 : ew.EW).AJB(ew == null ? "" : ew.NP).EW(2).EW("fill_type", Integer.valueOf(i2)).EW("waterfall_abtest", str).EW("server_bidding_extra", str2).EW("ad_count", Integer.valueOf(i3));
        if (list != null && !list.isEmpty()) {
            YB yb = list.get(0);
            NP2.oA(yb.dZO());
            NP2.seu(yb.bTk());
            NP2.dZO(yb.seu());
        }
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        if (seuVar != null) {
            seuVar.EW(hashMap);
        }
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2, List<YB> list, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar3) {
        lc NP2 = lc.NP();
        NP2.EW("bidding_win_event");
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar3, (Jjt) null, lcVar, hashMap);
        if (lcVar2 != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("adn_name", lcVar2.du());
                jSONObject.put("mediation_rit", lcVar2.rkJ());
                jSONObject.put("rit_cpm", lcVar2.MsH());
                jSONObject.put("exchange_rate", lcVar2.UtC());
                jSONObject.put("req_bidding_type", lcVar2.Yx());
                jSONObject.put("win_callback", lcVar2.bTk());
                jSONObject.put("loss_callback", lcVar2.oIF());
            } catch (JSONException unused) {
            }
            NP2.EW("sec_high_price", jSONObject);
        }
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            for (YB yb : list) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("name", yb.dZO());
                    jSONObject2.put("slot_id", yb.seu());
                    jSONObject2.put("req_bidding_type", yb.oA());
                    jSONObject2.put("win_callback", yb.AJB());
                    jSONObject2.put("loss_callback", yb.YB());
                    jSONObject2.put("ad_extra", yb.Zd());
                    jSONObject2.put(BidResponsed.KEY_PRICE, yb.bTk());
                } catch (JSONException unused2) {
                }
                jSONArray.put(jSONObject2);
            }
            NP2.EW("bidding_winners", jSONArray);
        }
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(Jjt jjt, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, String str) {
        lc NP2 = lc.NP();
        NP2.EW("get_bidding_adm_to_adn").bTk(str);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, jjt, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, Jjt jjt, long j) {
        lc NP2 = lc.NP();
        NP2.EW("bidding_adm_load").EW(j);
        HashMap hashMap = new HashMap();
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().pi() && lcVar != null && 5 == lcVar.eZ()) {
            NP2.EW("ex_info", oIF.EW().EW(lcVar));
        }
        EW(NP2, lcVar2, jjt, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, Jjt jjt) {
        lc NP2 = lc.NP();
        NP2.EW("bidding_adm_cache");
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar2, jjt, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, String str, String str2) {
        lc NP2 = lc.NP();
        NP2.EW("cache_cannot_use").EW("cache_invalid_info", str).EW("waterfall_abtest", str2);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2, String str) {
        lc NP2 = lc.NP();
        NP2.EW("rit_cache_cannot_use").EW("cache_invalid_info", str);
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar, (Jjt) null, lcVar2, hashMap);
        NP2.EW("mediationrit_req_type", 2);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, int i, int i2, String str) {
        EW(lcVar, lcVar2, ew, i, i2, str, (String) null);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, int i, int i2, String str, String str2) {
        lc NP2 = lc.NP();
        NP2.bTk(i).NP(ew != null ? ew.lc : 0).AJB(ew != null ? ew.Zd : null).EW("media_show_fail_listen").EW("play_again", Integer.valueOf(i2));
        EW(lcVar2, NP2);
        if (str != null) {
            NP2.EW("sub_adn_name", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            NP2.EW("callstack_message", str2);
        }
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar2, (Jjt) null, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, int i, int i2, int i3, String str) {
        lc NP2 = lc.NP();
        NP2.bTk(i2).EW("media_show_after").EW("play_again", Integer.valueOf(i3)).EW("reason", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            NP2.EW("callstack_message", str);
        }
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar2, (Jjt) null, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    public static void EW(String str, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, Jjt jjt, com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        lc NP2 = lc.NP();
        lc AJB = NP2.NP(ew != null ? ew.EW : 0).AJB(ew != null ? ew.NP : null);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        AJB.oA(str).EW("custom_adn_init_fail");
        HashMap hashMap = new HashMap();
        EW(NP2, lcVar2, jjt, lcVar, hashMap);
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), NP2, hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void EW(com.bytedance.sdk.openadsdk.mediation.dZO.lc r9, com.bytedance.sdk.openadsdk.mediation.NP.lc r10, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt r11, com.bytedance.sdk.openadsdk.mediation.lc.lc r12, java.util.Map<java.lang.String, java.lang.Object> r13) {
        /*
            Method dump skipped, instructions count: 875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(com.bytedance.sdk.openadsdk.mediation.dZO.lc, com.bytedance.sdk.openadsdk.mediation.NP.lc, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt, com.bytedance.sdk.openadsdk.mediation.lc.lc, java.util.Map):void");
    }

    private static void EW(lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2, Jjt jjt, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3) {
        EW(lcVar, lcVar2, jjt, lcVar3, (Map<String, Object>) null);
    }
}
