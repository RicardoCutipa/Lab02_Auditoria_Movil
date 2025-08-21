package com.bytedance.sdk.openadsdk.YB.EW;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.EW.PS;
import com.bytedance.sdk.openadsdk.core.DF;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO extends com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject> {
    private final DF EW;

    public dZO(DF df) {
        this.EW = df;
    }

    public static void EW(PS ps, DF df) {
        ps.EW("overlayRenderFinish", new dZO(df));
    }

    @Override // com.bytedance.sdk.component.EW.oA
    @Nullable
    public JSONObject EW(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        this.EW.ypP();
        return null;
    }
}
