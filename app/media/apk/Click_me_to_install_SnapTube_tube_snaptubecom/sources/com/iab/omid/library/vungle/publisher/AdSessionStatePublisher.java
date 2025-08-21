package com.iab.omid.library.vungle.publisher;

import android.webkit.WebView;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Date;
import o.ai9;
import o.di9;
import o.h8;
import o.ic;
import o.kc;
import o.ll8;
import o.se9;
import o.sg9;
import o.tf9;
import o.vh9;
import o.wf9;
import o.xe9;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public abstract class AdSessionStatePublisher {
    public String a;
    public wf9 b;
    public h8 c;
    public a d;
    public long e;

    /* loaded from: classes2.dex */
    public enum a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher(String str) {
        a();
        this.a = str;
        this.b = new wf9(null);
    }

    public void a() {
        this.e = vh9.b();
        this.d = a.AD_STATE_IDLE;
    }

    public void b(float f) {
        di9.a().c(s(), this.a, f);
    }

    public void c(WebView webView) {
        this.b = new wf9(webView);
    }

    public void d(String str, long j) {
        if (j >= this.e) {
            a aVar = this.d;
            a aVar2 = a.AD_STATE_NOTVISIBLE;
            if (aVar != aVar2) {
                this.d = aVar2;
                di9.a().l(s(), this.a, str);
            }
        }
    }

    public void e(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        sg9.h(jSONObject, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(date.getTime()));
        di9.a().i(s(), jSONObject);
    }

    public void f(h8 h8Var) {
        this.c = h8Var;
    }

    public void g(ic icVar) {
        di9.a().e(s(), this.a, icVar.c());
    }

    public void h(se9 se9Var, kc kcVar) {
        i(se9Var, kcVar, null);
    }

    public void i(se9 se9Var, kc kcVar, JSONObject jSONObject) {
        String o2 = se9Var.o();
        JSONObject jSONObject2 = new JSONObject();
        sg9.h(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        sg9.h(jSONObject2, "adSessionType", kcVar.c());
        sg9.h(jSONObject2, "deviceInfo", tf9.d());
        sg9.h(jSONObject2, "deviceCategory", xe9.a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        sg9.h(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        sg9.h(jSONObject3, "partnerName", kcVar.h().b());
        sg9.h(jSONObject3, "partnerVersion", kcVar.h().c());
        sg9.h(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        sg9.h(jSONObject4, "libraryVersion", "1.5.2-Vungle");
        sg9.h(jSONObject4, RemoteConfigConstants$RequestFieldKey.APP_ID, ai9.c().a().getApplicationContext().getPackageName());
        sg9.h(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (kcVar.d() != null) {
            sg9.h(jSONObject2, "contentUrl", kcVar.d());
        }
        if (kcVar.e() != null) {
            sg9.h(jSONObject2, "customReferenceData", kcVar.e());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (ll8 ll8Var : kcVar.i()) {
            sg9.h(jSONObject5, ll8Var.c(), ll8Var.d());
        }
        di9.a().f(s(), o2, jSONObject2, jSONObject5, jSONObject);
    }

    public void j(JSONObject jSONObject) {
        di9.a().m(s(), this.a, jSONObject);
    }

    public void k(boolean z) {
        if (p()) {
            di9.a().n(s(), this.a, z ? "foregrounded" : "backgrounded");
        }
    }

    public void l() {
        this.b.clear();
    }

    public void m(String str, long j) {
        if (j >= this.e) {
            this.d = a.AD_STATE_VISIBLE;
            di9.a().l(s(), this.a, str);
        }
    }

    public void n(boolean z) {
        if (p()) {
            di9.a().d(s(), this.a, z ? "locked" : "unlocked");
        }
    }

    public h8 o() {
        return this.c;
    }

    public boolean p() {
        return this.b.get() != 0;
    }

    public void q() {
        di9.a().b(s(), this.a);
    }

    public void r() {
        di9.a().k(s(), this.a);
    }

    public WebView s() {
        return (WebView) this.b.get();
    }

    public void t() {
        j(null);
    }

    public void u() {
    }
}
