package com.iab.omid.library.mmadbridge.publisher;

import android.webkit.WebView;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Date;
import o.ag9;
import o.bf9;
import o.dg9;
import o.gf9;
import o.i8;
import o.jc;
import o.lc;
import o.ml8;
import o.ng9;
import o.sh9;
import o.xh9;
import o.yh9;
import o.zl4;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public abstract class AdSessionStatePublisher {
    public dg9 a;
    public i8 b;
    public zl4 c;
    public a d;
    public long e;

    /* loaded from: classes2.dex */
    public enum a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        a();
        this.a = new dg9(null);
    }

    public void a() {
        this.e = sh9.b();
        this.d = a.AD_STATE_IDLE;
    }

    public void b(float f) {
        yh9.a().c(v(), f);
    }

    public void c(WebView webView) {
        this.a = new dg9(webView);
    }

    public void d(String str) {
        yh9.a().f(v(), str, null);
    }

    public void e(String str, long j) {
        if (j >= this.e) {
            a aVar = this.d;
            a aVar2 = a.AD_STATE_NOTVISIBLE;
            if (aVar != aVar2) {
                this.d = aVar2;
                yh9.a().d(v(), str);
            }
        }
    }

    public void f(String str, JSONObject jSONObject) {
        yh9.a().f(v(), str, jSONObject);
    }

    public void g(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        ng9.h(jSONObject, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(date.getTime()));
        yh9.a().o(v(), jSONObject);
    }

    public void h(i8 i8Var) {
        this.b = i8Var;
    }

    public void i(jc jcVar) {
        yh9.a().j(v(), jcVar.d());
    }

    public void j(zl4 zl4Var) {
        this.c = zl4Var;
    }

    public void k(bf9 bf9Var, lc lcVar) {
        l(bf9Var, lcVar, null);
    }

    public void l(bf9 bf9Var, lc lcVar, JSONObject jSONObject) {
        String v = bf9Var.v();
        JSONObject jSONObject2 = new JSONObject();
        ng9.h(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        ng9.h(jSONObject2, "adSessionType", lcVar.c());
        ng9.h(jSONObject2, "deviceInfo", ag9.d());
        ng9.h(jSONObject2, "deviceCategory", gf9.a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        ng9.h(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        ng9.h(jSONObject3, "partnerName", lcVar.h().b());
        ng9.h(jSONObject3, "partnerVersion", lcVar.h().c());
        ng9.h(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        ng9.h(jSONObject4, "libraryVersion", "1.4.2-Mmadbridge");
        ng9.h(jSONObject4, RemoteConfigConstants$RequestFieldKey.APP_ID, xh9.c().a().getApplicationContext().getPackageName());
        ng9.h(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (lcVar.d() != null) {
            ng9.h(jSONObject2, "contentUrl", lcVar.d());
        }
        if (lcVar.e() != null) {
            ng9.h(jSONObject2, "customReferenceData", lcVar.e());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (ml8 ml8Var : lcVar.i()) {
            ng9.h(jSONObject5, ml8Var.d(), ml8Var.e());
        }
        yh9.a().g(v(), v, jSONObject2, jSONObject5, jSONObject);
    }

    public void m(JSONObject jSONObject) {
        yh9.a().n(v(), jSONObject);
    }

    public void n(boolean z) {
        if (s()) {
            yh9.a().m(v(), z ? "foregrounded" : "backgrounded");
        }
    }

    public void o() {
        this.a.clear();
    }

    public void p(String str, long j) {
        if (j >= this.e) {
            this.d = a.AD_STATE_VISIBLE;
            yh9.a().d(v(), str);
        }
    }

    public i8 q() {
        return this.b;
    }

    public zl4 r() {
        return this.c;
    }

    public boolean s() {
        return this.a.get() != 0;
    }

    public void t() {
        yh9.a().b(v());
    }

    public void u() {
        yh9.a().l(v());
    }

    public WebView v() {
        return (WebView) this.a.get();
    }

    public void w() {
    }
}
