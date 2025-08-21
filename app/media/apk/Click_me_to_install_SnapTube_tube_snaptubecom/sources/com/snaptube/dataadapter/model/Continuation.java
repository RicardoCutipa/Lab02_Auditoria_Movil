package com.snaptube.dataadapter.model;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class Continuation {
    public static final int HOST_TYPE_DESKTOP = 0;
    public static final int HOST_TYPE_MUSIC = 1;
    private String clickTrackingParams;
    public int hostType;
    private ContinuationModel model;
    private Map<String, Object> sessionMeta;
    private String token;

    public Continuation(String str, String str2, Map<String, Object> map, ContinuationModel continuationModel, int i) {
        this.token = str;
        this.clickTrackingParams = str2;
        this.sessionMeta = map;
        this.model = continuationModel;
        this.hostType = i;
    }

    private ContinuationModel getModel() {
        if (this.model == null) {
            this.model = ContinuationModel.fromJson(this.token);
        }
        return this.model;
    }

    public void addRefererToToken(String str) {
        ContinuationModel model = getModel();
        model.setReferer(str);
        this.token = model.toJson();
    }

    public void addSessionMeta(String str, Object obj) {
        if (getSessionMeta() == null) {
            setSessionMeta(new HashMap());
        }
        getSessionMeta().put(str, obj);
    }

    public void addWebCommandMetadata(WebCommandMetadata webCommandMetadata) {
        ContinuationModel model = getModel();
        model.setWebCommandMetadata(webCommandMetadata);
        this.token = model.toJson();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Continuation;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Continuation)) {
            return false;
        }
        Continuation continuation = (Continuation) obj;
        if (!continuation.canEqual(this) || getHostType() != continuation.getHostType()) {
            return false;
        }
        String token = getToken();
        String token2 = continuation.getToken();
        if (token != null ? !token.equals(token2) : token2 != null) {
            return false;
        }
        String clickTrackingParams = getClickTrackingParams();
        String clickTrackingParams2 = continuation.getClickTrackingParams();
        if (clickTrackingParams != null ? !clickTrackingParams.equals(clickTrackingParams2) : clickTrackingParams2 != null) {
            return false;
        }
        Map<String, Object> sessionMeta = getSessionMeta();
        Map<String, Object> sessionMeta2 = continuation.getSessionMeta();
        if (sessionMeta != null ? !sessionMeta.equals(sessionMeta2) : sessionMeta2 != null) {
            return false;
        }
        ContinuationModel model = getModel();
        ContinuationModel model2 = continuation.getModel();
        if (model != null ? model.equals(model2) : model2 == null) {
            return true;
        }
        return false;
    }

    public String getClickTrackingParams() {
        return this.clickTrackingParams;
    }

    public int getHostType() {
        return this.hostType;
    }

    public Object getMeta(String str) {
        if (getSessionMeta() == null) {
            return null;
        }
        return getSessionMeta().get(str);
    }

    public String getReferer() {
        return getModel().getReferer();
    }

    public Map<String, Object> getSessionMeta() {
        return this.sessionMeta;
    }

    public String getToken() {
        return getModel().getToken();
    }

    public WebCommandMetadata getWebCommandMetadata() {
        return getModel().getWebCommandMetadata();
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String token = getToken();
        int hostType = (getHostType() + 59) * 59;
        int i = 43;
        if (token == null) {
            hashCode = 43;
        } else {
            hashCode = token.hashCode();
        }
        int i2 = hostType + hashCode;
        String clickTrackingParams = getClickTrackingParams();
        int i3 = i2 * 59;
        if (clickTrackingParams == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = clickTrackingParams.hashCode();
        }
        int i4 = i3 + hashCode2;
        Map<String, Object> sessionMeta = getSessionMeta();
        int i5 = i4 * 59;
        if (sessionMeta == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = sessionMeta.hashCode();
        }
        int i6 = i5 + hashCode3;
        ContinuationModel model = getModel();
        int i7 = i6 * 59;
        if (model != null) {
            i = model.hashCode();
        }
        return i7 + i;
    }

    public boolean isMetaTrue(String str) {
        if (getSessionMeta() != null && Boolean.TRUE.equals(getSessionMeta().get(str))) {
            return true;
        }
        return false;
    }

    public boolean isMusicHost() {
        if (this.hostType == 1) {
            return true;
        }
        return false;
    }

    public void setClickTrackingParams(String str) {
        this.clickTrackingParams = str;
    }

    public void setHostType(int i) {
        this.hostType = i;
    }

    public void setModel(ContinuationModel continuationModel) {
        this.model = continuationModel;
    }

    public void setSessionMeta(Map<String, Object> map) {
        this.sessionMeta = map;
    }

    public void setToken(String str) {
        ContinuationModel model = getModel();
        model.setToken(str);
        this.token = model.toJson();
    }

    public String toString() {
        String token = getToken();
        String clickTrackingParams = getClickTrackingParams();
        Map<String, Object> sessionMeta = getSessionMeta();
        ContinuationModel model = getModel();
        int hostType = getHostType();
        return "Continuation(token=" + token + ", clickTrackingParams=" + clickTrackingParams + ", sessionMeta=" + sessionMeta + ", model=" + model + ", hostType=" + hostType + ")";
    }

    public Continuation withClickTrackingParams(String str) {
        if (this.clickTrackingParams == str) {
            return this;
        }
        return new Continuation(this.token, str, this.sessionMeta, this.model, this.hostType);
    }

    public Continuation withHostType(int i) {
        if (this.hostType == i) {
            return this;
        }
        return new Continuation(this.token, this.clickTrackingParams, this.sessionMeta, this.model, i);
    }

    public Continuation withModel(ContinuationModel continuationModel) {
        if (this.model == continuationModel) {
            return this;
        }
        return new Continuation(this.token, this.clickTrackingParams, this.sessionMeta, continuationModel, this.hostType);
    }

    public Continuation withSessionMeta(Map<String, Object> map) {
        if (this.sessionMeta == map) {
            return this;
        }
        return new Continuation(this.token, this.clickTrackingParams, map, this.model, this.hostType);
    }

    public Continuation withToken(String str) {
        if (this.token == str) {
            return this;
        }
        return new Continuation(str, this.clickTrackingParams, this.sessionMeta, this.model, this.hostType);
    }

    public Continuation() {
        this.hostType = 0;
    }
}
