package g3;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
/* compiled from: Analytics.java */
/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* compiled from: Analytics.java */
    /* renamed from: g3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0021a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Runnable f1501a;

        public RunnableC0021a(Runnable runnable) {
            this.f1501a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(10);
            this.f1501a.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(new RunnableC0021a(runnable));
    }
}
