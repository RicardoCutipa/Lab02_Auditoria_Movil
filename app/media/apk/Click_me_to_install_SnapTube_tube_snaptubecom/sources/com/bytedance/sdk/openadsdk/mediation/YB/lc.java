package com.bytedance.sdk.openadsdk.mediation.YB;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class lc {
    private static volatile lc lc;
    private volatile String EW = "";
    private volatile ExecutorService NP = com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW("gaid", 2, new RejectedExecutionHandler() { // from class: com.bytedance.sdk.openadsdk.mediation.YB.lc.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    });

    /* loaded from: classes.dex */
    public class EW implements Callable<String> {
        private EW() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: EW */
        public String call() throws Exception {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
                if (advertisingIdInfo != null) {
                    String id = advertisingIdInfo.getId();
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("gaid-", "getAdvertisingId: ".concat(String.valueOf(id)));
                    lc.NP(id);
                }
            } catch (Throwable unused) {
            }
            try {
                AdvertisingIdClient.Info advertisingIdInfo2 = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
                if (advertisingIdInfo2 != null) {
                    lc.this.EW = advertisingIdInfo2.getId();
                    advertisingIdInfo2.isLimitAdTrackingEnabled();
                }
            } catch (Throwable unused2) {
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("AdvertisingIdHelper", "mGAId:" + lc.this.EW + " , get gaid consume time :" + (System.currentTimeMillis() - currentTimeMillis));
            return lc.this.EW;
        }
    }

    private lc() {
    }

    public String NP() {
        try {
            this.EW = fg.EW("tt_device_info", com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).NP("gaid", "");
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("gaid", "--==-- getGAIdTimeOut-mGAId = " + this.EW);
            if (TextUtils.isEmpty(this.EW)) {
                synchronized (this) {
                    if (this.NP != null) {
                        FutureTask futureTask = new FutureTask(new EW());
                        this.NP.execute(futureTask);
                        this.EW = (String) futureTask.get(500000L, TimeUnit.MICROSECONDS);
                        if (!TextUtils.isEmpty(this.EW)) {
                            this.NP.shutdown();
                            this.NP = null;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return this.EW;
    }

    public synchronized void lc() {
        try {
            this.EW = fg.EW("tt_device_info", com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).NP("gaid", "");
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("gaid", "--==-- initGAIdByAsyc-mGAId = " + this.EW);
            if (TextUtils.isEmpty(this.EW) && this.NP != null) {
                this.NP.execute(new FutureTask(new EW()));
            }
        } catch (Throwable unused) {
        }
    }

    public static lc EW() {
        if (lc == null) {
            synchronized (lc.class) {
                try {
                    if (lc == null) {
                        lc = new lc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return lc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        fg.EW("tt_device_info", com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).EW("gaid", str);
    }
}
