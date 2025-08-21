package com.mbridge.msdk.newreward.function.c.b.a;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class g implements com.mbridge.msdk.newreward.function.c.b.d {
    public final Object a(Object obj) {
        Map map;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        if (map == null) {
            return null;
        }
        com.mbridge.msdk.newreward.a.e eVar = (com.mbridge.msdk.newreward.a.e) map.get("adapter_model");
        long longValue = ((Long) map.get("last_response_empty_time")).longValue();
        if (eVar == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(eVar.A()) && eVar.p() != null && eVar.p().b() != null && System.currentTimeMillis() - longValue < eVar.p().b().a() * 1000) {
            hashMap.put("error_code", "-1");
            hashMap.put("msg", "EXCEPTION_RETURN_EMPTY");
            return hashMap;
        }
        com.mbridge.msdk.foundation.same.net.k a = com.mbridge.msdk.foundation.same.net.g.c.a().a(eVar.t(), eVar.y(), eVar.u(), eVar.A(), eVar.n() + "");
        if (a != null) {
            try {
                JSONObject jSONObject = new JSONObject(a.c.toString());
                jSONObject.optInt("status");
                jSONObject.optString("msg");
                hashMap.put("error_code", jSONObject.optInt("status") + "");
                hashMap.put("msg", jSONObject.optString("msg"));
            } catch (JSONException e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
        return hashMap;
    }
}
