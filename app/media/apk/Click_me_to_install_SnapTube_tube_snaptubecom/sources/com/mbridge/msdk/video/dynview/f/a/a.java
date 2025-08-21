package com.mbridge.msdk.video.dynview.f.a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.d.b;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.f.c;
import com.mbridge.msdk.foundation.same.net.k;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public abstract class a extends f<JSONObject> {
    private int a;
    private String b;

    public abstract void a(int i, String str);

    public abstract void a(List<b> list, CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        a(aVar.a, com.mbridge.msdk.foundation.same.net.g.a.a(aVar));
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onSuccess(k<JSONObject> kVar) {
        c cVar;
        CampaignUnit parseCampaignUnit;
        String str;
        super.onSuccess(kVar);
        if (kVar != null && (cVar = kVar.b) != null && this.a == 0) {
            List<b> list = cVar.b;
            JSONObject jSONObject = kVar.c;
            int optInt = jSONObject.optInt("status");
            if (1 == optInt) {
                calcRequestTime(System.currentTimeMillis());
                if ("v5".equals(jSONObject.optString("version"))) {
                    parseCampaignUnit = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.b);
                } else {
                    parseCampaignUnit = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.b);
                }
                if (parseCampaignUnit != null && parseCampaignUnit.getAds() != null && parseCampaignUnit.getAds().size() > 0) {
                    a(list, parseCampaignUnit);
                    saveRequestTime(parseCampaignUnit.getAds().size());
                    return;
                }
                if (parseCampaignUnit != null) {
                    str = parseCampaignUnit.getMsg();
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = jSONObject.optString("msg");
                }
                a(optInt, str);
                return;
            }
            a(optInt, jSONObject.optString("msg"));
        }
    }
}
