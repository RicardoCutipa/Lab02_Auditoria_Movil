package o;

import java.util.concurrent.ThreadFactory;
/* loaded from: classes3.dex */
public final class q04 implements ThreadFactory {
    public final String a;

    public q04(String str) {
        cr3.f(str, "name");
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.a);
    }
}
