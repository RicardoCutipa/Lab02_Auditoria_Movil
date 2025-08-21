package io.intercom.android.sdk.api;

import androidx.annotation.VisibleForTesting;
import com.intercom.commons.utilities.TimeProvider;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.logger.LumberMill;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class RateLimiter {
    private final AppConfig appConfig;
    private int limitedRequestCount;
    private long periodStartTimestamp;
    private final TimeProvider timeProvider;
    private final Twig twig;

    public RateLimiter(AppConfig appConfig) {
        this(appConfig, TimeProvider.SYSTEM);
    }

    private boolean hasReachedMaxCount() {
        if (this.limitedRequestCount >= this.appConfig.getRateLimitCount()) {
            return true;
        }
        return false;
    }

    private boolean isInsideCurrentTimePeriod() {
        if (this.timeProvider.currentTimeMillis() - this.periodStartTimestamp < this.appConfig.getRateLimitPeriodMs()) {
            return true;
        }
        return false;
    }

    public boolean isLimited() {
        if (isInsideCurrentTimePeriod() && hasReachedMaxCount()) {
            return true;
        }
        return false;
    }

    public void logError() {
        this.twig.e("Your app is being rate limited because you're performing too many requests per minute", new Object[0]);
    }

    public void recordRequest() {
        if (!isInsideCurrentTimePeriod()) {
            this.periodStartTimestamp = this.timeProvider.currentTimeMillis();
            this.limitedRequestCount = 0;
        }
        this.limitedRequestCount++;
    }

    @VisibleForTesting
    public RateLimiter(AppConfig appConfig, TimeProvider timeProvider) {
        this.twig = LumberMill.getLogger();
        this.appConfig = appConfig;
        this.timeProvider = timeProvider;
    }
}
