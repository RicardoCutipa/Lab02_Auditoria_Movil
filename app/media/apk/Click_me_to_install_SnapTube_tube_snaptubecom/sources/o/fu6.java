package o;

import java.util.concurrent.TimeUnit;
import rx.d;
import rx.internal.subscriptions.SequentialSubscription;
/* loaded from: classes5.dex */
public abstract class fu6 {
    public static final long a = TimeUnit.MINUTES.toNanos(Long.getLong("rx.scheduler.drift-tolerance", 15).longValue());

    /* loaded from: classes5.dex */
    public static class a implements v3 {
        public long a;
        public long b;
        public long c;
        public final /* synthetic */ long d;
        public final /* synthetic */ long e;
        public final /* synthetic */ v3 f;
        public final /* synthetic */ SequentialSubscription g;
        public final /* synthetic */ d.a h;
        public final /* synthetic */ long i;

        public a(long j, long j2, v3 v3Var, SequentialSubscription sequentialSubscription, b bVar, d.a aVar, long j3) {
            this.d = j;
            this.e = j2;
            this.f = v3Var;
            this.g = sequentialSubscription;
            this.h = aVar;
            this.i = j3;
            this.b = j;
            this.c = j2;
        }

        @Override // o.v3
        public void call() {
            long j;
            this.f.call();
            if (!this.g.isUnsubscribed()) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(this.h.a());
                long j2 = fu6.a;
                long j3 = this.b;
                if (nanos + j2 >= j3) {
                    long j4 = this.i;
                    if (nanos < j3 + j4 + j2) {
                        long j5 = this.c;
                        long j6 = this.a + 1;
                        this.a = j6;
                        j = j5 + (j6 * j4);
                        this.b = nanos;
                        this.g.replace(this.h.c(this, j - nanos, TimeUnit.NANOSECONDS));
                    }
                }
                long j7 = this.i;
                long j8 = nanos + j7;
                long j9 = this.a + 1;
                this.a = j9;
                this.c = j8 - (j7 * j9);
                j = j8;
                this.b = nanos;
                this.g.replace(this.h.c(this, j - nanos, TimeUnit.NANOSECONDS));
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface b {
        long a();
    }

    public static qr7 a(d.a aVar, v3 v3Var, long j, long j2, TimeUnit timeUnit, b bVar) {
        long nanos;
        long nanos2 = timeUnit.toNanos(j2);
        if (bVar != null) {
            nanos = bVar.a();
        } else {
            nanos = TimeUnit.MILLISECONDS.toNanos(aVar.a());
        }
        long j3 = nanos;
        SequentialSubscription sequentialSubscription = new SequentialSubscription();
        SequentialSubscription sequentialSubscription2 = new SequentialSubscription(sequentialSubscription);
        sequentialSubscription.replace(aVar.c(new a(j3, timeUnit.toNanos(j) + j3, v3Var, sequentialSubscription2, bVar, aVar, nanos2), j, timeUnit));
        return sequentialSubscription2;
    }
}
