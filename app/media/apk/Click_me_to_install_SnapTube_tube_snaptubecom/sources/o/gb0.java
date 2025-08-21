package o;

import java.util.concurrent.CountDownLatch;
/* loaded from: classes5.dex */
public abstract class gb0 {
    public static void a(CountDownLatch countDownLatch, qr7 qr7Var) {
        if (countDownLatch.getCount() == 0) {
            return;
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            qr7Var.unsubscribe();
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e);
        }
    }
}
