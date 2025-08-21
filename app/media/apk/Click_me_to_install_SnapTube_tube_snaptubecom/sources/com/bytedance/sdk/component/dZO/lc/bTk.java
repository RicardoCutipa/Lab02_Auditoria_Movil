package com.bytedance.sdk.component.dZO.lc;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ypP;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class bTk extends ThreadPoolExecutor {
    private final String EW;
    private int NP;
    private int Zd;
    private int bTk;
    private LinkedHashMap<String, com.bytedance.sdk.component.dZO.lc.EW.EW> dZO;
    private int lc;
    private int oA;
    private boolean oIF;

    /* loaded from: classes.dex */
    public static class EW {
        private String EW = "cache";
        private int NP = 4;
        private int lc = 100;
        private int Zd = 0;
        private long oA = 30000;
        private boolean bTk = false;
        private TimeUnit oIF = TimeUnit.MILLISECONDS;
        private int dZO = -1;
        private int seu = 20;
        private boolean AJB = false;
        private BlockingQueue<Runnable> YB = new PriorityBlockingQueue();
        private ThreadFactory ypP = null;

        public EW EW(String str) {
            this.EW = str;
            return this;
        }

        public EW NP(int i) {
            this.lc = i;
            return this;
        }

        public EW Zd(int i) {
            this.seu = i;
            return this;
        }

        public EW lc(int i) {
            this.Zd = i;
            return this;
        }

        public EW oA(int i) {
            this.dZO = i;
            return this;
        }

        public EW EW(int i) {
            this.NP = i;
            return this;
        }

        public EW NP(boolean z) {
            this.AJB = z;
            return this;
        }

        public EW EW(long j) {
            this.oA = j;
            return this;
        }

        public EW EW(boolean z) {
            this.bTk = z;
            return this;
        }

        public bTk EW() {
            if (this.ypP == null) {
                this.ypP = new Zd(this.EW);
            }
            if (this.NP < 0) {
                this.NP = 8;
            }
            if (this.NP == 0) {
                this.YB = new SynchronousQueue();
            }
            if (this.YB == null) {
                this.YB = new LinkedBlockingQueue();
            }
            if (this.lc > 100) {
                this.lc = 100;
            }
            int i = this.lc;
            int i2 = this.NP;
            if (i < i2) {
                this.lc = i2;
            }
            if (this.seu < 0) {
                this.seu = 20;
            }
            if (this.seu > 100) {
                this.seu = 100;
            }
            return new bTk(this);
        }
    }

    private void Zd() {
        try {
            if (this.Zd != 0 && getCorePoolSize() < this.oA) {
                int size = getQueue().size();
                if (getActiveCount() >= this.Zd && size >= this.bTk) {
                    setCorePoolSize(this.oA);
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void bTk() {
        if (getCompletedTaskCount() > this.NP) {
            oA EW2 = lc.EW();
            if (EW2 != null) {
                EW2.EW(this);
            }
            this.NP = -1;
        }
    }

    private void oA() {
        try {
            if (this.Zd != 0 && getCorePoolSize() > this.Zd && getQueue().size() == 0) {
                setCorePoolSize(this.Zd);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private boolean oIF() {
        if (this.NP > 0) {
            return true;
        }
        return false;
    }

    public void EW(EW ew) {
        try {
            if (ew.NP >= 0 && this.Zd != ew.NP) {
                int i = ew.NP;
                this.Zd = i;
                setCorePoolSize(i);
            }
            this.oA = ew.lc;
            this.bTk = ew.Zd;
            allowCoreThreadTimeOut(ew.bTk);
            this.NP = ew.dZO;
            this.lc = ew.seu;
            this.oIF = ew.AJB;
        } catch (Throwable th) {
            ypP.EW("PAGThreadPoolExecutor", th.getMessage());
        }
        String unused = ew.EW;
        int unused2 = ew.NP;
        int unused3 = ew.lc;
        long unused4 = ew.oA;
        int unused5 = ew.Zd;
        int unused6 = ew.seu;
        boolean unused7 = ew.AJB;
        BlockingQueue unused8 = ew.YB;
    }

    public String NP() {
        return this.EW;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        boolean z = runnable instanceof NP;
        if (z) {
            ((NP) runnable).lc(SystemClock.elapsedRealtime());
            try {
                if (oIF() && this.dZO != null) {
                    EW((NP) runnable);
                    bTk();
                }
            } catch (Exception e) {
                ypP.EW("PAGThreadPoolExecutor", e.getMessage());
            }
        }
        super.afterExecute(runnable, th);
        if (z) {
            NP np = (NP) runnable;
            np.NP();
            np.EW();
            np.lc();
            np.Zd();
            np.oA();
        }
        oA();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof NP) {
            ((NP) runnable).NP(SystemClock.elapsedRealtime());
        }
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bytedance.sdk.component.dZO.lc.EW NP;
        if (!(runnable instanceof NP)) {
            runnable = new NP("unknown", runnable) { // from class: com.bytedance.sdk.component.dZO.lc.bTk.3
                @Override // java.lang.Runnable
                public void run() {
                    Runnable dZO = dZO();
                    if (dZO != null) {
                        dZO.run();
                    }
                }
            };
        }
        if (!"cache".equals(this.EW)) {
            String name = Thread.currentThread().getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(Zd.EW(this.EW)) && (NP = lc.NP()) != null) {
                NP.EW(this, (NP) runnable);
            }
        }
        ((NP) runnable).EW(SystemClock.elapsedRealtime());
        try {
            super.execute(runnable);
            Zd();
        } catch (Throwable th) {
            EW(runnable, th);
        }
    }

    public boolean lc() {
        return this.oIF;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.EW)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if ("aidl".equals(this.EW)) {
            return Collections.emptyList();
        }
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        int i;
        String str;
        runnable.getClass();
        final RunnableFuture newTaskFor = newTaskFor(runnable, null);
        if (runnable instanceof NP) {
            NP np = (NP) runnable;
            i = np.EW();
            str = np.NP();
        } else {
            i = 6;
            str = "";
        }
        if (i == 0 || TextUtils.isEmpty(str)) {
            new RuntimeException();
        }
        execute(new NP(i, str) { // from class: com.bytedance.sdk.component.dZO.lc.bTk.2
            @Override // java.lang.Runnable
            public void run() {
                newTaskFor.run();
            }
        });
        return newTaskFor;
    }

    private bTk(EW ew) {
        super(ew.NP, Integer.MAX_VALUE, ew.oA, ew.oIF, ew.YB, ew.ypP);
        this.oIF = false;
        String unused = ew.EW;
        int unused2 = ew.NP;
        int unused3 = ew.lc;
        long unused4 = ew.oA;
        int unused5 = ew.Zd;
        int unused6 = ew.seu;
        boolean unused7 = ew.AJB;
        BlockingQueue unused8 = ew.YB;
        this.EW = ew.EW;
        this.Zd = ew.NP;
        this.oA = ew.lc;
        this.bTk = ew.Zd;
        allowCoreThreadTimeOut(ew.bTk);
        this.NP = ew.dZO;
        this.lc = ew.seu;
        this.oIF = ew.AJB;
        if (oIF()) {
            final int i = this.lc + 4;
            this.dZO = new LinkedHashMap<String, com.bytedance.sdk.component.dZO.lc.EW.EW>(i, 0.75f, true) { // from class: com.bytedance.sdk.component.dZO.lc.bTk.1
                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(Map.Entry<String, com.bytedance.sdk.component.dZO.lc.EW.EW> entry) {
                    if (size() > i) {
                        return true;
                    }
                    return false;
                }
            };
        }
    }

    private void EW(Runnable runnable, Throwable th) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Handler lc = lc.lc();
                if (lc != null) {
                    lc.post(runnable);
                    return;
                }
                return;
            }
            runnable.run();
        } catch (Throwable th2) {
            ypP.EW("PAGThreadPoolExecutor", "try exc failed", th2);
        }
    }

    private void EW(NP np) {
        LinkedHashMap<String, com.bytedance.sdk.component.dZO.lc.EW.EW> linkedHashMap = this.dZO;
        if (linkedHashMap != null) {
            com.bytedance.sdk.component.dZO.lc.EW.EW ew = linkedHashMap.get(np.NP());
            if (ew == null) {
                synchronized (linkedHashMap) {
                    try {
                        ew = linkedHashMap.get(np.NP());
                        if (ew == null) {
                            ew = new com.bytedance.sdk.component.dZO.lc.EW.EW();
                            linkedHashMap.put(np.NP(), ew);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ew.EW(np);
        }
    }

    public LinkedHashMap<String, com.bytedance.sdk.component.dZO.lc.EW.EW> EW() {
        return this.dZO;
    }
}
