package com.bytedance.sdk.openadsdk.mediation.EW.lc;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.bytedance.sdk.component.dZO.bTk;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class lc {
    private static final int AJB;
    static final /* synthetic */ boolean EW = true;
    private static final Object NP = new Object();
    private static volatile ThreadPoolExecutor Wd = null;
    private static final int YB;
    private static Handler Zd = null;
    private static Handler bTk = null;
    private static Handler dZO = null;
    private static volatile ThreadPoolExecutor dms = null;
    private static boolean lc = false;
    private static HandlerThread oA;
    private static HandlerThread oIF;
    private static HandlerThread seu;
    private static final ExecutorService ypP;

    static {
        EW();
        YB();
        ypP();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        AJB = availableProcessors;
        YB = Math.min(availableProcessors, 4);
        ypP = dms();
    }

    private static boolean AJB() {
        HandlerThread handlerThread = oA;
        if (handlerThread != null && handlerThread.isAlive() && bTk != null) {
            return true;
        }
        return false;
    }

    public static Handler EW() {
        HandlerThread handlerThread = oA;
        if (handlerThread != null && handlerThread.isAlive()) {
            if (bTk == null) {
                synchronized (lc.class) {
                    try {
                        if (bTk == null) {
                            bTk = new Handler(oA.getLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } else {
            synchronized (lc.class) {
                HandlerThread handlerThread2 = new HandlerThread("pagm_t_main", -19);
                oA = handlerThread2;
                handlerThread2.start();
                bTk = new Handler(oA.getLooper());
            }
        }
        return bTk;
    }

    public static Looper NP() {
        Looper looper;
        HandlerThread handlerThread = oA;
        if (handlerThread != null && handlerThread.isAlive()) {
            return oA.getLooper();
        }
        synchronized (lc.class) {
            HandlerThread handlerThread2 = new HandlerThread("pagm_t_main", -19);
            oA = handlerThread2;
            handlerThread2.start();
            looper = oA.getLooper();
        }
        return looper;
    }

    private static void YB() {
        HandlerThread handlerThread = new HandlerThread("pagm_t_token", -19);
        oIF = handlerThread;
        handlerThread.start();
    }

    public static Handler Zd() {
        HandlerThread handlerThread = oIF;
        if (handlerThread != null && handlerThread.isAlive()) {
            if (dZO == null) {
                synchronized (lc.class) {
                    try {
                        if (dZO == null) {
                            dZO = new Handler(oIF.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } else {
            synchronized (lc.class) {
                try {
                    HandlerThread handlerThread2 = oIF;
                    if (handlerThread2 != null) {
                        if (!handlerThread2.isAlive()) {
                        }
                    }
                    HandlerThread handlerThread3 = new HandlerThread("pagm_t_token", -19);
                    oIF = handlerThread3;
                    handlerThread3.start();
                    dZO = new Handler(oIF.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dZO;
    }

    public static boolean bTk() {
        if (oA().getLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static Executor dZO() {
        if (dms == null) {
            synchronized (bTk.class) {
                try {
                    if (dms == null) {
                        dms = new ThreadPoolExecutor(16, 16, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), EW("pagm_t_log_upload:"), new ThreadPoolExecutor.DiscardPolicy());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return dms;
        }
        return dms;
    }

    private static ExecutorService dms() {
        int i = YB;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), EW("pagm_t_executor:"), new ThreadPoolExecutor.DiscardOldestPolicy());
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception e) {
            Log.e("ThreadHelper", "stackerror:", e);
        } catch (NoSuchMethodError unused) {
        }
        return threadPoolExecutor;
    }

    public static boolean lc() {
        return AJB() && oA.getLooper() == Looper.myLooper();
    }

    public static Handler oA() {
        Handler handler;
        synchronized (NP) {
            try {
                if (Zd == null) {
                    if (!lc) {
                        Zd = new Handler(Looper.getMainLooper());
                    } else {
                        throw new RuntimeException("Did not yet override the UI thread");
                    }
                }
                handler = Zd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static ExecutorService oIF() {
        return ypP;
    }

    public static Executor seu() {
        if (Wd == null) {
            synchronized (bTk.class) {
                try {
                    if (Wd == null) {
                        Wd = new ThreadPoolExecutor(8, 8, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), EW("pagm_t_log_save:"), new ThreadPoolExecutor.DiscardPolicy());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return Wd;
        }
        return Wd;
    }

    private static void ypP() {
        HandlerThread handlerThread = new HandlerThread("pagm_t_log", -19);
        seu = handlerThread;
        handlerThread.start();
    }

    public static void lc(Runnable runnable) {
        EW(ypP, runnable);
    }

    public static void NP(Runnable runnable) {
        if (bTk()) {
            runnable.run();
        } else {
            oA().post(runnable);
        }
    }

    public static void EW(Runnable runnable) {
        if (AJB()) {
            if (lc()) {
                runnable.run();
                return;
            } else {
                bTk.post(runnable);
                return;
            }
        }
        EW().post(runnable);
    }

    public static void EW(Runnable runnable, long j) {
        if (AJB()) {
            bTk.postDelayed(runnable, j);
        } else {
            EW().postDelayed(runnable, j);
        }
    }

    public static ThreadFactory EW(final String str) {
        return new ThreadFactory() { // from class: com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.1
            private final AtomicInteger NP = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, str + " # " + this.NP.getAndIncrement());
            }
        };
    }

    public static ExecutorService EW(String str, int i, RejectedExecutionHandler rejectedExecutionHandler) {
        return new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(i), EW("pagm_t_single_".concat(String.valueOf(str))), rejectedExecutionHandler);
    }

    private static boolean EW(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
            return true;
        } catch (Exception e) {
            Log.e("ThreadHelper", "stackerror:", e);
            return false;
        }
    }
}
