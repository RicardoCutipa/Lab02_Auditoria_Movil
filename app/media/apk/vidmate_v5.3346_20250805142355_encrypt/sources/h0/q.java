package h0;

import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
/* compiled from: WorkTimer.java */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledExecutorService f1818a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f1819b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f1820c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1821d;

    /* compiled from: WorkTimer.java */
    /* loaded from: classes.dex */
    public class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        public int f1822a = 0;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            StringBuilder c6 = c.b.c("WorkManager-WorkTimer-thread-");
            c6.append(this.f1822a);
            newThread.setName(c6.toString());
            this.f1822a++;
            return newThread;
        }
    }

    /* compiled from: WorkTimer.java */
    /* loaded from: classes.dex */
    public interface b {
        void b(String str);
    }

    /* compiled from: WorkTimer.java */
    /* loaded from: classes.dex */
    public static class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final q f1823a;

        /* renamed from: b  reason: collision with root package name */
        public final String f1824b;

        public c(q qVar, String str) {
            this.f1823a = qVar;
            this.f1824b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this.f1823a.f1821d) {
                if (((c) this.f1823a.f1819b.remove(this.f1824b)) != null) {
                    b bVar = (b) this.f1823a.f1820c.remove(this.f1824b);
                    if (bVar != null) {
                        bVar.b(this.f1824b);
                    }
                } else {
                    x.h a6 = x.h.a();
                    String.format("Timer with %s is already marked as complete.", this.f1824b);
                    a6.getClass();
                }
            }
        }
    }

    static {
        x.h.b("WorkTimer");
    }

    public q() {
        a aVar = new a();
        this.f1819b = new HashMap();
        this.f1820c = new HashMap();
        this.f1821d = new Object();
        this.f1818a = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    public final void a(String str, b bVar) {
        synchronized (this.f1821d) {
            x.h a6 = x.h.a();
            String.format("Starting timer for %s", str);
            a6.getClass();
            b(str);
            c cVar = new c(this, str);
            this.f1819b.put(str, cVar);
            this.f1820c.put(str, bVar);
            this.f1818a.schedule(cVar, 600000L, TimeUnit.MILLISECONDS);
        }
    }

    public final void b(String str) {
        synchronized (this.f1821d) {
            if (((c) this.f1819b.remove(str)) != null) {
                x.h a6 = x.h.a();
                String.format("Stopping timer for %s", str);
                a6.getClass();
                this.f1820c.remove(str);
            }
        }
    }
}
