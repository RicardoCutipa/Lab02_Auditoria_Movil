package com.bytedance.sdk.component.dZO;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ypP;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class EW extends ThreadPoolExecutor {
    private String EW;

    /* renamed from: com.bytedance.sdk.component.dZO.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0118EW {
        private RejectedExecutionHandler dZO;
        private String EW = "io";
        private int NP = 1;
        private long lc = 30;
        private TimeUnit Zd = TimeUnit.SECONDS;
        private int oA = Integer.MAX_VALUE;
        private BlockingQueue<Runnable> bTk = null;
        private ThreadFactory oIF = null;
        private int seu = 5;

        public C0118EW EW(String str) {
            this.EW = str;
            return this;
        }

        public C0118EW NP(int i) {
            this.seu = i;
            return this;
        }

        public C0118EW EW(int i) {
            this.NP = i;
            return this;
        }

        public C0118EW EW(long j) {
            this.lc = j;
            return this;
        }

        public C0118EW EW(TimeUnit timeUnit) {
            this.Zd = timeUnit;
            return this;
        }

        public C0118EW EW(BlockingQueue<Runnable> blockingQueue) {
            this.bTk = blockingQueue;
            return this;
        }

        public C0118EW EW(ThreadFactory threadFactory) {
            this.oIF = threadFactory;
            return this;
        }

        public C0118EW EW(RejectedExecutionHandler rejectedExecutionHandler) {
            this.dZO = rejectedExecutionHandler;
            return this;
        }

        public EW EW() {
            if (this.oIF == null) {
                this.oIF = oA.EW().createThreadFactory(this.seu, this.EW);
            }
            if (this.dZO == null) {
                this.dZO = bTk.dZO();
            }
            if (this.bTk == null) {
                this.bTk = new LinkedBlockingQueue();
            }
            return new EW(this.EW, this.NP, this.oA, this.lc, this.Zd, this.bTk, this.oIF, this.dZO);
        }
    }

    public EW(String str, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.EW = str;
    }

    private void EW(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e) {
            EW(runnable, e);
        } catch (Throwable th) {
            EW(runnable, th);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        BlockingQueue<Runnable> queue;
        super.afterExecute(runnable, th);
        if (bTk.oIF() && !TextUtils.isEmpty(this.EW) && (queue = getQueue()) != null) {
            String str = this.EW;
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case 3366:
                    if (str.equals("io")) {
                        c = 0;
                        break;
                    }
                    break;
                case 107332:
                    if (str.equals("log")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2993840:
                    if (str.equals("aidl")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    EW(queue, 2);
                    return;
                case 1:
                    EW(queue, 4);
                    return;
                case 2:
                    EW(queue, 2);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        BlockingQueue<Runnable> queue;
        if (runnable instanceof dZO) {
            EW(new NP((dZO) runnable, this));
        } else {
            EW(new NP(new dZO("unknown") { // from class: com.bytedance.sdk.component.dZO.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (bTk.oIF() && !TextUtils.isEmpty(this.EW) && (queue = getQueue()) != null) {
            String str = this.EW;
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case 3366:
                    if (str.equals("io")) {
                        c = 0;
                        break;
                    }
                    break;
                case 107332:
                    if (str.equals("log")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2993840:
                    if (str.equals("aidl")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    EW(queue, bTk.EW + 2, getCorePoolSize() * 2);
                    return;
                case 1:
                    EW(queue, 8, 8);
                    return;
                case 2:
                    EW(queue, 5, 5);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (!"io".equals(this.EW) && !"aidl".equals(this.EW)) {
            super.shutdown();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if (!"io".equals(this.EW) && !"aidl".equals(this.EW)) {
            return super.shutdownNow();
        }
        return Collections.emptyList();
    }

    private void EW(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        EW(runnable, (Throwable) outOfMemoryError);
    }

    private void EW(Runnable runnable, Throwable th) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                runnable.run();
            } catch (Throwable th2) {
                ypP.EW("", "try exc failed", th2);
            }
        }
    }

    private void EW(BlockingQueue<Runnable> blockingQueue, int i) {
        if (getCorePoolSize() == i || blockingQueue == null || blockingQueue.size() > 0) {
            return;
        }
        try {
            setCorePoolSize(i);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void EW(BlockingQueue<Runnable> blockingQueue, int i, int i2) {
        if (getCorePoolSize() == i || blockingQueue == null || blockingQueue.size() < i2) {
            return;
        }
        try {
            setCorePoolSize(i);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public String EW() {
        return this.EW;
    }
}
