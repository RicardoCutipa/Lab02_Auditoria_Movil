package com.bytedance.sdk.component.dZO;

import com.bytedance.sdk.component.dZO.EW;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class bTk extends oA {
    private static volatile ThreadPoolExecutor AJB;
    public static lc NP;
    private static volatile ScheduledExecutorService YB;
    private static volatile ThreadPoolExecutor bTk;
    private static volatile ThreadPoolExecutor dZO;
    private static volatile ThreadPoolExecutor oA;
    private static volatile ThreadPoolExecutor oIF;
    private static volatile ThreadPoolExecutor seu;
    public static final int EW = Runtime.getRuntime().availableProcessors();
    public static int lc = 120;
    public static boolean Zd = true;

    public static ExecutorService AJB() {
        if (seu == null) {
            synchronized (bTk.class) {
                try {
                    if (seu == null) {
                        EW EW2 = new EW.C0118EW().EW("computation").EW(3).NP(10).EW(20L).EW(TimeUnit.SECONDS).EW(new PriorityBlockingQueue()).EW(dZO()).EW(oA.EW().createThreadFactory(10, "computation")).EW();
                        seu = EW2;
                        EW2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return seu;
    }

    public static void EW(dZO dzo) {
        if (oA == null) {
            NP();
        }
        if (dzo == null || oA == null) {
            return;
        }
        oA.execute(dzo);
    }

    public static ExecutorService NP() {
        if (oA == null) {
            synchronized (bTk.class) {
                try {
                    if (oA == null) {
                        oA = new EW.C0118EW().EW("init").EW(0).NP(10).EW(5L).EW(TimeUnit.SECONDS).EW(new SynchronousQueue()).EW(dZO()).EW(oA.EW().createThreadFactory(10, "init")).EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oA;
    }

    public static ExecutorService Zd() {
        if (dZO == null) {
            synchronized (bTk.class) {
                try {
                    if (dZO == null) {
                        EW EW2 = new EW.C0118EW().EW("log").NP(10).EW(4).EW(20L).EW(TimeUnit.SECONDS).EW(new PriorityBlockingQueue()).EW(dZO()).EW(oA.EW().createThreadFactory(10, "log")).EW();
                        dZO = EW2;
                        EW2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dZO;
    }

    public static ScheduledExecutorService bTk() {
        if (YB == null) {
            synchronized (bTk.class) {
                try {
                    if (YB == null) {
                        YB = Executors.newSingleThreadScheduledExecutor(oA.EW().createThreadFactory(5, "scheduled"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YB;
    }

    public static RejectedExecutionHandler dZO() {
        return new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.dZO.bTk.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    public static ExecutorService lc() {
        return EW(10);
    }

    public static ExecutorService oA() {
        if (AJB == null) {
            synchronized (bTk.class) {
                try {
                    if (AJB == null) {
                        EW EW2 = new EW.C0118EW().EW("aidl").NP(10).EW(2).EW(30L).EW(TimeUnit.SECONDS).EW(new PriorityBlockingQueue()).EW(dZO()).EW(oA.EW().createThreadFactory(10, "aidl")).EW();
                        AJB = EW2;
                        EW2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return AJB;
    }

    public static boolean oIF() {
        return Zd;
    }

    public static lc seu() {
        return NP;
    }

    public static void lc(dZO dzo) {
        if (dZO == null) {
            Zd();
        }
        if (dzo == null || dZO == null) {
            return;
        }
        dZO.execute(dzo);
    }

    public static ExecutorService EW(int i) {
        if (bTk == null) {
            synchronized (bTk.class) {
                try {
                    if (bTk == null) {
                        EW EW2 = new EW.C0118EW().EW("io").EW(2).NP(i).EW(20L).EW(TimeUnit.SECONDS).EW(new LinkedBlockingQueue()).EW(dZO()).EW(oA.EW().createThreadFactory(i, "io")).EW();
                        bTk = EW2;
                        EW2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bTk;
    }

    public static void lc(dZO dzo, int i) {
        if (dzo != null) {
            dzo.setPriority(i);
        }
        Zd(dzo);
    }

    public static void lc(int i) {
        lc = i;
    }

    public static void NP(dZO dzo) {
        if (bTk == null) {
            lc();
        }
        if (bTk != null) {
            bTk.execute(dzo);
        }
    }

    public static void Zd(dZO dzo) {
        if (AJB == null) {
            oA();
        }
        if (dzo == null || AJB == null) {
            return;
        }
        AJB.execute(dzo);
    }

    public static void oA(dZO dzo) {
        if (oIF == null) {
            NP(5);
        }
        if (dzo == null || oIF == null) {
            return;
        }
        oIF.execute(dzo);
    }

    public static void NP(dZO dzo, int i) {
        if (dzo != null) {
            dzo.setPriority(i);
        }
        lc(dzo);
    }

    public static void EW(dZO dzo, int i) {
        NP(dzo);
    }

    public static void EW(dZO dzo, int i, int i2) {
        if (bTk == null) {
            EW(i2);
        }
        if (dzo == null || bTk == null) {
            return;
        }
        dzo.setPriority(i);
        bTk.execute(dzo);
    }

    public static ExecutorService NP(int i) {
        if (oIF == null) {
            synchronized (bTk.class) {
                try {
                    if (oIF == null) {
                        EW EW2 = new EW.C0118EW().EW("ad").EW(2).NP(i).EW(20L).EW(TimeUnit.SECONDS).EW(new LinkedBlockingQueue()).EW(dZO()).EW(oA.EW().createThreadFactory(i, "ad")).EW();
                        oIF = EW2;
                        EW2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oIF;
    }

    public static void EW(boolean z) {
        Zd = z;
    }

    public static void EW(lc lcVar) {
        NP = lcVar;
    }
}
