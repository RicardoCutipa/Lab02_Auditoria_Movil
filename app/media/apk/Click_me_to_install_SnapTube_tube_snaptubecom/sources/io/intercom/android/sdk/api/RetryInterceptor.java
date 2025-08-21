package io.intercom.android.sdk.api;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import o.gk6;
import o.iq3;
/* loaded from: classes5.dex */
class RetryInterceptor implements iq3 {
    private static final int MAX_RETRIES = 3;
    private final Sleeper sleeper;

    /* loaded from: classes5.dex */
    public static class Sleeper {
        public void sleep(int i) {
            try {
                TimeUnit.SECONDS.sleep(i);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public RetryInterceptor(Sleeper sleeper) {
        this.sleeper = sleeper;
    }

    public static int getRetryTimer(int i) {
        return (int) Math.pow(2.0d, i);
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) throws IOException {
        int i = 0;
        while (i <= 3) {
            try {
                return aVar.a(aVar.request());
            } catch (IOException e) {
                if (i != 3) {
                    i++;
                    this.sleeper.sleep(getRetryTimer(i));
                } else {
                    throw e;
                }
            }
        }
        throw new IOException("request failed due to network errors");
    }
}
