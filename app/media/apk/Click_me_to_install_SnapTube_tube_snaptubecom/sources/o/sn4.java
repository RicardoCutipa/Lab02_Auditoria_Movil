package o;

import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class sn4 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final rx.c a() {
            rx.c W = rx.c.M(100L, 500L, TimeUnit.MILLISECONDS).W(yh.c());
            cr3.e(W, "interval(\n        PROGRE…dSchedulers.mainThread())");
            return W;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
