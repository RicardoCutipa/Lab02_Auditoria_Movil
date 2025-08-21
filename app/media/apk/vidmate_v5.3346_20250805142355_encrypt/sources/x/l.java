package x;

import com.nemo.vidmate.ShadowWorker;
import java.util.concurrent.TimeUnit;
import x.o;
/* compiled from: PeriodicWorkRequest.java */
/* loaded from: classes.dex */
public final class l extends o {

    /* compiled from: PeriodicWorkRequest.java */
    /* loaded from: classes.dex */
    public static final class a extends o.a<a, l> {
        public a(TimeUnit timeUnit) {
            super(ShadowWorker.class);
            g0.o oVar = this.f4630b;
            long j6 = 900000;
            long millis = timeUnit.toMillis(900000L);
            oVar.getClass();
            if (millis < 900000) {
                h.a().c(g0.o.f1450s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
                millis = 900000;
            }
            if (millis < 900000) {
                h.a().c(g0.o.f1450s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            } else {
                j6 = millis;
            }
            if (millis < 300000) {
                h.a().c(g0.o.f1450s, String.format("Flex duration lesser than minimum allowed value; Changed to %s", 300000L), new Throwable[0]);
                millis = 300000;
            }
            if (millis > j6) {
                h.a().c(g0.o.f1450s, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j6)), new Throwable[0]);
                millis = j6;
            }
            oVar.f1457h = j6;
            oVar.f1458i = millis;
        }

        @Override // x.o.a
        public final l b() {
            return new l(this);
        }

        @Override // x.o.a
        public final a c() {
            return this;
        }
    }

    public l(a aVar) {
        super(aVar.f4629a, aVar.f4630b, aVar.f4631c);
    }
}
