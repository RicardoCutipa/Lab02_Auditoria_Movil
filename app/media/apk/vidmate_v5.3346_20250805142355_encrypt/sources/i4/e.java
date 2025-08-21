package i4;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: RxThreadFactory.java */
/* loaded from: classes.dex */
public final class e extends AtomicLong implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final String f1945a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1946b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1947c;

    /* compiled from: RxThreadFactory.java */
    /* loaded from: classes.dex */
    public static final class a extends Thread {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public e(String str) {
        this(5, str, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread;
        String str = this.f1945a + '-' + incrementAndGet();
        if (this.f1947c) {
            thread = new a(runnable, str);
        } else {
            thread = new Thread(runnable, str);
        }
        thread.setPriority(this.f1946b);
        thread.setDaemon(true);
        return thread;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return k3.e.f(c.b.c("RxThreadFactory["), this.f1945a, "]");
    }

    public e(int i6, String str, boolean z5) {
        this.f1945a = str;
        this.f1946b = i6;
        this.f1947c = z5;
    }
}
