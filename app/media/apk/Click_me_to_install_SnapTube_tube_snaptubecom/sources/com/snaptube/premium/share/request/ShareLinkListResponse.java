package com.snaptube.premium.share.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import o.u87;
/* loaded from: classes4.dex */
public class ShareLinkListResponse implements Serializable, u87 {
    public String content;
    public String message;
    public ResultStatus resultStatus;
    public List<SharelinkResponse> results;

    public ShareLinkListResponse() {
        this.results = new ArrayList();
    }

    @Override // o.u87
    public ResultStatus getResultStatus() {
        return this.resultStatus;
    }

    public ShareLinkListResponse(List<SharelinkResponse> list, String str) {
        this.results = list;
        this.message = str;
        this.resultStatus = ResultStatus.LOCAL;
    }
}
