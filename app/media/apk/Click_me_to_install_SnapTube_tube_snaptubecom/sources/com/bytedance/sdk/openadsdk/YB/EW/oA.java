package com.bytedance.sdk.openadsdk.YB.EW;

import com.bytedance.sdk.component.EW.PS;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA extends com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject> {
    private final WeakReference<DF> EW;

    public oA(DF df) {
        this.EW = new WeakReference<>(df);
    }

    public static void EW(PS ps, DF df) {
        ps.EW("interactiveFinish", new oA(df));
    }

    @Override // com.bytedance.sdk.component.EW.oA
    public JSONObject EW(JSONObject jSONObject, com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<DF> weakReference = this.EW;
        if (weakReference != null && weakReference.get() != null) {
            DF df = this.EW.get();
            UtC lc = df.lc();
            try {
                boolean z = true;
                int i = 0;
                if (jSONObject.optInt(OpsMetricTracker.FINISH, 1) != 1) {
                    z = false;
                }
                int optInt = jSONObject.optInt("reduce_duration", -1);
                int Me = lc != null ? lc.Me() : 0;
                if (optInt >= 0 && Me >= 0) {
                    optInt = Math.min(optInt, Me);
                } else if (optInt < 0) {
                    optInt = Me >= 0 ? Me : 0;
                }
                if (z) {
                    df.lc(optInt);
                } else {
                    i = -1;
                }
                jSONObject2.put("code", i);
                jSONObject2.put("reduce_duration", optInt);
            } catch (JSONException e) {
                ypP.EW("InteractiveFinishMethod", e.getMessage());
            }
        }
        return jSONObject2;
    }
}
