package net.pubnative.mediation.config.model;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import net.pubnative.mediation.config.PubnativeConfigManager;
/* loaded from: classes5.dex */
public class PubnativeConfigRequestModel {
    public Context context;
    public PubnativeConfigManager.Listener listener;
    public Map<String, String> parameters;

    public String getAppToken() {
        return this.parameters.get("app_token");
    }

    public void setAppToken(String str) {
        if (this.parameters == null) {
            this.parameters = new HashMap();
        }
        this.parameters.put("app_token", str);
    }
}
