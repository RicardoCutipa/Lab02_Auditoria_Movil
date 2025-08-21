package com.snaptube.video.videoextractor;

import com.snaptube.video.videoextractor.exception.ExtractError;
import o.la2;
/* loaded from: classes4.dex */
public class ExtractException extends Exception {
    public static final int ERR_DECIPHER = 7;
    public static final int ERR_DOWNLOAD_HTML = 4;
    public static final int ERR_DOWNLOAD_URL_ACCESS_FAIL = 102;
    public static final int ERR_EXTRACTOR_MISMATCH = 15;
    public static final int ERR_EXTRACTOR_STRATEGY = 13;
    public static final int ERR_INVALID_HTML = 5;
    public static final int ERR_INVALID_STATUS = 100;
    public static final int ERR_INVALID_URL = 1;
    public static final int ERR_IOException = 14;
    public static final int ERR_JSON_EXCEPTION = 9;
    public static final int ERR_MEDIA_PRIVATE = 104;
    public static final int ERR_MEDIA_UNAVAILABLE = 12;
    public static final int ERR_NEED_LOGIN = 101;
    @Deprecated
    public static final int ERR_NETWORK = 3;
    public static final int ERR_NOT_PLAYABLE = 10;
    public static final int ERR_PARSE = 6;
    public static final int ERR_REDIRECT_LOGIN = 105;
    public static final int ERR_SERVER = 8;
    public static final int ERR_UNKNOWN = 0;
    public static final int ERR_UNSUPPORTED_ENCODING = 2;
    public static final int ERR_VIDEO_INFO_NULL = 17;
    public static final int ERR_VIDEO_STRICT = 11;
    public static final int TIKTOK_ERR_IS_CONTENT_CLASSIFIED = 103;
    private static final long serialVersionUID = -1903728252400571709L;
    private int errCode;
    private la2 extractInfo;

    public ExtractException(ExtractError extractError, Throwable th) {
        super(extractError.getMessage(), th);
        this.errCode = extractError.getCode();
    }

    public static String safeGetMsg(Exception exc) {
        if (!(exc instanceof ExtractException) || exc.getMessage() == null) {
            return "";
        }
        return exc.getMessage();
    }

    public int getErrorCode() {
        return this.errCode;
    }

    public la2 getExtractInfo() {
        return this.extractInfo;
    }

    public void setErrorCode(int i) {
        this.errCode = i;
    }

    public void setExtractInfo(la2 la2Var) {
        this.extractInfo = la2Var;
    }

    @Override // java.lang.Throwable
    public String toString() {
        String localizedMessage = getLocalizedMessage();
        StringBuilder sb = new StringBuilder();
        sb.append(this.errCode);
        sb.append("|");
        String str = "ExtractException";
        if (localizedMessage != null) {
            str = "ExtractException: " + localizedMessage;
        }
        sb.append(str);
        return sb.toString();
    }

    public ExtractException(String str, Throwable th) {
        super(str, th);
        this.errCode = 0;
    }

    public ExtractException(String str) {
        super(str);
        this.errCode = 0;
    }

    public ExtractException(String str, la2 la2Var) {
        this(str);
        this.extractInfo = la2Var;
    }

    public ExtractException(String str, Throwable th, la2 la2Var) {
        this(str, th);
        this.extractInfo = la2Var;
    }

    public ExtractException(String str, Throwable th, la2 la2Var, int i) {
        this(str, th);
        this.extractInfo = la2Var;
        this.errCode = i;
    }

    public ExtractException(String str, la2 la2Var, int i) {
        this(str);
        this.extractInfo = la2Var;
        this.errCode = i;
    }

    public ExtractException(int i, String str) {
        this(str);
        this.errCode = i;
    }

    public ExtractException(int i, String str, Throwable th) {
        this(str, th);
        this.errCode = i;
    }
}
