package rx.internal.schedulers;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import o.j58;
import o.ou2;
import o.xm6;
import rx.internal.util.RxThreadFactory;
/* loaded from: classes5.dex */
enum GenericScheduledExecutorServiceFactory {
    ;
    
    static final String THREAD_NAME_PREFIX = "RxScheduledExecutorPool-";
    static final RxThreadFactory THREAD_FACTORY = new RxThreadFactory(THREAD_NAME_PREFIX);

    public static ScheduledExecutorService create() {
        ou2 a2 = xm6.a();
        if (a2 == null) {
            return createDefault();
        }
        return (ScheduledExecutorService) a2.call();
    }

    public static ScheduledExecutorService createDefault() {
        return Executors.newScheduledThreadPool(1, threadFactory());
    }

    public static ThreadFactory threadFactory() {
        return THREAD_FACTORY;
    }

    public static GenericScheduledExecutorServiceFactory valueOf(String str) {
        j58.a(Enum.valueOf(GenericScheduledExecutorServiceFactory.class, str));
        return null;
    }
}
