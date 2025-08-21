package com.wandoujia.rpc.http.exception;
/* loaded from: classes4.dex */
public class HttpException extends Exception {
    private static final long serialVersionUID = -3072988987189952939L;
    private final int statusCode;

    public HttpException(int i, String str) {
        super(str);
        this.statusCode = i;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
