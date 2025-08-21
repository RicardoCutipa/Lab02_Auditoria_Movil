package o;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.d;
import rx.internal.schedulers.ScheduledAction;
import rx.internal.util.RxThreadFactory;
/* loaded from: classes5.dex */
public class p45 extends d.a implements qr7 {
    public static final boolean c;
    public static volatile Object g;
    public final ScheduledExecutorService a;
    public volatile boolean b;
    public static final Object h = new Object();
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public static final AtomicReference f = new AtomicReference();
    public static final int d = Integer.getInteger("rx.scheduler.jdk6.purge-frequency-millis", 1000).intValue();

    /* loaded from: classes5.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            p45.g();
        }
    }

    static {
        boolean z;
        boolean z2 = Boolean.getBoolean("rx.scheduler.jdk6.purge-force");
        int a2 = er5.a();
        if (!z2 && (a2 == 0 || a2 >= 21)) {
            z = true;
        } else {
            z = false;
        }
        c = z;
    }

    public p45(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (!l(newScheduledThreadPool) && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            h((ScheduledThreadPoolExecutor) newScheduledThreadPool);
        }
        this.a = newScheduledThreadPool;
    }

    public static void e(ScheduledExecutorService scheduledExecutorService) {
        e.remove(scheduledExecutorService);
    }

    public static Method f(ScheduledExecutorService scheduledExecutorService) {
        Method[] methods;
        for (Method method : scheduledExecutorService.getClass().getMethods()) {
            if (method.getName().equals("setRemoveOnCancelPolicy")) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Boolean.TYPE) {
                    return method;
                }
            }
        }
        return null;
    }

    public static void g() {
        try {
            Iterator it2 = e.keySet().iterator();
            while (it2.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it2.next();
                if (!scheduledThreadPoolExecutor.isShutdown()) {
                    scheduledThreadPoolExecutor.purge();
                } else {
                    it2.remove();
                }
            }
        } catch (Throwable th) {
            b62.e(th);
            xm6.j(th);
        }
    }

    public static void h(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        while (true) {
            AtomicReference atomicReference = f;
            if (((ScheduledExecutorService) atomicReference.get()) != null) {
                break;
            }
            ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge-"));
            if (f24.a(atomicReference, null, newScheduledThreadPool)) {
                a aVar = new a();
                int i = d;
                newScheduledThreadPool.scheduleAtFixedRate(aVar, i, i, TimeUnit.MILLISECONDS);
                break;
            }
            newScheduledThreadPool.shutdownNow();
        }
        e.putIfAbsent(scheduledThreadPoolExecutor, scheduledThreadPoolExecutor);
    }

    public static boolean l(ScheduledExecutorService scheduledExecutorService) {
        Method f2;
        if (c) {
            if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
                Object obj = g;
                Object obj2 = h;
                if (obj == obj2) {
                    return false;
                }
                if (obj == null) {
                    f2 = f(scheduledExecutorService);
                    if (f2 != null) {
                        obj2 = f2;
                    }
                    g = obj2;
                } else {
                    f2 = (Method) obj;
                }
            } else {
                f2 = f(scheduledExecutorService);
            }
            if (f2 != null) {
                try {
                    f2.invoke(scheduledExecutorService, Boolean.TRUE);
                    return true;
                } catch (IllegalAccessException e2) {
                    xm6.j(e2);
                } catch (IllegalArgumentException e3) {
                    xm6.j(e3);
                } catch (InvocationTargetException e4) {
                    xm6.j(e4);
                }
            }
        }
        return false;
    }

    @Override // rx.d.a
    public qr7 b(v3 v3Var) {
        return c(v3Var, 0L, null);
    }

    @Override // rx.d.a
    public qr7 c(v3 v3Var, long j, TimeUnit timeUnit) {
        if (this.b) {
            return ds7.c();
        }
        return i(v3Var, j, timeUnit);
    }

    public ScheduledAction i(v3 v3Var, long j, TimeUnit timeUnit) {
        Future<?> schedule;
        ScheduledAction scheduledAction = new ScheduledAction(xm6.p(v3Var));
        if (j <= 0) {
            schedule = this.a.submit(scheduledAction);
        } else {
            schedule = this.a.schedule(scheduledAction, j, timeUnit);
        }
        scheduledAction.add(schedule);
        return scheduledAction;
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        return this.b;
    }

    public ScheduledAction j(v3 v3Var, long j, TimeUnit timeUnit, xz0 xz0Var) {
        Future<?> schedule;
        ScheduledAction scheduledAction = new ScheduledAction(xm6.p(v3Var), xz0Var);
        xz0Var.a(scheduledAction);
        if (j <= 0) {
            schedule = this.a.submit(scheduledAction);
        } else {
            schedule = this.a.schedule(scheduledAction, j, timeUnit);
        }
        scheduledAction.add(schedule);
        return scheduledAction;
    }

    public ScheduledAction k(v3 v3Var, long j, TimeUnit timeUnit, bs7 bs7Var) {
        Future<?> schedule;
        ScheduledAction scheduledAction = new ScheduledAction(xm6.p(v3Var), bs7Var);
        bs7Var.a(scheduledAction);
        if (j <= 0) {
            schedule = this.a.submit(scheduledAction);
        } else {
            schedule = this.a.schedule(scheduledAction, j, timeUnit);
        }
        scheduledAction.add(schedule);
        return scheduledAction;
    }

    @Override // o.qr7
    public void unsubscribe() {
        this.b = true;
        this.a.shutdownNow();
        e(this.a);
    }
}
