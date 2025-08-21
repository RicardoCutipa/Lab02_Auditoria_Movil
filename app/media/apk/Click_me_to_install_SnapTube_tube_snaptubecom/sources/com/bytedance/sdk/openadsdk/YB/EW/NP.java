package com.bytedance.sdk.openadsdk.YB.EW;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.EW.PS;
import com.bytedance.sdk.component.EW.Zd;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.DF;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends com.bytedance.sdk.component.EW.Zd<JSONObject, JSONObject> {
    private final WeakReference<DF> EW;

    public NP(DF df) {
        this.EW = new WeakReference<>(df);
    }

    public static void EW(PS ps, final DF df) {
        ps.EW("interstitial_webview_close", new Zd.NP() { // from class: com.bytedance.sdk.openadsdk.YB.EW.NP.1
            @Override // com.bytedance.sdk.component.EW.Zd.NP
            public com.bytedance.sdk.component.EW.Zd EW() {
                return new NP(DF.this);
            }
        });
    }

    @Override // com.bytedance.sdk.component.EW.Zd
    public void EW(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        com.bytedance.sdk.openadsdk.core.seu.NP().PS();
        DF df = this.EW.get();
        if (df == null) {
            ypP.EW("DoInterstitialWebViewCloseMethod", "invoke error");
            lc();
            return;
        }
        df.oIF();
    }
}
