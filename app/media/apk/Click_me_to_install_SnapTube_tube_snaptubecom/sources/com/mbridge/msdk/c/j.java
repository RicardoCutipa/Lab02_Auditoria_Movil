package com.mbridge.msdk.c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.vungle.ads.internal.signals.SignalManager;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class j {
    private static final String a = "j";

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final Context context, final String str, final String str2) {
        String[] split;
        if (!com.mbridge.msdk.foundation.same.net.g.d.f().a()) {
            try {
                if (com.mbridge.msdk.foundation.same.net.g.d.f().q) {
                    return;
                }
                com.mbridge.msdk.foundation.same.net.g.d.f().q = true;
                if (System.currentTimeMillis() >= com.mbridge.msdk.foundation.a.a.a.a().b("mkey_spare_host_ts").longValue() + SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                    String a2 = com.mbridge.msdk.foundation.a.a.a.a().a("mkey_spare_host");
                    if (!TextUtils.isEmpty(a2)) {
                        for (String str3 : a2.split("\n")) {
                            if (!TextUtils.isEmpty(str3.trim()) && !com.mbridge.msdk.foundation.same.net.g.d.f().t.contains(str3.trim())) {
                                com.mbridge.msdk.foundation.same.net.g.d.f().t.add(str3.trim());
                                com.mbridge.msdk.foundation.same.net.g.d.f().w.add(str3.trim());
                            }
                        }
                        b(context, str, str2);
                        return;
                    }
                }
                new com.mbridge.msdk.foundation.same.net.h.c(context.getApplicationContext()).get(0, com.mbridge.msdk.foundation.same.net.g.d.f().b, new com.mbridge.msdk.foundation.same.net.h.e(), new com.mbridge.msdk.foundation.same.net.c.a() { // from class: com.mbridge.msdk.c.j.2
                    @Override // com.mbridge.msdk.foundation.same.net.c.a
                    public final void a(String str4) {
                        com.mbridge.msdk.foundation.same.net.g.d.f().q = false;
                        String str5 = j.a;
                        ad.a(str5, "fetch CNDSettingHost failed, errorCode = " + str4);
                    }

                    @Override // com.mbridge.msdk.foundation.same.net.c.a
                    public final void b(String str4) {
                        String[] split2;
                        ad.a(j.a, "fetch CNDSettingHost success, content = " + str4);
                        if (!TextUtils.isEmpty(str4)) {
                            com.mbridge.msdk.foundation.a.a.a.a().a("mkey_spare_host_ts", System.currentTimeMillis());
                            com.mbridge.msdk.foundation.a.a.a.a().a("mkey_spare_host", str4);
                            for (String str5 : str4.split("\n")) {
                                if (!TextUtils.isEmpty(str5.trim()) && !com.mbridge.msdk.foundation.same.net.g.d.f().t.contains(str5.trim())) {
                                    com.mbridge.msdk.foundation.same.net.g.d.f().t.add(str5.trim());
                                    com.mbridge.msdk.foundation.same.net.g.d.f().w.add(str5.trim());
                                }
                            }
                            j.this.b(context, str, str2);
                        }
                    }
                });
                return;
            } catch (Throwable th) {
                com.mbridge.msdk.foundation.same.net.g.d.f().q = false;
                ad.b(a, th.getMessage());
                return;
            }
        }
        a(context, str, str2);
    }

    public final void a(final Context context, final String str, final String str2) {
        if (context == null) {
            return;
        }
        com.mbridge.msdk.foundation.same.net.h.e eVar = new com.mbridge.msdk.foundation.same.net.h.e();
        eVar.a("app_id", str);
        eVar.a("sign", SameMD5.getMD5(str + str2));
        try {
            String ax = h.a().a(str).ax();
            if (TextUtils.isEmpty(ax)) {
                ax = "";
            }
            eVar.a("vtag", ax);
        } catch (Throwable th) {
            ad.b(a, th.getMessage());
        }
        if (com.mbridge.msdk.foundation.same.net.g.d.f().q) {
            eVar.a("st_net", com.mbridge.msdk.foundation.same.net.g.d.f().s + "");
        }
        com.mbridge.msdk.foundation.same.net.h.d dVar = new com.mbridge.msdk.foundation.same.net.h.d() { // from class: com.mbridge.msdk.c.j.1
            @Override // com.mbridge.msdk.foundation.same.net.h.d
            public final void a(JSONObject jSONObject) {
                try {
                    j.this.a(1, 0, "");
                } catch (Throwable th2) {
                    ad.b(j.a, th2.getMessage());
                }
                try {
                    if (ai.a(jSONObject)) {
                        if (jSONObject.optInt("vtag_status", 0) == 1) {
                            String g = h.a().g(str);
                            if (!TextUtils.isEmpty(g)) {
                                try {
                                    jSONObject = h.a().a(new JSONObject(g), jSONObject);
                                } catch (Exception e) {
                                    ad.b(j.a, e.getMessage());
                                }
                            }
                        }
                        jSONObject.put("current_time", System.currentTimeMillis());
                        if (com.mbridge.msdk.foundation.same.net.g.d.f().r) {
                            if (TextUtils.isEmpty(jSONObject.optString("hst_st_t"))) {
                                jSONObject.put("hst_st_t", com.mbridge.msdk.foundation.same.net.g.d.f().l);
                            }
                        } else if (TextUtils.isEmpty(jSONObject.optString("hst_st"))) {
                            jSONObject.put("hst_st", com.mbridge.msdk.foundation.same.net.g.d.f().h);
                        }
                        h.a().g(str, jSONObject.toString());
                        com.mbridge.msdk.foundation.same.net.g.d.f().e();
                        try {
                            if (!TextUtils.isEmpty(jSONObject.optString("mraid_js"))) {
                                com.mbridge.msdk.c.b.a.a().a(context, jSONObject.optString("mraid_js"));
                            }
                        } catch (Exception e2) {
                            ad.b(j.a, e2.getMessage());
                        }
                        if (!TextUtils.isEmpty(jSONObject.optString("web_env_url"))) {
                            com.mbridge.msdk.c.b.b.a().a(context, jSONObject.optString("web_env_url"));
                        }
                        j.a(j.this, context, str);
                    } else {
                        h.a().f(str);
                    }
                    j.a(j.this);
                } catch (Exception e3) {
                    ad.b(j.a, e3.getMessage());
                }
            }

            @Override // com.mbridge.msdk.foundation.same.net.h.d
            public final void a(String str3) {
                try {
                    j.this.a(2, 0, str3);
                } catch (Throwable th2) {
                    ad.b(j.a, th2.getMessage());
                }
                if (!com.mbridge.msdk.foundation.same.net.g.d.f().r) {
                    com.mbridge.msdk.foundation.same.net.g.d.f().u++;
                } else {
                    com.mbridge.msdk.foundation.same.net.g.d.f().v++;
                }
                j.this.b(context, str, str2);
                j.a(j.this);
                ad.b(j.a, "get app setting error" + str3);
            }
        };
        com.mbridge.msdk.c.a.c cVar = new com.mbridge.msdk.c.a.c(context);
        String str3 = com.mbridge.msdk.foundation.same.net.g.d.f().G;
        try {
            if (com.mbridge.msdk.foundation.same.net.g.d.f().r && com.mbridge.msdk.foundation.same.net.g.d.f().q && com.mbridge.msdk.foundation.same.net.g.d.f().v < com.mbridge.msdk.foundation.same.net.g.d.f().w.size()) {
                String str4 = com.mbridge.msdk.foundation.same.net.g.d.f().w.get(com.mbridge.msdk.foundation.same.net.g.d.f().v);
                if (!TextUtils.isEmpty(str4)) {
                    if (!str4.startsWith("http")) {
                        if (str4.startsWith("https")) {
                        }
                    }
                    str3 = str4 + "/setting";
                }
            }
        } catch (Throwable th2) {
            ad.b(a, th2.getMessage());
        }
        cVar.get(1, str3, eVar, dVar);
        a(3, 0, "");
    }

    private String b() {
        String str = com.mbridge.msdk.foundation.same.net.g.d.f().r ? com.mbridge.msdk.foundation.same.net.g.d.f().H : com.mbridge.msdk.foundation.same.net.g.d.f().G;
        try {
            if (com.mbridge.msdk.foundation.same.net.g.d.f().r && com.mbridge.msdk.foundation.same.net.g.d.f().q && com.mbridge.msdk.foundation.same.net.g.d.f().v < com.mbridge.msdk.foundation.same.net.g.d.f().w.size()) {
                String str2 = com.mbridge.msdk.foundation.same.net.g.d.f().w.get(com.mbridge.msdk.foundation.same.net.g.d.f().v);
                if (TextUtils.isEmpty(str2)) {
                    return str;
                }
                if (!str2.startsWith("http") && !str2.startsWith("https")) {
                    return str;
                }
                return str2 + "/setting";
            }
            return str;
        } catch (Throwable th) {
            ad.b(a, th.getMessage());
            return str;
        }
    }

    public final void a(Context context, final String str, String str2, final String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str = com.mbridge.msdk.foundation.controller.c.m().k();
            str2 = com.mbridge.msdk.foundation.controller.c.m().b();
        }
        if (h.a().e(str3, str) && h.a().a(str, 2, str3)) {
            com.mbridge.msdk.foundation.same.net.h.e eVar = new com.mbridge.msdk.foundation.same.net.h.e();
            String str4 = "[" + str3 + "]";
            eVar.a("unit_ids", str4);
            eVar.a("app_id", str);
            eVar.a("sign", SameMD5.getMD5(str + str2));
            try {
                String t = h.a().c(str, str4).t();
                if (TextUtils.isEmpty(t)) {
                    t = "";
                }
                eVar.a("vtag", t);
            } catch (Throwable th) {
                ad.b(a, th.getMessage());
            }
            new com.mbridge.msdk.c.a.c(context).get(1, com.mbridge.msdk.foundation.same.net.g.d.f().G, eVar, new com.mbridge.msdk.foundation.same.net.h.d() { // from class: com.mbridge.msdk.c.j.3
                @Override // com.mbridge.msdk.foundation.same.net.h.d
                public final void a(JSONObject jSONObject) {
                    try {
                        if (ai.a(jSONObject)) {
                            String optString = jSONObject.optString("vtag", "");
                            String optString2 = jSONObject.optString("rid", "");
                            JSONArray optJSONArray = jSONObject.optJSONArray("unitSetting");
                            if (optJSONArray != null && optJSONArray.length() > 0) {
                                JSONObject optJSONObject = optJSONArray.optJSONObject(0);
                                if (jSONObject.optInt("vtag_status", 0) == 1) {
                                    h.a();
                                    String str5 = str;
                                    String str6 = str3;
                                    String a2 = com.mbridge.msdk.foundation.a.a.a.a().a(str5 + "_" + str6);
                                    if (!TextUtils.isEmpty(a2)) {
                                        try {
                                            optJSONObject = h.a().a(new JSONObject(a2), optJSONObject);
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    }
                                }
                                optJSONObject.put("current_time", System.currentTimeMillis());
                                optJSONObject.put("vtag", optString);
                                optJSONObject.put("rid", optString2);
                                h.a().a(str, str3, optJSONObject.toString());
                            }
                        } else {
                            h.a().h(str, str3);
                        }
                        j.this.a(1, 1, "");
                    } catch (Exception e2) {
                        ad.b(j.a, e2.getMessage());
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.net.h.d
                public final void a(String str5) {
                    j.this.a(2, 1, "");
                }
            });
            a(3, 1, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, String str) {
        String str2;
        try {
            com.mbridge.msdk.foundation.same.report.d.b bVar = new com.mbridge.msdk.foundation.same.report.d.b();
            com.mbridge.msdk.foundation.same.report.d.d dVar = new com.mbridge.msdk.foundation.same.report.d.d();
            dVar.a("key", "2000112");
            dVar.a("st_net", Integer.valueOf(com.mbridge.msdk.foundation.same.net.g.d.f().s));
            dVar.a(DbParams.KEY_CHANNEL_RESULT, Integer.valueOf(i));
            dVar.a("type", Integer.valueOf(i2));
            if (i2 == 0) {
                str2 = b();
            } else {
                str2 = com.mbridge.msdk.foundation.same.net.g.d.f().r ? com.mbridge.msdk.foundation.same.net.g.d.f().H : com.mbridge.msdk.foundation.same.net.g.d.f().G;
            }
            dVar.a("url", str2);
            dVar.a("reason", str);
            bVar.a("2000112", dVar);
            com.mbridge.msdk.foundation.same.report.d.c.a().a("2000112", bVar);
        } catch (Throwable th) {
            ad.b(a, th.getMessage());
        }
    }

    public static /* synthetic */ void a(j jVar, Context context, String str) {
        g b;
        h a2 = h.a();
        if (a2 != null && (b = a2.b(str)) != null) {
            MBridgeConstans.OMID_JS_SERVICE_URL = b.W();
            MBridgeConstans.OMID_JS_H5_URL = b.V();
        }
        com.mbridge.msdk.a.b.a(context);
        com.mbridge.msdk.a.b.b(context);
    }

    public static /* synthetic */ void a(j jVar) {
        try {
            new o(com.mbridge.msdk.foundation.controller.c.m().c()).a();
        } catch (Throwable th) {
            ad.b(a, th.getMessage());
        }
    }
}
