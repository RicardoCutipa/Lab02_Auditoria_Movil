package com.bytedance.sdk.openadsdk.YB.EW;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.EW.PS;
import com.bytedance.sdk.component.EW.Zd;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.component.EW.Zd<JSONObject, JSONObject> {
    private final WeakReference<DF> EW;

    public EW(DF df) {
        this.EW = new WeakReference<>(df);
    }

    public static void EW(PS ps, final DF df) {
        ps.EW("getNetworkData", new Zd.NP() { // from class: com.bytedance.sdk.openadsdk.YB.EW.EW.1
            @Override // com.bytedance.sdk.component.EW.Zd.NP
            public com.bytedance.sdk.component.EW.Zd EW() {
                return new EW(DF.this);
            }
        });
    }

    @Override // com.bytedance.sdk.component.EW.Zd
    public void EW(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        DF df = this.EW.get();
        if (df == null) {
            lc();
        } else {
            df.EW(jSONObject, new com.bytedance.sdk.openadsdk.ypP.lc() { // from class: com.bytedance.sdk.openadsdk.YB.EW.EW.2
                @Override // com.bytedance.sdk.openadsdk.ypP.lc
                public void EW(boolean z, List<UtC> list) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z) {
                            EW.this.EW((EW) jSONObject2);
                            return;
                        }
                        jSONObject2.put("creatives", DF.NP(list));
                        EW.this.EW((EW) jSONObject2);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
