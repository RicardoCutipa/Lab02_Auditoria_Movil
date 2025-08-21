package o;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;
import o.ic4;
import rx.d;
/* loaded from: classes5.dex */
public class rd2 extends rx.d {
    public static final rd2 b = new rd2();
    public final Handler a = new Handler(Looper.getMainLooper());

    /* loaded from: classes5.dex */
    public static class a extends ic4.a {
        public final Handler d;

        public a(Handler handler) {
            super(handler);
            this.d = handler;
        }

        @Override // o.ic4.a, rx.d.a
        public qr7 c(v3 v3Var, long j, TimeUnit timeUnit) {
            if (isUnsubscribed()) {
                return ds7.c();
            }
            if (j <= 0 && q18.b()) {
                ic4.b bVar = new ic4.b(v3Var, this.d);
                bVar.run();
                return bVar;
            }
            return super.c(v3Var, j, timeUnit);
        }
    }

    @Override // rx.d
    public d.a a() {
        return new a(this.a);
    }
}
