package com.mbridge.msdk.foundation.same.net.h;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.ad;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public abstract class d extends com.mbridge.msdk.foundation.same.net.f<JSONObject> {
    private static final String a = "d";

    private void a(k<JSONObject> kVar) {
        JSONObject jSONObject = kVar.c;
        if (jSONObject == null) {
            a("response result is null");
            return;
        }
        int optInt = jSONObject.optInt("status", -9999);
        if (optInt == -9999) {
            a(kVar.c);
        } else if (optInt != 1 && optInt != 200) {
            String optString = kVar.c.optString("msg");
            if (TextUtils.isEmpty(optString)) {
                optString = "error message is null";
            }
            a(optString);
        } else {
            a(kVar.c.optJSONObject("data"));
        }
    }

    public abstract void a(String str);

    public abstract void a(JSONObject jSONObject);

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        String str = a;
        ad.b(str, "errorCode = " + aVar.a);
        a(com.mbridge.msdk.foundation.same.net.g.a.a(aVar));
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onSuccess(k<JSONObject> kVar) {
        if (kVar == null) {
            a("response is null");
            return;
        }
        com.mbridge.msdk.foundation.same.net.f.c cVar = kVar.b;
        if (cVar == null) {
            a(kVar);
        } else if (cVar.d == 204) {
            a(new JSONObject());
        } else {
            a(kVar);
        }
    }
}
