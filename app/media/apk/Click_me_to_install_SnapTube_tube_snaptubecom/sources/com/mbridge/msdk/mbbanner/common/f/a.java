package com.mbridge.msdk.mbbanner.common.f;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.d.b;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.ad;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public abstract class a extends f<JSONObject> {
    private static final String a = "a";
    private String b = "";

    public abstract void a(int i, String str);

    public abstract void a(CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        String str = a;
        ad.c(str, "onFailed errorCode = " + aVar.a);
        a(aVar.a, com.mbridge.msdk.foundation.same.net.g.a.a(aVar));
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onSuccess(k<JSONObject> kVar) {
        super.onSuccess(kVar);
        List<b> list = kVar.b.b;
        final JSONObject jSONObject = kVar.c;
        String str = a;
        ad.c(str, "parseLoad content = " + jSONObject);
        final int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            final String optString = jSONObject.optString("version");
            com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.f.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    final CampaignUnit parseCampaignUnit;
                    if ("v5".equals(optString)) {
                        parseCampaignUnit = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), a.this.b);
                    } else {
                        parseCampaignUnit = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(jSONObject.optJSONObject("data"), a.this.b);
                    }
                    com.mbridge.msdk.foundation.same.f.b.e().post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.f.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str2;
                            CampaignUnit campaignUnit = parseCampaignUnit;
                            if (campaignUnit != null && campaignUnit.getAds() != null && parseCampaignUnit.getAds().size() > 0) {
                                a.this.a(parseCampaignUnit);
                                if (!TextUtils.isEmpty(a.this.b)) {
                                    a.this.saveHbState(1);
                                }
                                a.this.saveRequestTime(parseCampaignUnit.getAds().size());
                                return;
                            }
                            CampaignUnit campaignUnit2 = parseCampaignUnit;
                            if (campaignUnit2 != null) {
                                str2 = campaignUnit2.getMsg();
                            } else {
                                str2 = null;
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = jSONObject.optString("msg");
                            }
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            a.this.a(optInt, str2);
                        }
                    });
                }
            });
            return;
        }
        a(optInt, jSONObject.optString("msg"));
    }

    public final void a(String str) {
        this.b = str;
    }
}
