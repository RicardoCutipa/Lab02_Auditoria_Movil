package com.bytedance.sdk.openadsdk.mediation.adapter.util;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.mediation.EW.lc.lc;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class PAGMUtils {
    private static final Object EW = new Object();
    private static Handler NP;
    private static volatile Handler Zd;
    private static volatile HandlerThread lc;

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Handler getChildHandler() {
        if (lc != null && lc.isAlive()) {
            if (Zd == null) {
                synchronized (PAGMUtils.class) {
                    try {
                        if (Zd == null) {
                            Zd = new Handler(lc.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } else {
            synchronized (PAGMUtils.class) {
                try {
                    if (lc != null) {
                        if (!lc.isAlive()) {
                        }
                    }
                    HandlerThread handlerThread = new HandlerThread("csj_init_mtg", 10);
                    lc = handlerThread;
                    handlerThread.start();
                    Zd = new Handler(lc.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Zd;
    }

    public static ExecutorService getThreadExecutor() {
        return lc.oIF();
    }

    public static Handler getUiThreadHandler() {
        Handler handler;
        synchronized (EW) {
            try {
                if (NP == null) {
                    NP = new Handler(Looper.getMainLooper());
                }
                handler = NP;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static boolean isMainThread() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    public static void runOnUiThread(Runnable runnable) {
        if (isMainThread()) {
            runnable.run();
        } else {
            getUiThreadHandler().post(runnable);
        }
    }
}
