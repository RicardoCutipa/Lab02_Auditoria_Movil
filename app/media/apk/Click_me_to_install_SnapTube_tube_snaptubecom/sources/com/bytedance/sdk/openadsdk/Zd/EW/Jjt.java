package com.bytedance.sdk.openadsdk.Zd.EW;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Jjt implements com.bytedance.sdk.openadsdk.Wd.NP {
    private final com.bytedance.sdk.openadsdk.Zd.EW.EW.EW EW;
    private final boolean NP;

    public Jjt(boolean z, com.bytedance.sdk.openadsdk.Zd.EW.EW.EW ew) {
        this.EW = ew;
        this.NP = z;
    }

    @Override // com.bytedance.sdk.openadsdk.Wd.NP
    @Nullable
    public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
        int i;
        if (this.EW == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", this.NP);
        jSONObject.put("url", this.EW.EW());
        int NP = this.EW.NP();
        if (NP <= 0) {
            NP = 0;
        }
        jSONObject.put("retry_times", NP);
        jSONObject.put("ad_id", this.EW.Zd());
        jSONObject.put("track_type", this.EW.lc());
        if (this.NP) {
            if (this.EW.oIF()) {
                i = 3;
            } else if (this.EW.NP() <= 0) {
                i = 1;
            } else {
                i = 2;
            }
        } else {
            i = 4;
        }
        jSONObject.put("upload_scene", i);
        String oA = this.EW.oA();
        if (!TextUtils.isEmpty(oA)) {
            JSONArray jSONArray = new JSONArray();
            for (String str : oA.split(RequestTimeModel.DELIMITER)) {
                jSONArray.put(str);
            }
            jSONObject.put("error_code", jSONArray);
        }
        String bTk = this.EW.bTk();
        if (!TextUtils.isEmpty(bTk)) {
            JSONArray jSONArray2 = new JSONArray();
            for (String str2 : bTk.split(RequestTimeModel.DELIMITER)) {
                jSONArray2.put(str2);
            }
            jSONObject.put("error_msg", jSONArray2);
        }
        return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("track_link_result").NP(jSONObject.toString());
    }
}
