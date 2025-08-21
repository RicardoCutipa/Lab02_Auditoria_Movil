package com.snaptube.dataadapter.plugin;

import android.system.ErrnoException;
import com.snaptube.dataadapter.TraceContext;
import com.snaptube.dataadapter.exceptions.YouTubeDataAdapterException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import o.po6;
import o.s68;
import o.z18;
/* loaded from: classes3.dex */
class TraceAndTrackProxy {
    private void attachPreviousThrowable(Throwable th, Throwable th2) {
        if (th != null) {
            try {
                Throwable a = z18.a(th2);
                if (a != null) {
                    a.initCause(th);
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
    }

    private boolean filterError(Throwable th) {
        Throwable b = s68.b(th);
        if ((b instanceof UnknownHostException) || (b instanceof InterruptedIOException) || (b instanceof SocketException) || (b instanceof SSLException) || (b instanceof InterruptedException) || (b instanceof ErrnoException)) {
            return false;
        }
        return true;
    }

    private boolean filterMethod(String str) {
        return !YtbAdapterConfig.getBlackMethodSet().contains(str);
    }

    private void reportException(String str, Throwable th) {
        if (filterError(th) && filterMethod(str)) {
            po6.b(String.valueOf(System.currentTimeMillis()), str, new YouTubeDataAdapterException(th.getMessage(), th, TraceContext.getItems()));
        }
    }

    public Object invokeWithTrace(Object obj, String str, Method method, Object[] objArr) throws Throwable {
        return invokeWithTrace(obj, str, method, objArr, null);
    }

    public Object invokeWithTrack(Object obj, String str, Method method, Object[] objArr) throws Throwable {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Object invoke = method.invoke(obj, objArr);
            s68.c(method.getName(), str, System.currentTimeMillis() - currentTimeMillis);
            return invoke;
        } catch (Throwable th) {
            s68.e(method.getName(), th, str, System.currentTimeMillis() - currentTimeMillis);
            throw th;
        }
    }

    public Object invokeWithTrace(Object obj, String str, Method method, Object[] objArr, Throwable th) throws Throwable {
        try {
            TraceContext.log(String.format("Start: %s, engine = %s", method.getName(), str));
            return invokeWithTrack(obj, str, method, objArr);
        } catch (Throwable th2) {
            TraceContext.error(th2);
            attachPreviousThrowable(th, th2);
            throw th2;
        }
    }
}
