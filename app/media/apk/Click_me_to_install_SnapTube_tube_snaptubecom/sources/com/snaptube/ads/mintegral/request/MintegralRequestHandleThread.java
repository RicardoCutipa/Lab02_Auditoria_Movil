package com.snaptube.ads.mintegral.request;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import o.cr3;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class MintegralRequestHandleThread {
    public static final MintegralRequestHandleThread a = new MintegralRequestHandleThread();
    public static final String b = "MintegralRequestHandleThread";
    public static final i14 c = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.snaptube.ads.mintegral.request.MintegralRequestHandleThread$handler$2
        @Override // o.tu2
        @NotNull
        public final Handler invoke() {
            HandlerThread handlerThread = new HandlerThread(MintegralRequestHandleThread.a.b());
            handlerThread.start();
            return new Handler(handlerThread.getLooper());
        }
    });

    public final Handler a() {
        return (Handler) c.getValue();
    }

    public final String b() {
        return b;
    }

    public final void c(Runnable runnable) {
        cr3.f(runnable, "runnable");
        a().post(runnable);
    }
}
