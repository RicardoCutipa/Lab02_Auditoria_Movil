package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class ServiceEndpoint {
    private String clickTrackingParams;
    private String csn;
    private String data;
    private String sessionToken;
    private CommandType type;
    private WebCommandMetadata webCommandMetadata;

    /* loaded from: classes3.dex */
    public static class ServiceEndpointBuilder {
        private String clickTrackingParams;
        private String csn;
        private String data;
        private String sessionToken;
        private CommandType type;
        private WebCommandMetadata webCommandMetadata;

        public ServiceEndpoint build() {
            return new ServiceEndpoint(this.clickTrackingParams, this.type, this.webCommandMetadata, this.csn, this.sessionToken, this.data);
        }

        public ServiceEndpointBuilder clickTrackingParams(String str) {
            this.clickTrackingParams = str;
            return this;
        }

        public ServiceEndpointBuilder csn(String str) {
            this.csn = str;
            return this;
        }

        public ServiceEndpointBuilder data(String str) {
            this.data = str;
            return this;
        }

        public ServiceEndpointBuilder sessionToken(String str) {
            this.sessionToken = str;
            return this;
        }

        public String toString() {
            String str = this.clickTrackingParams;
            CommandType commandType = this.type;
            WebCommandMetadata webCommandMetadata = this.webCommandMetadata;
            String str2 = this.csn;
            String str3 = this.sessionToken;
            String str4 = this.data;
            return "ServiceEndpoint.ServiceEndpointBuilder(clickTrackingParams=" + str + ", type=" + commandType + ", webCommandMetadata=" + webCommandMetadata + ", csn=" + str2 + ", sessionToken=" + str3 + ", data=" + str4 + ")";
        }

        public ServiceEndpointBuilder type(CommandType commandType) {
            this.type = commandType;
            return this;
        }

        public ServiceEndpointBuilder webCommandMetadata(WebCommandMetadata webCommandMetadata) {
            this.webCommandMetadata = webCommandMetadata;
            return this;
        }
    }

    public ServiceEndpoint(String str, CommandType commandType, WebCommandMetadata webCommandMetadata, String str2, String str3, String str4) {
        this.clickTrackingParams = str;
        this.type = commandType;
        this.webCommandMetadata = webCommandMetadata;
        this.csn = str2;
        this.sessionToken = str3;
        this.data = str4;
    }

    public static ServiceEndpointBuilder builder() {
        return new ServiceEndpointBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ServiceEndpoint;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ServiceEndpoint)) {
            return false;
        }
        ServiceEndpoint serviceEndpoint = (ServiceEndpoint) obj;
        if (!serviceEndpoint.canEqual(this)) {
            return false;
        }
        String clickTrackingParams = getClickTrackingParams();
        String clickTrackingParams2 = serviceEndpoint.getClickTrackingParams();
        if (clickTrackingParams != null ? !clickTrackingParams.equals(clickTrackingParams2) : clickTrackingParams2 != null) {
            return false;
        }
        CommandType type = getType();
        CommandType type2 = serviceEndpoint.getType();
        if (type != null ? !type.equals(type2) : type2 != null) {
            return false;
        }
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        WebCommandMetadata webCommandMetadata2 = serviceEndpoint.getWebCommandMetadata();
        if (webCommandMetadata != null ? !webCommandMetadata.equals(webCommandMetadata2) : webCommandMetadata2 != null) {
            return false;
        }
        String csn = getCsn();
        String csn2 = serviceEndpoint.getCsn();
        if (csn != null ? !csn.equals(csn2) : csn2 != null) {
            return false;
        }
        String sessionToken = getSessionToken();
        String sessionToken2 = serviceEndpoint.getSessionToken();
        if (sessionToken != null ? !sessionToken.equals(sessionToken2) : sessionToken2 != null) {
            return false;
        }
        String data = getData();
        String data2 = serviceEndpoint.getData();
        if (data != null ? data.equals(data2) : data2 == null) {
            return true;
        }
        return false;
    }

    public String getClickTrackingParams() {
        return this.clickTrackingParams;
    }

    public String getCsn() {
        return this.csn;
    }

    public String getData() {
        return this.data;
    }

    public String getSessionToken() {
        return this.sessionToken;
    }

    public CommandType getType() {
        return this.type;
    }

    public WebCommandMetadata getWebCommandMetadata() {
        return this.webCommandMetadata;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String clickTrackingParams = getClickTrackingParams();
        int i = 43;
        if (clickTrackingParams == null) {
            hashCode = 43;
        } else {
            hashCode = clickTrackingParams.hashCode();
        }
        CommandType type = getType();
        int i2 = (hashCode + 59) * 59;
        if (type == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = type.hashCode();
        }
        int i3 = i2 + hashCode2;
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        int i4 = i3 * 59;
        if (webCommandMetadata == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = webCommandMetadata.hashCode();
        }
        int i5 = i4 + hashCode3;
        String csn = getCsn();
        int i6 = i5 * 59;
        if (csn == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = csn.hashCode();
        }
        int i7 = i6 + hashCode4;
        String sessionToken = getSessionToken();
        int i8 = i7 * 59;
        if (sessionToken == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = sessionToken.hashCode();
        }
        int i9 = i8 + hashCode5;
        String data = getData();
        int i10 = i9 * 59;
        if (data != null) {
            i = data.hashCode();
        }
        return i10 + i;
    }

    public void setClickTrackingParams(String str) {
        this.clickTrackingParams = str;
    }

    public void setCsn(String str) {
        this.csn = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setSessionToken(String str) {
        this.sessionToken = str;
    }

    public void setType(CommandType commandType) {
        this.type = commandType;
    }

    public void setWebCommandMetadata(WebCommandMetadata webCommandMetadata) {
        this.webCommandMetadata = webCommandMetadata;
    }

    public String toString() {
        String clickTrackingParams = getClickTrackingParams();
        CommandType type = getType();
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        String csn = getCsn();
        String sessionToken = getSessionToken();
        String data = getData();
        return "ServiceEndpoint(clickTrackingParams=" + clickTrackingParams + ", type=" + type + ", webCommandMetadata=" + webCommandMetadata + ", csn=" + csn + ", sessionToken=" + sessionToken + ", data=" + data + ")";
    }
}
