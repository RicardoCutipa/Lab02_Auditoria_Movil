package com.mbridge.msdk.foundation.same.net.h;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.i;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ag;
import com.mbridge.msdk.foundation.tools.z;
import com.snaptube.ad.guardian.GuardianManager;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes3.dex */
public final class f {
    public static void a(e eVar) {
        eVar.a("api_version", com.mbridge.msdk.foundation.same.a.d);
    }

    public static void b(e eVar) {
        try {
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.U)) {
                com.mbridge.msdk.foundation.same.a.U = com.mbridge.msdk.foundation.a.a.a.a().a("b");
            }
            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.U)) {
                eVar.a("b", com.mbridge.msdk.foundation.same.a.U);
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                com.mbridge.msdk.foundation.same.a.g = com.mbridge.msdk.foundation.a.a.a.a().a(com.snaptube.player_guide.c.a);
            }
            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                eVar.a(com.snaptube.player_guide.c.a, com.mbridge.msdk.foundation.same.a.g);
            }
        } catch (Exception e) {
            ad.b("CommonRequestParamsForAdd", e.getMessage());
        }
    }

    public static void c(e eVar) {
        eVar.a("dyview_type", com.mbridge.msdk.foundation.same.a.w);
    }

    public static void d(e eVar) {
        String str;
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            eVar.a("withGP", z.u() + "");
            eVar.a("has_wx", z.u(com.mbridge.msdk.foundation.controller.c.m().c()) + "");
            eVar.a("integrated_wx", z.y() + "");
            eVar.a("opensdk_ver", z.t() + "");
            eVar.a("wx_api_ver", z.c(com.mbridge.msdk.foundation.controller.c.m().h()) + "");
            eVar.a("mnc", z.k(com.mbridge.msdk.foundation.controller.c.m().c()));
            eVar.a("mcc", z.j(com.mbridge.msdk.foundation.controller.c.m().c()));
            String i = z.i();
            if (!TextUtils.isEmpty(i)) {
                eVar.a("hardware", i);
            }
            eVar.a("adid_limit", com.mbridge.msdk.foundation.tools.e.a() + "");
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.b()) {
                str = "1";
            } else {
                str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            eVar.a("adid_limit_dev", str);
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_OTHER)) {
            eVar.a(e.g, z.n());
        }
        g.b(eVar);
        a(eVar, false);
        g(eVar);
        b(eVar);
        h(eVar);
        i(eVar);
    }

    public static void e(e eVar) {
        if (z.q() == 0) {
            return;
        }
        eVar.a("tun", z.q() + "");
    }

    public static void f(e eVar) {
        if (eVar != null) {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                eVar.a(GuardianManager.MODEL);
                eVar.a(GuardianManager.BRAND);
                eVar.a("screen_size");
                eVar.a("sub_ip");
                eVar.a("network_type");
                eVar.a("useragent");
                eVar.a("ua");
                eVar.a("language");
                eVar.a("network_str");
                eVar.a("os_version");
                eVar.a("country_code");
                eVar.a("cronet_env");
                eVar.a("adid_limit");
                eVar.a("adid_limit_dev");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_OTHER)) {
                eVar.a(e.a);
                eVar.a(e.b);
                eVar.a("power_rate");
                eVar.a("charging");
                eVar.a("timezone");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                eVar.a("gaid");
                eVar.a("gaid2");
                eVar.a("az_aid_info");
            }
            g.c(eVar);
        }
    }

    private static void g(e eVar) {
        int s = z.s();
        if (s != -1) {
            eVar.a("unknown_source", s + "");
        }
    }

    private static void h(e eVar) {
        String e = com.mbridge.msdk.foundation.tools.e.e();
        if (!TextUtils.isEmpty(e)) {
            eVar.a("az_aid_info", e);
        }
    }

    private static void i(e eVar) {
        String str = com.mbridge.msdk.f.c.a;
        if (!TextUtils.isEmpty(str)) {
            eVar.a("cronet_env", str);
        }
    }

    public static void a(e eVar, Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            eVar.a("withGP", z.u() + "");
            eVar.a("has_wx", z.u(context) + "");
            eVar.a("integrated_wx", z.y() + "");
            eVar.a("opensdk_ver", z.t() + "");
            eVar.a("wx_api_ver", z.c(com.mbridge.msdk.foundation.controller.c.m().h()) + "");
            eVar.a("mnc", z.k(com.mbridge.msdk.foundation.controller.c.m().c()));
            eVar.a("mcc", z.j(com.mbridge.msdk.foundation.controller.c.m().c()));
            String i = z.i();
            if (!TextUtils.isEmpty(i)) {
                eVar.a("hardware", i);
            }
            com.mbridge.msdk.foundation.controller.authoritycontroller.c.j();
            if (com.mbridge.msdk.foundation.a.a.a.a().a(MBridgeConstans.AUTHORITY_DNT, 0) == 1) {
                eVar.a(PubnativeRequest.Parameters.NO_USER_ID, "1");
            }
            String str = e.c;
            eVar.a(str, com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().f() + "");
            eVar.a("adid_limit", com.mbridge.msdk.foundation.tools.e.a() + "");
            eVar.a("adid_limit_dev", com.mbridge.msdk.foundation.controller.authoritycontroller.b.b() ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_OTHER)) {
            String str2 = e.a;
            eVar.a(str2, ag.b() + "");
            String str3 = e.b;
            eVar.a(str3, ag.a() + "");
            eVar.a(e.g, z.n());
        }
        eVar.a("pkg_source", z.a(z.e(context), context));
        if (com.mbridge.msdk.foundation.controller.c.m().i() != null) {
            eVar.a("web_env", com.mbridge.msdk.foundation.controller.c.m().i().toString());
        }
        eVar.a("http_req", MBridgeConstans.API_REUQEST_CATEGORY_APP);
        g.a(eVar, context);
        a(eVar, true);
        g(eVar);
        b(eVar);
        com.mbridge.msdk.c.g b = com.mbridge.msdk.c.h.a().b(com.mbridge.msdk.foundation.controller.c.m().k());
        if (b == null) {
            com.mbridge.msdk.c.h.a();
            b = i.a();
        }
        if (b.I() == 1) {
            eVar.a("gdpr_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().g() + "");
        } else if (b.aG()) {
            eVar.a("gdpr_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().g() + "");
        }
        String i2 = com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().i();
        if (!TextUtils.isEmpty(i2)) {
            eVar.a("tc_string", i2);
        }
        h(eVar);
        i(eVar);
        g.a(eVar);
    }

    private static void a(e eVar, boolean z) {
        com.mbridge.msdk.c.g b = com.mbridge.msdk.c.h.a().b(com.mbridge.msdk.foundation.controller.c.m().k());
        Context c = com.mbridge.msdk.foundation.controller.c.m().c();
        if (b != null) {
            if (!TextUtils.isEmpty(b.a()) && z) {
                eVar.a("a_stid", b.a());
            }
            try {
                g.a(eVar, c, z, b);
            } catch (Exception e) {
                ad.b("CommonRequestParamsForAdd", e.getMessage());
            }
        }
    }
}
