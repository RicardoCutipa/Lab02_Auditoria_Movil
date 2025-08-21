package com.snaptube.dataadapter.model;

import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.ClientSettings;
import com.snaptube.plugin.HostConfigType;
import o.av3;
import o.nv3;
/* loaded from: classes3.dex */
public class ClientParams {
    private String browseId;
    private String clientName;
    private String clientVersion;
    private String continuation;
    private String gl;
    private String hl;
    private String params;
    private String userAgent;
    private String visitorData;

    /* loaded from: classes3.dex */
    public static class ClientParamsBuilder {
        private String browseId;
        private String clientName;
        private String clientVersion;
        private String continuation;
        private String gl;
        private String hl;
        private String params;
        private String userAgent;
        private String visitorData;

        public ClientParamsBuilder browseId(String str) {
            this.browseId = str;
            return this;
        }

        public ClientParams build() {
            return new ClientParams(this.hl, this.gl, this.visitorData, this.userAgent, this.clientName, this.clientVersion, this.continuation, this.browseId, this.params);
        }

        public ClientParamsBuilder clientName(String str) {
            this.clientName = str;
            return this;
        }

        public ClientParamsBuilder clientVersion(String str) {
            this.clientVersion = str;
            return this;
        }

        public ClientParamsBuilder continuation(String str) {
            this.continuation = str;
            return this;
        }

        public ClientParamsBuilder gl(String str) {
            this.gl = str;
            return this;
        }

        public ClientParamsBuilder hl(String str) {
            this.hl = str;
            return this;
        }

        public ClientParamsBuilder params(String str) {
            this.params = str;
            return this;
        }

        public String toString() {
            String str = this.hl;
            String str2 = this.gl;
            String str3 = this.visitorData;
            String str4 = this.userAgent;
            String str5 = this.clientName;
            String str6 = this.clientVersion;
            String str7 = this.continuation;
            String str8 = this.browseId;
            String str9 = this.params;
            return "ClientParams.ClientParamsBuilder(hl=" + str + ", gl=" + str2 + ", visitorData=" + str3 + ", userAgent=" + str4 + ", clientName=" + str5 + ", clientVersion=" + str6 + ", continuation=" + str7 + ", browseId=" + str8 + ", params=" + str9 + ")";
        }

        public ClientParamsBuilder userAgent(String str) {
            this.userAgent = str;
            return this;
        }

        public ClientParamsBuilder visitorData(String str) {
            this.visitorData = str;
            return this;
        }
    }

    public ClientParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.hl = str;
        this.gl = str2;
        this.visitorData = str3;
        this.userAgent = str4;
        this.clientName = str5;
        this.clientVersion = str6;
        this.continuation = str7;
        this.browseId = str8;
        this.params = str9;
    }

    public static ClientParamsBuilder builder(ClientSettings clientSettings) {
        ClientParamsBuilder clientParamsBuilder = new ClientParamsBuilder();
        clientParamsBuilder.clientName = clientSettings.getClientName();
        clientParamsBuilder.clientVersion = clientSettings.getClientVersion();
        clientParamsBuilder.visitorData = clientSettings.getVisitorData();
        clientParamsBuilder.hl = clientSettings.getHl();
        clientParamsBuilder.gl = clientSettings.getGl();
        return clientParamsBuilder;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ClientParams;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientParams)) {
            return false;
        }
        ClientParams clientParams = (ClientParams) obj;
        if (!clientParams.canEqual(this)) {
            return false;
        }
        String hl = getHl();
        String hl2 = clientParams.getHl();
        if (hl != null ? !hl.equals(hl2) : hl2 != null) {
            return false;
        }
        String gl = getGl();
        String gl2 = clientParams.getGl();
        if (gl != null ? !gl.equals(gl2) : gl2 != null) {
            return false;
        }
        String visitorData = getVisitorData();
        String visitorData2 = clientParams.getVisitorData();
        if (visitorData != null ? !visitorData.equals(visitorData2) : visitorData2 != null) {
            return false;
        }
        String userAgent = getUserAgent();
        String userAgent2 = clientParams.getUserAgent();
        if (userAgent != null ? !userAgent.equals(userAgent2) : userAgent2 != null) {
            return false;
        }
        String clientName = getClientName();
        String clientName2 = clientParams.getClientName();
        if (clientName != null ? !clientName.equals(clientName2) : clientName2 != null) {
            return false;
        }
        String clientVersion = getClientVersion();
        String clientVersion2 = clientParams.getClientVersion();
        if (clientVersion != null ? !clientVersion.equals(clientVersion2) : clientVersion2 != null) {
            return false;
        }
        String continuation = getContinuation();
        String continuation2 = clientParams.getContinuation();
        if (continuation != null ? !continuation.equals(continuation2) : continuation2 != null) {
            return false;
        }
        String browseId = getBrowseId();
        String browseId2 = clientParams.getBrowseId();
        if (browseId != null ? !browseId.equals(browseId2) : browseId2 != null) {
            return false;
        }
        String params = getParams();
        String params2 = clientParams.getParams();
        if (params != null ? params.equals(params2) : params2 == null) {
            return true;
        }
        return false;
    }

    public String getBrowseId() {
        return this.browseId;
    }

    public String getClientName() {
        return this.clientName;
    }

    public String getClientVersion() {
        return this.clientVersion;
    }

    public av3 getContext() {
        nv3 nv3Var = new nv3();
        nv3 nv3Var2 = new nv3();
        nv3Var2.t("hl", this.hl);
        nv3Var2.t("gl", this.gl);
        nv3Var2.t("visitorData", this.visitorData);
        nv3Var2.t("clientName", this.clientName);
        nv3Var2.t("clientVersion", this.clientVersion);
        nv3Var2.t("userAgent", this.userAgent);
        nv3Var.p(HostConfigType.CLIENT, nv3Var2);
        return nv3Var;
    }

    public String getContinuation() {
        return this.continuation;
    }

    public String getGl() {
        return this.gl;
    }

    public String getHl() {
        return this.hl;
    }

    public String getParams() {
        return this.params;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public String getVisitorData() {
        return this.visitorData;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        String hl = getHl();
        int i = 43;
        if (hl == null) {
            hashCode = 43;
        } else {
            hashCode = hl.hashCode();
        }
        String gl = getGl();
        int i2 = (hashCode + 59) * 59;
        if (gl == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = gl.hashCode();
        }
        int i3 = i2 + hashCode2;
        String visitorData = getVisitorData();
        int i4 = i3 * 59;
        if (visitorData == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = visitorData.hashCode();
        }
        int i5 = i4 + hashCode3;
        String userAgent = getUserAgent();
        int i6 = i5 * 59;
        if (userAgent == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = userAgent.hashCode();
        }
        int i7 = i6 + hashCode4;
        String clientName = getClientName();
        int i8 = i7 * 59;
        if (clientName == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = clientName.hashCode();
        }
        int i9 = i8 + hashCode5;
        String clientVersion = getClientVersion();
        int i10 = i9 * 59;
        if (clientVersion == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = clientVersion.hashCode();
        }
        int i11 = i10 + hashCode6;
        String continuation = getContinuation();
        int i12 = i11 * 59;
        if (continuation == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = continuation.hashCode();
        }
        int i13 = i12 + hashCode7;
        String browseId = getBrowseId();
        int i14 = i13 * 59;
        if (browseId == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = browseId.hashCode();
        }
        int i15 = i14 + hashCode8;
        String params = getParams();
        int i16 = i15 * 59;
        if (params != null) {
            i = params.hashCode();
        }
        return i16 + i;
    }

    public void setBrowseId(String str) {
        this.browseId = str;
    }

    public void setClientName(String str) {
        this.clientName = str;
    }

    public void setClientVersion(String str) {
        this.clientVersion = str;
    }

    public void setContinuation(String str) {
        this.continuation = str;
    }

    public void setGl(String str) {
        this.gl = str;
    }

    public void setHl(String str) {
        this.hl = str;
    }

    public void setParams(String str) {
        this.params = str;
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }

    public void setVisitorData(String str) {
        this.visitorData = str;
    }

    public String toJson() {
        nv3 nv3Var = new nv3();
        nv3 nv3Var2 = new nv3();
        nv3Var2.t("hl", this.hl);
        nv3Var2.t("gl", this.gl);
        nv3Var2.t("visitorData", this.visitorData);
        nv3Var2.t("clientName", this.clientName);
        nv3Var2.t("clientVersion", this.clientVersion);
        nv3Var2.t("userAgent", this.userAgent);
        nv3Var.p(HostConfigType.CLIENT, nv3Var2);
        nv3 nv3Var3 = new nv3();
        nv3Var3.p("context", nv3Var);
        if (!TextUtils.isEmpty(this.continuation)) {
            nv3Var3.t("continuation", this.continuation);
        }
        if (!TextUtils.isEmpty(this.browseId)) {
            nv3Var3.t("browseId", this.browseId);
        }
        if (!TextUtils.isEmpty(this.params)) {
            nv3Var3.t(SnapAdConstants.KEY_PARAMS, this.params);
        }
        return nv3Var3.toString();
    }

    public String toString() {
        String hl = getHl();
        String gl = getGl();
        String visitorData = getVisitorData();
        String userAgent = getUserAgent();
        String clientName = getClientName();
        String clientVersion = getClientVersion();
        String continuation = getContinuation();
        String browseId = getBrowseId();
        String params = getParams();
        return "ClientParams(hl=" + hl + ", gl=" + gl + ", visitorData=" + visitorData + ", userAgent=" + userAgent + ", clientName=" + clientName + ", clientVersion=" + clientVersion + ", continuation=" + continuation + ", browseId=" + browseId + ", params=" + params + ")";
    }
}
