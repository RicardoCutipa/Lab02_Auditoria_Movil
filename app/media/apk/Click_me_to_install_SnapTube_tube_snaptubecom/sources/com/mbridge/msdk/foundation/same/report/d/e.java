package com.mbridge.msdk.foundation.same.report.d;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.c.i;
import com.mbridge.msdk.c.k;
import com.mbridge.msdk.e.m;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class e {
    private Map<String, String> c(String str, b bVar) {
        d dVar = new d();
        try {
            if (str.equals("2000125")) {
                dVar.a(IntentUtil.DURATION, Long.valueOf(bVar.l("2000123")));
            } else if (str.equals("2000126")) {
                dVar.a(IntentUtil.DURATION, Long.valueOf(bVar.l("2000125")));
            } else if (str.equals("2000127")) {
                dVar.a(IntentUtil.DURATION, Long.valueOf(bVar.l("2000123")));
            } else if (str.equals("2000154")) {
                dVar.a(IntentUtil.DURATION, Long.valueOf(bVar.l("2000126")));
            } else if (str.equals("2000047")) {
                dVar.a(IntentUtil.DURATION, Long.valueOf(bVar.l("2000123")));
            } else if (str.equals("2000048")) {
                dVar.a(IntentUtil.DURATION, Long.valueOf(bVar.l("2000123")));
            } else if (str.equals("2000155")) {
                dVar.a(IntentUtil.DURATION, Long.valueOf(bVar.l("2000154")));
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return dVar.a();
    }

    private Map<String, String> d(String str, b bVar) {
        HashMap hashMap = new HashMap();
        try {
            if (Arrays.asList(a.e).contains(str)) {
                String str2 = "";
                if (bVar != null) {
                    str2 = bVar.d();
                }
                hashMap.put("auto_load", str2);
            }
            if (bVar != null) {
                Map<String, Map<String, String>> p = bVar.p();
                String str3 = bVar.f() + str;
                if (p.containsKey(str3) && p.get(str3) != null) {
                    hashMap.putAll(p.get(str3));
                }
                try {
                    Map<String, Map<String, String>> q = bVar.q();
                    String str4 = bVar.f() + "_" + bVar.b() + "_" + str;
                    if (q.containsKey(str4) && q.get(str4) != null) {
                        hashMap.putAll(q.get(str4));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return hashMap;
    }

    public final void a(String str, m mVar, b bVar, com.mbridge.msdk.foundation.same.report.d.a.a aVar) {
        Map<String, String> c;
        HashMap hashMap = new HashMap();
        if (bVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            bVar.a(str);
            if (str.equals("2000146")) {
                bVar.j();
            }
            Map<String, String> b = b(str, bVar);
            if (b != null) {
                hashMap.putAll(b);
            }
            Map<String, String> a = a(str, bVar.i(), mVar);
            if (a != null) {
                hashMap.putAll(a);
            }
            if (Arrays.asList(a.d).contains(str) && (c = c(str, bVar)) != null) {
                hashMap.putAll(c);
            }
            Map<String, String> d = d(str, bVar);
            if (d != null) {
                hashMap.putAll(d);
            }
            if (!hashMap.containsKey("lrid") || TextUtils.isEmpty(hashMap.get("lrid"))) {
                hashMap.put("lrid", bVar.f());
            }
            Map<String, String> a2 = a(str, bVar);
            if (a2 != null) {
                hashMap.putAll(a2);
            }
            if (bVar.d() != null && bVar.d().equals("1") && Arrays.asList(a.b).contains(str)) {
                return;
            }
            if (MBridgeConstans.DEBUG) {
                ad.b("MetricsRefactor", "reportkey: " + str + " 详细数据 " + hashMap.toString());
            }
            com.mbridge.msdk.e.e a3 = a(str, hashMap);
            if (mVar != null && a3 != null) {
                mVar.a(a3);
            }
            if (aVar != null) {
                aVar.a();
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public final void b(String str, m mVar, b bVar, com.mbridge.msdk.foundation.same.report.d.a.a aVar) {
        if (bVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap hashMap = new HashMap();
            bVar.a(str);
            Map<String, String> a = a(str, bVar.i(), mVar);
            if (a != null) {
                hashMap.putAll(a);
            }
            Map<String, String> d = d(str, bVar);
            if (d != null) {
                hashMap.putAll(d);
            }
            Map<String, String> a2 = a(str, bVar);
            if (a2 != null) {
                hashMap.putAll(a2);
            }
            if (MBridgeConstans.DEBUG) {
                ad.b("MetricsRefactor", "reportkey: " + str + " 详细数据 " + hashMap.toString());
            }
            com.mbridge.msdk.e.e a3 = a(str, hashMap);
            if (mVar != null && a3 != null) {
                mVar.a(a3);
            }
            if (aVar != null) {
                aVar.a();
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    private Map<String, String> b(String str, b bVar) {
        Iterator<CampaignEx> it2;
        String str2;
        boolean contains;
        String str3 = CampaignEx.JSON_KEY_EC_TEMP_ID;
        String str4 = "endcard_crid";
        String str5 = "video_crid";
        String str6 = "crid";
        String str7 = "vtid";
        d dVar = new d();
        try {
        } catch (Exception e) {
            e = e;
        }
        if (Arrays.asList(a.g).contains(str)) {
            return dVar.a();
        }
        if (bVar == null) {
            dVar.a("metrics_data_reason", "metrics 上报时意外为空");
            return dVar.a();
        }
        List<CampaignEx> arrayList = new ArrayList<>();
        try {
            if ((bVar.g() == null || bVar.g().getAdType() != 295) && Arrays.asList(a.f).contains(str)) {
                if (!"m_download_start".equals(str) && !"m_download_end".equals(str)) {
                    List<CampaignEx> h = bVar.h() != null ? bVar.h() : bVar.e();
                    if (h != null && h.size() > 0) {
                        arrayList.addAll(h);
                    }
                } else {
                    arrayList = a(bVar, str);
                }
            } else {
                List<CampaignEx> h2 = bVar.h() != null ? bVar.h() : bVar.e();
                if (h2 != null) {
                    if (h2.size() == 1) {
                        arrayList.addAll(h2);
                    } else if (bVar.g() != null) {
                        arrayList.add(bVar.g());
                    } else {
                        arrayList.addAll(h2);
                    }
                } else if (bVar.g() != null) {
                    arrayList.add(bVar.g());
                }
            }
        } catch (Exception e2) {
            e = e2;
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return dVar.a();
        }
        if (arrayList != null && arrayList.size() != 0) {
            Iterator<CampaignEx> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                CampaignEx next = it3.next();
                if (next != null) {
                    if (!TextUtils.isEmpty(next.getNLRid())) {
                        dVar.a("n_lrid", next.getNLRid());
                        if (!TextUtils.isEmpty(next.getNRid())) {
                            dVar.a("n_rid", next.getNRid());
                        }
                        dVar.a("lrid", next.getLocalRequestId());
                    } else {
                        dVar.a("lrid", next.getLocalRequestId());
                    }
                    dVar.a("rid", next.getRequestId());
                    if (next.getMof_tplid() != 0) {
                        dVar.a("stid", Integer.valueOf(next.getMof_tplid()));
                    }
                    CampaignEx.c rewardTemplateMode = next.getRewardTemplateMode();
                    if (rewardTemplateMode == null || rewardTemplateMode.f() == 0) {
                        it2 = it3;
                    } else if (dVar.a(str7)) {
                        StringBuilder sb = new StringBuilder();
                        it2 = it3;
                        sb.append(dVar.b(str7));
                        sb.append(RequestTimeModel.DELIMITER);
                        sb.append(rewardTemplateMode.f());
                        dVar.a(str7, sb.toString());
                    } else {
                        it2 = it3;
                        dVar.a(str7, Integer.valueOf(rewardTemplateMode.f()));
                    }
                    if (next.getCreativeId() != 0) {
                        if (dVar.a(str6)) {
                            dVar.a(str6, dVar.b(str6) + RequestTimeModel.DELIMITER + next.getCreativeId());
                        } else {
                            dVar.a(str6, Long.valueOf(next.getCreativeId()));
                        }
                    }
                    if (next.getVidCrtvId() != 0) {
                        if (dVar.a(str5)) {
                            dVar.a(str5, dVar.b(str5) + RequestTimeModel.DELIMITER + next.getVidCrtvId());
                        } else {
                            dVar.a(str5, Long.valueOf(next.getVidCrtvId()));
                        }
                    }
                    if (next.getEcCrtvId() != 0) {
                        if (dVar.a(str4)) {
                            dVar.a(str4, dVar.b(str4) + RequestTimeModel.DELIMITER + next.getEcCrtvId());
                        } else {
                            dVar.a(str4, Long.valueOf(next.getEcCrtvId()));
                        }
                    }
                    if (next.getEcTemplateId() != 0) {
                        if (dVar.a(str3)) {
                            dVar.a(str3, dVar.b(str3) + RequestTimeModel.DELIMITER + next.getEcTemplateId());
                        } else {
                            dVar.a(str3, Long.valueOf(next.getEcTemplateId()));
                        }
                    }
                    dVar.a("bid_tk", next.getBidToken());
                    String str8 = str3;
                    String str9 = str4;
                    Object obj = "1";
                    String str10 = str5;
                    String str11 = str6;
                    if (next.isDynamicView()) {
                        if (!TextUtils.isEmpty(next.getMof_template_url())) {
                            dVar.a("sdyv", "1");
                        }
                        if (dVar.a("vdyv")) {
                            StringBuilder sb2 = new StringBuilder();
                            str2 = str7;
                            sb2.append(dVar.b("vdyv"));
                            sb2.append(",1");
                            dVar.a("vdyv", sb2.toString());
                        } else {
                            str2 = str7;
                            dVar.a("vdyv", "1");
                        }
                        boolean l = ai.l(next.getendcard_url());
                        if (dVar.a("edyv")) {
                            if (l) {
                                dVar.a("edyv", dVar.b("edyv") + ",2");
                            } else {
                                dVar.a("edyv", dVar.b("edyv") + ",1");
                            }
                        } else if (l) {
                            dVar.a("edyv", MBridgeConstans.API_REUQEST_CATEGORY_APP);
                        } else {
                            dVar.a("edyv", "1");
                        }
                    } else {
                        str2 = str7;
                        if (!TextUtils.isEmpty(next.getMof_template_url())) {
                            dVar.a("sdyv", MBridgeConstans.API_REUQEST_CATEGORY_APP);
                        }
                        if (dVar.a("vdyv")) {
                            dVar.a("vdyv", dVar.b("vdyv") + ",2");
                        } else {
                            dVar.a("vdyv", MBridgeConstans.API_REUQEST_CATEGORY_APP);
                        }
                        if (dVar.a("edyv")) {
                            dVar.a("edyv", dVar.b("edyv") + ",2");
                        } else {
                            dVar.a("edyv", MBridgeConstans.API_REUQEST_CATEGORY_APP);
                        }
                    }
                    if (!TextUtils.isEmpty(next.getExt_data())) {
                        JSONObject jSONObject = new JSONObject(next.getExt_data());
                        if (dVar.a("dspid")) {
                            dVar.a("dspid", dVar.b("dspid") + RequestTimeModel.DELIMITER + jSONObject.optString("par_dspid"));
                        } else {
                            dVar.a("dspid", jSONObject.optString("par_dspid"));
                        }
                    }
                    if (next.getPlayable_ads_without_video() == 2) {
                        if (dVar.a("only_ec")) {
                            dVar.a("only_ec", dVar.b("only_ec") + ",2");
                        } else {
                            dVar.a("only_ec", MBridgeConstans.API_REUQEST_CATEGORY_APP);
                        }
                    } else if (dVar.a("only_ec")) {
                        dVar.a("only_ec", dVar.b("only_ec") + ",1");
                    } else {
                        dVar.a("only_ec", "1");
                    }
                    if (!next.isBidCampaign()) {
                        obj = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                    }
                    dVar.a(CampaignEx.JSON_KEY_HB, obj);
                    dVar.a(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(next.getAdSpaceT()));
                    if (dVar.a(BidResponsedEx.KEY_CID)) {
                        dVar.a(BidResponsedEx.KEY_CID, dVar.b(BidResponsedEx.KEY_CID) + RequestTimeModel.DELIMITER + next.getId());
                    } else {
                        dVar.a(BidResponsedEx.KEY_CID, next.getId());
                    }
                    if (!dVar.a("rid_n")) {
                        dVar.a("rid_n", next.getRequestIdNotice());
                    } else {
                        dVar.a("rid_n", dVar.b("rid_n") + RequestTimeModel.DELIMITER + next.getRequestIdNotice());
                    }
                    HashMap<String, String> hashMap = com.mbridge.msdk.foundation.controller.a.b;
                    if (hashMap != null) {
                        String str12 = hashMap.get(next.getCampaignUnitId());
                        if (!TextUtils.isEmpty(str12)) {
                            dVar.a("u_stid", str12);
                        }
                    }
                    if (!TextUtils.isEmpty(next.getCampaignUnitId())) {
                        dVar.a("unit_id", next.getCampaignUnitId());
                    }
                    if (next.getAdType() != 0) {
                        dVar.a("adtp", Integer.valueOf(next.getAdType()));
                    }
                    dVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(next.isBidCampaign() ? 1 : 0));
                    dVar.a(CampaignEx.URL_KEY_EXP_IDS, next.getExpIds());
                    if ("2000047".contains(str)) {
                        if (next.getTyped() != -1) {
                            dVar.a("type_d", Integer.valueOf(next.getTyped()));
                        }
                        if (!TextUtils.isEmpty(next.getReasond())) {
                            dVar.a("reason_d", next.getReasond());
                        }
                    }
                    if ("2000048".contains(str)) {
                        if (next.getTyped() != -1) {
                            dVar.a("type", Integer.valueOf(next.getTyped()));
                        }
                        if (!TextUtils.isEmpty(next.getReasond())) {
                            dVar.a("reason", next.getReasond());
                        }
                        dVar.a(CampaignEx.JSON_KEY_RETARGET_TYPE, Integer.valueOf(next.getRtinsType()));
                    }
                    if (next.getAdType() != 94) {
                        if (next.getAdType() == 287) {
                        }
                        it3 = it2;
                        str3 = str8;
                        str4 = str9;
                        str5 = str10;
                        str6 = str11;
                        str7 = str2;
                    }
                    if (Arrays.asList(a.j).contains(str)) {
                        dVar.a(CampaignEx.KEY_SHOW_INDEX, Integer.valueOf(next.getShowIndex()));
                        dVar.a("trigger_show_type", Integer.valueOf(next.getShowType()));
                        if (str.equals("2000136")) {
                            dVar.a("temp_display_type", Integer.valueOf(next.isTemplateRenderSucc() ? 1 : 2));
                        }
                        if (str.equals("2000147")) {
                            dVar.a("temp_display_type", Integer.valueOf(next.isECTemplateRenderSucc() ? 1 : 2));
                        }
                    }
                    if (Arrays.asList(a.k).contains(str)) {
                        int clickTempSource = next.getClickTempSource();
                        if (clickTempSource == 1) {
                            if (next.getRewardTemplateMode().e().contains("alecfc=1")) {
                                dVar.a("full_screen_click", 1);
                            } else {
                                dVar.a("full_screen_click", 2);
                            }
                            dVar.a("temp_display_type", Integer.valueOf(next.isTemplateRenderSucc() ? 1 : 2));
                        } else if (clickTempSource == 2) {
                            String str13 = next.getendcard_url();
                            if (next.getMof_tplid() == 501 && !TextUtils.isEmpty(next.getMof_template_url())) {
                                contains = next.getMof_template_url().contains("alecfc=1");
                            } else {
                                contains = !TextUtils.isEmpty(str13) ? str13.contains("alecfc=1") : false;
                            }
                            if (contains) {
                                dVar.a("full_screen_click", 1);
                            } else {
                                dVar.a("full_screen_click", 2);
                            }
                            dVar.a("temp_display_type", Integer.valueOf(next.isECTemplateRenderSucc() ? 1 : 2));
                        }
                        dVar.a(CampaignEx.KEY_CLICK_TEMP_SOURCE, Integer.valueOf(next.getClickTempSource()));
                        dVar.a("trigger_click_type", Integer.valueOf(next.getClickType()));
                        dVar.a(CampaignEx.KEY_TRIGGER_CLICK_SOURCE, Integer.valueOf(next.getTriggerClickSource()));
                        it3 = it2;
                        str3 = str8;
                        str4 = str9;
                        str5 = str10;
                        str6 = str11;
                        str7 = str2;
                    }
                    it3 = it2;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    str6 = str11;
                    str7 = str2;
                }
            }
            return dVar.a();
        }
        return dVar.a();
    }

    private Map<String, String> a(String str, b bVar) {
        return (bVar == null || TextUtils.isEmpty(str)) ? new HashMap() : bVar.j(str);
    }

    private com.mbridge.msdk.e.e a(String str, Map<String, String> map) {
        if (map == null || TextUtils.isEmpty(str)) {
            return null;
        }
        com.mbridge.msdk.e.e eVar = new com.mbridge.msdk.e.e(str);
        try {
            eVar.a(new JSONObject(map));
            eVar.a(0);
            eVar.b(0);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar;
    }

    private Map<String, String> a(String str, String str2, m mVar) {
        d dVar = new d();
        try {
            g b = h.a().b(com.mbridge.msdk.foundation.controller.c.m().k());
            if (b == null) {
                h.a();
                b = i.a();
            }
            if (!TextUtils.isEmpty(b.am())) {
                dVar.a("as_rid", b.am());
            }
            String N = b.N();
            JSONArray M = b.M();
            if (M != null) {
                int i = 0;
                while (true) {
                    if (i >= M.length()) {
                        break;
                    } else if (str.equals(M.getString(i))) {
                        N = "1.0";
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (!TextUtils.isEmpty(N)) {
                dVar.a("log_rate", N);
            } else {
                dVar.a("log_rate", -1);
            }
            if (!TextUtils.isEmpty(str2)) {
                k c = h.a().c(com.mbridge.msdk.foundation.controller.c.m().k(), str2);
                if (c != null && !TextUtils.isEmpty(c.s())) {
                    dVar.a("us_rid", c.s());
                }
                if (c != null && !TextUtils.isEmpty(c.a())) {
                    dVar.a("u_stid", c.a());
                }
                d a = c.a().a(str2);
                if (a != null) {
                    if (mVar != null && mVar.f() != null) {
                        try {
                            mVar.f().put("r_stid", a.b("r_stid"));
                            a.c("r_stid");
                        } catch (JSONException unused) {
                        }
                    }
                    dVar.a(a);
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return dVar.a();
    }

    private List<CampaignEx> a(b bVar, String str) {
        ArrayList arrayList = new ArrayList();
        if (bVar != null) {
            try {
                String str2 = bVar.f() + str;
                Map<String, Map<String, String>> p = bVar.p();
                int i = -1;
                if (p != null && p.containsKey(str2)) {
                    try {
                        String str3 = p.get(str2).get("resource_type");
                        if (str3 instanceof String) {
                            i = Integer.parseInt(str3);
                        } else if (str3 instanceof Integer) {
                            i = ((Integer) str3).intValue();
                        }
                    } catch (NumberFormatException e) {
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                }
                if (i == 1) {
                    List<CampaignEx> h = bVar.h() != null ? bVar.h() : bVar.e();
                    if (h != null && h.size() > 0) {
                        arrayList.addAll(h);
                    }
                } else if (bVar.g() != null) {
                    arrayList.add(bVar.g());
                } else {
                    List<CampaignEx> h2 = bVar.h() != null ? bVar.h() : bVar.e();
                    if (h2 != null && h2.size() > 0) {
                        arrayList.addAll(h2);
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
        return arrayList;
    }
}
