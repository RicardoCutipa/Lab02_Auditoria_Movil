package o;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes4.dex */
public abstract class w30 {
    public ThreadPoolExecutor a;

    /* loaded from: classes4.dex */
    public abstract class a implements Runnable {
        public long a = 0;

        public a() {
        }

        public abstract void a();
    }

    /* loaded from: classes4.dex */
    public static final class b implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);
        public String b;

        public b(String str) {
            this.b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.b + " #" + this.a.getAndIncrement());
        }
    }

    public abstract void d(String str, String str2, mc2 mc2Var);

    public abstract void f(String str, String str2, String str3, mc2 mc2Var);

    public abstract void g(String str, String str2, int i, mc2 mc2Var);

    public abstract int h();

    public void c(String str, String str2, mc2 mc2Var) {
    }

    public void a(String str, String str2, String str3, mc2 mc2Var) {
    }

    public void e(String str, String str2, int i, mc2 mc2Var) {
    }

    public void b(String str, String str2, String str3, long j, mc2 mc2Var) {
    }
}
