package i4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: SchedulerPoolFactory.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f1956a;

    /* renamed from: b  reason: collision with root package name */
    public static final int f1957b;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReference<ScheduledExecutorService> f1958c = new AtomicReference<>();

    /* renamed from: d  reason: collision with root package name */
    public static final ConcurrentHashMap f1959d = new ConcurrentHashMap();

    /* compiled from: SchedulerPoolFactory.java */
    /* loaded from: classes.dex */
    public static final class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = new ArrayList(h.f1959d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    h.f1959d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b A[LOOP:0: B:21:0x003b->B:33:0x0071, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            i4.h.f1958c = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            i4.h.f1959d = r0
            java.lang.String r0 = "rx2.purge-enabled"
            r1 = 1
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto L18
            goto L20
        L18:
            java.lang.String r2 = "true"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
        L20:
            r0 = 1
        L21:
            i4.h.f1956a = r0
            java.lang.String r2 = "rx2.purge-period-seconds"
            if (r0 == 0) goto L34
            java.lang.String r0 = java.lang.System.getProperty(r2)     // Catch: java.lang.Throwable -> L33
            if (r0 != 0) goto L2e
            goto L34
        L2e:
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L33
            goto L35
        L33:
        L34:
            r0 = 1
        L35:
            i4.h.f1957b = r0
            boolean r0 = i4.h.f1956a
            if (r0 == 0) goto L75
        L3b:
            java.util.concurrent.atomic.AtomicReference<java.util.concurrent.ScheduledExecutorService> r0 = i4.h.f1958c
            java.lang.Object r2 = r0.get()
            java.util.concurrent.ScheduledExecutorService r2 = (java.util.concurrent.ScheduledExecutorService) r2
            if (r2 == 0) goto L46
            goto L75
        L46:
            i4.e r3 = new i4.e
            java.lang.String r4 = "RxSchedulerPurge"
            r3.<init>(r4)
            java.util.concurrent.ScheduledExecutorService r5 = java.util.concurrent.Executors.newScheduledThreadPool(r1, r3)
        L51:
            boolean r3 = r0.compareAndSet(r2, r5)
            if (r3 == 0) goto L59
            r0 = 1
            goto L60
        L59:
            java.lang.Object r3 = r0.get()
            if (r3 == r2) goto L51
            r0 = 0
        L60:
            if (r0 == 0) goto L71
            i4.h$a r6 = new i4.h$a
            r6.<init>()
            int r0 = i4.h.f1957b
            long r9 = (long) r0
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.SECONDS
            r7 = r9
            r5.scheduleAtFixedRate(r6, r7, r9, r11)
            goto L75
        L71:
            r5.shutdownNow()
            goto L3b
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.h.<clinit>():void");
    }
}
