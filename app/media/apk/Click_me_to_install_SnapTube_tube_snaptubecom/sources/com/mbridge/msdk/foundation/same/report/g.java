package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.z;
import com.snaptube.ad.guardian.GuardianManager;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class g {
    private static final String a = "g";

    public static JSONObject a() {
        return a.a();
    }

    public static com.mbridge.msdk.e.f b() {
        return new com.mbridge.msdk.e.f() { // from class: com.mbridge.msdk.foundation.same.report.g.1
            @Override // com.mbridge.msdk.e.f
            public final boolean a(com.mbridge.msdk.e.e eVar) throws Exception {
                return g.a(eVar);
            }
        };
    }

    public static com.mbridge.msdk.e.h c() {
        return new com.mbridge.msdk.e.h() { // from class: com.mbridge.msdk.foundation.same.report.g.2
            @Override // com.mbridge.msdk.e.h
            public final JSONObject a(com.mbridge.msdk.e.e eVar) {
                String str = "";
                if (eVar == null) {
                    return null;
                }
                JSONObject d = eVar.d();
                if (d == null) {
                    d = new JSONObject();
                }
                try {
                    d.put("key", eVar.a());
                    Context c = com.mbridge.msdk.foundation.controller.c.m().c();
                    int l = z.l(c);
                    if (!d.has("network_type")) {
                        d.put("network_type", l);
                        d.put("network_str", z.a(c, l));
                    }
                    if (!d.has("st")) {
                        d.put("st", System.currentTimeMillis());
                    }
                    String optString = d.optString("unit_id", "");
                    if (!TextUtils.isEmpty(optString)) {
                        String str2 = com.mbridge.msdk.foundation.controller.a.b.get(optString);
                        if (str2 != null) {
                            str = str2;
                        }
                        d.put("u_stid", str);
                    }
                    if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.U) && !d.has("b")) {
                        d.put("b", com.mbridge.msdk.foundation.same.a.U);
                    }
                    if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g) && !d.has(com.snaptube.player_guide.c.a)) {
                        d.put(com.snaptube.player_guide.c.a, com.mbridge.msdk.foundation.same.a.g);
                    }
                } catch (Exception e) {
                    ad.b(g.a, e.getMessage());
                }
                return d;
            }
        };
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            jSONObject.remove(GuardianManager.MODEL);
            jSONObject.remove(GuardianManager.BRAND);
            jSONObject.remove("screen_size");
            jSONObject.remove("sub_ip");
            jSONObject.remove("network_type");
            jSONObject.remove("useragent");
            jSONObject.remove("ua");
            jSONObject.remove("language");
            jSONObject.remove("network_str");
            jSONObject.remove("mnc");
            jSONObject.remove("mcc");
            jSONObject.remove("os_version");
            jSONObject.remove("gp_version");
            jSONObject.remove("country_code");
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_OTHER)) {
            jSONObject.remove(com.mbridge.msdk.foundation.same.net.h.e.a);
            jSONObject.remove(com.mbridge.msdk.foundation.same.net.h.e.b);
            jSONObject.remove("power_rate");
            jSONObject.remove("charging");
            jSONObject.remove("timezone");
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return;
        }
        jSONObject.remove("gaid");
        jSONObject.remove("gaid2");
        jSONObject.remove("oaid");
        jSONObject.remove("az_aid_info");
    }

    public static /* synthetic */ boolean a(com.mbridge.msdk.e.e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.a())) {
            return false;
        }
        String a2 = eVar.a();
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        com.mbridge.msdk.c.g b = com.mbridge.msdk.c.h.a().b(com.mbridge.msdk.foundation.controller.c.m().k());
        if (b == null) {
            return true;
        }
        return f.a(b, a2);
    }
}
