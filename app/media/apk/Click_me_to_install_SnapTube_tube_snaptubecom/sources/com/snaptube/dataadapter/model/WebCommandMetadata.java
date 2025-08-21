package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class WebCommandMetadata {
    private String apiUrl;
    private boolean sendPost;
    private String url;

    /* loaded from: classes3.dex */
    public static class WebCommandMetadataBuilder {
        private String apiUrl;
        private boolean sendPost;
        private String url;

        public WebCommandMetadataBuilder apiUrl(String str) {
            this.apiUrl = str;
            return this;
        }

        public WebCommandMetadata build() {
            return new WebCommandMetadata(this.url, this.sendPost, this.apiUrl);
        }

        public WebCommandMetadataBuilder sendPost(boolean z) {
            this.sendPost = z;
            return this;
        }

        public String toString() {
            String str = this.url;
            boolean z = this.sendPost;
            String str2 = this.apiUrl;
            return "WebCommandMetadata.WebCommandMetadataBuilder(url=" + str + ", sendPost=" + z + ", apiUrl=" + str2 + ")";
        }

        public WebCommandMetadataBuilder url(String str) {
            this.url = str;
            return this;
        }
    }

    public WebCommandMetadata(String str, boolean z, String str2) {
        this.url = str;
        this.sendPost = z;
        this.apiUrl = str2;
    }

    public static WebCommandMetadataBuilder builder() {
        return new WebCommandMetadataBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof WebCommandMetadata;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebCommandMetadata)) {
            return false;
        }
        WebCommandMetadata webCommandMetadata = (WebCommandMetadata) obj;
        if (!webCommandMetadata.canEqual(this) || isSendPost() != webCommandMetadata.isSendPost()) {
            return false;
        }
        String url = getUrl();
        String url2 = webCommandMetadata.getUrl();
        if (url != null ? !url.equals(url2) : url2 != null) {
            return false;
        }
        String apiUrl = getApiUrl();
        String apiUrl2 = webCommandMetadata.getApiUrl();
        if (apiUrl != null ? apiUrl.equals(apiUrl2) : apiUrl2 == null) {
            return true;
        }
        return false;
    }

    public String getApiUrl() {
        return this.apiUrl;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int i;
        int hashCode;
        if (isSendPost()) {
            i = 79;
        } else {
            i = 97;
        }
        String url = getUrl();
        int i2 = (i + 59) * 59;
        int i3 = 43;
        if (url == null) {
            hashCode = 43;
        } else {
            hashCode = url.hashCode();
        }
        int i4 = i2 + hashCode;
        String apiUrl = getApiUrl();
        int i5 = i4 * 59;
        if (apiUrl != null) {
            i3 = apiUrl.hashCode();
        }
        return i5 + i3;
    }

    public boolean isSendPost() {
        return this.sendPost;
    }

    public void setApiUrl(String str) {
        this.apiUrl = str;
    }

    public void setSendPost(boolean z) {
        this.sendPost = z;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        String url = getUrl();
        boolean isSendPost = isSendPost();
        String apiUrl = getApiUrl();
        return "WebCommandMetadata(url=" + url + ", sendPost=" + isSendPost + ", apiUrl=" + apiUrl + ")";
    }
}
