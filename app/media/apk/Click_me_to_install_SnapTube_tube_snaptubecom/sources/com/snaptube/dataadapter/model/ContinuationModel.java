package com.snaptube.dataadapter.model;

import com.snaptube.dataadapter.youtube.GsonFactory;
import o.av3;
import o.qv3;
/* loaded from: classes3.dex */
public class ContinuationModel {
    private String referer;
    private String token;
    private WebCommandMetadata webCommandMetadata;

    /* loaded from: classes3.dex */
    public static class ContinuationModelBuilder {
        private String referer;
        private String token;
        private WebCommandMetadata webCommandMetadata;

        public ContinuationModel build() {
            return new ContinuationModel(this.token, this.referer, this.webCommandMetadata);
        }

        public ContinuationModelBuilder referer(String str) {
            this.referer = str;
            return this;
        }

        public String toString() {
            String str = this.token;
            String str2 = this.referer;
            WebCommandMetadata webCommandMetadata = this.webCommandMetadata;
            return "ContinuationModel.ContinuationModelBuilder(token=" + str + ", referer=" + str2 + ", webCommandMetadata=" + webCommandMetadata + ")";
        }

        public ContinuationModelBuilder token(String str) {
            this.token = str;
            return this;
        }

        public ContinuationModelBuilder webCommandMetadata(WebCommandMetadata webCommandMetadata) {
            this.webCommandMetadata = webCommandMetadata;
            return this;
        }
    }

    public ContinuationModel(String str, String str2, WebCommandMetadata webCommandMetadata) {
        this.token = str;
        this.referer = str2;
        this.webCommandMetadata = webCommandMetadata;
    }

    public static ContinuationModelBuilder builder() {
        return new ContinuationModelBuilder();
    }

    public static ContinuationModel fromJson(String str) {
        if (str == null) {
            return builder().build();
        }
        av3 b = new qv3().b(str);
        if (b.n()) {
            return (ContinuationModel) GsonFactory.getGson().n(b, ContinuationModel.class);
        }
        return builder().token(str).build();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ContinuationModel;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContinuationModel)) {
            return false;
        }
        ContinuationModel continuationModel = (ContinuationModel) obj;
        if (!continuationModel.canEqual(this)) {
            return false;
        }
        String token = getToken();
        String token2 = continuationModel.getToken();
        if (token != null ? !token.equals(token2) : token2 != null) {
            return false;
        }
        String referer = getReferer();
        String referer2 = continuationModel.getReferer();
        if (referer != null ? !referer.equals(referer2) : referer2 != null) {
            return false;
        }
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        WebCommandMetadata webCommandMetadata2 = continuationModel.getWebCommandMetadata();
        if (webCommandMetadata != null ? webCommandMetadata.equals(webCommandMetadata2) : webCommandMetadata2 == null) {
            return true;
        }
        return false;
    }

    public String getReferer() {
        return this.referer;
    }

    public String getToken() {
        return this.token;
    }

    public WebCommandMetadata getWebCommandMetadata() {
        return this.webCommandMetadata;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String token = getToken();
        int i = 43;
        if (token == null) {
            hashCode = 43;
        } else {
            hashCode = token.hashCode();
        }
        String referer = getReferer();
        int i2 = (hashCode + 59) * 59;
        if (referer == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = referer.hashCode();
        }
        int i3 = i2 + hashCode2;
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        int i4 = i3 * 59;
        if (webCommandMetadata != null) {
            i = webCommandMetadata.hashCode();
        }
        return i4 + i;
    }

    public void setReferer(String str) {
        this.referer = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setWebCommandMetadata(WebCommandMetadata webCommandMetadata) {
        this.webCommandMetadata = webCommandMetadata;
    }

    public String toJson() {
        return GsonFactory.getGson().x(this);
    }

    public String toString() {
        String token = getToken();
        String referer = getReferer();
        WebCommandMetadata webCommandMetadata = getWebCommandMetadata();
        return "ContinuationModel(token=" + token + ", referer=" + referer + ", webCommandMetadata=" + webCommandMetadata + ")";
    }
}
