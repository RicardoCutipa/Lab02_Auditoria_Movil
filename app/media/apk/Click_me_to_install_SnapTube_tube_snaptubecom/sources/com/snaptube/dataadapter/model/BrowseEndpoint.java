package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class BrowseEndpoint {
    private String browseId;
    private String canonicalBaseUrl;
    private String params;

    /* loaded from: classes3.dex */
    public static class BrowseEndpointBuilder {
        private String browseId;
        private String canonicalBaseUrl;
        private String params;

        public BrowseEndpointBuilder browseId(String str) {
            this.browseId = str;
            return this;
        }

        public BrowseEndpoint build() {
            return new BrowseEndpoint(this.browseId, this.params, this.canonicalBaseUrl);
        }

        public BrowseEndpointBuilder canonicalBaseUrl(String str) {
            this.canonicalBaseUrl = str;
            return this;
        }

        public BrowseEndpointBuilder params(String str) {
            this.params = str;
            return this;
        }

        public String toString() {
            String str = this.browseId;
            String str2 = this.params;
            String str3 = this.canonicalBaseUrl;
            return "BrowseEndpoint.BrowseEndpointBuilder(browseId=" + str + ", params=" + str2 + ", canonicalBaseUrl=" + str3 + ")";
        }
    }

    public BrowseEndpoint(String str, String str2, String str3) {
        this.browseId = str;
        this.params = str2;
        this.canonicalBaseUrl = str3;
    }

    public static BrowseEndpointBuilder builder() {
        return new BrowseEndpointBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof BrowseEndpoint;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrowseEndpoint)) {
            return false;
        }
        BrowseEndpoint browseEndpoint = (BrowseEndpoint) obj;
        if (!browseEndpoint.canEqual(this)) {
            return false;
        }
        String browseId = getBrowseId();
        String browseId2 = browseEndpoint.getBrowseId();
        if (browseId != null ? !browseId.equals(browseId2) : browseId2 != null) {
            return false;
        }
        String params = getParams();
        String params2 = browseEndpoint.getParams();
        if (params != null ? !params.equals(params2) : params2 != null) {
            return false;
        }
        String canonicalBaseUrl = getCanonicalBaseUrl();
        String canonicalBaseUrl2 = browseEndpoint.getCanonicalBaseUrl();
        if (canonicalBaseUrl != null ? canonicalBaseUrl.equals(canonicalBaseUrl2) : canonicalBaseUrl2 == null) {
            return true;
        }
        return false;
    }

    public String getBrowseId() {
        return this.browseId;
    }

    public String getCanonicalBaseUrl() {
        return this.canonicalBaseUrl;
    }

    public String getParams() {
        return this.params;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String browseId = getBrowseId();
        int i = 43;
        if (browseId == null) {
            hashCode = 43;
        } else {
            hashCode = browseId.hashCode();
        }
        String params = getParams();
        int i2 = (hashCode + 59) * 59;
        if (params == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = params.hashCode();
        }
        int i3 = i2 + hashCode2;
        String canonicalBaseUrl = getCanonicalBaseUrl();
        int i4 = i3 * 59;
        if (canonicalBaseUrl != null) {
            i = canonicalBaseUrl.hashCode();
        }
        return i4 + i;
    }

    public void setBrowseId(String str) {
        this.browseId = str;
    }

    public void setCanonicalBaseUrl(String str) {
        this.canonicalBaseUrl = str;
    }

    public void setParams(String str) {
        this.params = str;
    }

    public String toString() {
        String browseId = getBrowseId();
        String params = getParams();
        String canonicalBaseUrl = getCanonicalBaseUrl();
        return "BrowseEndpoint(browseId=" + browseId + ", params=" + params + ", canonicalBaseUrl=" + canonicalBaseUrl + ")";
    }
}
