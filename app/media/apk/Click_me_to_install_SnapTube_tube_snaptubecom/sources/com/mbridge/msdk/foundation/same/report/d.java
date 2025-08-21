package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.z;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
/* loaded from: classes3.dex */
public final class d implements c {
    @Override // com.mbridge.msdk.foundation.same.report.c
    public final com.mbridge.msdk.foundation.same.net.h.e a(b bVar) throws Exception {
        if (bVar == null) {
            return null;
        }
        Context c = bVar.c() == null ? com.mbridge.msdk.foundation.controller.c.m().c() : bVar.c();
        String k = bVar.k();
        String b = bVar.b();
        String g = bVar.g();
        try {
            String a = a(a(bVar, c, b, k));
            bVar.a(a);
            if (TextUtils.isEmpty(a)) {
                if (MBridgeConstans.DEBUG) {
                    ad.b("CommonReport", "decorate report data is null");
                }
                return null;
            }
            com.mbridge.msdk.foundation.same.net.h.e a2 = q.a(c);
            a2.a("data", URLEncoder.encode(a, "utf-8"));
            if (TextUtils.isEmpty(b)) {
                b = com.mbridge.msdk.foundation.controller.c.m().k();
            }
            a2.a("app_id", b);
            a2.a("m_sdk", "msdk");
            a2.a("r_stid", g);
            if (!TextUtils.isEmpty(k)) {
                a2.a("unit_id", k);
            }
            return a2;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                ad.b("CommonReport", "decorate report data error: " + e.getMessage());
            }
            return null;
        }
    }

    private Map<String, String> a(b bVar, Context context, String str, String str2) {
        if (bVar == null) {
            return null;
        }
        Map<String, String> f = bVar.f();
        if (f == null) {
            f = new HashMap<>();
        }
        if (!TextUtils.isEmpty(bVar.a())) {
            f.put("adtp", bVar.a());
        }
        if (!TextUtils.isEmpty(str2)) {
            f.put("unit_id", str2);
            String str3 = com.mbridge.msdk.foundation.controller.a.b.get(str2);
            if (TextUtils.isEmpty(str)) {
                str = com.mbridge.msdk.foundation.controller.c.m().k();
            }
            com.mbridge.msdk.c.k d = com.mbridge.msdk.c.h.a().d(str, str2);
            if (d != null && !TextUtils.isEmpty(d.s())) {
                f.put("us_rid", d.s());
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            }
            f.put("u_stid", str3);
        }
        com.mbridge.msdk.c.g b = com.mbridge.msdk.c.h.a().b(str);
        if (b == null) {
            com.mbridge.msdk.c.h.a();
            b = com.mbridge.msdk.c.i.a();
        }
        if (!TextUtils.isEmpty(b.am())) {
            f.put("as_rid", b.am());
        }
        try {
            String h = bVar.h();
            String N = b.N();
            JSONArray M = b.M();
            if (M != null) {
                int i = 0;
                while (true) {
                    if (i >= M.length()) {
                        break;
                    } else if (h.equals(M.getString(i))) {
                        N = "1.0";
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (!TextUtils.isEmpty(N)) {
                f.put("log_rate", N);
            } else {
                f.put("log_rate", "-1");
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        String h2 = bVar.h();
        if (!TextUtils.isEmpty(h2)) {
            f.put("key", h2);
        }
        if (context != null) {
            f.put("network_type", String.valueOf(z.l(context)));
            f.put("network_available", String.valueOf(ai.l(context)));
        }
        if (bVar.n()) {
            f.put(IntentUtil.DURATION, String.valueOf(bVar.e()));
        }
        return f;
    }

    private String a(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            if (map.containsKey(CampaignEx.JSON_KEY_CAMPAIGN_UNITID) && map.containsKey("unit_id")) {
                map.remove(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            }
            StringBuilder sb = new StringBuilder();
            try {
                int i = 0;
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = map.get(str);
                        if (i == 0) {
                            sb.append(str);
                            sb.append("=");
                            if (str2 == null) {
                                str2 = "";
                            }
                            sb.append(str2);
                        } else {
                            sb.append("&");
                            sb.append(str);
                            sb.append("=");
                            if (str2 == null) {
                                str2 = "";
                            }
                            sb.append(str2);
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    ad.b("CommonReport", e.getMessage());
                }
                sb = null;
            }
            if (sb != null && sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }
}
