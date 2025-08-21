package com.snaptube.premium.log;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import okhttp3.internal.http2.StreamResetException;
/* loaded from: classes4.dex */
public class NonFatalConsts {

    @Target({ElementType.PARAMETER, ElementType.METHOD, ElementType.FIELD})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface NonFatalKey {
    }

    public static boolean a(Throwable th) {
        if (th.getMessage() != null && th.getMessage().startsWith("Ignore non-fatal")) {
            return true;
        }
        return th instanceof UnsupportedOperationException;
    }

    public static boolean b(Throwable th) {
        while (th != null) {
            if (a(th)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static boolean c(Throwable th) {
        while (th != null) {
            if (((th instanceof RuntimeException) && "getFeedMusic not supported in engine: pbj_pc".equals(th.getMessage())) || a(th)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static boolean d(Throwable th) {
        while (th != null) {
            if (e(th)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static boolean e(Throwable th) {
        if (th == null) {
            return false;
        }
        if (!(th instanceof SocketTimeoutException) && !(th instanceof UnknownHostException) && !(th instanceof SSLHandshakeException) && !(th instanceof SocketException) && !(th instanceof StreamResetException)) {
            return false;
        }
        return true;
    }

    public static boolean f(String str) {
        return "Invalid video info: null".equals(str);
    }

    public static boolean g(Throwable th) {
        if (!d(th) && !c(th)) {
            return false;
        }
        return true;
    }

    public static boolean h(Throwable th) {
        if (!d(th) && !b(th)) {
            return false;
        }
        return true;
    }
}
