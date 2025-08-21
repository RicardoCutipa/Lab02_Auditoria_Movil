package com.sensorsdata.analytics.android.sdk.core.mediator.advert;

import com.sensorsdata.analytics.android.sdk.core.mediator.protocol.SAModuleProtocol;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public interface SAAdvertModuleProtocol extends SAModuleProtocol, SAAdvertAPIProtocol {
    void commitRequestDeferredDeeplink(boolean z);

    JSONObject getLatestUtmProperties();

    JSONObject mergeChannelEventProperties(String str, JSONObject jSONObject);

    void removeDeepLinkInfo(JSONObject jSONObject);
}
