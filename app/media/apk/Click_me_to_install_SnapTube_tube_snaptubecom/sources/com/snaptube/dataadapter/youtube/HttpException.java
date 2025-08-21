package com.snaptube.dataadapter.youtube;

import java.io.IOException;
/* loaded from: classes3.dex */
public class HttpException extends IOException {
    private final int statusCode;

    public HttpException(int i) {
        this.statusCode = i;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public HttpException(int i, String str) {
        super(str);
        this.statusCode = i;
    }

    public HttpException(int i, String str, Throwable th) {
        super(str, th);
        this.statusCode = i;
    }

    public HttpException(int i, Throwable th) {
        super(th);
        this.statusCode = i;
    }
}
