package com.mbridge.msdk.newreward.function.g;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.c.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.h.e;
import com.mbridge.msdk.foundation.same.net.h.f;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.j;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.CustomInfoManager;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public final class d extends a {
    private final int c;
    private final String d;
    private final String e;
    private final boolean f;
    private final String g;
    private int h;
    private final Map<String, String> a = new HashMap();
    private boolean i = false;
    private final Context b = com.mbridge.msdk.foundation.controller.c.m().c();

    public d(int i, String str, String str2, boolean z, String str3) {
        this.c = i;
        this.d = str;
        this.e = str2;
        this.f = z;
        this.g = str3;
    }

    public final void a(boolean z) {
        this.i = z;
    }

    public final int b() {
        return this.c;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.g;
    }

    public final Map<String, String> f() {
        int i;
        int i2;
        int i3;
        Map<String, String> a = a();
        if (a != null) {
            this.a.putAll(a);
        }
        e eVar = new e(this.a);
        if (com.mbridge.msdk.f.b.a()) {
            eVar.a("gp_version", j.c(this.b));
        }
        String str = "1";
        eVar.a("version_flag", "1");
        int i4 = 1;
        if (com.mbridge.msdk.f.b.a()) {
            com.mbridge.msdk.foundation.controller.authoritycontroller.c.c(true);
        }
        eVar.a("misk_spt", String.valueOf(ai.a()));
        String c = ai.c();
        if (!TextUtils.isEmpty(c)) {
            eVar.a("misk_spt_det", c);
        }
        String str2 = this.e;
        if (str2 != null) {
            CustomInfoManager customInfoManager = CustomInfoManager.getInstance();
            if (this.f) {
                i3 = 7;
            } else {
                i3 = 8;
            }
            String customInfoByUnitId = customInfoManager.getCustomInfoByUnitId(str2, i3);
            if (!TextUtils.isEmpty(customInfoByUnitId)) {
                eVar.a("ch_info", customInfoByUnitId);
            }
            k d = h.a().d(com.mbridge.msdk.foundation.controller.c.m().k(), str2);
            if (d != null && !TextUtils.isEmpty(d.a())) {
                eVar.a("u_stid", d.a());
            }
        }
        String a2 = com.mbridge.msdk.foundation.same.a.d.a(this.e, "reward");
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "unit_id", this.e);
        if (!TextUtils.isEmpty(this.d)) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, MBridgeConstans.PLACEMENT_ID, this.d);
        }
        com.mbridge.msdk.videocommon.d.c a3 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), this.e);
        if (a3 != null) {
            i = a3.t();
            i2 = a3.u();
        } else {
            i = 0;
            i2 = 0;
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ad_num", String.valueOf(i));
        if (this.c != 287) {
            i4 = i2;
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "tnum", String.valueOf(i4));
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "only_impression", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ping_mode", "1");
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, e.d, a2);
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
        String str3 = e.f;
        String str4 = MBridgeGlobalCommon.SESSION_ID;
        if (str4 == null) {
            str4 = "";
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, str3, str4);
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ad_type", String.valueOf(this.c));
        if (!TextUtils.isEmpty(this.g)) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, BidResponsed.KEY_TOKEN, this.g);
        }
        if (this.c == 287) {
            int i5 = this.h;
            if (i5 != com.mbridge.msdk.foundation.same.a.H && i5 != com.mbridge.msdk.foundation.same.a.G) {
                com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ivrwd", MBridgeConstans.ENDCARD_URL_TYPE_PL);
            } else {
                com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "ivrwd", "1");
            }
        }
        if (a3 != null && !TextUtils.isEmpty(a3.k())) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "u_stid", a3.k());
        }
        com.mbridge.msdk.videocommon.d.a b = com.mbridge.msdk.videocommon.d.b.a().b();
        if (b != null && !TextUtils.isEmpty(b.b())) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "r_stid", b.b());
        }
        if (!this.i) {
            str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "rw_plus", str);
        String d2 = ai.d(this.e);
        if (!TextUtils.isEmpty(d2)) {
            com.mbridge.msdk.foundation.same.net.g.b.a(eVar, "j", d2);
        }
        f.a(eVar, this.b);
        f.a(eVar);
        f.c(eVar);
        f.e(eVar);
        f.f(eVar);
        return eVar.a();
    }

    public final void a(int i) {
        this.h = i;
    }

    public final void b(String str) {
        if (TextUtils.isEmpty(str) || !com.mbridge.msdk.f.b.a()) {
            return;
        }
        this.a.put("install_ids", str);
    }

    public final void c(String str) {
        if (!TextUtils.isEmpty(str) && com.mbridge.msdk.f.b.a() && com.mbridge.msdk.f.b.a()) {
            this.a.put("ttc_ids", str);
        }
    }

    public final void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put(e.f, str);
    }

    public final void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, str);
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.put(e.e, str);
    }

    public final void b(int i) {
        this.a.put("offset", String.valueOf(i));
    }

    public final void c(int i) {
        this.a.put("req_type", String.valueOf(i));
    }
}
