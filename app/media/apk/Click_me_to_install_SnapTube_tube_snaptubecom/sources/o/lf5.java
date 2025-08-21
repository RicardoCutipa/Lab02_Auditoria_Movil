package o;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
/* loaded from: classes4.dex */
public interface lf5 extends androidx.lifecycle.g {

    /* loaded from: classes4.dex */
    public static final class a {
        public static void a(lf5 lf5Var, j24 j24Var, Lifecycle.Event event) {
            cr3.f(j24Var, "source");
            cr3.f(event, NotificationCompat.CATEGORY_EVENT);
            int i = b.a[event.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        lf5Var.I();
                        return;
                    }
                    return;
                }
                lf5Var.a0();
                return;
            }
            lf5Var.E();
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    void E();

    void I();

    void a0();
}
