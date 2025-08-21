package com.snaptube.extractor.pluginlib.common;

import androidx.annotation.Keep;
import com.snaptube.extractor.pluginlib.models.ExtractError;
@Keep
/* loaded from: classes3.dex */
public class ExtractionException extends Exception {
    private ExtractError error;
    private SiteExtractLog siteExtractLog;

    public ExtractionException(ExtractError extractError) {
        this.error = extractError;
    }

    public ExtractError getError() {
        return this.error;
    }

    public SiteExtractLog getSiteExtractLog() {
        return this.siteExtractLog;
    }

    public ExtractionException(ExtractError extractError, String str) {
        super(str);
        this.error = extractError;
    }

    public ExtractionException(ExtractError extractError, String str, Exception exc) {
        super(str, exc);
        this.error = extractError;
    }

    public ExtractionException(ExtractError extractError, String str, Exception exc, SiteExtractLog siteExtractLog) {
        this(extractError, str, exc);
        this.siteExtractLog = siteExtractLog;
    }
}
