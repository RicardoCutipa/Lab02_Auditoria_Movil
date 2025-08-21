package com.mbridge.msdk.mbbid.common.b;

import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.f.c;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public abstract class b extends f<JSONObject> {
    private static final String a = "b";

    public b(String str, String str2) {
        this.unitId = str2;
        this.placementId = str;
    }

    public abstract void a(int i, String str);

    public abstract void a(BidResponsedEx bidResponsedEx);

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        String str = a;
        ad.b(str, "errorCode = " + aVar.a);
        a(aVar.a, com.mbridge.msdk.foundation.same.net.g.a.a(aVar));
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onSuccess(k<JSONObject> kVar) {
        c cVar;
        super.onSuccess(kVar);
        if (kVar != null && (cVar = kVar.b) != null) {
            List<com.mbridge.msdk.foundation.same.net.d.b> list = cVar.b;
            JSONObject jSONObject = kVar.c;
            int optInt = jSONObject.optInt("status");
            if (200 == optInt) {
                BidResponsedEx parseBidResponsedEx = BidResponsedEx.parseBidResponsedEx(jSONObject.optJSONObject("data"), this.unitId);
                if (parseBidResponsedEx != null) {
                    a(parseBidResponsedEx);
                    return;
                } else {
                    a(optInt, jSONObject.optString("msg"));
                    return;
                }
            }
            a(optInt, jSONObject.optString("msg"));
        }
    }
}
