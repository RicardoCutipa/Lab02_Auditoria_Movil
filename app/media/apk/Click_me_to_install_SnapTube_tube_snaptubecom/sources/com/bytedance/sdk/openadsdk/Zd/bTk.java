package com.bytedance.sdk.openadsdk.Zd;

import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk extends EW {
    public static final SimpleDateFormat lc = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public bTk(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.EW
    public JSONObject lc() {
        return this.NP;
    }
}
