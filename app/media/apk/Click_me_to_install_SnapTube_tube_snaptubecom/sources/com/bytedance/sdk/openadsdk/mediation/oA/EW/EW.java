package com.bytedance.sdk.openadsdk.mediation.oA.EW;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements com.bytedance.sdk.component.bTk.NP.EW.NP.lc {
    private static final Handler NP = new Handler(com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP());
    private static final Runnable lc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.oA.EW.EW.2
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.mediation.dZO.NP.NP.NP();
            EW.EW();
        }
    };
    public com.bytedance.sdk.openadsdk.mediation.dZO.lc.EW<com.bytedance.sdk.openadsdk.mediation.dZO.EW> EW;

    private void NP(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        if (jSONObject != null) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject(SnapAdConstants.KEY_PARAMS);
                if (optJSONObject != null) {
                    if (jSONObject2 != null) {
                        jSONObject3 = jSONObject2.optJSONObject(SnapAdConstants.KEY_PARAMS);
                    } else {
                        jSONObject3 = null;
                    }
                    EW(optJSONObject, i, j, i2, jSONObject3);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.NP.lc
    public void EW(final List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list, @Nullable final com.bytedance.sdk.component.bTk.NP.EW.NP.NP np) {
        if (list != null && list.size() > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            final ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = null;
            int i = 0;
            for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew : list) {
                JSONObject oIF = ew.oIF();
                ew.oA();
                if (ew.Zd() == 0) {
                    NP(oIF, list.size(), currentTimeMillis, i, jSONObject);
                    arrayList.add(new com.bytedance.sdk.openadsdk.mediation.dZO.EW(ew.lc(), oIF));
                } else {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("not_v1v3", oIF);
                        jSONObject2.putOpt("batchId", Long.valueOf(currentTimeMillis));
                        jSONObject2.putOpt("batchIndex", Integer.valueOf(i));
                        fg.EW(jSONObject2);
                    } catch (Throwable unused) {
                    }
                }
                i++;
                jSONObject = oIF;
            }
            if (arrayList.size() > 0) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.dZO().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.oA.EW.EW.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.mediation.dZO.oA EW = EW.this.EW(arrayList);
                        if (np != null && EW != null) {
                            com.bytedance.sdk.component.bTk.NP.EW.NP.lc.NP np2 = new com.bytedance.sdk.component.bTk.NP.EW.NP.lc.NP(EW.EW, EW.NP, EW.lc, EW.Zd, "");
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(new com.bytedance.sdk.component.bTk.NP.EW.NP.lc.EW(np2, list));
                            np.EW(arrayList2);
                            if (EW.EW) {
                                EW.EW();
                            }
                        }
                    }
                });
            }
        }
    }

    private void EW(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                String optString = jSONObject.optString("event_extra");
                if (TextUtils.isEmpty(optString)) {
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(optString);
                jSONObject3.putOpt(Format.Fields.SIZE, Integer.valueOf(i));
                jSONObject3.putOpt("batchId", Long.valueOf(j));
                jSONObject3.putOpt("batchIndex", Integer.valueOf(i2));
                jSONObject3.putOpt("preEventId", jSONObject2 != null ? jSONObject2.optString("event_id") : "-1");
                jSONObject.put("event_extra", jSONObject3.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.mediation.dZO.oA EW(List<com.bytedance.sdk.openadsdk.mediation.dZO.EW> list) {
        try {
            if (this.EW == null) {
                this.EW = com.bytedance.sdk.openadsdk.mediation.Zd.EW.NP();
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.lc.EW<com.bytedance.sdk.openadsdk.mediation.dZO.EW> ew = this.EW;
        if (ew == null) {
            return null;
        }
        return ew.EW(list);
    }

    public static void EW() {
        Handler handler = NP;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(lc, com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().MP());
    }
}
