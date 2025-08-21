package com.snaptube.extractor.pluginlib.common;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import o.gm3;
import o.jz;
import o.n69;
import o.sb2;
import o.x83;
/* loaded from: classes3.dex */
public class AvailabilityChecker implements x83 {
    private static final int MAX_DELAY_IN_SECONDS = 512;
    public static final String METHOD_IS_AVAILABLE = "isAvailable";
    public static final String METHOD_SETLOGGER = "setLogger";
    public static final String METHOD_WITH = "with";
    public static final String TAG = "AvailabilityChecker";
    private static volatile AvailabilityChecker instance;
    public static int sHttpStatus;
    private volatile Context context;
    private CountDownLatch countDownLatch;
    private Object pluginChecker;
    private long remoteCheckStartTime;
    private volatile Boolean result;
    private AtomicBoolean checkInProgress = new AtomicBoolean();
    private final Runnable checkStart = new a();
    private final Runnable checkRemote = new b();
    private final Runnable checkDone = new c();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int checkDelayFactor = 1;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!AvailabilityChecker.this.checkInProgress.get() && AvailabilityChecker.this.result == null) {
                AvailabilityChecker.this.doCheck();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00e2  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 300
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.extractor.pluginlib.common.AvailabilityChecker.b.run():void");
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AvailabilityChecker.this.checkInProgress.set(false);
            if (AvailabilityChecker.this.result == null) {
                AvailabilityChecker.this.scheduleNextCheck();
            } else {
                AvailabilityChecker.this.countDownLatch.countDown();
            }
        }
    }

    private AvailabilityChecker(@Nullable Context context) {
        this.checkInProgress.set(false);
        this.countDownLatch = new CountDownLatch(1);
        check();
        if (context != null) {
            this.context = context.getApplicationContext();
        }
    }

    private long calculateRemoteCheckDuration() {
        return SystemClock.elapsedRealtime() - this.remoteCheckStartTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doCheck() {
        try {
            if (sb2.v(this.context, true)) {
                this.result = Boolean.TRUE;
                if (!isSessionNeedRefresh()) {
                    this.handler.post(this.checkDone);
                    return;
                }
                this.countDownLatch.countDown();
            }
        } catch (Exception unused) {
        }
        this.checkInProgress.set(true);
        this.remoteCheckStartTime = SystemClock.elapsedRealtime();
        new Thread(this.checkRemote).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getNetworkCountryIso() {
        String str;
        String str2 = "";
        if (this.context == null) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService(AttributeType.PHONE);
            str2 = telephonyManager.getNetworkCountryIso();
            str = telephonyManager.getSimCountryIso();
        } catch (Throwable unused) {
            str = null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = gm3.d().f().e();
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        if (TextUtils.isEmpty(str)) {
            str = gm3.d().f().k();
        }
        if (!TextUtils.isEmpty(str)) {
            return str.toUpperCase();
        }
        return str;
    }

    private Boolean getResultFormPlugin() {
        if (this.pluginChecker == null || AvailabilityChecker.class.getClassLoader() == this.pluginChecker.getClass().getClassLoader()) {
            return null;
        }
        try {
            return (Boolean) this.pluginChecker.getClass().getMethod(METHOD_IS_AVAILABLE, null).invoke(this.pluginChecker, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private boolean isSessionNeedRefresh() {
        if (this.context == null) {
            return false;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            long q = sb2.q(this.context);
            long p = sb2.p(this.context);
            if (q <= 0 || p <= 0) {
                return false;
            }
            if (q - currentTimeMillis >= p / 2) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logFail(int i, String str, String str2) {
        jz.a(i, str, str2, calculateRemoteCheckDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logSuc(int i, long j) {
        jz.b(i, j, calculateRemoteCheckDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleNextCheck() {
        int i = this.checkDelayFactor * 2;
        if (i > 512) {
            i = 512;
        }
        this.checkDelayFactor = i;
        this.handler.postDelayed(this.checkStart, i * 1000);
    }

    private void updateContext(Context context) {
        if (this.context == null && context != null) {
            this.context = context.getApplicationContext();
        }
    }

    public static AvailabilityChecker with(@Nullable Context context) {
        if (instance == null) {
            synchronized (AvailabilityChecker.class) {
                try {
                    if (instance == null) {
                        instance = new AvailabilityChecker(context);
                    }
                } finally {
                }
            }
        }
        instance.updateContext(context);
        return instance;
    }

    public void check() {
        if (this.result != null) {
            return;
        }
        this.handler.post(this.checkStart);
    }

    @Override // o.x83
    public boolean checkAndWait(long j) {
        if (this.result != null) {
            return true;
        }
        check();
        try {
            return this.countDownLatch.await(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            return false;
        }
    }

    public void forceCheck() {
        if (this.result != null && this.result.booleanValue()) {
            return;
        }
        this.handler.post(this.checkStart);
    }

    @Override // o.x83
    public int getLastHttpStatusCode() {
        return sHttpStatus;
    }

    @Deprecated
    public boolean isAvailable() {
        return isAvailable(this.context != null ? true ^ n69.c(this.context) : true);
    }

    public void loadPluginImpl(ClassLoader classLoader) {
        try {
            this.pluginChecker = classLoader.loadClass(AvailabilityChecker.class.getName()).getMethod(METHOD_WITH, Context.class).invoke(null, this.context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onStoragePermissionGranted() {
        long q = sb2.q(this.context);
        if (q > 0) {
            sb2.E(this.context, q);
        }
    }

    public void setLogger(Object obj) {
    }

    @Override // o.x83
    public boolean isAvailable(boolean z) {
        Boolean resultFormPlugin = getResultFormPlugin();
        if (resultFormPlugin != null) {
            return resultFormPlugin.booleanValue();
        }
        return this.result == null ? z : this.result.booleanValue();
    }
}
