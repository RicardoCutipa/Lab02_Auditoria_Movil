package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.Logger;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class BlockingAnalyticsEventLogger implements AnalyticsEventReceiver, AnalyticsEventLogger {

    /* renamed from: a  reason: collision with root package name */
    public final CrashlyticsOriginAnalyticsEventLogger f484a;

    /* renamed from: b  reason: collision with root package name */
    public final int f485b;

    /* renamed from: c  reason: collision with root package name */
    public final TimeUnit f486c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f487d = new Object();
    public CountDownLatch e;

    public BlockingAnalyticsEventLogger(CrashlyticsOriginAnalyticsEventLogger crashlyticsOriginAnalyticsEventLogger, int i6, TimeUnit timeUnit) {
        this.f484a = crashlyticsOriginAnalyticsEventLogger;
        this.f485b = i6;
        this.f486c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void logEvent(String str, Bundle bundle) {
        synchronized (this.f487d) {
            Logger.getLogger().d("Logging Crashlytics event to Firebase");
            this.e = new CountDownLatch(1);
            this.f484a.logEvent(str, bundle);
            Logger.getLogger().d("Awaiting app exception callback from FA...");
            try {
                if (this.e.await(this.f485b, this.f486c)) {
                    Logger.getLogger().d("App exception callback received from FA listener.");
                } else {
                    Logger.getLogger().d("Timeout exceeded while awaiting app exception callback from FA listener.");
                }
            } catch (InterruptedException unused) {
                Logger.getLogger().d("Interrupted while awaiting app exception callback from FA listener.");
            }
            this.e = null;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void onEvent(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
