package o;

import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import o.iu6;
/* loaded from: classes5.dex */
public final class o45 extends iu6 {
    public static final RxThreadFactory c = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
    public final ThreadFactory b;

    public o45() {
        this(c);
    }

    @Override // o.iu6
    public iu6.c a() {
        return new io.reactivex.internal.schedulers.a(this.b);
    }

    public o45(ThreadFactory threadFactory) {
        this.b = threadFactory;
    }
}
