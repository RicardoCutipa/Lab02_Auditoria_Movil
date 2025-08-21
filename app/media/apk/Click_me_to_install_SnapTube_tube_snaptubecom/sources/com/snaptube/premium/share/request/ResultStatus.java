package com.snaptube.premium.share.request;

import java.io.Serializable;
/* loaded from: classes4.dex */
public class ResultStatus implements Serializable {
    static ResultStatus LOCAL = new ResultStatus(-47, "local generated");
    int statusCode;
    String statusDescription;

    public ResultStatus(int i, String str) {
        this.statusCode = i;
        this.statusDescription = str;
    }
}
