package o;

import android.app.Activity;
import android.view.Window;
/* loaded from: classes4.dex */
public final class ju2 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Activity activity, boolean z) {
            cr3.f(activity, "activity");
            new androidx.core.view.c(activity.getWindow(), activity.getWindow().getDecorView());
            if (z) {
                Window window = activity.getWindow();
                cr3.e(window, "activity.window");
                io7.p(window, 0, 1, null);
                return;
            }
            Window window2 = activity.getWindow();
            cr3.e(window2, "activity.window");
            io7.t(window2, 0, 1, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
