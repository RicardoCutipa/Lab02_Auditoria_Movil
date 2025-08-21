package com.mobiuspace.youtube.ump;

import java.io.IOException;
/* loaded from: classes3.dex */
public class UmpException extends IOException {
    private final int errorCode;

    public UmpException(int i, String str) {
        this(i, str, null);
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public UmpException(int i, String str, Exception exc) {
        super(str, exc);
        this.errorCode = i;
    }

    public UmpException(int i, Exception exc) {
        this(i, exc.getMessage(), exc);
    }
}
