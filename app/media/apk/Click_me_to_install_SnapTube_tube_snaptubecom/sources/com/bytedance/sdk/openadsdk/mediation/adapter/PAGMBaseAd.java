package com.bytedance.sdk.openadsdk.mediation.adapter;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class PAGMBaseAd {
    private double EW;
    private String NP;
    private JSONObject lc;

    /* loaded from: classes.dex */
    public enum AdIsReadyStatus {
        ADN_NO_READY_API,
        AD_IS_READY,
        AD_IS_NOT_READY
    }

    public JSONObject getAdnEventExtra() {
        return this.lc;
    }

    public double getClientBiddingCpm() {
        return this.EW;
    }

    public Map<String, Object> getMediaExtraInfo() {
        return new HashMap();
    }

    public String getReqId() {
        return null;
    }

    public String getSubAdnName() {
        return this.NP;
    }

    public boolean isAdnPreload() {
        return false;
    }

    public AdIsReadyStatus isReadyStatus() {
        return AdIsReadyStatus.ADN_NO_READY_API;
    }

    public void setAdnEventExtra(JSONObject jSONObject) {
        this.lc = jSONObject;
    }

    public void setClientBiddingCpm(double d) {
        this.EW = d;
    }

    @Deprecated
    public void setCpm(double d) {
        this.EW = d;
    }

    public void setSubAdnName(String str) {
        this.NP = str;
    }
}
