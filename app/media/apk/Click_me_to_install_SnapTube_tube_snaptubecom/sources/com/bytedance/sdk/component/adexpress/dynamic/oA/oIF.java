package com.bytedance.sdk.component.adexpress.dynamic.oA;

import com.bytedance.sdk.component.adexpress.NP.dms;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF implements dZO {
    private com.bytedance.sdk.component.adexpress.dynamic.bTk.NP EW;

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(dms dmsVar) {
        try {
            JSONObject lc = dmsVar.lc();
            JSONObject jSONObject = new JSONObject(lc.optString("template_Plugin"));
            JSONObject optJSONObject = lc.optJSONObject("creative");
            com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO EW = new bTk(jSONObject, optJSONObject, lc.optJSONObject("AdSize"), new JSONObject(lc.optString("diff_template_Plugin"))).EW(dmsVar.NP(), dmsVar.AJB(), optJSONObject.optDouble("score_exact_i18n"), optJSONObject.optString("comment_num_i18n"), dmsVar);
            try {
                JSONObject jSONObject2 = new JSONObject(optJSONObject.optString("dynamic_creative"));
                EW.EW(jSONObject2.optString(TtmlNode.ATTR_TTS_COLOR));
                EW.EW(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.EW.EW(EW);
        } catch (Exception unused2) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.oA.dZO
    public void EW(com.bytedance.sdk.component.adexpress.dynamic.bTk.NP np) {
        this.EW = np;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.oA.dZO
    public void EW(final dms dmsVar) {
        if (dmsVar.ypP() == 1) {
            NP(dmsVar);
        } else {
            com.bytedance.sdk.component.adexpress.Zd.Zd.EW(new com.bytedance.sdk.component.dZO.dZO("dynamicparse") { // from class: com.bytedance.sdk.component.adexpress.dynamic.oA.oIF.1
                @Override // java.lang.Runnable
                public void run() {
                    oIF.this.NP(dmsVar);
                }
            }, 5);
        }
    }
}
