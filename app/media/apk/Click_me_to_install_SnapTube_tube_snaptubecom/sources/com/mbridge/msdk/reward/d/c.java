package com.mbridge.msdk.reward.d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.out.Frame;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public abstract class c extends f<JSONObject> {
    private static final String a = "c";
    private int b;
    private String c;
    private com.mbridge.msdk.foundation.same.report.d.b d;

    public abstract void a(List<Frame> list);

    public abstract void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, CampaignUnit campaignUnit);

    public abstract void b(int i, String str, com.mbridge.msdk.foundation.same.report.d.b bVar);

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        String str = a;
        ad.b(str, "errorCode = " + aVar.a);
        com.mbridge.msdk.foundation.c.b bVar = new com.mbridge.msdk.foundation.c.b(aVar.a, com.mbridge.msdk.foundation.same.net.g.a.a(aVar));
        bVar.a("campaign_request_error", aVar);
        bVar.e(aVar.b);
        this.d.a(bVar);
        b(aVar.a, com.mbridge.msdk.foundation.same.net.g.a.a(aVar), this.d);
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onSuccess(k<JSONObject> kVar) {
        com.mbridge.msdk.foundation.same.net.f.c cVar;
        CampaignUnit parseCampaignUnit;
        String str;
        super.onSuccess(kVar);
        if (kVar != null && (cVar = kVar.b) != null) {
            int i = this.b;
            if (i == 0) {
                final List<com.mbridge.msdk.foundation.same.net.d.b> list = cVar.b;
                final JSONObject jSONObject = kVar.c;
                final int optInt = jSONObject.optInt("status");
                if (1 == optInt) {
                    calcRequestTime(System.currentTimeMillis());
                    final String optString = jSONObject.optString("version");
                    com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.d.c.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            final CampaignUnit parseCampaignUnit2;
                            if ("v5".equals(optString)) {
                                parseCampaignUnit2 = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), c.this.c);
                            } else {
                                parseCampaignUnit2 = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(jSONObject.optJSONObject("data"), c.this.c);
                            }
                            com.mbridge.msdk.foundation.same.f.b.e().post(new Runnable() { // from class: com.mbridge.msdk.reward.d.c.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str2;
                                    CampaignUnit campaignUnit = parseCampaignUnit2;
                                    if (campaignUnit != null && campaignUnit.getAds() != null && parseCampaignUnit2.getAds().size() > 0) {
                                        parseCampaignUnit2.setMetricsData(c.this.d);
                                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                        c.this.a(list, parseCampaignUnit2);
                                        c.this.saveRequestTime(parseCampaignUnit2.getAds().size());
                                        return;
                                    }
                                    CampaignUnit campaignUnit2 = parseCampaignUnit2;
                                    if (campaignUnit2 != null) {
                                        str2 = campaignUnit2.getMsg();
                                    } else {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        str2 = jSONObject.optString("msg");
                                    }
                                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                    c cVar2 = c.this;
                                    cVar2.b(optInt, str2, cVar2.d);
                                }
                            });
                        }
                    });
                    return;
                }
                a(list, jSONObject, optInt, this.d);
            } else if (i == 1) {
                List<com.mbridge.msdk.foundation.same.net.d.b> list2 = cVar.b;
                JSONObject jSONObject2 = kVar.c;
                int optInt2 = jSONObject2.optInt("status");
                if (1 == optInt2) {
                    calcRequestTime(System.currentTimeMillis());
                    if ("v5".equals(jSONObject2.optString("version"))) {
                        parseCampaignUnit = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(jSONObject2.optJSONObject("data"), this.c);
                    } else {
                        parseCampaignUnit = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(jSONObject2.optJSONObject("data"), this.c);
                    }
                    if (parseCampaignUnit != null && parseCampaignUnit.getListFrames() != null && parseCampaignUnit.getListFrames().size() > 0) {
                        List<Frame> listFrames = parseCampaignUnit.getListFrames();
                        a(listFrames);
                        saveRequestTime(listFrames.size());
                        return;
                    }
                    if (parseCampaignUnit != null) {
                        str = parseCampaignUnit.getMsg();
                    } else {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = jSONObject2.optString("msg");
                    }
                    b(optInt2, str, this.d);
                    return;
                }
                a(list2, jSONObject2, optInt2, this.d);
            }
        }
    }

    public final void a(String str) {
        this.c = str;
    }

    public final void a(com.mbridge.msdk.foundation.same.report.d.b bVar) {
        this.d = bVar;
    }

    private void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, JSONObject jSONObject, int i, com.mbridge.msdk.foundation.same.report.d.b bVar) {
        com.mbridge.msdk.foundation.c.b b;
        String str = "";
        if (list != null && list.size() > 0) {
            for (com.mbridge.msdk.foundation.same.net.d.b bVar2 : list) {
                if (bVar2 != null) {
                    String a2 = bVar2.a();
                    if (!TextUtils.isEmpty(a2) && a2.equals("data_res_type")) {
                        str = bVar2.b();
                    }
                }
            }
        }
        String str2 = "errorCode: 3507 errorMessage: data load failed, errorMsg is " + jSONObject.optString("msg");
        if (!TextUtils.isEmpty(str) && str.equals("1")) {
            com.mbridge.msdk.foundation.c.b b2 = com.mbridge.msdk.foundation.c.a.b(880018, str2);
            if (bVar != null) {
                bVar.a(b2);
                bVar.b(true);
                if (TextUtils.isEmpty(str2)) {
                    str2 = b2.b();
                }
            }
            b(i, str2, bVar);
            return;
        }
        if (i == -1) {
            b = com.mbridge.msdk.foundation.c.a.b(880017, str2);
        } else {
            b = com.mbridge.msdk.foundation.c.a.b(880003, str2);
        }
        if (bVar != null) {
            bVar.a(b);
            bVar.b(false);
            if (TextUtils.isEmpty(str2)) {
                str2 = b.b();
            }
        }
        b(i, str2, bVar);
    }
}
