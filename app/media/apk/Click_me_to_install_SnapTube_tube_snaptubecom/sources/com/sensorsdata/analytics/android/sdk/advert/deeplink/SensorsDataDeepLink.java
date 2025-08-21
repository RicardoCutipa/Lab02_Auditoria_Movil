package com.sensorsdata.analytics.android.sdk.advert.deeplink;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.ServerUrl;
import com.sensorsdata.analytics.android.sdk.advert.deeplink.DeepLinkManager;
import com.sensorsdata.analytics.android.sdk.advert.utils.ChannelUtils;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.sensorsdata.analytics.android.sdk.network.HttpCallback;
import com.sensorsdata.analytics.android.sdk.network.HttpMethod;
import com.sensorsdata.analytics.android.sdk.network.RequestHelper;
import com.sensorsdata.analytics.android.sdk.util.JSONUtils;
import com.sensorsdata.analytics.android.sdk.util.NetworkUtils;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class SensorsDataDeepLink extends AbsDeepLink {
    private String adSlinkId;
    private String customADChannelUrl;
    private String errorMsg;
    private String pageParams;
    private String project;
    private String serverUrl;
    private boolean success;

    public SensorsDataDeepLink(Intent intent, String str, String str2) {
        super(intent);
        this.serverUrl = str;
        this.customADChannelUrl = str2;
        this.project = new ServerUrl(str).getProject();
    }

    private String getSlinkRequestUrl() {
        if (!TextUtils.isEmpty(this.customADChannelUrl)) {
            return NetworkUtils.getRequestUrl(this.customADChannelUrl, "slink/config/query");
        }
        return "";
    }

    private boolean isSlink(Uri uri, String str) {
        List<String> pathSegments;
        if (TextUtils.isEmpty(str) || (pathSegments = uri.getPathSegments()) == null || pathSegments.isEmpty() || !pathSegments.get(0).equals("slink")) {
            return false;
        }
        String host = uri.getHost();
        if (TextUtils.isEmpty(host)) {
            return false;
        }
        if (!NetworkUtils.compareMainDomain(str, host) && !host.equals(DbParams.DATABASE_NAME)) {
            return false;
        }
        return true;
    }

    public String getRequestUrl() {
        int lastIndexOf;
        if (!TextUtils.isEmpty(this.serverUrl) && (lastIndexOf = this.serverUrl.lastIndexOf("/")) != -1) {
            return this.serverUrl.substring(0, lastIndexOf) + "/sdk/deeplink/param";
        }
        return "";
    }

    @Override // com.sensorsdata.analytics.android.sdk.advert.deeplink.DeepLinkProcessor
    public void mergeDeepLinkProperty(JSONObject jSONObject) {
        try {
            jSONObject.put("$deeplink_url", getDeepLinkUrl());
        } catch (JSONException e) {
            SALog.printStackTrace(e);
        }
    }

    @Override // com.sensorsdata.analytics.android.sdk.advert.deeplink.DeepLinkProcessor
    public void parseDeepLink(Intent intent) {
        String requestUrl;
        if (intent != null && intent.getData() != null) {
            Uri data = intent.getData();
            String lastPathSegment = data.getLastPathSegment();
            if (!TextUtils.isEmpty(lastPathSegment)) {
                final long currentTimeMillis = System.currentTimeMillis();
                HashMap hashMap = new HashMap();
                hashMap.put("key", lastPathSegment);
                hashMap.put("system_type", "ANDROID");
                hashMap.put("project", this.project);
                HttpMethod httpMethod = HttpMethod.GET;
                if (isSlink(data, NetworkUtils.getHost(this.customADChannelUrl))) {
                    requestUrl = getSlinkRequestUrl();
                } else {
                    requestUrl = getRequestUrl();
                }
                new RequestHelper.Builder(httpMethod, requestUrl).params(hashMap).callback(new HttpCallback.JsonCallback() { // from class: com.sensorsdata.analytics.android.sdk.advert.deeplink.SensorsDataDeepLink.1
                    @Override // com.sensorsdata.analytics.android.sdk.network.HttpCallback.JsonCallback, com.sensorsdata.analytics.android.sdk.network.HttpCallback
                    public void onAfter() {
                        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            if (!TextUtils.isEmpty(SensorsDataDeepLink.this.pageParams)) {
                                jSONObject.put("$deeplink_options", SensorsDataDeepLink.this.pageParams);
                            }
                            if (!TextUtils.isEmpty(SensorsDataDeepLink.this.errorMsg)) {
                                jSONObject.put("$deeplink_match_fail_reason", SensorsDataDeepLink.this.errorMsg);
                            }
                            if (!TextUtils.isEmpty(SensorsDataDeepLink.this.adSlinkId)) {
                                jSONObject.put("$ad_slink_id", SensorsDataDeepLink.this.adSlinkId);
                            }
                            jSONObject.put("$deeplink_url", SensorsDataDeepLink.this.getDeepLinkUrl());
                            jSONObject.put("$event_duration", TimeUtils.duration((float) currentTimeMillis2));
                        } catch (JSONException e) {
                            SALog.printStackTrace(e);
                        }
                        SensorsDataUtils.mergeJSONObject(ChannelUtils.getUtmProperties(), jSONObject);
                        SensorsDataDeepLink sensorsDataDeepLink = SensorsDataDeepLink.this;
                        DeepLinkManager.OnDeepLinkParseFinishCallback onDeepLinkParseFinishCallback = sensorsDataDeepLink.mCallBack;
                        if (onDeepLinkParseFinishCallback != null) {
                            onDeepLinkParseFinishCallback.onFinish(DeepLinkManager.DeepLinkType.SENSORSDATA, sensorsDataDeepLink.pageParams, SensorsDataDeepLink.this.success, currentTimeMillis2);
                        }
                        SensorsDataAPI.sharedInstance().trackInternal("$AppDeeplinkMatchedResult", jSONObject);
                    }

                    @Override // com.sensorsdata.analytics.android.sdk.network.HttpCallback
                    public void onFailure(int i, String str) {
                        SensorsDataDeepLink.this.errorMsg = str;
                        SensorsDataDeepLink.this.success = false;
                    }

                    @Override // com.sensorsdata.analytics.android.sdk.network.HttpCallback
                    public void onResponse(JSONObject jSONObject) {
                        if (jSONObject != null) {
                            SensorsDataDeepLink.this.success = true;
                            ChannelUtils.parseParams(JSONUtils.json2Map(jSONObject.optJSONObject("channel_params")));
                            SensorsDataDeepLink.this.pageParams = jSONObject.optString("page_params");
                            SensorsDataDeepLink.this.errorMsg = jSONObject.optString("errorMsg");
                            if (TextUtils.isEmpty(SensorsDataDeepLink.this.errorMsg)) {
                                SensorsDataDeepLink.this.errorMsg = jSONObject.optString("error_msg");
                            }
                            SensorsDataDeepLink.this.adSlinkId = jSONObject.optString("ad_slink_id");
                            if (TextUtils.isEmpty(SensorsDataDeepLink.this.errorMsg)) {
                                return;
                            }
                            SensorsDataDeepLink.this.success = false;
                            return;
                        }
                        SensorsDataDeepLink.this.success = false;
                    }
                }).execute();
            }
        }
    }
}
