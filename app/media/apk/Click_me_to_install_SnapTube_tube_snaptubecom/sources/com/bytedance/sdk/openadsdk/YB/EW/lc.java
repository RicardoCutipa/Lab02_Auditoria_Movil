package com.bytedance.sdk.openadsdk.YB.EW;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.EW.PS;
import com.bytedance.sdk.component.EW.Zd;
import com.bytedance.sdk.openadsdk.core.DF;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc extends com.bytedance.sdk.component.EW.Zd<JSONObject, JSONObject> {
    private final WeakReference<DF> EW;

    public lc(DF df) {
        this.EW = new WeakReference<>(df);
    }

    public static void EW(PS ps, final DF df) {
        ps.EW("newClickEvent", new Zd.NP() { // from class: com.bytedance.sdk.openadsdk.YB.EW.lc.1
            @Override // com.bytedance.sdk.component.EW.Zd.NP
            public com.bytedance.sdk.component.EW.Zd EW() {
                return new lc(DF.this);
            }
        });
    }

    @Override // com.bytedance.sdk.component.EW.Zd
    public void EW(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        DF df = this.EW.get();
        if (df == null) {
            lc();
        } else {
            df.Zd(jSONObject);
        }
    }
}
