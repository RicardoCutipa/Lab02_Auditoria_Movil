package com.dywx.hybrid.handler;

import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import o.v73;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class ReportHandler extends BaseUrlHandler {
    @HandlerMethod
    public void trackEvent(@Parameter("event") String str, @Parameter("properties") String str2) {
        JSONObject jSONObject;
        if (v73.d != null) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Exception e) {
                e.printStackTrace();
                jSONObject = null;
            }
            v73.d.a(str, jSONObject);
        }
    }
}
