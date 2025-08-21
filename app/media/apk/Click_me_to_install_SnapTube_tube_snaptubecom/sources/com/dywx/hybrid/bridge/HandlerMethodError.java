package com.dywx.hybrid.bridge;
/* loaded from: classes2.dex */
public class HandlerMethodError extends Exception {
    public HandlerMethodError(Throwable th) {
        super(th);
    }

    public HandlerMethodError(String str) {
        super(str);
    }

    public HandlerMethodError(String str, Throwable th) {
        super(str, th);
    }
}
