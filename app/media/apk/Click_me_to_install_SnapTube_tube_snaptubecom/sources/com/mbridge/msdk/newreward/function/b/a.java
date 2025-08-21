package com.mbridge.msdk.newreward.function.b;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.d.d;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.newreward.a.e;
import com.mbridge.msdk.newreward.function.a.a;
import com.mbridge.msdk.newreward.function.c.c;
import com.mbridge.msdk.videocommon.d.b;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class a {
    private static String a = "RewardCandidateController";
    private final c b;
    private com.mbridge.msdk.newreward.function.a.c c;

    public a(String str, boolean z, c cVar) {
        this.b = cVar;
        try {
            com.mbridge.msdk.newreward.function.a.c a2 = com.mbridge.msdk.newreward.function.a.a.a.a().a(str, b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), str, z).G());
            this.c = a2;
            a2.a(cVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private List<com.mbridge.msdk.newreward.function.d.a.b> b(List<com.mbridge.msdk.newreward.function.d.a.b> list, com.mbridge.msdk.newreward.function.a.b bVar) {
        List<com.mbridge.msdk.newreward.function.d.a.a> s;
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                com.mbridge.msdk.newreward.function.d.a.b bVar2 = list.get(i);
                if (bVar2 != null && (s = bVar2.s()) != null && s.size() != 0) {
                    arrayList.add(bVar2);
                }
            }
            return arrayList;
        }
        return list;
    }

    public final com.mbridge.msdk.newreward.function.a.b a(com.mbridge.msdk.foundation.same.report.d.b bVar, com.mbridge.msdk.foundation.c.b bVar2, e eVar, int i) {
        String str;
        CampaignEx campaignEx;
        int i2;
        String str2;
        String requestId;
        String str3;
        int i3;
        String str4;
        com.mbridge.msdk.newreward.function.a.b a2;
        com.mbridge.msdk.newreward.function.a.b bVar3 = new com.mbridge.msdk.newreward.function.a.b();
        if (eVar == null) {
            str = "";
            campaignEx = null;
            str2 = null;
            i2 = 94;
        } else {
            try {
                String A = eVar.A();
                CampaignEx campaignEx2 = (eVar.v() == null || eVar.v().b() == null || eVar.v().b().C() == null || eVar.v().b().C().size() <= 0) ? null : eVar.v().b().C().get(0);
                if (this.c == null) {
                    str = "";
                    campaignEx = campaignEx2;
                    i2 = 94;
                } else {
                    int n = eVar.n();
                    String u = eVar.u();
                    this.c.a(n);
                    this.c.f(u);
                    this.c.a(eVar);
                    i2 = n;
                    campaignEx = campaignEx2;
                    str = u;
                }
                str2 = A;
            } catch (Exception unused) {
                bVar3.d("getCandidateCampaignList result exception");
                bVar3.a(com.mbridge.msdk.foundation.b.c.c);
                return bVar3;
            }
        }
        if (campaignEx == null) {
            requestId = "";
        } else {
            try {
                requestId = campaignEx.getRequestId();
            } catch (Exception unused2) {
                bVar3.d("getRewardCandidateCampaignList result exception");
                bVar3.a(com.mbridge.msdk.foundation.b.c.c);
                return bVar3;
            }
        }
        if (bVar2 != null) {
            i3 = bVar2.f();
            str3 = bVar2.b();
        } else {
            str3 = null;
            i3 = 0;
        }
        com.mbridge.msdk.newreward.function.a.c cVar = this.c;
        if (cVar == null) {
            a2 = new com.mbridge.msdk.newreward.function.a.b();
            a2.d("can not get manager");
            a2.a(com.mbridge.msdk.foundation.b.c.c);
        } else {
            com.mbridge.msdk.newreward.function.a.b c = cVar.c(str2);
            if (c.h() > com.mbridge.msdk.foundation.b.c.b) {
                return c;
            }
            String[] split = x.a(str2.split("_")[3]).split("\\|");
            double parseDouble = Double.parseDouble(split[0]);
            if (split.length <= 1) {
                str4 = "";
            } else {
                str4 = split[1];
            }
            a2 = a(parseDouble, str4, bVar, str2, eVar, i, i2, str);
            if (a2 != null && a2.a() != null) {
                this.c.a(a2.a().s(), bVar, requestId, i3, str3, i, parseDouble);
            }
        }
        return a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v6 */
    private com.mbridge.msdk.newreward.function.a.b a(double d, String str, com.mbridge.msdk.foundation.same.report.d.b bVar, String str2, e eVar, int i, int i2, String str3) {
        JSONObject jSONObject;
        com.mbridge.msdk.newreward.function.a.b bVar2;
        ArrayList arrayList;
        int i3;
        JSONObject jSONObject2;
        List<com.mbridge.msdk.newreward.function.d.a.a> s;
        com.mbridge.msdk.newreward.function.a.b bVar3 = this;
        com.mbridge.msdk.newreward.function.a.b a2 = bVar3.c.a();
        try {
        } catch (Exception unused) {
            bVar3 = a2;
        }
        if (a2.h() > 0) {
            return a2;
        }
        JSONObject a3 = bVar3.c.a(str);
        try {
            if (a3 != null) {
                int optInt = a3.optInt("max_usage_limit", 10);
                if (a3.optInt("max_cache_num", 20) > 0) {
                    List<com.mbridge.msdk.newreward.function.d.a.b> a4 = bVar3.c.a(optInt, i2, str3);
                    if (a4 != null && a4.size() > 0) {
                        com.mbridge.msdk.newreward.function.a.b bVar4 = new com.mbridge.msdk.newreward.function.a.b();
                        if (a4.size() == 0) {
                            bVar4.d("candidate is null");
                            bVar4.a(com.mbridge.msdk.foundation.b.c.c);
                        } else {
                            for (int i4 = 0; i4 < a4.size(); i4++) {
                                com.mbridge.msdk.newreward.function.d.a.b bVar5 = a4.get(i4);
                                if (bVar5 != null) {
                                    bVar4.a(bVar5.d());
                                }
                            }
                            if (a4.size() > 0) {
                                if (a4.size() != 0) {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (int i5 = 0; i5 < a4.size(); i5++) {
                                        com.mbridge.msdk.newreward.function.d.a.b bVar6 = a4.get(i5);
                                        if (bVar6 != null && (s = bVar6.s()) != null && s.size() != 0) {
                                            int i6 = 0;
                                            boolean z = false;
                                            while (true) {
                                                if (i6 >= s.size()) {
                                                    break;
                                                }
                                                com.mbridge.msdk.newreward.function.d.a.a aVar = s.get(i6);
                                                boolean c = ai.c(com.mbridge.msdk.foundation.controller.c.m().c(), aVar.g().getPackageName());
                                                if (c) {
                                                    bVar4.c(bVar6.d());
                                                    com.mbridge.msdk.newreward.function.a.c cVar = bVar3.c;
                                                    if (cVar != null) {
                                                        cVar.a(bVar6.e(), bVar6.d(), 2, aVar.h().q());
                                                    }
                                                    z = c;
                                                } else {
                                                    i6++;
                                                    z = c;
                                                }
                                            }
                                            if (!z) {
                                                arrayList2.add(bVar6);
                                            }
                                        }
                                    }
                                    a4 = arrayList2;
                                }
                                if (a4.size() == 0) {
                                    bVar4.d("existed");
                                    bVar4.a(com.mbridge.msdk.foundation.b.c.c);
                                }
                            }
                            if (a4.size() > 0 && ((a4 = bVar3.a(a4, bVar4)) == null || a4.size() == 0)) {
                                bVar4.d("not ready");
                                bVar4.a(com.mbridge.msdk.foundation.b.c.c);
                            }
                            if (a4.size() > 0 && ((a4 = bVar3.b(a4, bVar4)) == null || a4.size() == 0)) {
                                bVar4.d("had in cache");
                                bVar4.a(com.mbridge.msdk.foundation.b.c.c);
                            }
                            if (a4 == null || a4.size() <= 0) {
                                jSONObject = a3;
                                bVar2 = a2;
                                arrayList = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                double optDouble = a3.optDouble("t_disc", 0.8d);
                                double optDouble2 = a3.optDouble("u_disc", 0.95d);
                                double optDouble3 = a3.optDouble("max_ecppv_diff", 0.0d);
                                int optInt2 = a3.optInt("time_interval", 1800);
                                int size = a4.size();
                                double d2 = 0.0d;
                                com.mbridge.msdk.newreward.function.d.a.b bVar7 = null;
                                int i7 = 0;
                                while (i7 < size) {
                                    com.mbridge.msdk.newreward.function.d.a.b bVar8 = a4.get(i7);
                                    if (bVar8 != null) {
                                        bVar2 = a2;
                                        i3 = size;
                                        jSONObject2 = a3;
                                        try {
                                            double pow = Math.pow(optDouble2, bVar8.r()) * bVar8.q() * Math.pow(optDouble, (System.currentTimeMillis() - bVar8.G()) / (optInt2 * 1000.0d));
                                            arrayList3.add(new a.C0311a(pow, bVar8));
                                            if (pow >= d - optDouble3 && pow > d2) {
                                                d2 = pow;
                                                bVar7 = bVar8;
                                            }
                                        } catch (Exception unused2) {
                                            bVar3 = bVar2;
                                            bVar3.d("getHighestCampaigns exception");
                                            bVar3.a(com.mbridge.msdk.foundation.b.c.c);
                                            return bVar3;
                                        }
                                    } else {
                                        i3 = size;
                                        jSONObject2 = a3;
                                        bVar2 = a2;
                                    }
                                    i7++;
                                    a3 = jSONObject2;
                                    size = i3;
                                    a2 = bVar2;
                                }
                                jSONObject = a3;
                                bVar2 = a2;
                                if (bVar7 != null) {
                                    bVar4.a(bVar7);
                                    bVar4.a(com.mbridge.msdk.foundation.b.c.d);
                                } else {
                                    bVar4.d("no match campaign");
                                    bVar4.a(com.mbridge.msdk.foundation.b.c.c);
                                }
                                arrayList = arrayList3;
                            }
                            a(bVar, str2, bVar4, arrayList, jSONObject, eVar, i);
                        }
                        return bVar4;
                    }
                    com.mbridge.msdk.newreward.function.a.b bVar9 = a2;
                    bVar9.d("no cache");
                    bVar9.a(com.mbridge.msdk.foundation.b.c.c);
                    a(bVar, str2, bVar9, null, a3, eVar, 2);
                    bVar3 = bVar9;
                } else {
                    com.mbridge.msdk.newreward.function.a.b bVar10 = a2;
                    bVar10.d("max cache num error");
                    bVar10.a(com.mbridge.msdk.foundation.b.c.c);
                    bVar3 = bVar10;
                }
            } else {
                com.mbridge.msdk.newreward.function.a.b bVar11 = a2;
                bVar11.d("setting config not mapping");
                bVar11.a(com.mbridge.msdk.foundation.b.c.c);
                bVar3 = bVar11;
            }
        } catch (Exception unused3) {
        }
        return bVar3;
    }

    private List<com.mbridge.msdk.newreward.function.d.a.b> a(List<com.mbridge.msdk.newreward.function.d.a.b> list, com.mbridge.msdk.newreward.function.a.b bVar) {
        List<com.mbridge.msdk.newreward.function.d.a.a> s;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.mbridge.msdk.newreward.function.d.a.b bVar2 = list.get(i);
            if (bVar2 != null && (s = bVar2.s()) != null && s.size() != 0) {
                int i2 = 0;
                boolean z = false;
                while (true) {
                    if (i2 >= s.size()) {
                        break;
                    }
                    com.mbridge.msdk.newreward.function.d.a.a aVar = s.get(i2);
                    boolean y = aVar.h().y();
                    if (y) {
                        i2++;
                        z = y;
                    } else {
                        bVar.b(bVar2.d());
                        com.mbridge.msdk.newreward.function.a.c cVar = this.c;
                        if (cVar != null) {
                            cVar.a(bVar2.e(), bVar2.d(), 2, aVar.h().q());
                        }
                        z = y;
                    }
                }
                if (z) {
                    arrayList.add(bVar2);
                }
            }
        }
        return arrayList;
    }

    public final boolean a(String str) {
        JSONObject a2;
        try {
            com.mbridge.msdk.newreward.function.a.c cVar = this.c;
            if (cVar != null && (a2 = cVar.a(cVar.b(str))) != null) {
                return a2.optInt("c_cb", 0) == 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public final void a(com.mbridge.msdk.foundation.same.report.d.b bVar, String str, com.mbridge.msdk.newreward.function.a.b bVar2, List<a.C0311a> list, JSONObject jSONObject, e eVar, int i) {
        String str2;
        try {
            d dVar = new d();
            if (i == 1) {
                str2 = "cb";
            } else if (i == 2) {
                str2 = "candidate";
            } else if (i != 3) {
                str2 = "unknown";
            } else {
                str2 = "track";
            }
            dVar.a("scene", str2);
            com.mbridge.msdk.newreward.function.a.c cVar = this.c;
            if (cVar != null) {
                double d = cVar.d(str);
                if (d >= 0.0d) {
                    dVar.a("bp", x.b(d + ""));
                }
                dVar.a("cb_state", a(str) ? MRAIDPresenter.OPEN : "close");
                try {
                    com.mbridge.msdk.newreward.function.a.c cVar2 = this.c;
                    JSONObject a2 = cVar2.a(cVar2.b(str));
                    if (a2 != null) {
                        dVar.a("config", a2.toString());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (bVar2 != null) {
                if (bVar2.h() == com.mbridge.msdk.foundation.b.c.d) {
                    dVar.a(DbParams.KEY_CHANNEL_RESULT, 1);
                } else {
                    dVar.a(DbParams.KEY_CHANNEL_RESULT, 2);
                    dVar.a("reason", bVar2.b());
                }
                dVar.a("acr", bVar2.c());
                dVar.a("her", bVar2.e());
                dVar.a("nrr", bVar2.d());
                dVar.a("cer", bVar2.f());
            } else {
                dVar.a(DbParams.KEY_CHANNEL_RESULT, 2);
                dVar.a("reason", "candidate result is null");
            }
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    com.mbridge.msdk.newreward.function.d.a.b a3 = list.get(i2).a();
                    if (a3 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ecppv", x.b(a3.q() + ""));
                        jSONObject2.put("showCount", a3.r());
                        jSONObject2.put("intervalTime", System.currentTimeMillis() - a3.G());
                        jSONArray.put(jSONObject2);
                    }
                }
                dVar.a("data", jSONArray.toString());
            }
            if (bVar != null) {
                bVar.a("m_candidate_data");
                bVar.k("m_candidate_data");
                bVar.a("m_candidate_data", dVar);
                if (bVar2 != null && bVar2.a() != null && eVar != null) {
                    bVar.b(eVar.v().a());
                }
            }
            c cVar3 = this.b;
            cVar3.a(eVar, com.mbridge.msdk.newreward.function.c.e.METRICS_KEY_M_CANDIDATE_DATE, cVar3.a("metrics_data", dVar));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
