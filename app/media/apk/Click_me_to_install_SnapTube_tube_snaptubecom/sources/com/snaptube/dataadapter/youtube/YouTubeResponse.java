package com.snaptube.dataadapter.youtube;

import com.snaptube.dataadapter.model.AdapterResult;
import java.util.HashMap;
import o.av3;
import o.m73;
import o.nv3;
import o.ou3;
/* loaded from: classes3.dex */
public class YouTubeResponse {
    private Object cacheData;
    private String csn;
    private String page;
    private av3 responseNode;
    private av3 rootNode;
    private String xsrfToken;

    /* loaded from: classes3.dex */
    public static class YouTubeResponseBuilder {
        private Object cacheData;
        private String csn;
        private String page;
        private av3 responseNode;
        private av3 rootNode;
        private String xsrfToken;

        public YouTubeResponse build() {
            return new YouTubeResponse(this.page, this.xsrfToken, this.csn, this.responseNode, this.rootNode, this.cacheData);
        }

        public YouTubeResponseBuilder cacheData(Object obj) {
            this.cacheData = obj;
            return this;
        }

        public YouTubeResponseBuilder csn(String str) {
            this.csn = str;
            return this;
        }

        public YouTubeResponseBuilder page(String str) {
            this.page = str;
            return this;
        }

        public YouTubeResponseBuilder responseNode(av3 av3Var) {
            this.responseNode = av3Var;
            return this;
        }

        public YouTubeResponseBuilder rootNode(av3 av3Var) {
            this.rootNode = av3Var;
            return this;
        }

        public String toString() {
            String str = this.page;
            String str2 = this.xsrfToken;
            String str3 = this.csn;
            av3 av3Var = this.responseNode;
            av3 av3Var2 = this.rootNode;
            Object obj = this.cacheData;
            return "YouTubeResponse.YouTubeResponseBuilder(page=" + str + ", xsrfToken=" + str2 + ", csn=" + str3 + ", responseNode=" + av3Var + ", rootNode=" + av3Var2 + ", cacheData=" + obj + ")";
        }

        public YouTubeResponseBuilder xsrfToken(String str) {
            this.xsrfToken = str;
            return this;
        }
    }

    public YouTubeResponse(String str, String str2, String str3, av3 av3Var, av3 av3Var2, Object obj) {
        this.page = str;
        this.xsrfToken = str2;
        this.csn = str3;
        this.responseNode = av3Var;
        this.rootNode = av3Var2;
        this.cacheData = obj;
    }

    public static YouTubeResponseBuilder builder() {
        return new YouTubeResponseBuilder();
    }

    public static YouTubeResponse fromJson(av3 av3Var) {
        av3 av3Var2;
        String str;
        String str2;
        nv3 parseResponseNode = parseResponseNode(av3Var);
        if (parseResponseNode.z("response")) {
            av3Var2 = parseResponseNode.v("response");
        } else if (parseResponseNode.z("data")) {
            av3Var2 = parseResponseNode.v("data");
        } else {
            av3Var2 = parseResponseNode;
        }
        YouTubeResponseBuilder rootNode = builder().rootNode(av3Var);
        String str3 = null;
        if (parseResponseNode.z("csn")) {
            str = parseResponseNode.v("csn").k();
        } else {
            str = null;
        }
        YouTubeResponseBuilder csn = rootNode.csn(str);
        if (parseResponseNode.z(Constants.XSRF_TOKEN)) {
            str2 = parseResponseNode.v(Constants.XSRF_TOKEN).k();
        } else {
            str2 = null;
        }
        YouTubeResponseBuilder xsrfToken = csn.xsrfToken(str2);
        if (parseResponseNode.z("page")) {
            str3 = parseResponseNode.v("page").k();
        }
        return xsrfToken.page(str3).responseNode(av3Var2).build();
    }

    public static YouTubeResponse fromJsonMobile(String str, av3 av3Var) {
        String str2;
        boolean equals = "1".equals(m73.m(str).q("ajax"));
        nv3 parseResponseNode = parseResponseNode(av3Var);
        if (equals) {
            str2 = "content";
        } else {
            str2 = "response";
        }
        return builder().csn(YouTubeJsonUtil.getString(parseResponseNode.v("csn"))).rootNode(av3Var).responseNode(parseResponseNode.v(str2)).build();
    }

    private static nv3 parseResponseNode(av3 av3Var) {
        nv3 nv3Var = null;
        if (av3Var.l()) {
            ou3 f = av3Var.f();
            for (int i = 0; i < f.size(); i++) {
                if (f.r(i).n()) {
                    nv3 g = f.r(i).g();
                    if (g.z("response")) {
                        nv3Var = g;
                    }
                }
            }
        } else if (av3Var.n() && (av3Var.g().z("response") || av3Var.g().z("data") || av3Var.g().z("responseContext"))) {
            nv3Var = av3Var.g();
        }
        if (nv3Var != null) {
            return nv3Var;
        }
        throw new ReloadException("Not find response node");
    }

    public <T> AdapterResult<T> buildAdapterResult(T t) {
        HashMap hashMap = new HashMap();
        hashMap.put(Constants.XSRF_TOKEN, this.xsrfToken);
        hashMap.put("csn", this.csn);
        return AdapterResult.builder().data(t).sessionMeta(hashMap).build();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof YouTubeResponse;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YouTubeResponse)) {
            return false;
        }
        YouTubeResponse youTubeResponse = (YouTubeResponse) obj;
        if (!youTubeResponse.canEqual(this)) {
            return false;
        }
        String page = getPage();
        String page2 = youTubeResponse.getPage();
        if (page != null ? !page.equals(page2) : page2 != null) {
            return false;
        }
        String xsrfToken = getXsrfToken();
        String xsrfToken2 = youTubeResponse.getXsrfToken();
        if (xsrfToken != null ? !xsrfToken.equals(xsrfToken2) : xsrfToken2 != null) {
            return false;
        }
        String csn = getCsn();
        String csn2 = youTubeResponse.getCsn();
        if (csn != null ? !csn.equals(csn2) : csn2 != null) {
            return false;
        }
        av3 responseNode = getResponseNode();
        av3 responseNode2 = youTubeResponse.getResponseNode();
        if (responseNode != null ? !responseNode.equals(responseNode2) : responseNode2 != null) {
            return false;
        }
        av3 rootNode = getRootNode();
        av3 rootNode2 = youTubeResponse.getRootNode();
        if (rootNode != null ? !rootNode.equals(rootNode2) : rootNode2 != null) {
            return false;
        }
        Object cacheData = getCacheData();
        Object cacheData2 = youTubeResponse.getCacheData();
        if (cacheData != null ? cacheData.equals(cacheData2) : cacheData2 == null) {
            return true;
        }
        return false;
    }

    public Object getCacheData() {
        return this.cacheData;
    }

    public String getCsn() {
        return this.csn;
    }

    public String getPage() {
        return this.page;
    }

    public av3 getResponseNode() {
        av3 av3Var = this.responseNode;
        if (av3Var != null) {
            return av3Var;
        }
        return this.rootNode;
    }

    public av3 getRootNode() {
        return this.rootNode;
    }

    public String getXsrfToken() {
        return this.xsrfToken;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String page = getPage();
        int i = 43;
        if (page == null) {
            hashCode = 43;
        } else {
            hashCode = page.hashCode();
        }
        String xsrfToken = getXsrfToken();
        int i2 = (hashCode + 59) * 59;
        if (xsrfToken == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = xsrfToken.hashCode();
        }
        int i3 = i2 + hashCode2;
        String csn = getCsn();
        int i4 = i3 * 59;
        if (csn == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = csn.hashCode();
        }
        int i5 = i4 + hashCode3;
        av3 responseNode = getResponseNode();
        int i6 = i5 * 59;
        if (responseNode == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = responseNode.hashCode();
        }
        int i7 = i6 + hashCode4;
        av3 rootNode = getRootNode();
        int i8 = i7 * 59;
        if (rootNode == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = rootNode.hashCode();
        }
        int i9 = i8 + hashCode5;
        Object cacheData = getCacheData();
        int i10 = i9 * 59;
        if (cacheData != null) {
            i = cacheData.hashCode();
        }
        return i10 + i;
    }

    public void setCacheData(Object obj) {
        this.cacheData = obj;
    }

    public void setCsn(String str) {
        this.csn = str;
    }

    public void setPage(String str) {
        this.page = str;
    }

    public void setResponseNode(av3 av3Var) {
        this.responseNode = av3Var;
    }

    public void setRootNode(av3 av3Var) {
        this.rootNode = av3Var;
    }

    public void setXsrfToken(String str) {
        this.xsrfToken = str;
    }

    public String toString() {
        String page = getPage();
        String xsrfToken = getXsrfToken();
        String csn = getCsn();
        av3 responseNode = getResponseNode();
        av3 rootNode = getRootNode();
        Object cacheData = getCacheData();
        return "YouTubeResponse(page=" + page + ", xsrfToken=" + xsrfToken + ", csn=" + csn + ", responseNode=" + responseNode + ", rootNode=" + rootNode + ", cacheData=" + cacheData + ")";
    }
}
