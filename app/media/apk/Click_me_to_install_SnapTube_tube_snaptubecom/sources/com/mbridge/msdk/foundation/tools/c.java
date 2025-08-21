package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.ads.mraid.SnapAdConstants;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class c {
    public int a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String j;
    public String k;
    public int m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public String f300o;
    public String p;
    public String r;
    public String s;
    public String t;
    public String v;
    public String q = "android";
    public String i = z.m();
    public String u = z.v();
    public String l = e.c();

    public c(Context context) {
        int l = z.l(context);
        this.n = String.valueOf(l);
        this.f300o = z.a(context, l);
        this.j = z.f(context);
        this.e = com.mbridge.msdk.foundation.controller.c.m().b();
        this.d = com.mbridge.msdk.foundation.controller.c.m().k();
        this.t = String.valueOf(ai.f(context));
        this.s = String.valueOf(ai.e(context));
        this.r = String.valueOf(ai.d(context));
        this.v = com.mbridge.msdk.foundation.controller.c.m().i().toString();
        this.g = z.w();
        this.m = ai.a();
        if (context.getResources().getConfiguration().orientation == 2) {
            this.p = SnapAdConstants.VALUE_ORI_LANDSCAPE;
        } else {
            this.p = SnapAdConstants.VALUE_ORI_PORTRAIT;
        }
        this.f = com.mbridge.msdk.foundation.same.a.U;
        this.h = com.mbridge.msdk.foundation.same.a.g;
        this.k = z.n();
        this.c = e.d();
        this.a = e.a();
        this.b = com.mbridge.msdk.foundation.controller.authoritycontroller.b.b() ? 1 : 0;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("device", this.i);
                jSONObject.put("system_version", this.u);
                jSONObject.put("network_type", this.n);
                jSONObject.put("network_type_str", this.f300o);
                jSONObject.put("device_ua", this.j);
                jSONObject.put("has_wx", z.u(com.mbridge.msdk.foundation.controller.c.m().c()));
                jSONObject.put("integrated_wx", z.y());
                jSONObject.put("opensdk_ver", z.t() + "");
                jSONObject.put("wx_api_ver", z.c(com.mbridge.msdk.foundation.controller.c.m().h()) + "");
                jSONObject.put(GuardianManager.BRAND, this.g);
                jSONObject.put("mnc", z.k(com.mbridge.msdk.foundation.controller.c.m().c()));
                jSONObject.put("mcc", z.j(com.mbridge.msdk.foundation.controller.c.m().c()));
                jSONObject.put("adid_limit", this.a);
                jSONObject.put("adid_limit_dev", this.b);
            }
            jSONObject.put("plantform", this.q);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.l);
                jSONObject.put("az_aid_info", this.c);
            }
            jSONObject.put("appkey", this.e);
            jSONObject.put(RemoteConfigConstants$RequestFieldKey.APP_ID, this.d);
            jSONObject.put("screen_width", this.t);
            jSONObject.put("screen_height", this.s);
            jSONObject.put("orientation", this.p);
            jSONObject.put("scale", this.r);
            jSONObject.put("b", this.f);
            jSONObject.put(com.snaptube.player_guide.c.a, this.h);
            jSONObject.put("web_env", this.v);
            jSONObject.put(com.snaptube.player_guide.f.c, this.k);
            jSONObject.put("misk_spt", this.m);
            if (z.q() != 0) {
                jSONObject.put("tun", z.q());
            }
            String str = com.mbridge.msdk.foundation.same.net.h.e.c;
            jSONObject.put(str, com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().f() + "");
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("adid_limit", this.a);
                jSONObject2.put("adid_limit_dev", this.b);
                jSONObject.put("dvi", x.b(jSONObject2.toString()));
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.a()) {
                jSONObject.put("dev_source", MBridgeConstans.API_REUQEST_CATEGORY_APP);
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
