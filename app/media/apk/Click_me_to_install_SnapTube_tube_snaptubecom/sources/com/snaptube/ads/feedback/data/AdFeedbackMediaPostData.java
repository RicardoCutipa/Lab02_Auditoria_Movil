package com.snaptube.ads.feedback.data;

import androidx.annotation.Keep;
@Keep
/* loaded from: classes3.dex */
public class AdFeedbackMediaPostData {
    private String bucket;
    private String fileName;
    private String format;
    private String url;

    public String getBucket() {
        return this.bucket;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getFormat() {
        return this.format;
    }

    public String getUrl() {
        return this.url;
    }

    public void setBucket(String str) {
        this.bucket = str;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
