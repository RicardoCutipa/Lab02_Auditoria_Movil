package com.bytedance.sdk.openadsdk.core.dms;

import com.bytedance.sdk.openadsdk.core.dms.lc.EW;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends lc {
    private long AJB;
    private long YB;

    public NP(int i, int i2, long j, long j2, EW.EnumC0159EW enumC0159EW, EW.NP np, String str, List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list, List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list2, String str2) {
        super(i, i2, enumC0159EW, np, str, list, list2, str2);
        this.AJB = j;
        this.YB = j2;
        this.seu = "icon_click";
    }

    @Override // com.bytedance.sdk.openadsdk.core.dms.lc
    public JSONObject EW() throws JSONException {
        JSONObject EW = super.EW();
        if (EW != null) {
            EW.put("offset", this.AJB);
            EW.put(IntentUtil.DURATION, this.YB);
        }
        return EW;
    }

    public static NP EW(JSONObject jSONObject) {
        lc NP = lc.NP(jSONObject);
        if (NP == null) {
            return null;
        }
        return new NP(NP.EW, NP.NP, jSONObject.optLong("offset", -1L), jSONObject.optLong(IntentUtil.DURATION, -1L), NP.lc, NP.Zd, NP.oA, NP.bTk, NP.oIF, NP.dZO);
    }
}
