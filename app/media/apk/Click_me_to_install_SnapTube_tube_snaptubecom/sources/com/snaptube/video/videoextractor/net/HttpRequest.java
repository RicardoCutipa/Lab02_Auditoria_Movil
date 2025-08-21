package com.snaptube.video.videoextractor.net;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class HttpRequest {
    public static final int ENCODE_BASE64 = 2;
    public static final int ENCODE_UTF_8 = 1;
    public static final int FOLLOW_REDIRECTION_BEHAVIOR_EXECUTOR = 2;
    public static final int FOLLOW_REDIRECTION_BEHAVIOR_LIBRARY = 1;
    public static final int FOLLOW_REDIRECTION_BEHAVIOR_NOT_ALLOWED = 0;
    public static final String KEY_HTTP_PROTOCOL = "http_protocol";
    public static final String KEY_USE_HOST_APP_REQUEST = "use_host_app_request";
    public static final String VALUE_HTTP_1_1 = "http1_1";
    public static final String VALUE_HTTP_2 = "http2";
    private boolean allowErrorHttpCode;
    private Map<String, Object> customParams;
    private String data;
    private String method;
    private String proxyGroup;
    private String url;
    @Deprecated
    private boolean followRedirection = true;
    private int followRedirectBehavior = 1;
    private int maxBodySize = 4194304;
    private int dataEncodeType = 1;
    private List<HttpHeader> headers = new ArrayList();

    public void addAllHeaders(List<HttpHeader> list) {
        this.headers.addAll(list);
    }

    public boolean canEqual(Object obj) {
        return obj instanceof HttpRequest;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HttpRequest)) {
            return false;
        }
        HttpRequest httpRequest = (HttpRequest) obj;
        if (!httpRequest.canEqual(this)) {
            return false;
        }
        String proxyGroup = getProxyGroup();
        String proxyGroup2 = httpRequest.getProxyGroup();
        if (proxyGroup != null ? !proxyGroup.equals(proxyGroup2) : proxyGroup2 != null) {
            return false;
        }
        String method = getMethod();
        String method2 = httpRequest.getMethod();
        if (method != null ? !method.equals(method2) : method2 != null) {
            return false;
        }
        String url = getUrl();
        String url2 = httpRequest.getUrl();
        if (url != null ? !url.equals(url2) : url2 != null) {
            return false;
        }
        List<HttpHeader> headers = getHeaders();
        List<HttpHeader> headers2 = httpRequest.getHeaders();
        if (headers != null ? !headers.equals(headers2) : headers2 != null) {
            return false;
        }
        if (isFollowRedirection() != httpRequest.isFollowRedirection() || getFollowRedirectBehavior() != httpRequest.getFollowRedirectBehavior()) {
            return false;
        }
        Map<String, Object> customParams = getCustomParams();
        Map<String, Object> customParams2 = httpRequest.getCustomParams();
        if (customParams != null ? !customParams.equals(customParams2) : customParams2 != null) {
            return false;
        }
        if (getMaxBodySize() != httpRequest.getMaxBodySize()) {
            return false;
        }
        String data = getData();
        String data2 = httpRequest.getData();
        if (data != null ? !data.equals(data2) : data2 != null) {
            return false;
        }
        if (getDataEncodeType() == httpRequest.getDataEncodeType() && isAllowErrorHttpCode() == httpRequest.isAllowErrorHttpCode()) {
            return true;
        }
        return false;
    }

    public Map<String, Object> getCustomParams() {
        return this.customParams;
    }

    public String getData() {
        return this.data;
    }

    public int getDataEncodeType() {
        return this.dataEncodeType;
    }

    public int getFollowRedirectBehavior() {
        return this.followRedirectBehavior;
    }

    public List<HttpHeader> getHeaders() {
        return this.headers;
    }

    public int getMaxBodySize() {
        return this.maxBodySize;
    }

    public String getMethod() {
        return this.method;
    }

    public String getProxyGroup() {
        return this.proxyGroup;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i;
        int hashCode5;
        String proxyGroup = getProxyGroup();
        int i2 = 0;
        if (proxyGroup == null) {
            hashCode = 0;
        } else {
            hashCode = proxyGroup.hashCode();
        }
        String method = getMethod();
        int i3 = (hashCode + 31) * 31;
        if (method == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = method.hashCode();
        }
        int i4 = i3 + hashCode2;
        String url = getUrl();
        int i5 = i4 * 31;
        if (url == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = url.hashCode();
        }
        int i6 = i5 + hashCode3;
        List<HttpHeader> headers = getHeaders();
        int i7 = i6 * 31;
        if (headers == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = headers.hashCode();
        }
        int i8 = (i7 + hashCode4) * 31;
        int i9 = 1237;
        if (isFollowRedirection()) {
            i = 1231;
        } else {
            i = 1237;
        }
        int followRedirectBehavior = ((i8 + i) * 31) + getFollowRedirectBehavior();
        Map<String, Object> customParams = getCustomParams();
        int i10 = followRedirectBehavior * 31;
        if (customParams == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = customParams.hashCode();
        }
        int maxBodySize = ((i10 + hashCode5) * 31) + getMaxBodySize();
        String data = getData();
        int i11 = maxBodySize * 31;
        if (data != null) {
            i2 = data.hashCode();
        }
        int dataEncodeType = (((i11 + i2) * 31) + getDataEncodeType()) * 31;
        if (isAllowErrorHttpCode()) {
            i9 = 1231;
        }
        return dataEncodeType + i9;
    }

    public boolean isAllowErrorHttpCode() {
        return this.allowErrorHttpCode;
    }

    @Deprecated
    public boolean isFollowRedirection() {
        return this.followRedirection;
    }

    public void setAllowErrorHttpCode(boolean z) {
        this.allowErrorHttpCode = z;
    }

    public void setCustomParams(Map<String, Object> map) {
        this.customParams = map;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setDataEncodeType(int i) {
        this.dataEncodeType = i;
    }

    public void setFollowRedirectBehavior(int i) {
        boolean z;
        this.followRedirectBehavior = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.followRedirection = z;
    }

    public void setHeaders(List<HttpHeader> list) {
        this.headers = list;
    }

    public void setMaxBodySize(int i) {
        this.maxBodySize = i;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setProxyGroup(String str) {
        this.proxyGroup = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "HttpRequest(proxyGroup=" + getProxyGroup() + ", method=" + getMethod() + ", url=" + getUrl() + ", headers=" + getHeaders() + ", followRedirection=" + isFollowRedirection() + ", followRedirectBehavior=" + getFollowRedirectBehavior() + ", customParams=" + getCustomParams() + ", maxBodySize=" + getMaxBodySize() + ", data=" + getData() + ", dataEncodeType=" + getDataEncodeType() + ", allowErrorHttpCode=" + isAllowErrorHttpCode() + ")";
    }
}
