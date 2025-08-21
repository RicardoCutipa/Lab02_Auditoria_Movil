package com.snaptube.extractor.pluginlib.common;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
@Keep
/* loaded from: classes3.dex */
public class ExtractException extends Exception {
    public static final int ERR_ADDON_EXTRACT = 19;
    public static final int ERR_CONTENT_INCOMPLETE = 27;
    public static final int ERR_DECIPHER = 7;
    public static final int ERR_DISABLE_RETRY = 16;
    public static final int ERR_DOWNLOAD_HTML = 4;
    public static final int ERR_EXTRACTOR_STRATEGY = 13;
    public static final int ERR_HLS_LIVE_STREAM = 17;
    public static final int ERR_HOST_COMPAT = 21;
    public static final int ERR_HTTP_ERROR = 18;
    public static final int ERR_INVALID_HTML = 5;
    public static final int ERR_INVALID_URL = 1;
    public static final int ERR_JSON_EXCEPTION = 9;
    public static final int ERR_LOGIN_REQUIRED_AGE_GATED = 102;
    public static final int ERR_LOGIN_REQUIRED_BOT = 101;
    public static final int ERR_LOGIN_REQUIRED_OTHER = 103;
    public static final int ERR_LOGIN_REQUIRED_UPPER = 199;
    public static final int ERR_LOGIN_STATUS = 100;
    public static final int ERR_MEDIA_UNAVAILABLE = 12;
    public static final int ERR_NETWORK = 3;
    public static final int ERR_NETWORK_IO_EXCEPTION = 14;
    public static final int ERR_NOT_PLAYABLE = 10;
    public static final int ERR_ONESIE_REQUEST = 25;
    public static final int ERR_OTHER_IO_EXCEPTION = 26;
    public static final int ERR_PARSE = 6;
    public static final int ERR_PLAYER_JS = 22;
    public static final int ERR_POTOKEN_EXPERIMENTS_BROKEN_FORMAT = 23;
    public static final int ERR_POTOKEN_EXTRACT_FAIL = 24;
    public static final int ERR_REGEX = 20;
    public static final int ERR_SERVER = 8;
    public static final int ERR_UNKNOWN = 0;
    public static final int ERR_UNSUPPORTED_ENCODING = 2;
    public static final int ERR_VIDEO_STRICT = 11;
    public static final int ERR_YOUTUBE_DOWNLOAD_HOST_PAGE = 15;
    private int code;
    private String extraMsg;
    private SiteExtractLog extractLog;
    private String reason;
    private String subreason;

    public ExtractException(Throwable th) {
        this(0, th);
    }

    public static String getDetailMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int indexOf = str.indexOf("] |");
        if (indexOf > 0) {
            return str.substring(indexOf + 3);
        }
        int indexOf2 = str.indexOf("] ");
        if (indexOf2 > 0) {
            return str.substring(indexOf2 + 2);
        }
        return str;
    }

    public int getErrorCode() {
        return this.code;
    }

    public String getReason() {
        return this.reason;
    }

    public SiteExtractLog getSiteExtractLog() {
        return this.extractLog;
    }

    public String getSubreason() {
        return this.subreason;
    }

    public void setErrorCode(int i) {
        this.code = i;
    }

    public void setExtraMsg(String str) {
        this.extraMsg = str;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setSiteExtractLog(SiteExtractLog siteExtractLog) {
        this.extractLog = siteExtractLog;
    }

    public void setSubreason(String str) {
        this.subreason = str;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String toString() {
        String message = getMessage();
        if (TextUtils.isEmpty(message)) {
            message = super.toString();
        }
        if (!TextUtils.isEmpty(this.extraMsg)) {
            return message + " extra:" + this.extraMsg;
        }
        return message;
    }

    public ExtractException(int i, String str) {
        super("[" + i + "] " + str);
        this.code = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExtractException(int r3, java.lang.Throwable r4) {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "["
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = "] "
            r0.append(r1)
            if (r4 == 0) goto L19
            java.lang.String r1 = r4.getMessage()
            goto L1b
        L19:
            java.lang.String r1 = ""
        L1b:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.<init>(r0, r4)
            r2.code = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.extractor.pluginlib.common.ExtractException.<init>(int, java.lang.Throwable):void");
    }

    public ExtractException(int i, String str, Throwable th) {
        super("[" + i + "] " + str, th);
        this.code = i;
    }

    public ExtractException(int i, String str, @NonNull SiteExtractLog siteExtractLog) {
        this(i, str);
        this.extractLog = siteExtractLog;
    }

    public ExtractException(int i, Exception exc, @NonNull SiteExtractLog siteExtractLog) {
        this(i, exc);
        this.extractLog = siteExtractLog;
    }

    public ExtractException(int i, String str, Exception exc, @NonNull SiteExtractLog siteExtractLog) {
        this(i, str, exc);
        this.extractLog = siteExtractLog;
    }
}
