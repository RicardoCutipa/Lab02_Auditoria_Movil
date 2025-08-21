package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class phC implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene EW;

    public phC(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        this.EW = cryptDataScene;
    }

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject jSONObject, int i) {
        rHn.EW(1, this.EW, i);
        return com.bytedance.sdk.component.utils.EW.EW(jSONObject);
    }
}
